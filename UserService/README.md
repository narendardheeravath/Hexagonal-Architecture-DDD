# UserService

A Spring Boot REST API for user management backed by an H2 in-memory database, with Swagger UI and Spring Actuator support.

---

## Tech Stack

| Component         | Technology                          |
|-------------------|-------------------------------------|
| Language          | Java 21                             |
| Framework         | Spring Boot 3.3.4                   |
| Persistence       | Spring Data JPA + H2 (in-memory)    |
| Validation        | Spring Boot Starter Validation      |
| API Documentation | SpringDoc OpenAPI (Swagger UI) 2.6.0|
| Monitoring        | Spring Boot Actuator                |
| Build Tool        | Maven                               |

---

## Project Structure

```
UserService/
├── src/main/java/com/userservice/
│   ├── UserServiceApplication.java   # Entry point
│   ├── config/                       # Spring configuration classes
│   ├── controller/
│   │   └── UserController.java       # REST endpoints
│   ├── dto/
│   │   ├── UserRequest.java          # Incoming request payload
│   │   └── UserResponse.java         # Outgoing response payload
│   ├── entity/
│   │   └── User.java                 # JPA entity mapped to "users" table
│   ├── exception/                    # Custom exceptions & global handler
│   ├── repository/                   # Spring Data JPA repository
│   └── service/
│       ├── UserService.java          # Service interface
│       └── UserServiceImpl.java      # Service implementation
└── src/main/resources/
    ├── application.yml               # App configuration
    └── data.sql                      # Seed data (loaded on startup)
```

---

## Data Model

**User entity** (`users` table)

| Field     | Type   | Constraints               |
|-----------|--------|---------------------------|
| `id`      | Long   | PK, auto-generated        |
| `userId`  | String | Unique, not null          |
| `role`    | String | Not null                  |
| `name`    | String | Not null                  |
| `address` | String | Optional                  |

---

## API Endpoints

Base URL: `http://localhost:8092/api/users`

| Method   | Endpoint          | Description                                 | Status Codes        |
|----------|-------------------|---------------------------------------------|---------------------|
| `POST`   | `/`               | Create a new user                           | 201, 400, 409       |
| `GET`    | `/{id}`           | Get user by numeric ID                      | 200, 404            |
| `GET`    | `/`               | Get all users                               | 200                 |
| `GET`    | `/search?name=`   | Search users by name (case-insensitive)     | 200                 |
| `PUT`    | `/{id}`           | Update user by numeric ID                   | 200, 400, 404, 409  |
| `DELETE` | `/{id}`           | Delete user by numeric ID                   | 204, 404            |

### Request Body (POST / PUT)

```json
{
  "userId": "USR-001",
  "role": "ADMIN",
  "name": "Alice Johnson",
  "address": "10 Downing St, London, UK"
}
```

### Response Body

```json
{
  "id": 1,
  "userId": "USR-001",
  "role": "ADMIN",
  "name": "Alice Johnson",
  "address": "10 Downing St, London, UK"
}
```

---

## Configuration

Key settings in `application.yml`:

| Property                         | Value                          |
|----------------------------------|--------------------------------|
| Server port                      | `8092`                         |
| H2 datasource URL                | `jdbc:h2:mem:userdb`           |
| H2 console path                  | `/h2-console`                  |
| Hibernate DDL auto               | `create-drop`                  |
| Swagger UI path                  | `/swagger-ui.html`             |
| OpenAPI docs path                | `/api-docs`                    |
| Actuator endpoints               | `health`, `info`, `metrics`    |

---

## Getting Started

### Prerequisites

- Java 21+
- Maven 3.8+

### Run the application

```bash
cd UserService
mvn spring-boot:run
```

### Build a JAR

```bash
mvn clean package
java -jar target/user-service-1.0.0.jar
```

---

## Useful URLs

| Resource         | URL                                        |
|------------------|--------------------------------------------|
| Swagger UI       | http://localhost:8092/swagger-ui.html      |
| OpenAPI JSON     | http://localhost:8092/api-docs             |
| H2 Console       | http://localhost:8092/h2-console           |
| Health Check     | http://localhost:8092/actuator/health      |
| Metrics          | http://localhost:8092/actuator/metrics     |

> **H2 Console credentials:** JDBC URL `jdbc:h2:mem:userdb`, Username `sa`, Password _(empty)_

---

## Seed Data

The following users are pre-loaded on every startup via `data.sql`:

| userId  | Role      | Name           | Address                                  |
|---------|-----------|----------------|------------------------------------------|
| USR-001 | ADMIN     | Alice Johnson  | 10 Downing St, London, UK                |
| USR-002 | USER      | Bob Smith      | 221B Baker St, London, UK                |
| USR-003 | MANAGER   | Carol White    | 1600 Pennsylvania Ave, Washington, DC    |
| USR-004 | USER      | David Brown    | 42 Wallaby Way, Sydney, Australia        |
| USR-005 | DEVELOPER | Eva Martinez   | 9 Rue de Rivoli, Paris, France           |

---

## Error Handling

| Scenario                        | HTTP Status | Description                              |
|---------------------------------|-------------|------------------------------------------|
| User not found                  | `404`       | `UserNotFoundException` thrown           |
| Duplicate `userId`              | `409`       | `IllegalArgumentException` thrown        |
| Validation failure              | `400`       | Bean Validation constraint violation     |
