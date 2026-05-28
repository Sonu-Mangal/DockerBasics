# chat System - Chat Storage & Management API

A Spring Boot-based REST API for managing chat (Retrieval-Augmented Generation) chat sessions and messages, rate
limiting, and API key authentication.

## 📋 Table of Contents

- [Overview](#overview)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Setup Instructions](#setup-instructions)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [Available Endpoints](#available-endpoints)
- [Docker Deployment](#docker-deployment)
- [Troubleshooting](#troubleshooting)

---

## Overview

The **chat System** is a backend service designed to store and manage chat sessions and messages for chat-based chatbot
applications. It provides comprehensive APIs for:

- Creating and managing chat sessions
- Adding and retrieving chat messages
- Session metadata management (renaming, favorites)
- Rate limiting and API key authentication

---

## Tech Stack

- **Framework**: Spring Boot 3.3.0
- **Language**: Java 21
- **Database**: MySQL 8.0
- **Authentication**: API Key-based authentication
- **Rate Limiting**: Bucket4j
- **Documentation**: SpringDoc OpenAPI/Swagger
- **Build Tool**: Maven
- **Logging**: SLF4J + Logback
- **ORM**: Spring Data JPA with Hibernate

---

## Prerequisites

### Required

- Java 21 (JDK 21)
- Maven 3.6+
- MySQL 8.0+

### Optional

- Docker & Docker Compose (for containerized deployment)
- Postman or cURL (for API testing)

---

## Setup Instructions

### 1. Clone the Repository

```bash
git clone <repository-url>
cd DockerBasics
```

### 2. Configure Environment Variables

#### Option A: Using .env file

```bash
cp .env.example .env
# Edit .env with your configuration
nano .env
```

#### Option B: Set System Environment Variables

```bash
export DB_URL=jdbc:mysql://localhost:3306/chat_service_db
export DB_USERNAME=root
export DB_PASSWORD=your_password
```

### 3. Create Database

```bash
mysql -u root -p
CREATE DATABASE chat_service_db;
EXIT;
```

### 4. Build the Application

```bash
mvn clean install
```

### 5. Run Database Migrations

Migrations run automatically on startup (configured via `spring.jpa.hibernate.ddl-auto=update`)

---

## Running the Application

### Option 1: Local Development

#### Using Maven

```bash
mvn spring-boot:run
```

#### Using IDE

- Open the project in your IDE (IntelliJ IDEA, Eclipse, VS Code)
- Run `DockerBasicsApplication.java` as Java Application

#### Using Compiled JAR

```bash
java -jar target/DockerBasics-1.0-SNAPSHOT.jar
```

### Option 2: Docker Deployment

#### Using Docker Compose

```bash
docker-compose up -d
```

#### Using Docker CLI

```bash
docker build -t chat-system:latest .
docker run -d \
  -e DB_URL=jdbc:mysql://mysql:3306/chat_service_db \
  -e DB_USERNAME=root \
  -e DB_PASSWORD=password \
  -p 8080:8080 \
  --name chat-system \
  chat-system:latest
```

### Verify Application is Running

```bash
curl -X GET http://localhost:8080/swagger-ui.html
# Expected: Swagger UI page loads successfully
```

---

## API Documentation

### Base URL

```
http://localhost:8080
```

### Response Format

## Available Endpoints

### 1. Create Chat Session

**Endpoint:** `POST /chat/session`

**Request Body:**

```json
{
  "userName": "sonu mangal",
  "sessionName": "Chat with Support Team"
}
```

**Response (201 Created):**

```json
{
  "sessionId": 1,
  "userName": "sonu mangal",
  "sessionName": "Chat with Support Team",
  "favourite": false,
  "createdAt": "2026-05-13T10:00:00Z"
}
```

**Example cURL:**

```bash
curl -X POST http://localhost:8080/chat/session \
  -H "Content-Type: application/json" \
  -d '{
    "userName": "sonu mangal",
    "sessionName": "Chat with Support Team"
  }'
```

---

### 2. Add Message to Session

**Endpoint:** `POST /chat/session/{sessionId}/message`

**URL Parameters:**

- `sessionId`: ID of the chat session (Long)

**Request Body:**

```json
{
  "senderType": "USER",
  "message": "Hello, how can I help?",
  "ragContext": "context-key-123"
}
```

**Response (201 Created):**

```json
"Message added successfully with message ID: 5"
```

**Example cURL:**

```bash
curl -X POST http://localhost:8080/chat/session/1/message \
  -H "Content-Type: application/json" \
  -d '{
    "senderType": "USER",
    "message": "What is RAG?",
    "ragContext": "context-123"
  }'
```

---

### 3. Get Message History

**Endpoint:** `GET /chat/session/{sessionId}/messageHistory`

**URL Parameters:**

- `sessionId`: ID of the chat session (Long)

**Response (200 OK):**

```json
{
  "sessionId": 1,
  "sessionName": "Chat with Support Team",
  "userName": "sonu mangal",
  "favourite": false,
  "createdAt": "2026-05-13T10:00:00Z",
  "messages": [
    {
      "message": "What is RAG?",
      "senderType": "USER",
      "ragContext": "context-123",
      "createdAt": "2026-05-13T10:05:00Z"
    },
    {
      "message": "RAG stands for Retrieval-Augmented Generation",
      "senderType": "ASSISTANT",
      "ragContext": null,
      "createdAt": "2026-05-13T10:06:00Z"
    }
  ]
}
```

### 4. Rename Chat Session

**Endpoint:** `PATCH /chat/session/{sessionId}/rename`

**URL Parameters:**

- `sessionId`: ID of the chat session (Long)

**Request Body:**

```json
{
  "sessionName": "Updated Session Name"
}
```

**Response (200 OK):**

```json
{
  "sessionId": 1,
  "userName": "sonu mangal",
  "sessionName": "Chat with IT Team",
  "favourite": false,
  "createdAt": "2026-05-13T10:00:00Z"
}
```

**Example cURL:**

```bash
curl -X PATCH http://localhost:8080/chat/session/1/rename \
  -H "Content-Type: application/json" \
  -d '{
    "sessionName": "Important Chat"
  }'
```

---

### 5. Mark Session as Favourite

**Endpoint:** `PATCH /chat/session/{sessionId}/favourite`

**URL Parameters:**

- `sessionId`: ID of the chat session (Long)

**Query Parameters:**

- `favorite`: Boolean (true to mark as favorite, false to unmark)

**Response (200 OK):**

```json
{
  "sessionId": 1,
  "userName": "sonu mangal",
  "sessionName": "Important Chat",
  "favourite": true,
  "createdAt": "2026-05-13T10:00:00Z"
}
```

**Example cURL:**

Mark as favourite:

```bash
curl -X PATCH "http://localhost:8080/chat/session/1/favourite?favorite=true" \
```

Unmark as favourite:

```bash
curl -X PATCH "http://localhost:8080/chat/session/1/favourite?favorite=false" \
```

---

## Docker Deployment

### docker-compose.yml

The project includes a complete Docker setup:

```bash
# Start all services (API + MySQL)
docker-compose up --build -d

# View logs
docker-compose logs -f chat-system

# Stop services
docker-compose down
```

### Services:

- **chat-system**: Spring Boot application (port 8080)
- **mysql**: MySQL database (port 3306)

### Access Points:

- API: `http://localhost:8080`
- Database: `mysql://localhost:3306` (username: root, password: from .env)

---

## Troubleshooting

### 1. Cannot Connect to Database

```
Error: SQLException: Unable to acquire a Connection
```

**Solution:**

```bash
# Check MySQL is running
docker-compose ps

# Verify connection string
echo $DB_URL
# Should be: jdbc:mysql://mysql:3306/chat_service_db
```

**Solution:**

### 3. Port Already in Use

```
Error: Address already in use: 0.0.0.0:8080
```

**Solution:**

```bash
# Change port in .env
SERVER_PORT=8083
```