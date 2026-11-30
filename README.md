# TaskFlow

A task management application built with Java, Spring Boot and PostgreSQL.

TaskFlow is a project focused on building a structured backend application using
REST APIs, Spring Boot, Spring Data JPA and PostgreSQL.

Currently under development.

## About the Project

TaskFlow is a task management application that allows users to create, retrieve,
update and delete tasks.

The project is being developed to explore real-world backend development concepts,
including layered architecture, database integration, REST API development,
authentication and full-stack application development.

## Technologies Used

### Backend
- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Hibernate
- PostgreSQL

### Development Tools
- Maven
- Git
- GitHub
- Visual Studio Code
- Postman

## Features

### Currently Implemented

- Create tasks
- Retrieve all tasks
- Retrieve a task by ID
- Update existing tasks
- Delete tasks
- RESTful API endpoints
- PostgreSQL database integration
- JPA and Hibernate integration
- Layered backend architecture
- Controller, Service and Repository layers

### Planned Features

- DTOs (Data Transfer Objects)
- Input validation
- Global exception handling
- User registration and authentication
- Spring Security and JWT
- User-specific task management
- Task priorities and deadlines
- Pagination and sorting
- Unit and integration testing
- Docker containerisation
- React frontend
- Cloud deployment

## Project Structure

```text
taskflow/
│
├── src/
│   ├── main/
│   │   ├── java/taskflow/
│   │   │   ├── controller/
│   │   │   │   ├── HelloController.java
│   │   │   │   └── TaskController.java
│   │   │   │
│   │   │   ├── model/
│   │   │   │   └── Task.java
│   │   │   │
│   │   │   ├── repository/
│   │   │   │   └── TaskRepository.java
│   │   │   │
│   │   │   ├── service/
│   │   │   │   └── TaskService.java
│   │   │   │
│   │   │   └── TaskflowApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties (local configuration)
│   │
│   └── test/
│
├── .gitignore
├── pom.xml
├── mvnw
└── mvnw.cmd
```

## API Endpoints

Base URL:

`http://localhost:8080`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/hello` | Check backend availability |
| GET | `/tasks` | Retrieve all tasks |
| GET | `/tasks/{id}` | Retrieve a task by ID |
| POST | `/tasks` | Create a new task |
| PUT | `/tasks/{id}` | Update an existing task |
| DELETE | `/tasks/{id}` | Delete a task |

### Example: Create a Task

POST `/tasks`

Request Body:

```json
{
  "title": "Learn Spring Boot",
  "description": "Build the TaskFlow backend",
  "status": "IN_PROGRESS"
}
```

## Database

TaskFlow currently uses PostgreSQL for persistent data storage.

Spring Data JPA and Hibernate handle object-relational mapping and database
operations.

The application uses the following database:

`taskflow_db`

## Installation and Setup

### Prerequisites

- Java Development Kit (JDK) 21
- PostgreSQL
- Git

### 1. Clone the repository

```bash
git clone https://github.com/amaanali2/TaskFlow.git
```

### 2. Navigate to the project directory

```bash
cd TaskFlow
```

### 3. Create the PostgreSQL database

```sql
CREATE DATABASE taskflow_db;
```

### 4. Configure database connection

Create a local `application.properties` file inside:

`src/main/resources/`

Add your PostgreSQL connection settings:

```properties
spring.application.name=taskflow

spring.datasource.url=jdbc:postgresql://localhost:5432/taskflow_db
spring.datasource.username=YOUR_POSTGRES_USERNAME
spring.datasource.password=YOUR_LOCAL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Replace the placeholders with your local PostgreSQL credentials.

**Important:** Keep your application.properties file private.
It is excluded through `.gitignore` and should never contain committed passwords.

### 5. Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The backend will start at:

`http://localhost:8080`

### 6. Test the APIs

Use Postman to test the available REST API endpoints.

## Future Improvements

TaskFlow is actively being developed.

Planned improvements include:

- Professional API architecture using DTOs
- Request validation and exception handling
- Authentication and authorisation
- JWT-based security
- Advanced database operations
- Automated testing
- Docker and Docker Compose
- React-based frontend
- Cloud deployment

## Author

**Amaan**

GitHub: [@amaanali2](https://github.com/amaanali2)

---

Built as a hands-on project to learn and practise Java backend and full-stack development.