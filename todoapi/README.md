# To-Do REST API

**Author: T. Ruchitha**

## Project Description
A REST API developed using Spring Boot to manage daily tasks. It supports creating, viewing, updating, deleting, and filtering tasks.

## Technologies Used
- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Gradle
- JUnit 5

## Task Fields
- ID
- Title
- Description
- Status
- Due Date

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tasks` | Get all tasks |
| GET | `/api/tasks/{id}` | Get task by ID |
| POST | `/api/tasks` | Create a task |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |
| GET | `/api/tasks?status=DONE` | Filter tasks by status |

## Sample JSON

```json
{
  "title": "Study Java",
  "description": "Practice Spring Boot",
  "status": "DONE",
  "dueDate": "2026-12-30"
}
```

## Run the Project

```bash
./gradlew bootRun
```

## Run Tests

```bash
./gradlew test
```

## Database
The project uses the H2 in-memory database.

## Validation
- Task title cannot be empty.
- Task status cannot be empty.
- Invalid input returns HTTP 400.
- Missing tasks return HTTP 404.

## Author
T. Ruchitha