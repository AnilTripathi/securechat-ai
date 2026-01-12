# Spring Security Demo Application

Professional Spring Boot application with Spring Security, OpenAI integration, REST API documentation, and modern web interface.

## Features

- **Security**: Form-based authentication with Spring Security
- **Database**: H2 in-memory database with JPA
- **AI Integration**: OpenAI ChatGPT integration using Spring AI
- **API Documentation**: OpenAPI/Swagger documentation
- **Web Interface**: Professional Bootstrap 5 UI
- **Authentication**: BCrypt password encoding
- **Auto-initialization**: Default users created on startup

## Prerequisites

- Java 21
- Maven 3.6+
- OpenAI API Key (optional for AI features)

## Setup

1. Clone the repository
2. Set your OpenAI API key (optional):
   ```bash
   export SPRING_AI_OPENAI_API_KEY=your-api-key-here
   ```
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

## Access Points

- **Login Page**: http://localhost:8080/login
- **Home Dashboard**: http://localhost:8080/home (after login)
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs
- **H2 Console**: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:testdb)

## Default Users

The application automatically creates these users on startup:

- **Admin**: `admin` / `admin123` (ROLE_ADMIN)
- **User**: `user` / `user123` (ROLE_USER)

## API Endpoints

- `POST /api/ai/chat` - Send message in request body (public access)
- `GET /api/ai/chat?message=your_message` - Send message as query parameter (public access)

## Architecture

```
src/
├── main/
│   ├── java/com/spring/security/
│   │   ├── SecurityAppApplication.java  # Main application class
│   │   ├── config/                     # Configuration classes
│   │   │   ├── SecurityConfig.java     # Spring Security configuration
│   │   │   ├── DataInitializer.java    # Database initialization
│   │   │   └── OpenApiConfig.java      # OpenAPI configuration
│   │   ├── controller/                 # REST and Web controllers
│   │   │   └── AuthController.java     # Authentication controller
│   │   ├── service/                    # Business logic layer
│   │   │   ├── UserService.java        # User service interface
│   │   │   └── impl/                   # Service implementations
│   │   │       └── UserServiceImpl.java
│   │   ├── repository/                 # Data access layer
│   │   │   └── UserRepository.java     # User repository
│   │   └── entity/                     # JPA entities
│   │       └── UserEntity.java        # User entity
│   └── resources/
│       ├── application.yml             # Application configuration
│       └── templates/                  # Thymeleaf templates
│           ├── login.html              # Login page
│           └── home.html               # Home dashboard
```

## Technology Stack

- **Backend**: Spring Boot 3.5.9, Spring Security, Spring Data JPA
- **AI**: Spring AI 1.1.2 with OpenAI integration
- **Database**: H2 (in-memory)
- **Frontend**: Thymeleaf, Bootstrap 5.3.0
- **Documentation**: OpenAPI 3 (SpringDoc)
- **Security**: BCrypt password encoding
- **Build Tool**: Maven
- **Java Version**: 21

## Security Features

- Form-based authentication with custom login page
- BCrypt password encoding
- Role-based access control (ADMIN/USER)
- Session management
- CSRF protection
- Public access to API documentation and AI endpoints
- Secure logout functionality

## Database Schema

The application uses H2 in-memory database with auto-generated schema:

```sql
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(255) NOT NULL
);
```