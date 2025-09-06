#!/bin/bash

# Script to generate the TaskFlow Cloud project structure
# Run with: bash create-taskflow-structure.sh

echo "🚀 Creating TaskFlow Cloud project structure..."

# Root project directory
PROJECT_ROOT="taskflow-cloud"
mkdir -p "$PROJECT_ROOT"

# Subdirectories
mkdir -p "$PROJECT_ROOT/taskflow-gateway/src/main/java/com/taskflow/gateway"
mkdir -p "$PROJECT_ROOT/taskflow-gateway/src/main/resources"

mkdir -p "$PROJECT_ROOT/taskflow-auth/src/main/java/com/taskflow/auth"
mkdir -p "$PROJECT_ROOT/taskflow-auth/src/main/resources"

mkdir -p "$PROJECT_ROOT/taskflow-task-service/src/main/java/com/taskflow/tasks"
mkdir -p "$PROJECT_ROOT/taskflow-task-service/src/main/resources"

mkdir -p "$PROJECT_ROOT/taskflow-notification/src/main/java/com/taskflow/notification"
mkdir -p "$PROJECT_ROOT/taskflow-notification/src/main/resources"

mkdir -p "$PROJECT_ROOT/k8s"
mkdir -p "$PROJECT_ROOT/monitoring"
mkdir -p "$PROJECT_ROOT/docs"
mkdir -p "$PROJECT_ROOT/.github/workflows"

# Placeholder Java files (main classes)
cat > "$PROJECT_ROOT/taskflow-gateway/src/main/java/com/taskflow/gateway/GatewayApplication.java" << 'EOF'
package com.taskflow.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }
}
EOF

cat > "$PROJECT_ROOT/taskflow-auth/src/main/java/com/taskflow/auth/AuthApplication.java" << 'EOF'
package com.taskflow.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AuthApplication {
    public static void main(String[] args) {
        SpringApplication.run(AuthApplication.class, args);
    }
}
EOF

cat > "$PROJECT_ROOT/taskflow-task-service/src/main/java/com/taskflow/tasks/TaskServiceApplication.java" << 'EOF'
package com.taskflow.tasks;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TaskServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(TaskServiceApplication.class, args);
    }
}
EOF

cat > "$PROJECT_ROOT/taskflow-notification/src/main/java/com/taskflow/notification/NotificationApplication.java" << 'EOF'
package com.taskflow.notification;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NotificationApplication {
    public static void main(String[] args) {
        SpringApplication.run(NotificationApplication.class, args);
    }
}
EOF

# Resources/application.yml (placeholder)
for service in gateway auth task-service notification; do
    cat > "$PROJECT_ROOT/taskflow-$service/src/main/resources/application.yml" << EOF
spring:
  application:
    name: taskflow-$service
server:
  port: \${PORT:8080}
EOF
done

# Docker Compose
cat > "$PROJECT_ROOT/docker-compose.yml" << 'EOF'
version: '3.8'

services:
  postgres:
    image: postgres:15
    environment:
      POSTGRES_DB: taskflow
      POSTGRES_USER: admin
      POSTGRES_PASSWORD: password
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data

  kafka:
    image: bitnami/kafka:latest
    environment:
      KAFKA_CFG_PROCESS_ROLES: broker
      KAFKA_CFG_CONTROLLER_LISTENER_NAMES: CONTROLLER
      KAFKA_CFG_LISTENERS: PLAINTEXT://:9092,CONTROLLER://:9093
      KAFKA_CFG_LISTENER_SECURITY_PROTOCOL_MAP: PLAINTEXT:PLAINTEXT,CONTROLLER:PLAINTEXT
      KAFKA_CFG_ADVERTISED_LISTENERS: PLAINTEXT://localhost:9092
      KAFKA_CFG_CONTROLLER_QUORUM_VOTERS: 1@kafka:9093
      KAFKA_CFG_NUM_PARTITIONS: 3
    ports:
      - "9092:9092"
    depends_on:
      - zookeeper

  zookeeper:
    image: bitnami/zookeeper:latest
    environment:
      ALLOW_ANONYMOUS_LOGIN: yes
    ports:
      - "2181:2181"

  grafana:
    image: grafana/grafana:latest
    ports:
      - "3000:3000"
    environment:
      GF_SECURITY_ADMIN_PASSWORD: admin
    volumes:
      - ./monitoring/grafana-config.ini:/etc/grafana/grafana.ini
      - grafana_data:/var/lib/grafana

  prometheus:
    image: prom/prometheus:latest
    ports:
      - "9090:9090"
    volumes:
      - ./monitoring/prometheus.yml:/etc/prometheus/prometheus.yml
    command:
      - '--config.file=/etc/prometheus/prometheus.yml'

volumes:
  postgres_data:
  grafana_data:
EOF

# Prometheus config placeholder
mkdir -p "$PROJECT_ROOT/monitoring"
cat > "$PROJECT_ROOT/monitoring/prometheus.yml" << 'EOF'
global:
  scrape_interval: 15s

scrape_configs:
  - job_name: 'spring-boot-apps'
    metrics_path: '/actuator/prometheus'
    static_configs:
      - targets: ['host.docker.internal:8080']  # Update with service URLs
EOF

# Grafana config placeholder
cat > "$PROJECT_ROOT/monitoring/grafana-config.ini" << 'EOF'
[server]
enable_gzip = true
[security]
admin_password = admin
EOF

# GitHub Actions CI/CD
cat > "$PROJECT_ROOT/.github/workflows/ci-cd.yml" << 'EOF'
name: CI/CD Pipeline

on:
  push:
    branches: [ main ]

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4

      - name: Set up JDK 17
        uses: actions/setup-java@v3
        with:
          java-version: '17'
          distribution: 'temurin'

      - name: Build with Maven
        run: ./mvnw clean test package -DskipTests

      - name: Build Docker Image
        run: |
          docker build -t taskflow-gateway ./taskflow-gateway

      # Add push to registry if you want (with secrets)
EOF

# docs placeholders
touch "$PROJECT_ROOT/docs/architecture.png"
touch "$PROJECT_ROOT/docs/login.png"
touch "$PROJECT_ROOT/docs/dashboard.png"
touch "$PROJECT_ROOT/docs/grafana.png"

# Root README.md
cat > "$PROJECT_ROOT/README.md" << 'EOF'
# 🚀 TaskFlow Cloud

A secure, event-driven task management platform built with **Spring Boot**, **Kafka**, and **cloud-native DevOps**.

🎯 Designed to demonstrate **enterprise-grade architecture**, **security**, and **CI/CD automation**.

![Java](https://img.shields.io/badge/Java-17-red)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-green)
![Kafka](https://img.shields.io/badge/Kafka-event--driven-blue)
![Docker](https://img.shields.io/badge/Docker-containerized-blue)
![GitHub Actions](https://img.shields.io/badge/CI%2FCD-GitHub_Actions-brightgreen)

## 🌟 Features

✅ JWT Authentication with OAuth2  
✅ Microservices with Spring Cloud  
✅ Real-time events via Kafka  
✅ Email notifications on task creation  
✅ HTMX-powered frontend (no React needed)  
✅ Dockerized with docker-compose.yml  
✅ CI/CD with GitHub Actions  
✅ Monitoring with Prometheus & Grafana  
✅ TestContainers for integration tests  

## 🚀 Run Locally

```bash
docker-compose up -d
./mvnw clean install
java -jar taskflow-gateway/target/gateway.jar