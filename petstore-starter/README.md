# Petstore Starter — Spring Boot API

This is the starter project used throughout the **Mastering Claude Code** course.

## Requirements

- Java 21+
- Maven 3.9+
- Claude Code (see [Module 01](../module-01-setup/README.md))

## Quick Start

```bash
# Build
mvn clean package

# Run
mvn spring-boot:run

# Test
mvn test

# API docs (once running)
open http://localhost:8080/swagger-ui
open http://localhost:8080/h2-console
```

## Project Structure

```
src/
├── main/java/com/example/petstore/
│   ├── PetstoreApplication.java     ← entry point
│   ├── controller/
│   │   └── PetController.java       ← REST endpoints
│   ├── service/
│   │   └── PetService.java          ← business logic
│   ├── repository/
│   │   └── PetRepository.java       ← data access
│   └── model/
│       └── Pet.java                 ← JPA entity
└── test/java/com/example/petstore/
    └── PetServiceTest.java          ← unit tests
```

## API Endpoints

| Method | Path | Description |
|--------|------|-------------|
| GET | /pets | List all pets |
| GET | /pets/{id} | Get pet by ID |
| GET | /pets/findByStatus?status= | Filter by status |
| POST | /pets | Create new pet |
| PUT | /pets/{id} | Update pet |
| DELETE | /pets/{id} | Delete pet |

## Used in Modules

| Module | What you'll add |
|--------|----------------|
| 01 | Explore this codebase with Claude Code |
| 02 | Add CLAUDE.md |
| 03 | Add /inventory CRUD resource |
| 04 | Automate git workflow |
| 05 | Add .claude/commands/ and skills |
| 06 | Add hooks and MCP |
| 07 | Parallel agents (security + search) |
