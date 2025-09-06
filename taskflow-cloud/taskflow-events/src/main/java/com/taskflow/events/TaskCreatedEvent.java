package com.taskflow.events;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskCreatedEvent {
    private Long taskId;
    private String title;
    private String username;
    private String dueDate;
}