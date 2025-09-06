package com.taskflow.notification.consumer;

import com.taskflow.events.TaskCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class TaskEventConsumer {

    @KafkaListener(topics = "task-created", groupId = "notification-group")
    public void handleTaskCreated(TaskCreatedEvent event) {
        System.out.printf("🔔 New task: %s for %s%n", event.getTitle(), event.getUsername());
    }
}