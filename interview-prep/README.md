# NextRound - AI Interview Prep Platform

## Overview

NextRound is a full-stack AI-powered interview preparation backend platform built using Spring Boot, PostgreSQL, JWT Authentication, and Gemini AI.

The platform allows users to:
- Register and securely authenticate using JWT
- Start interview sessions
- Submit interview answers
- Receive AI-generated evaluation feedback
- Track performance analytics
- View leaderboards and recent activity

The project focuses heavily on backend architecture, security, scalability, and AI integration.

---

# Features

## Authentication & Security
- JWT-based authentication
- BCrypt password hashing
- Stateless session management using Spring Security
- Protected APIs with role-based authorization

## Interview System
- Start interview sessions by category and difficulty
- Submit interview answers
- AI-based answer evaluation using Gemini API
- Dynamic AI score extraction

## Analytics & Platform Features
- Personalized interview history
- Performance summary analytics
- Leaderboard API
- Recent activity feed

## Backend Architecture
- Layered architecture (Controller → Service → Repository)
- DTO-based request handling
- Global exception handling
- Request validation
- Swagger/OpenAPI documentation

---

# Tech Stack

## Backend
- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate

## Database
- PostgreSQL

## Authentication
- JWT (JSON Web Tokens)
- BCrypt Password Encoder

## AI Integration
- Gemini API

## Documentation & Testing
- Swagger/OpenAPI
- Postman
- cURL

---

# Project Architecture

```text
Controller Layer
        ↓
Service Layer
        ↓
Repository Layer
        ↓
PostgreSQL Database