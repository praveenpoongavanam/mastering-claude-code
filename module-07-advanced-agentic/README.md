# Module 07 — Advanced & Agentic Patterns

> **Milestone:** Multi-agent Spring Boot workflows running autonomously
> **Duration:** ~2 hours | **Level:** Advanced

## Lessons

### Lesson 1 — Git Worktrees for Parallel Agents (25 min)

Run multiple Claude Code agents simultaneously on isolated branches:

```bash
# Create two worktrees for parallel development
git worktree add ../petstore-auth   -b feature/oauth2-security main
git worktree add ../petstore-search -b feature/advanced-search  main

# Launch Agent A (OAuth2 + Spring Security)
cd ../petstore-auth
claude "Implement OAuth2 with Spring Security. Add JWT tokens, 
        protect all /inventory and /orders endpoints, leave /pets public."

# Launch Agent B (Search endpoint) — in a separate terminal
cd ../petstore-search
claude "Add a full-text search endpoint GET /pets/search using Spring Data 
        JPA Specifications. Support filtering by name, status, category, 
        and price range. Add pagination."
```

Both agents work in complete isolation — no file conflicts, no context bleed.

Merge when done:
```bash
cd petstore-starter  # main worktree
git merge feature/oauth2-security
git merge feature/advanced-search
# Resolve any conflicts with Claude's help
```

---

### Lesson 2 — Headless Mode for Scripting (20 min)

`claude -p` runs one prompt and exits — perfect for automation:

```bash
# One-shot task
claude -p "Generate a Flyway migration to add an index on pets.status"

# JSON output for scripts
claude -p "List all endpoints missing @PreAuthorize annotation" \
  --output-format json | jq '.content[0].text'

# Resume a previous session
SESSION=$(claude -p "Start a performance audit" --output-format json | jq -r '.session_id')
claude --resume $SESSION -p "Now check the database query count for each endpoint"
claude --resume $SESSION -p "Generate a summary report"

# Pipe input
cat error.log | claude -p "Identify patterns and suggest root causes"
```

---

### Lesson 3 — Agent Teams (Experimental) (20 min)

Enable multi-agent collaboration:
```bash
export CLAUDE_CODE_EXPERIMENTAL_AGENT_TEAMS=1
claude
```

Claude automatically delegates subtasks to specialist agents:
```
Perform a full technical audit of this Spring Boot application:
1. Security vulnerabilities
2. Performance bottlenecks (N+1 queries, missing indexes)
3. Test coverage gaps
4. Missing OpenAPI documentation
```

With agent teams, Claude spins up sub-agents for each area in parallel.

> ⚠️ This is token-intensive — use with Max plan or API access.

📖 https://code.claude.com/docs/en/agent-teams

---

### Lesson 4 — Memories (15 min)

Claude automatically records important facts as it works and recalls them in future sessions.

```
/memory               # view stored memories
/memory add "We use Testcontainers for all integration tests. Never use H2 in tests."
/memory add "The payments module is owned by the fintech team — always ask before modifying."
```

Memories persist across sessions and projects where enabled.

---

### Lesson 5 — Computer Use (Preview) (10 min)

On Pro/Max plans, Claude can operate your GUI:

```
Run the Spring Boot application, open localhost:8080/swagger-ui, 
and take a screenshot of all available endpoints
```

Claude opens a browser, navigates, and reports back — useful for visual verification.

> Available in Claude Code and Cowork. Requires Pro or Max.

---

### Lesson 6 — Context & Cost Management (10 min)

**Monitor usage:**
```bash
/context              # see current token usage
/usage                # session cost breakdown
```

**Save context:**
```bash
/compact              # compress history, keep thread
/clear                # full reset (keep file edits)
```

**Control model cost vs capability:**
```bash
claude --model claude-sonnet-4-6   # best for daily coding (default)
claude --model claude-opus-4-6     # complex architecture, multi-file refactors
claude --model claude-haiku-4-5    # simple edits, quick scripts
```

**Best practices:**
- One task per session — use `/clear` between unrelated tasks
- Use `/compact` when context > 50% full
- Use Sonnet for everyday work, Opus only for complex architecture decisions

---

## Milestone Checklist

- [ ] Two parallel agents on worktrees — both features merged cleanly
- [ ] Headless `claude -p` piped into a shell script
- [ ] Multi-session workflow with `--resume`
- [ ] Agent teams tried on a complex task
- [ ] Memory items set for the project

---

## Resources

| Resource | URL |
|----------|-----|
| CLI reference | https://code.claude.com/docs/en/cli-reference |
| Agent teams | https://code.claude.com/docs/en/agent-teams |
| Memory | https://code.claude.com/docs/en/memory |

---

🎉 **Course Complete!** You've gone from zero to running autonomous multi-agent Spring Boot workflows with Claude Code.
