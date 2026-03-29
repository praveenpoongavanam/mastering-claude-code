# Exercise 02 — Write a Production-Ready CLAUDE.md

## Goal
Create a CLAUDE.md for the Petstore project that Claude will use as its constitution for all future sessions.

## Steps

1. **Generate a draft** — ask Claude:
   ```
   Analyse this project and generate a CLAUDE.md file with build commands,
   architecture rules, coding conventions, and testing standards.
   ```

2. **Review and edit** — check the generated file includes:
   - [ ] `mvn clean package` build command
   - [ ] `mvn test` test command
   - [ ] Layered architecture note (controller → service → repository)
   - [ ] Java 21 + Spring Boot 3.x version callout
   - [ ] DTO convention (never expose entities directly)
   - [ ] At least one "don't do this" rule

3. **Test it** — start a brand new session:
   ```bash
   /clear
   # or open a new terminal and cd to petstore-starter
   claude
   ```
   Then ask:
   ```
   How do I run the tests for this project?
   What architecture pattern does this project use?
   ```
   Claude should answer correctly without you explaining anything.

4. **Commit it:**
   ```bash
   git add CLAUDE.md
   git commit -m "docs: add CLAUDE.md project constitution"
   ```

## Expected Outcome
A committed CLAUDE.md that makes Claude immediately useful in any new session, with zero onboarding conversation required.

## Bonus
Add a `~/.claude/CLAUDE.md` with your personal preferences:
```markdown
## My Preferences
- I prefer verbose explanations for architectural decisions
- Always suggest tests when adding new code
- Use conventional commit format: feat/fix/chore(scope): description
```
