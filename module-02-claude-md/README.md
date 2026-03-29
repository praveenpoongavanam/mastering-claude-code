# Module 02 — CLAUDE.md: Your Project's Constitution

> **Milestone:** Persistent project context that survives every new session
> **Duration:** ~1.5 hours | **Level:** Beginner–Intermediate

---

## Lessons

### Lesson 1 — What is CLAUDE.md? (10 min)

CLAUDE.md is a markdown file Claude Code reads at the start of **every session**.
It acts as a persistent project brief — your coding standards, architecture, commands — without you re-explaining them every time.

```
petstore-starter/
├── CLAUDE.md          ← project-level (team shared, commit to git)
└── src/...

~/.claude/
└── CLAUDE.md          ← global (personal, applies to all projects)
```

📖 https://code.claude.com/docs/en/memory

---

### Lesson 2 — Global vs Project CLAUDE.md (10 min)

| | Global `~/.claude/CLAUDE.md` | Project `./CLAUDE.md` |
|---|---|---|
| Scope | All your projects | This project only |
| Commit to git? | No | Yes |
| Best for | Personal style, preferred tools | Team standards, architecture |

---

### Lesson 3 — Writing Effective CLAUDE.md (20 min)

A good CLAUDE.md answers:
- How do I build, test, and run this project?
- What are the architectural rules?
- What coding conventions must be followed?
- What should Claude never do?

**Template for Spring Boot projects:**
```markdown
## Build & Run
- Build: `mvn clean package`
- Run: `mvn spring-boot:run`
- Test: `mvn test`
- Single test: `mvn test -Dtest=PetControllerTest`

## Architecture
- Layered: Controller → Service → Repository → Entity
- Never put business logic in controllers
- Services are @Transactional, repositories are not

## Conventions
- Java 21, Spring Boot 3.x
- Package: com.example.petstore
- DTOs for all request/response bodies (never expose entities directly)
- Validation with jakarta.validation annotations on DTOs

## Testing
- Unit tests: JUnit 5 + Mockito (suffix: Test)
- Integration tests: @SpringBootTest + Testcontainers (suffix: IT)
- Test coverage minimum: 80%

## What NOT to do
- Don't commit secrets or API keys
- Don't modify the database schema directly — use Flyway migrations
- Don't skip tests when adding new endpoints
```

---

### Lesson 4 — Spring Boot Specific Conventions (20 min)

Add Spring Boot-specific context Claude often lacks:
```markdown
## Spring Boot Context
- Spring Security is configured in SecurityConfig.java — ask before modifying
- Database: PostgreSQL (dev: H2 in-memory for tests)
- Flyway manages migrations in src/main/resources/db/migration/
- OpenAPI docs auto-generated — add @Operation annotations to all endpoints
- Use constructor injection, never field injection with @Autowired
```

---

### Lesson 5 — Context Drift in Long Sessions (15 min)

**Problem:** In very long sessions, Claude may deprioritise CLAUDE.md instructions in favour of recent conversation.

**Solutions:**
- Keep CLAUDE.md concise (focus on must-know facts, not nice-to-haves)
- Start a new session for a new task
- Use `/compact` to summarise and reset without losing thread

---

### Lesson 6 — /compact vs /clear (15 min)

| Command | What it does | When to use |
|---------|-------------|-------------|
| `/clear` | Deletes all conversation history | Starting a completely new task |
| `/compact` | Replaces history with a compressed summary | Mid-task when context window is filling up |

```bash
/compact    # summarise this session and continue
/clear      # fresh start (file edits are kept)
```

📖 https://code.claude.com/docs/en/cli-reference

---

## Milestone Checklist

- [ ] CLAUDE.md created in `petstore-starter/`
- [ ] Build, test commands verified working
- [ ] Architecture rules documented
- [ ] Committed CLAUDE.md to git
- [ ] Started a new session and verified Claude uses the context

---

## Resources

| Resource | URL |
|----------|-----|
| Memory & CLAUDE.md docs | https://code.claude.com/docs/en/memory |
| CLI reference | https://code.claude.com/docs/en/cli-reference |

➡️ **Next:** [Module 03 — Core Coding Workflows](../module-03-core-workflows/README.md)
