package com.taskflow.tasks.controller;

import com.taskflow.tasks.dto.TaskRequest;
import com.taskflow.tasks.dto.TaskResponse;
import com.taskflow.tasks.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    // GET /api/tasks - Get all tasks for the logged-in user
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks(Principal principal) {
        List<TaskResponse> tasks = taskService.getAllTasks(principal);
        return ResponseEntity.ok(tasks);
    }

    // POST /api/tasks - Create a new task
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @RequestBody TaskRequest request,
            Principal principal) {
        TaskResponse task = taskService.createTask(request, principal);
        return ResponseEntity.ok(task);
    }

    // PUT /api/tasks/{id} - Update a task
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable Long id,
            @RequestBody TaskRequest request,
            Principal principal) {
        TaskResponse task = taskService.updateTask(id, request, principal);
        return ResponseEntity.ok(task);
    }

    // DELETE /api/tasks/{id} - Delete a task
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id, Principal principal) {
        taskService.deleteTask(id, principal);
        return ResponseEntity.noContent().build();
    }
}