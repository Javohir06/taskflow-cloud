package com.taskflow.notification.event;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskCreatedEvent {
    private Long taskId;
    private String title;
    private String username;
    private String dueDate; // Optional
}