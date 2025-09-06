package com.taskflow.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.taskflow.auth.model.User;
import com.taskflow.auth.repository.UserRepository;

import com.taskflow.auth.model.Role;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class AuthApplication implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(AuthApplication.class, args);
    }
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("user").isEmpty()) {
            User user = User.builder()
                .username("user")
                .password(passwordEncoder.encode("password"))
        .email("user@taskflow.dev") 
                .role(Role.USER)
                .build();
            userRepository.save(user);
        }
    }
}
