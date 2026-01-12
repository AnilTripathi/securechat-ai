# SecureChat AI - Spring Boot Security & AI Chat Application

A professional Spring Boot application featuring secure authentication, AI-powered chat interfaces, and modern web design. Built with Spring Security, OpenAI integration, and responsive Bootstrap UI.

## 🚀 Features

- **🔐 Security**: Form-based authentication with Spring Security
- **💾 Database**: H2 in-memory database with JPA
- **🤖 AI Integration**: OpenAI ChatGPT integration using Spring AI
- **📚 API Documentation**: OpenAPI/Swagger documentation
- **🎨 Web Interface**: Professional Bootstrap 5 UI with Thymeleaf layouts
- **🔒 Authentication**: BCrypt password encoding
- **⚡ Auto-initialization**: Default users created on startup
- **🐳 Docker Support**: Containerized deployment ready

## 📋 Prerequisites

- Java 21 (LTS)
- Maven 3.6+
- Docker (optional)
- OpenAI API Key (optional for AI features)

## 🛠️ Quick Start

### Local Development

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd securechat-ai
   ```

2. **Set OpenAI API key** (optional):
   ```bash
   export OPENAI_API_KEY=your-api-key-here
   ```

3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

### Docker Deployment

1. **Using Docker Compose** (Recommended):
   ```bash
   export OPENAI_API_KEY=your-api-key-here
   docker-compose up --build
   ```

2. **Using Docker directly**:
   ```bash
   docker build -t securechat-ai .
   docker run -p 8080:8080 -e OPENAI_API_KEY=your-key securechat-ai
   ```

## 🌐 Access Points

- **🏠 Login Page**: http://localhost:8080/login
- **📊 Home Dashboard**: http://localhost:8080/home (after login)
- **💬 AI Chat**: http://localhost:8080/chat (professional chat interface)
- **🔄 Streaming Chat**: http://localhost:8080/stream-chat (real-time responses)
- **📖 Swagger UI**: http://localhost:8080/swagger-ui.html
- **📄 OpenAPI JSON**: http://localhost:8080/v3/api-docs
- **🗄️ H2 Console**: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:testdb)

## 👥 Default Users

The application automatically creates these users on startup:

- **Admin**: `admin` / `admin123` (ROLE_ADMIN)
- **User**: `user` / `user123` (ROLE_USER)

## 🔌 API Endpoints

- `POST /api/ai/chat` - Send message in request body (public access)
- `GET /api/ai/chat?message=your_message` - Send message as query parameter (public access)

## 🏗️ Architecture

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
│       ├── static/css/                 # Custom stylesheets
│       │   └── chat.css               # Chat interface styles
│       └── templates/                  # Thymeleaf templates
│           ├── layout/                 # Layout fragments
│           │   ├── layout.html         # Master layout
│           │   ├── header.html         # Navigation header
│           │   └── footer.html         # Page footer
│           ├── login.html              # Login page
│           ├── home.html               # Dashboard
│           ├── chat.html               # Basic chat
│           ├── chat-professional.html  # Professional chat UI
│           └── stream-chat.html        # Streaming chat interface
```

## 🛠️ Technology Stack

- **Backend**: Spring Boot 3.5.9, Spring Security, Spring Data JPA
- **AI**: Spring AI 1.1.2 with OpenAI integration
- **Database**: H2 (in-memory)
- **Frontend**: Thymeleaf, Bootstrap 5.3.0, Font Awesome 6.4.0
- **Documentation**: OpenAPI 3 (SpringDoc)
- **Security**: BCrypt password encoding
- **Build Tool**: Maven
- **Java Version**: 21 (LTS)
- **Containerization**: Docker & Docker Compose

## 🔒 Security Features

- Form-based authentication with custom login page
- BCrypt password encoding for secure password storage
- Role-based access control (ADMIN/USER)
- Session management with Spring Security
- CSRF protection (disabled for H2 console and API endpoints)
- Public access to API documentation and AI endpoints
- Secure logout functionality
- Thymeleaf Spring Security integration

## 🗄️ Database Schema

The application uses H2 in-memory database with auto-generated schema:

```sql
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(255) NOT NULL
);
```

## 🎨 UI Features

- **Responsive Design**: Mobile-first Bootstrap 5 layout
- **Professional Chat Interface**: Modern gradient design with animations
- **Real-time Streaming**: Live AI response streaming
- **Thymeleaf Layouts**: Reusable header/footer fragments
- **Custom Styling**: Professional chat.css with smooth animations
- **Font Awesome Icons**: Modern iconography throughout

## 🚀 Deployment

### Production Considerations

1. **Environment Variables**:
   ```bash
   OPENAI_API_KEY=your-production-api-key
   SPRING_PROFILES_ACTIVE=prod
   ```

2. **Database**: Replace H2 with production database (PostgreSQL, MySQL)

3. **Security**: Update default passwords and enable HTTPS

4. **Monitoring**: Add application monitoring and logging

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is licensed under the MIT License.

---

**SecureChat AI** - A modern, secure, and AI-powered chat application built with Spring Boot.