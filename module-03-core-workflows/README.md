# Module 03 — Core Coding Workflows

> **Milestone:** Ship a complete feature end-to-end using Claude Code
> **Duration:** ~2.5 hours | **Level:** Intermediate

---

## Lessons

### Lesson 1 — Feature Generation (20 min)

Describe what you want in plain language. Claude plans, writes across multiple files, and verifies.

```
Add a POST /orders endpoint that accepts a list of pet IDs and a customer email,
validates that all pets exist and are available, creates an order record,
and returns the order ID with a 201 status.
```

Claude will:
1. Create the `Order` entity
2. Create `OrderRepository`
3. Create `OrderService` with business logic
4. Create `OrderController` with validation
5. Add a DTO for request/response

**Tips:**
- Be specific about validation rules
- Mention the HTTP status codes you expect
- Reference existing patterns: *"Follow the same pattern as PetController"*

---

### Lesson 2 — Bug Fixing (20 min)

Paste the stack trace directly:
```
Fix this exception:

java.lang.NullPointerException: Cannot invoke "com.example.petstore.model.Pet.getStatus()"
  at com.example.petstore.service.PetService.findAvailable(PetService.java:47)
  at com.example.petstore.controller.PetController.listAvailable(PetController.java:32)
```

Or describe the symptom:
```
When I call GET /pets?status=available, I get a 500 error if any pet has a null status.
Fix it to return an empty list instead.
```

---

### Lesson 3 — Test Generation (20 min)

```
Write JUnit 5 unit tests for PetService using Mockito.
Cover: findById (found, not found), save (valid, duplicate name), delete (exists, not exists).
```

```
Write a @SpringBootTest integration test for PetController
using Testcontainers with a real PostgreSQL database.
Test the full POST /pets → GET /pets/{id} lifecycle.
```

📖 Test naming convention: `MethodName_StateUnderTest_ExpectedBehaviour`

---

### Lesson 4 — Refactoring (20 min)

```
Refactor PetService to extract validation into a separate PetValidator class.
Keep the same public API. Add unit tests for the new validator.
```

```
This service method is 80 lines long. Break it into smaller private methods
with clear names that explain intent.
```

---

### Lesson 5 — Multi-File Edits (15 min)

Claude edits multiple files in a single response. Always review diffs in VS Code's diff viewer or the terminal before accepting.

In VS Code: use **Plan Mode** — Claude describes all planned changes before touching any file.

```
Add a 'category' field to the Pet entity. Update:
- The entity class
- The DTO
- The repository (add findByCategory query)
- The service
- The controller
- The Flyway migration script
- All existing tests
```

---

### Lesson 6 — Code Explanation (10 min)

```
Explain why this method is annotated with @Transactional(readOnly = true).
What happens if I remove it?
```

```
Walk me through what happens step by step when a request hits POST /pets,
from the controller all the way to the database and back.
```

---

### Lesson 7 — Code Review Mode (15 min)

Before committing, ask Claude to review your changes:
```
Review my uncommitted changes for:
1. Security vulnerabilities
2. Missing error handling
3. Violations of our CLAUDE.md conventions
4. Missing test coverage
```

Or pipe a git diff:
```bash
git diff | claude -p "Review these changes for correctness and Spring Boot best practices"
```

---

### Lesson 8 — OpenAPI & Javadoc Generation (10 min)

```
Add @Operation and @ApiResponse annotations to all endpoints in PetController
following the OpenAPI 3.0 spec. Use the existing DTO classes as schema references.
```

```
Generate Javadoc comments for all public methods in PetService.
Focus on why, not what — the code explains what, the comment should explain why.
```

---

## Milestone Checklist

- [ ] Added a complete new endpoint (controller + service + repo + DTO + tests)
- [ ] Fixed a bug using a stack trace as input
- [ ] Generated unit tests with Mockito
- [ ] Generated an integration test with Testcontainers
- [ ] Reviewed a diff in VS Code before accepting

---

## Resources

| Resource | URL |
|----------|-----|
| Common workflows | https://code.claude.com/docs/en/common-workflows |
| CLI reference | https://code.claude.com/docs/en/cli-reference |

➡️ **Next:** [Module 04 — Git & CI/CD](../module-04-git-cicd/README.md)
