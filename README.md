# NotesApp – Spring Boot REST API with JWT Authentication

A Spring Boot 3 backend for a personal notes app. Users sign up and log in to get a JWT, which protects every other endpoint.

> **Status:** authentication (signup and login) is complete. The notes table is in the database schema; the notes CRUD API is the next step.

## Tech stack
- Java 17, Spring Boot 3.5
- Spring Security with stateless JWT (jjwt), BCrypt password hashing
- Spring Data JPA + PostgreSQL
- Flyway database migrations
- MapStruct (DTO mapping), Lombok, Bean Validation
- Global exception handling with consistent error responses

## Features
- Signup and login endpoints that return a signed JWT
- JWT filter that authenticates every request outside `/api/auth/**`
- User roles (`ADMIN`, `USER`)
- Request validation and a global exception handler
- Versioned schema with Flyway (`users` and `notes` tables, notes linked to their owner)

## API
| Method | Endpoint | Description | Auth |
|---|---|---|---|
| POST | `/api/auth/signup` | Create an account | Public |
| POST | `/api/auth/login` | Log in and receive a JWT | Public |

Example:
```bash
curl -X POST http://localhost:9090/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"sanket","password":"secret123"}'
```

## Run locally
1. Create a PostgreSQL database named `notesdb`.
2. Copy `src/main/resources/application-example.yml` to `application.yml` and fill in your database username, password and a JWT secret (at least 32 characters).
3. Start the app:
   ```bash
   ./mvnw spring-boot:run
   ```
   Flyway creates the tables on first start. The API runs on `http://localhost:9090`.

## Project structure
```
controller/   REST endpoints
service/      business logic (interfaces + serviceimpl/)
repository/   Spring Data JPA repositories
entity/       JPA entities
dto/          request and response objects
mapper/       MapStruct mappers
security/     JWT utility, filter and security configuration
exception/    global exception handler
```
