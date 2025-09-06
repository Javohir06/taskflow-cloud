package com.taskflow.tasks.dto;

import lombok.Data;

@Data
public class TaskRequest {
    private String title;
    private String description;
    private Boolean completed;
}