# Exercise 05 — Build Your Spring Boot Command Toolkit

## Goal
Create slash commands and a skill tailored for Spring Boot development.

## Part A — Three Slash Commands

### 1. `.claude/commands/spring-review.md`
```markdown
Perform a Spring Boot code review on recently changed files. Check:
1. Architecture violations (business logic in controllers, entities in responses)
2. Missing @Valid on request bodies
3. @Transactional placement and readOnly optimisation
4. Missing @ExceptionHandler / @ControllerAdvice
5. Test coverage gaps

Format: [SEVERITY] File:Line — Description  
Severity: CRITICAL | HIGH | MEDIUM | LOW
```

### 2. `.claude/commands/gen-test.md`
```markdown
Generate comprehensive JUnit 5 unit tests for: $ARGUMENTS

- Use Mockito for all dependencies
- Naming: methodName_stateUnderTest_expectedBehaviour
- Cover: happy path, not found, validation failures, edge cases
- Use @ExtendWith(MockitoExtension.class) and @DisplayName
```

### 3. `.claude/commands/check-security.md`
```markdown
Audit this Spring Boot codebase for security vulnerabilities:
1. Missing auth on endpoints (@PreAuthorize, @Secured)
2. SQL injection risks
3. Sensitive data in API responses
4. Missing input sanitisation
5. Hardcoded secrets

Report: severity, file, line, description, fix recommendation.
```

## Part B — One Skill

Create `.claude/skills/flyway-helper/SKILL.md`:
```markdown
---
name: flyway-helper
description: Use when the task involves database schema changes, adding columns,
             creating tables, or modifying entity fields in Spring Boot
---
When the user changes database schema:
1. Find existing migrations in src/main/resources/db/migration/
2. Create V{n+1}__{description}.sql with next version number
3. Update the JPA entity
4. Update repository query methods if needed
5. Run: mvn flyway:validate
```

## Testing
```bash
/spring-review
/gen-test PetService
/check-security
# Then test skill auto-invocation:
# "Add a 'weight' column to the pets table"
```

## Commit
```bash
git add .claude/
git commit -m "feat(claude): add spring-review, gen-test, check-security commands and flyway-helper skill"
```
