# NextRound - AI Interview Prep Platform

NextRound is a full-stack AI-powered interview preparation platform that helps users practice technical interviews with personalized AI-generated evaluations and analytics.

Users can register, log in securely, attempt technical interview questions, receive AI-generated feedback, track performance metrics, and view interview history through an interactive dashboard.

---

# Features

## Authentication & Security
- JWT-based authentication
- Secure login & registration
- BCrypt password hashing
- Protected frontend routes
- Spring Security integration

---

## AI Interview System
- Dynamic technical interview questions
- AI-powered answer evaluation using Gemini AI
- Automatic score generation
- Multi-question interview rounds
- Interview completion summary

---

## Dashboard & Analytics
- Performance analytics
- Leaderboard system
- Recent interview activity
- User interview history
- Score tracking

---

## Frontend
- React + Vite
- Tailwind CSS
- Responsive UI
- Protected routing
- Dynamic API integration

---

## Backend
- Spring Boot
- REST APIs
- Spring Security
- JWT Authentication


## Database
- PostgreSQL
- Persistent interview data storage
- User-based interview tracking

---

## DevOps & Deployment
- Dockerized frontend and backend
- Docker Compose multi-container setup
- Environment variable configuration
- Production-ready architecture

---

# Tech Stack

| Layer | Technology |
|------|------|
| Frontend | React, Vite, Tailwind CSS |
| Backend | Spring Boot, Java |
| Security | Spring Security, JWT |
| Database | PostgreSQL |
| AI Integration | Gemini AI |
| DevOps | Docker, Docker Compose |

---

# Project Architecture

Frontend (React)
↓
REST API Calls
↓
Spring Boot Backend
↓
JWT Authentication & Business Logic
↓
PostgreSQL Database
↓
Gemini AI Evaluation Service

---

# API Endpoints

## Authentication
- POST `/auth/register`
- POST `/auth/login`

---

## Interview APIs
- POST `/api/interview/start`
- POST `/api/interview/answer`
- GET `/api/interview/leaderboard`
- GET `/api/interview/recent`
- GET `/api/interview/performance/summary`

---

# Docker Setup

## Run Entire Project

```bash
docker-compose up --build



Author

Sahil Thakur

Built as a full-stack AI engineering project using React, Spring Boot, PostgreSQL, Docker, and Gemini AI.