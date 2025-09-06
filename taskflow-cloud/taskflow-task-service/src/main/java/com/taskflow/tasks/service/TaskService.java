package com.taskflow.tasks.service;

import com.taskflow.tasks.dto.TaskRequest;
import com.taskflow.tasks.dto.TaskResponse;
import com.taskflow.tasks.model.Task;
import com.taskflow.tasks.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import com.taskflow.events.TaskCreatedEvent;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final KafkaTemplate<String, TaskCreatedEvent> kafkaTemplate;

    public TaskService(TaskRepository taskRepository, KafkaTemplate<String, TaskCreatedEvent> kafkaTemplate) {
        this.taskRepository = taskRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    // Get all tasks for the logged-in user
    public List<TaskResponse> getAllTasks(Principal principal) {
        return taskRepository.findByUsername(principal.getName()).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // Create a new task
    public TaskResponse createTask(TaskRequest request, Principal principal) {
        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .completed(request.getCompleted() != null ? request.getCompleted() : false)
                .username(principal.getName())
                .build();

        Task saved = taskRepository.save(task);

//         TaskCreatedEvent event = new TaskCreatedEvent();
// event.setTaskId(saved.getId());
// event.setTitle(saved.getTitle());
// event.setUsername(saved.getUsername());
// event.setDueDate(null);
TaskCreatedEvent event = TaskCreatedEvent.builder()
            .taskId(saved.getId())
            .title(saved.getTitle())
            .username(saved.getUsername())
            .build();

kafkaTemplate.send("task-created", event);
        return toResponse(saved);
    }

    // Update an existing task (must belong to the user)
    public TaskResponse updateTask(Long id, TaskRequest request, Principal principal) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Task not found"));

        if (!task.getUsername().equals(principal.getName())) {
            throw new SecurityException("Access denied: You can only update your own tasks");
        }

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.getCompleted());

        return toResponse(taskRepository.save(task));
    }

    // Delete a task (must belong to the user)
    public void deleteTask(Long id, Principal principal) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Task not found"));

        if (!task.getUsername().equals(principal.getName())) {
            throw new SecurityException("Access denied: You can only delete your own tasks");
        }

        taskRepository.deleteById(id);
    }

    // Convert Task entity to TaskResponse DTO
    private TaskResponse toResponse(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .completed(task.getCompleted())
                .username(task.getUsername())
                .build();
    }

}