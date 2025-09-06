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
