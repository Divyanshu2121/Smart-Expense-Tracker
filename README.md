<div align="center">

# 💰 Smart Expense Tracker API

### 🚀 A Production-Style REST API for Personal Expense Management

<p align="center">
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=24&duration=3000&pause=1000&color=36BCF7&center=true&vCenter=true&width=750&lines=Track+Expenses+%7C+Analyze+Spending;Clean+REST+API+%7C+Layered+Architecture;Java+21+%7C+Spring+Boot+3.4.2+%7C+Maven;Validated+%7C+Tested+%7C+OpenAPI+Documented" alt="Typing SVG" />
</p>

<p align="center">
  <a href="https://github.com/Divyanshu2121/Smart-Expense-Tracker">
    <img src="https://img.shields.io/badge/GitHub-Repository-181717?style=for-the-badge&logo=github" alt="GitHub Repository"/>
  </a>
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21"/>
  <img src="https://img.shields.io/badge/Spring%20Boot-3.4.2-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot"/>
  <img src="https://img.shields.io/badge/Maven-3.9%2B-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven"/>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/REST%20API-Production%20Style-0A66C2?style=flat-square" />
  <img src="https://img.shields.io/badge/OpenAPI-Swagger-85EA2D?style=flat-square&logo=swagger&logoColor=black" />
  <img src="https://img.shields.io/badge/JUnit-5-25A162?style=flat-square&logo=junit5&logoColor=white" />
  <img src="https://img.shields.io/badge/Mockito-Testing-78C257?style=flat-square" />
  <img src="https://img.shields.io/badge/Validation-Jakarta%20Bean%20Validation-59666C?style=flat-square" />
</p>

<p align="center">
  <b>📊 Record</b> •
  <b>🔎 Query</b> •
  <b>📈 Summarize</b> •
  <b>🗑️ Delete</b> •
  <b>🛡️ Validate</b> •
  <b>🧪 Test</b>
</p>

</div>

---

## 🌟 About The Project

**Smart Expense Tracker** is a clean, maintainable, production-style REST API designed for recording, querying, summarizing, filtering, and deleting personal expenses.

The project demonstrates how a real-world Spring Boot service can be structured using **separation of concerns, DTO-based API contracts, validation, centralized exception handling, thread-safe data storage, constructor-based dependency injection, and automated testing**.

Unlike a simple CRUD implementation, the application focuses on writing an API that is:

* 🧩 **Modular**
* 🛡️ **Validated**
* ⚡ **Thread-safe**
* 🧪 **Testable**
* 📚 **OpenAPI documented**
* 🏗️ **Layered and maintainable**
* 🔄 **Easy to extend**

---

## ✨ Key Features

| Feature                  | Description                                            |
| ------------------------ | ------------------------------------------------------ |
| 💸 Expense Management    | Create, retrieve, list and delete expenses             |
| 🔎 Category Filtering    | Filter expenses by category                            |
| 📊 Expense Summary       | Calculate total spending and category-wise totals      |
| 🛡️ Input Validation     | Validate titles, amounts, categories, dates and IDs    |
| 🚨 Global Error Handling | Consistent error responses for invalid requests        |
| 🧱 Layered Architecture  | Controller → Service → Repository separation           |
| 🔐 Thread-Safe Storage   | `ConcurrentHashMap` with `AtomicLong`                  |
| 🧬 DTO Architecture      | Keeps public API contracts separate from domain models |
| 🔄 Mapper Layer          | Centralized DTO ↔ Model conversion                     |
| 🧪 Automated Testing     | Repository, service, mapper and controller tests       |
| 📖 Swagger/OpenAPI       | Interactive API documentation                          |
| 💉 Constructor Injection | Explicit and test-friendly dependency management       |

---

# 🛠️ Technology Stack

<div align="center">

### Backend

<a href="https://www.java.com/">
  <img src="https://skillicons.dev/icons?i=java" width="60" alt="Java"/>
</a>
<a href="https://spring.io/projects/spring-boot">
  <img src="https://skillicons.dev/icons?i=spring" width="60" alt="Spring"/>
</a>
<a href="https://maven.apache.org/">
  <img src="https://skillicons.dev/icons?i=maven" width="60" alt="Maven"/>
</a>

### Testing & API Documentation

<img src="https://img.shields.io/badge/JUnit%205-25A162?style=for-the-badge&logo=junit5&logoColor=white" />
<img src="https://img.shields.io/badge/Mockito-78C257?style=for-the-badge" />
<img src="https://img.shields.io/badge/OpenAPI-6BA539?style=for-the-badge&logo=openapiinitiative&logoColor=white" />
<img src="https://img.shields.io/badge/Swagger-85EA2D?style=for-the-badge&logo=swagger&logoColor=black" />

</div>

### Core Technologies

* ☕ **Java 21**
* 🍃 **Spring Boot 3.4.2**
* 📦 **Maven**
* 🌐 **Spring Web**
* 🛡️ **Jakarta Bean Validation**
* 📄 **Jackson**
* 📚 **Springdoc OpenAPI / Swagger UI**
* 🧪 **JUnit 5**
* 🎭 **Mockito**
* 🧵 **ConcurrentHashMap**
* 🔢 **AtomicLong**

---

# 🏗️ Architecture

The application follows a clean layered architecture:

```text
                     ┌──────────────────────┐
                     │      HTTP Client     │
                     │ Postman / Browser /  │
                     │      Frontend        │
                     └──────────┬───────────┘
                                │
                                ▼
                     ┌──────────────────────┐
                     │     Controller       │
                     │  HTTP & API Layer    │
                     └──────────┬───────────┘
                                │
                                ▼
                     ┌──────────────────────┐
                     │       Service        │
                     │ Business Logic       │
                     │ Summary Calculations │
                     └──────────┬───────────┘
                                │
                                ▼
                     ┌──────────────────────┐
                     │     Repository       │
                     │ Data Access Layer    │
                     │ ConcurrentHashMap    │
                     └──────────┬───────────┘
                                │
                                ▼
                     ┌──────────────────────┐
                     │   In-Memory Store    │
                     │   AtomicLong IDs     │
                     └──────────────────────┘
```

### Request Flow

```text
HTTP Request
     │
     ▼
Controller
     │
     ▼
DTO Validation
     │
     ▼
Service
     │
     ▼
Repository
     │
     ▼
Domain Model
     │
     ▼
Mapper
     │
     ▼
Response DTO
     │
     ▼
HTTP Response
```

The repository deliberately uses defensive copies so callers cannot directly mutate stored state. Deletion is also handled atomically to avoid check-then-delete race conditions.

---

# 📁 Project Structure

```text
Smart-Expense-Tracker/
│
├── .mvn/
│   └── wrapper/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── expense/
│       │           └── tracker/
│       │               │
│       │               ├── config/
│       │               │   └── OpenApiConfig.java
│       │               │
│       │               ├── controller/
│       │               │   └── ExpenseController.java
│       │               │
│       │               ├── dto/
│       │               │   ├── request/
│       │               │   └── response/
│       │               │
│       │               ├── exception/
│       │               │   └── Global Exception Handling
│       │               │
│       │               ├── mapper/
│       │               │   └── ExpenseMapper.java
│       │               │
│       │               ├── model/
│       │               │   └── Expense.java
│       │               │
│       │               ├── repository/
│       │               │   └── InMemoryExpenseRepository.java
│       │               │
│       │               ├── service/
│       │               │   └── ExpenseServiceImpl.java
│       │               │
│       │               └── SmartExpenseTrackerApplication.java
│       │
│       └── resources/
│           └── application.properties
│
├── tests/
│   └── com/
│       └── expense/
│           └── tracker/
│               ├── controller/
│               │   └── ExpenseControllerTest.java
│               │
│               ├── mapper/
│               │   └── ExpenseMapperTest.java
│               │
│               ├── repository/
│               │   └── InMemoryExpenseRepositoryTest.java
│               │
│               └── service/
│                   └── ExpenseServiceImplTest.java
│
├── AI_NOTES.md
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

---

# 🚀 Getting Started

## 📋 Prerequisites

Make sure you have:

* ☕ **JDK 21**
* 📦 **Maven 3.9+**
* 💻 Git
* 🌐 An API client such as Postman or Insomnia *(optional)*

Check Java:

```bash
java -version
```

Expected:

```text
java version "21"
```

---

## 1️⃣ Clone the Repository

```bash
git clone https://github.com/Divyanshu2121/Smart-Expense-Tracker.git
```

```bash
cd Smart-Expense-Tracker
```

---

## 2️⃣ Run Tests

### Windows

```powershell
.\mvnw.cmd clean test
```

### Linux / macOS

```bash
./mvnw clean test
```

---

## 3️⃣ Start the Application

### Windows

```powershell
.\mvnw.cmd spring-boot:run
```

### Linux / macOS

```bash
./mvnw spring-boot:run
```

---

## 4️⃣ Build the Application

```bash
./mvnw clean package
```

The generated JAR can then be executed with:

```bash
java -jar target/smart-expense-tracker-1.0.0.jar
```

---

# 🌐 API Information

Once the application is running:

| Resource        | URL                                     |
| --------------- | --------------------------------------- |
| 🚀 API Base URL | `http://localhost:8080`                 |
| 📖 Swagger UI   | `http://localhost:8080/swagger-ui.html` |
| 📄 OpenAPI JSON | `http://localhost:8080/v3/api-docs`     |

---

# 🔌 REST API Endpoints

### 💸 Expense API

|  Method  | Endpoint                         | Description          |     Response     |
| :------: | -------------------------------- | -------------------- | :--------------: |
|  `POST`  | `/api/v1/expenses`               | Create expense       |   `201 Created`  |
|   `GET`  | `/api/v1/expenses`               | Get all expenses     |     `200 OK`     |
|   `GET`  | `/api/v1/expenses?category=Food` | Filter by category   |     `200 OK`     |
|   `GET`  | `/api/v1/expenses/{id}`          | Get expense by ID    |     `200 OK`     |
|   `GET`  | `/api/v1/expenses/summary`       | Get spending summary |     `200 OK`     |
| `DELETE` | `/api/v1/expenses/{id}`          | Delete expense       | `204 No Content` |

### HTTP Error Responses

```text
200 OK
201 Created
204 No Content
400 Bad Request
404 Not Found
```

---

# 📝 API Examples

## ➕ Create an Expense

### Request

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

### Response

```json
{
  "id": 1,
  "title": "Team lunch",
  "amount": 24.50,
  "category": "Food",
  "date": "2026-07-31"
}
```

---

## 📋 Get All Expenses

```bash
curl http://localhost:8080/api/v1/expenses
```

---

## 🔎 Filter by Category

```bash
curl "http://localhost:8080/api/v1/expenses?category=Food"
```

The category filter is case-insensitive.

---

## 📊 Get Expense Summary

```bash
curl http://localhost:8080/api/v1/expenses/summary
```

Example:

```json
{
  "totalAmount": 44.50,
  "totalByCategory": {
    "Food": 24.50,
    "Transport": 20.00
  }
}
```

---

## 🗑️ Delete an Expense

```bash
curl -i -X DELETE \
  http://localhost:8080/api/v1/expenses/1
```

Successful deletion:

```text
204 No Content
```

---

# 🛡️ Validation

The API includes request validation using **Jakarta Bean Validation**.

### Validation Rules

| Field      | Rule                                    |
| ---------- | --------------------------------------- |
| `title`    | Required, non-blank, max 100 characters |
| `amount`   | Required and positive                   |
| `category` | Required, non-blank, max 50 characters  |
| `date`     | Required and cannot be in the future    |
| `id`       | Must be positive                        |

### Invalid Request Example

```json
{
  "title": "",
  "amount": -2,
  "category": "",
  "date": "2099-01-01"
}
```

### Response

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

This makes API failures predictable and much easier for clients to consume.

---

# 🧪 Testing Strategy

The project contains tests across the major architectural layers:

```text
                    🧪 Test Suite
                         │
          ┌──────────────┼──────────────┐
          │              │              │
          ▼              ▼              ▼
     Controller      Service        Repository
       Tests          Tests           Tests
          │              │              │
          └──────────────┼──────────────┘
                         │
                         ▼
                     Mapper Tests
```

### Test Areas

* ✅ Controller tests
* ✅ Service tests
* ✅ Repository tests
* ✅ Mapper tests
* ✅ Validation behavior
* ✅ REST endpoint behavior
* ✅ Error handling

Run everything with:

```bash
./mvnw clean test
```

---

# 🧠 Design Decisions

## 1. Layered Architecture

The project intentionally separates:

```text
Controller
    ↓
Service
    ↓
Repository
```

This prevents business logic from becoming tightly coupled to HTTP or storage implementation.

---

## 2. DTOs Instead of Exposing Domain Models

The API uses DTOs to separate the external API contract from internal domain objects.

Benefits:

* 🔒 Better encapsulation
* 🔄 Easier API evolution
* 🧪 Easier testing
* 🧩 Reduced coupling

---

## 3. Mapper Layer

`ExpenseMapper` centralizes transformations between:

```text
Request DTO
     ↓
Domain Model
     ↓
Response DTO
```

This keeps conversion logic out of controllers and services.

---

## 4. Thread-Safe Repository

The repository uses:

```java
ConcurrentHashMap
```

for storage and:

```java
AtomicLong
```

for ID generation.

This allows the in-memory implementation to safely handle concurrent access.

---

## 5. Defensive Copies

Repository reads return copies of stored models rather than exposing internal mutable state.

This protects repository state from accidental external mutation.

---

## 6. Atomic Delete

Deletion is implemented as a single repository operation rather than:

```text
check → then delete
```

This avoids a potential check-then-delete race condition.

---

## 7. Constructor Injection

Dependencies are injected through constructors instead of field injection.

This provides:

* Better testability
* Explicit dependencies
* Immutable dependency references
* Cleaner architecture

---

# 📚 OpenAPI / Swagger

Interactive API documentation is available through Springdoc OpenAPI.

After starting the application, open:

```text
http://localhost:8080/swagger-ui.html
```

You can explore and test endpoints directly from the browser.

The raw OpenAPI specification is available at:

```text
http://localhost:8080/v3/api-docs
```

---

# 📦 Maven Configuration

The project uses:

```text
Spring Boot       3.4.2
Java              21
Maven             3.9+
Spring Web
Spring Validation
Springdoc OpenAPI 2.8.5
JUnit 5
Mockito
Jackson
```

The application artifact is:

```text
smart-expense-tracker-1.0.0
```

---

# 🔄 Application Lifecycle

```text
        Client
          │
          ▼
   HTTP Request
          │
          ▼
┌───────────────────┐
│ ExpenseController │
└─────────┬─────────┘
          │
          ▼
     Validation
          │
          ▼
┌───────────────────┐
│ ExpenseService    │
└─────────┬─────────┘
          │
          ▼
┌────────────────────────────┐
│ InMemoryExpenseRepository  │
└─────────────┬──────────────┘
              │
              ▼
       ConcurrentHashMap
              │
              ▼
         Domain Model
              │
              ▼
        ExpenseMapper
              │
              ▼
        Response DTO
              │
              ▼
         HTTP Response
```

---

# 💡 Example Use Cases

The API can be used as the backend foundation for:

* 💰 Personal finance applications
* 📱 Expense tracking mobile apps
* 🌐 Web-based financial dashboards
* 📊 Spending analytics platforms
* 🧾 Personal budgeting systems
* 🔌 Frontend REST API integrations
* 🎓 Spring Boot learning projects
* 💼 Portfolio/backend engineering demonstrations

---

# 🚧 Current Limitations

The current implementation intentionally keeps storage simple.

### Current storage

```text
In-Memory
   ↓
ConcurrentHashMap
```

Therefore:

> ⚠️ All expense data is reset when the application restarts.

This is intentional for the current implementation and keeps the project lightweight and dependency-minimal.

---

# 🗺️ Future Roadmap

Potential next steps:

```text
[x] Expense CRUD
[x] Category filtering
[x] Expense summaries
[x] Validation
[x] Global exception handling
[x] Layered architecture
[x] Unit & web-layer tests
[x] OpenAPI documentation
[ ] PostgreSQL / MySQL persistence
[ ] Spring Data JPA
[ ] User authentication
[ ] JWT authorization
[ ] Monthly budgets
[ ] Recurring expenses
[ ] Advanced analytics
[ ] Docker support
[ ] CI/CD pipeline
[ ] Cloud deployment
[ ] Frontend dashboard
```

---

# 🔮 Future Architecture

A production deployment could evolve into:

```text
                         ┌──────────────┐
                         │   Frontend   │
                         │ React / Next │
                         └──────┬───────┘
                                │
                                ▼
                       ┌─────────────────┐
                       │ Spring Boot API │
                       └────────┬────────┘
                                │
              ┌─────────────────┼──────────────────┐
              │                 │                  │
              ▼                 ▼                  ▼
        Authentication      Expense Service    Analytics
              │                 │                  │
              └─────────────────┼──────────────────┘
                                │
                                ▼
                       ┌─────────────────┐
                       │ PostgreSQL DB   │
                       └─────────────────┘
```

---

# 👨‍💻 Author

<div align="center">

### **Divyanshu Sharma**

Java • Spring Boot • Backend Development • REST APIs

<a href="https://github.com/Divyanshu2121">
  <img src="https://img.shields.io/badge/GitHub-Divyanshu2121-181717?style=for-the-badge&logo=github" />
</a>

</div>

---

# 🤝 Contributing

Contributions, suggestions and improvements are welcome.

### 1. Fork the repository

```bash
git fork
```

### 2. Clone your fork

```bash
git clone <your-fork-url>
```

### 3. Create a feature branch

```bash
git checkout -b feature/amazing-feature
```

### 4. Commit your changes

```bash
git commit -m "feat: add amazing feature"
```

### 5. Push the branch

```bash
git push origin feature/amazing-feature
```

### 6. Open a Pull Request 🚀

---

# 📄 License

This project is currently intended as a personal/portfolio project.

If you plan to distribute or reuse it publicly, consider adding an explicit open-source license such as **MIT**.

---

<div align="center">

## ⭐ If you find this project useful, consider giving it a star!

<a href="https://github.com/Divyanshu2121/Smart-Expense-Tracker">
  <img src="https://img.shields.io/github/stars/Divyanshu2121/Smart-Expense-Tracker?style=for-the-badge&logo=github" alt="GitHub stars"/>
</a>

<br><br>

<img src="https://capsule-render.vercel.app/api?type=waving&color=36BCF7&height=120&section=footer" width="100%"/>

### 💰 Track Smart. Spend Smart. Build Smart.

</div>
