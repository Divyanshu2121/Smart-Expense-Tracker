# Smart Expense Tracker API

A clean, in-memory REST API for recording, querying, summarising, and deleting personal expenses. It is intentionally small, but is structured as a production-style Spring Boot service with clear boundaries, predictable error responses, validation, and unit/web-layer tests.

## Stack

- Java 21, Spring Boot 3.4.2, Maven
- JUnit 5 and Mockito
- Jakarta Bean Validation and Jackson
- springdoc-openapi (Swagger UI)
- Thread-safe in-memory repository; data resets when the application restarts

## Project structure

```text
your-repo/
├── README.md
├── AI_NOTES.md
├── pom.xml
├── src/
│   └── main/
│       ├── java/com/expense/tracker/
│       │   ├── config/OpenApiConfig.java
│       │   ├── controller/ExpenseController.java
│       │   ├── dto/
│       │   ├── exception/
│       │   ├── mapper/ExpenseMapper.java
│       │   ├── model/Expense.java
│       │   ├── repository/
│       │   ├── service/
│       │   └── SmartExpenseTrackerApplication.java
│       └── resources/application.properties
└── tests/
    └── com/expense/tracker/
        ├── controller/ExpenseControllerTest.java
        ├── mapper/ExpenseMapperTest.java
        ├── repository/InMemoryExpenseRepositoryTest.java
        └── service/ExpenseServiceImplTest.java
```

`tests/` is deliberately the Maven test source root to match the assignment layout. This is configured in `pom.xml`.

## Design

The request flow is `Controller → Service → Repository`. The controller owns HTTP concerns, the service owns use-case and summary logic, and the repository owns the storage details. DTOs isolate the public contract from the model, while the mapper centralises conversion. Constructor injection is used everywhere dependencies are needed.

The repository uses `ConcurrentHashMap` and `AtomicLong`. It returns copies of stored models so a caller cannot accidentally mutate repository state. Deletion is a single atomic repository action, avoiding a check-then-delete race.

## Prerequisites

- JDK 21 (`java -version` should report 21)
- Maven 3.9+; the included Maven wrapper may also be used

On Windows, set `JAVA_HOME` to your JDK 21 directory before running Maven, for example:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
```

## Build, run, and test

```powershell
# Run all unit and web-layer tests
.\mvnw.cmd clean test

# Start the API
.\mvnw.cmd spring-boot:run

# Or build a runnable JAR
.\mvnw.cmd clean package
java -jar target\smart-expense-tracker-1.0.0.jar
```

The API listens on `http://localhost:8080`. Swagger UI is available at `http://localhost:8080/swagger-ui.html`; the OpenAPI JSON document is at `http://localhost:8080/v3/api-docs`.

## API

| Method | Endpoint | Description | Success |
|---|---|---|---|
| `POST` | `/api/v1/expenses` | Create an expense | `201 Created` + `Location` |
| `GET` | `/api/v1/expenses` | List all expenses | `200 OK` |
| `GET` | `/api/v1/expenses?category=Food` | Filter by category (case-insensitive) | `200 OK` |
| `GET` | `/api/v1/expenses/{id}` | Retrieve one expense | `200 OK` |
| `GET` | `/api/v1/expenses/summary` | Overall and category totals | `200 OK` |
| `DELETE` | `/api/v1/expenses/{id}` | Delete one expense | `204 No Content` |

A missing ID returns `404 Not Found`; invalid request bodies, IDs, or JSON return `400 Bad Request`.

## Examples

Create an expense:

```bash
curl -i -X POST http://localhost:8080/api/v1/expenses \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Team lunch",
    "amount": 24.50,
    "category": "Food",
    "date": "2026-07-31"
  }'
```

Response (`201 Created`):

```json
{
  "id": 1,
  "title": "Team lunch",
  "amount": 24.50,
  "category": "Food",
  "date": "2026-07-31"
}
```

List and filter expenses:

```bash
curl http://localhost:8080/api/v1/expenses
curl "http://localhost:8080/api/v1/expenses?category=Food"
```

Get summary:

```bash
curl http://localhost:8080/api/v1/expenses/summary
```

Example summary:

```json
{
  "totalAmount": 44.50,
  "totalByCategory": {
    "Food": 24.50,
    "Transport": 20.00
  }
}
```

Delete an expense:

```bash
curl -i -X DELETE http://localhost:8080/api/v1/expenses/1
```

Validation example:

```json
{
  "title": "",
  "amount": -2,
  "category": "",
  "date": "2099-01-01"
}
```

Response (`400 Bad Request`):

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "fieldErrors": {
    "title": "Title is required",
    "amount": "Amount must be positive",
    "category": "Category is required",
    "date": "Date cannot be in the future"
  },
  "timestamp": "2026-07-31T12:00:00"
}
```

## Validation rules

- `title`: required, non-blank, maximum 100 characters
- `amount`: required, positive, maximum 12 whole digits and 2 fractional digits
- `category`: required, non-blank, maximum 50 characters
- `date`: required and cannot be in the future
- path `id`: must be positive

## Suggested commit history

1. `chore: initialise Spring Boot Maven project with Java 21`
2. `feat: add expense domain model and request-response DTOs`
3. `feat: implement thread-safe in-memory expense repository`
4. `feat: add expense service and summary calculations`
5. `feat: expose versioned REST expense endpoints`
6. `feat: add validation and global API exception handling`
7. `docs: add OpenAPI configuration and endpoint documentation`
8. `test: add repository, mapper, service, and controller tests`
9. `refactor: make repository reads defensive and delete atomic`
10. `docs: add assignment README and AI disclosure notes`

## Final checklist

- [x] Java 21, Spring Boot 3.x, Maven, JUnit 5, Mockito, Validation, and Jackson
- [x] Add, list, category-filter, summarise, and delete expenses
- [x] Layered controller/service/repository/model/DTO/mapper architecture
- [x] Constructor injection and `ResponseEntity` at the HTTP boundary
- [x] Appropriate `201`, `200`, `204`, `400`, and `404` responses
- [x] Input validation and `@RestControllerAdvice` global error handling
- [x] Thread-safe in-memory persistence with no database
- [x] Swagger/OpenAPI endpoint documentation
- [x] Happy-path and edge-case JUnit 5/Mockito coverage
- [x] Required root-level `src/` and `tests/` layout