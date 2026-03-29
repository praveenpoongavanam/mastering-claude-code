# Exercise 07 — Parallel Agents & Autonomous Workflows

## Goal
Use git worktrees to run two Claude Code agents in parallel, then merge and reconcile their work.

## Part A — Parallel Development

```bash
# From petstore-starter directory
git worktree add ../petstore-security -b feature/spring-security main
git worktree add ../petstore-search   -b feature/pet-search      main
```

**Agent A — Spring Security** (Terminal 1):
```bash
cd ../petstore-security
claude
```
Prompt:
```
Implement Spring Security for this Petstore API:
- Add spring-boot-starter-security to pom.xml
- Create SecurityConfig with JWT bearer token authentication
- Public: GET /pets, GET /pets/{id}
- Authenticated: all other endpoints
- Add a POST /auth/login endpoint that returns a JWT token
- Write integration tests using @WithMockUser
```

**Agent B — Pet Search** (Terminal 2):
```bash
cd ../petstore-search
claude
```
Prompt:
```
Add a search endpoint to the Petstore API:
- GET /pets/search?name=&status=&category=&minPrice=&maxPrice=
- All parameters optional, combinable
- Use Spring Data JPA Specifications
- Add pagination: ?page=0&size=20&sort=name,asc
- Return Page<PetDTO>
- Write unit tests for the Specification builder
- Write an integration test for the full search flow
```

## Part B — Merge & Reconcile

```bash
cd petstore-starter

# Merge both features
git merge feature/spring-security --no-ff -m "feat: add Spring Security with JWT"
git merge feature/pet-search      --no-ff -m "feat: add paginated pet search"

# If conflicts arise, ask Claude:
claude "Help me resolve the merge conflicts in pom.xml and SecurityConfig.java.
        Both branches added dependencies — combine them correctly."

# Run all tests
mvn test
```

## Part C — Headless Audit

```bash
claude -p \
  "Audit the merged codebase. Check that the security config correctly
   protects all endpoints except the public ones. List any gaps." \
  --output-format json | jq -r '.content[0].text'
```

## Part D — Final Commit

```bash
git tag v1.0.0-course-complete
git push origin main --tags
```

## Expected Outcome
- Two parallel features developed independently
- Clean merge with all tests passing
- Headless audit confirming security coverage
- Tagged release on main

Congratulations — you've completed the Mastering Claude Code course! 🎉
