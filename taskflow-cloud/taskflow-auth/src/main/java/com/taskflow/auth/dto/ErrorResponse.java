package com.taskflow.auth.dto;

import lombok.Data;

@Data
public class ErrorResponse {
    private String message;
    private String field;
    private long timestamp;

    public ErrorResponse(String message) {
        this.message = message;
        this.timestamp = System.currentTimeMillis();
    }
}