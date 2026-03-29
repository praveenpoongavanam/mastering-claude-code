# Petstore — CLAUDE.md

Spring Boot 3.2 REST API built with Java 21, Spring Data JPA, H2 (in-memory), and springdoc OpenAPI.

## Build Commands

```bash
# Build (skip tests)
mvn clean package -DskipTests

# Run locally (http://localhost:8080)
mvn spring-boot:run

# Run all tests
mvn test

# Build + test
mvn clean verify
```

## Architecture

Three strict layers — never skip or bypass them:

```
Controller  →  Service  →  Repository  →  DB
(HTTP only)    (logic)      (JPA only)
```

- **Controller** (`controller/`): HTTP in, HTTP out. No business logic. Delegates entirely to the service.
- **Service** (`service/`): All business logic lives here. Annotated `@Transactional`. Read-only queries use `@Transactional(readOnly = true)`.
- **Repository** (`repository/`): Spring Data JPA interfaces only. No custom SQL unless a derived query method cannot express it.
- **Model** (`model/`): JPA entities. Validation constraints (`@NotBlank`, etc.) belong here, not in the controller.

## Coding Conventions

- **Java 21** — use records, sealed classes, pattern matching where they reduce boilerplate.
- **Constructor injection** only — no `@Autowired` field injection.
- Controllers return `ResponseEntity<T>` for endpoints that may 404; use `@ResponseStatus` for fixed-status endpoints (e.g. `201 Created` on POST).
- `Optional` is the return type for single-entity lookups; never return `null`.
- `status` on `Pet` is a free-form `String` — if you add an enum, update `findByStatus` in both service and repository.
- New resources follow the same package structure: `controller/`, `service/`, `repository/`, `model/`.

## Database

- **H2 in-memory** — schema is auto-created by Hibernate on startup (`ddl-auto=create-drop`) and destroyed on shutdown. There is no migration tool.
- Adding or renaming a column in the entity is sufficient; restart the app to apply.
- H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:petstore`)

## Testing Standards

- Unit tests use **JUnit 5 + Mockito**; test class lives in `src/test/java/com/example/petstore/`.
- Mock `PetRepository` with `@Mock`; inject into the service under test with `@InjectMocks`.
- One test class per production class (e.g. `PetServiceTest` for `PetService`).
- Use `@DisplayName` on every test method — describe the scenario and expected outcome.
- Test naming convention: `methodName_scenario_expectedResult` (e.g. `findById_missingId_returnsEmpty`).
- Tests must not start the Spring context (`@SpringBootTest`) unless testing HTTP-layer behaviour.

## API & Docs

- Swagger UI: `http://localhost:8080/swagger-ui`
- OpenAPI JSON: `http://localhost:8080/api-docs`
- All new endpoints must be reachable through Swagger UI without extra configuration.
