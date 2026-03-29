# Module 05 — Slash Commands, Skills & Subagents

> **Milestone:** Custom automation workflows tailored to your Spring Boot team
> **Duration:** ~2 hours | **Level:** Intermediate–Advanced

## Lessons

### Lesson 1 — Built-in Slash Commands (15 min)

| Command | What it does |
|---------|-------------|
| `/help` | List all commands including custom ones |
| `/clear` | Delete conversation history |
| `/compact` | Compress history into a summary |
| `/context` | Show context window usage |
| `/hooks` | Manage lifecycle hooks |
| `/mcp` | Manage MCP server connections |
| `/model` | Switch models mid-session |

📖 https://code.claude.com/docs/en/cli-reference#slash-commands

---

### Lesson 2 — Custom Slash Commands (20 min)

Create `.claude/commands/` in your project:

```
.claude/
└── commands/
    ├── spring-review.md    → /spring-review
    ├── gen-test.md         → /gen-test
    └── check-security.md  → /check-security
```

**Personal** (all your projects): `~/.claude/commands/`
**Project** (team shared, commit to git): `.claude/commands/`

📖 https://code.claude.com/docs/en/slash-commands

---

### Lesson 3 — Parameterised Commands ($ARGUMENTS) (15 min)

```bash
/gen-test PetService
# Claude receives: "Generate JUnit 5 tests for PetService"

/fix-issue 247
# Claude receives: "Fix GitHub issue #247 following CLAUDE.md standards"
```

---

### Lesson 4 — Agent Skills (20 min)

Skills are **auto-invoked** by Claude when the task context matches — no explicit call needed.

```
.claude/skills/flyway-helper/
├── SKILL.md    ← description triggers automatic loading
└── templates/
    └── migration.sql.template
```

**SKILL.md structure:**
```markdown
---
name: flyway-helper
description: Use when the task involves database schema changes,
             Flyway migrations, or JPA entity modifications
---
# Instructions...
```

📖 https://code.claude.com/docs/en/agent-skills

---

### Lesson 5 — Subagents (20 min)

Specialised Claude instances with their own context and persona:

```
.claude/agents/security-auditor.md
```

```markdown
---
name: security-auditor
description: Spring Security expert for auditing auth and vulnerabilities
---
You are a Spring Security expert. Report findings as CRITICAL/HIGH/MEDIUM/LOW.
```

Usage:
```
Use the security-auditor agent to review the authentication flow
```

---

### Lesson 6 — Scope Reference (10 min)

| Location | Scope | Commit to git? |
|----------|-------|---------------|
| `.claude/commands/` | Project | ✅ Yes |
| `~/.claude/commands/` | Personal | ❌ No |
| `.claude/skills/` | Project | ✅ Yes |
| `.claude/agents/` | Project | ✅ Yes |

---

## Milestone Checklist

- [ ] `/spring-review` command created and tested
- [ ] `/gen-test ClassName` generates correct JUnit 5 tests
- [ ] `/check-security` audits the project
- [ ] Flyway-helper skill created and auto-invoked
- [ ] Commands committed to `.claude/commands/`

---

## Resources

| Resource | URL |
|----------|-----|
| Slash commands | https://code.claude.com/docs/en/slash-commands |
| Agent skills | https://code.claude.com/docs/en/agent-skills |

➡️ **Next:** [Module 06 — Hooks & MCP](../module-06-hooks-mcp/README.md)
