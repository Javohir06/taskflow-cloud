package com.taskflow.auth.dto;



import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class LoginResponse {
    private String token;
    private String username;
    private String role;
}
