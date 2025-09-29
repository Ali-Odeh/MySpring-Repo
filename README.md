# MySpring MySQL - Course Management API

A Spring Boot REST API application for managing topics and courses with MySQL database integration.

## 📋 Overview

This project is a learning management system that provides RESTful APIs to manage educational topics and their associated courses. It demonstrates Spring Boot best practices including JPA/Hibernate integration, validation, exception handling, and API documentation with Swagger.

## 🚀 Features

- **Topic Management**: Create, read, update, and delete educational topics
- **Course Management**: Manage courses associated with topics
- **MySQL Integration**: Persistent data storage with MySQL database
- **Data Validation**: Input validation using Bean Validation annotations
- **Exception Handling**: Global exception handling for better error responses
- **API Documentation**: Interactive API documentation with Swagger UI
- **Logging**: Comprehensive logging configuration

## 🛠️ Technology Stack

- **Java**: 21
- **Spring Boot**: 3.5.6
- **Spring Data JPA**: Database abstraction layer
- **MySQL**: Primary database
- **Maven**: Build and dependency management
- **Swagger/OpenAPI**: API documentation
- **Bean Validation**: Input validation

## 📁 Project Structure

```
MySpring_MySQL/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/org/javadev/springbootquickstart/
│   │   │   │   ├── Controllers/          # REST Controllers
│   │   │   │   │   ├── CourseController.java
│   │   │   │   │   └── TopicController.java
│   │   │   │   ├── Entities/             # JPA Entities
│   │   │   │   │   ├── Course.java
│   │   │   │   │   └── Topic.java
│   │   │   │   ├── Exceptions/           # Exception Handling
│   │   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   │   └── ResourceAlreadyExistsException.java
│   │   │   │   ├── Repositories/         # Data Access Layer
│   │   │   │   │   ├── CourseRepository.java
│   │   │   │   │   └── TopicRepository.java
│   │   │   │   ├── Services/             # Business Logic
│   │   │   │   │   ├── CourseService.java
│   │   │   │   │   └── TopicService.java
│   │   │   │   └── SpringbootquickstartApplication.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/                        # Test classes
│   └── pom.xml                          # Maven configuration
└── logs/                                # Application logs
```

## ⚙️ Prerequisites

- **Java 21** or higher
- **Maven 3.6+**
- **MySQL 8.0+**
- **Git** (for cloning the repository)

## 🔧 Setup Instructions

### 1. Clone the Repository
```bash
git clone https://github.com/Ali-Odeh/MySpring-Repo.git
cd MySpring_MySQL
```

### 2. Database Setup
1. Install and start MySQL server
2. Create a database named `my_spring_p2`:
   ```sql
   CREATE DATABASE my_spring_p2;
   ```

### 3. Configure Database Connection
Update the database credentials in `app/src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/my_spring_p2
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 4. Build and Run
Navigate to the app directory and run:
```bash
cd app
mvn clean install
mvn spring-boot:run
```

The application will start on `http://localhost:8081`

## 📚 API Endpoints

### Topics API
- `GET /topics` - Get all topics
- `GET /topics/{id}` - Get topic by ID
- `POST /topics` - Create a new topic
- `PUT /topics/{id}` - Update an existing topic
- `DELETE /topics/{id}` - Delete a topic

### Courses API
- `GET /courses` - Get all courses
- `GET /courses/{id}` - Get course by ID
- `POST /courses` - Create a new course
- `PUT /courses/{id}` - Update an existing course
- `DELETE /courses/{id}` - Delete a course

## 📖 API Documentation

Once the application is running, you can access the interactive API documentation at:
- **Swagger UI**: http://localhost:8081/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8081/v3/api-docs

## 🔍 Sample API Usage

### Create a Topic
```bash
curl -X POST http://localhost:8081/topics \
  -H "Content-Type: application/json" \
  -d '{
    "id": "java",
    "name": "Java Programming",
    "description": "Learn Java programming fundamentals"
  }'
```

### Get All Topics
```bash
curl -X GET http://localhost:8081/topics
```

### Create a Course
```bash
curl -X POST http://localhost:8081/courses \
  -H "Content-Type: application/json" \
  -d '{
    "id": "spring-boot",
    "name": "Spring Boot Basics",
    "description": "Introduction to Spring Boot framework",
    "topicId": "java"
  }'
```

## 🗂️ Data Models

### Topic Entity
```json
{
  "id": "string (required, min: 1 char)",
  "name": "string (required, 2-100 chars)",
  "description": "string (optional)"
}
```

### Course Entity
```json
{
  "id": "string (required)",
  "name": "string (required)",
  "description": "string (optional)",
  "topic": "Topic object"
}
```

## 🔧 Configuration

### Application Properties
Key configurations in `application.properties`:
- **Server Port**: 8081
- **Database**: MySQL connection settings
- **JPA**: Hibernate DDL auto-update enabled
- **Logging**: File and console logging configured
- **Swagger**: API documentation enabled

## 📝 Logging

Application logs are written to:
- **Console**: Formatted output during development
- **File**: `logs/myspringapp.log` for persistent logging

 
