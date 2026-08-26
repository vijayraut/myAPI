# Task API

A simple REST API for managing tasks, built with Spring Boot 3, Java 21, Gradle,
Spring Data JPA, and an in-memory H2 database.

## Requirements

- JDK 21+ (no local Gradle install needed — use the wrapper)

## Running

```bash
./gradlew bootRun
```

The API starts on `http://localhost:8080`. The H2 console is available at
`http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:taskdb`, user: `sa`,
no password).

## Running tests

```bash
./gradlew test
```

## Endpoints

| Method | Path              | Description          |
|--------|-------------------|-----------------------|
| GET    | `/api/tasks`      | List all tasks        |
| GET    | `/api/tasks/{id}` | Get a task by id      |
| POST   | `/api/tasks`      | Create a task         |
| PUT    | `/api/tasks/{id}` | Update a task         |
| DELETE | `/api/tasks/{id}` | Delete a task         |

### Task JSON shape

```json
{
  "id": 1,
  "title": "Buy milk",
  "description": "2% please",
  "status": "PENDING"
}
```

`status` is one of `PENDING`, `IN_PROGRESS`, `DONE`. `title` is required
(max 200 chars); `description` is optional (max 2000 chars).

### Example requests

```bash
# Create
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Buy milk","description":"2% please"}'

# List
curl http://localhost:8080/api/tasks

# Get one
curl http://localhost:8080/api/tasks/1

# Update
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Buy milk","description":"whole milk","status":"DONE"}'

# Delete
curl -X DELETE http://localhost:8080/api/tasks/1
```

Validation errors return `400` with a `fieldErrors` map; a missing task
returns `404` with a JSON error body.

## Project layout

```
src/main/java/com/example/taskapi/
├── TaskApiApplication.java   # Spring Boot entry point
├── controller/                # REST controllers + request/response DTOs
├── service/                   # Business logic
├── repository/                # Spring Data JPA repositories
├── model/                     # JPA entities
└── exception/                 # Custom exceptions + global error handling
```
