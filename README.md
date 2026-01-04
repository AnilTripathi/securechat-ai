# Demo AI Application

Professional Spring Boot application with OpenAI integration, REST API documentation, and modern web interface.

## Features

- OpenAI ChatGPT integration using Spring AI
- Professional web chat interface with modern UI/UX
- REST API endpoints for AI chat
- OpenAPI/Swagger documentation
- Thymeleaf templating with Bootstrap 5
- Service layer architecture
- Responsive design with animations

## Prerequisites

- Java 21
- Maven 3.6+
- OpenAI API Key

## Setup

1. Clone the repository
2. Set your OpenAI API key:
   ```bash
   export SPRING_AI_OPENAI_API_KEY=your-api-key-here
   ```
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

## Access Points

- **Web Chat Interface**: http://localhost:8080/chat
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

## API Endpoints

- `POST /api/ai/chat` - Send message in request body
- `GET /api/ai/chat?message=your_message` - Send message as query parameter

## Architecture

```
src/
├── main/
│   ├── java/com/demo/ai/
│   │   ├── controller/          # REST and Web controllers
│   │   ├── service/             # Business logic layer
│   │   │   └── impl/           # Service implementations
│   │   └── config/             # Configuration classes
│   └── resources/
│       ├── templates/          # Thymeleaf templates
│       └── static/css/         # CSS stylesheets
```

## Technology Stack

- **Backend**: Spring Boot 3.3.5, Spring AI 1.1.2
- **Frontend**: Thymeleaf, Bootstrap 5.3.0, Font Awesome 6.4.0
- **Documentation**: OpenAPI 3 (SpringDoc 2.6.0)
- **Build Tool**: Maven
- **Java Version**: 21

## Features Overview

### Web Interface
- Modern, professional chat UI with gradient backgrounds
- Real-time typing indicators and animations
- Markdown rendering for AI responses
- Responsive design for all devices
- Auto-scroll and message history

### API Integration
- Clean service layer architecture
- Interface-based design patterns
- Proper separation of concerns
- RESTful API endpoints

### Documentation
- Interactive Swagger UI
- Comprehensive API documentation
- Request/response examples