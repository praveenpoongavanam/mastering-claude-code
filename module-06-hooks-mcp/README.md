# Module 06 — Hooks & MCP Integrations

> **Milestone:** Automated quality gates and external tool connectivity
> **Duration:** ~2 hours | **Level:** Advanced

## Lessons

### Lesson 1 — Hooks Architecture (20 min)

Hooks run shell commands automatically at key Claude Code lifecycle events.

| Hook Type | Fires when... |
|-----------|--------------|
| `PostToolUse` | After Claude uses a tool (Write, Edit, Bash…) |
| `PreToolUse` | Before Claude uses a tool |
| `Notification` | Claude sends a status notification |

Configure in `.claude/settings.json`:
```json
{
  "hooks": {
    "PostToolUse": [
      {
        "matcher": "Write|Edit",
        "hooks": [
          {
            "type": "command",
            "command": "echo 'File modified: checking quality...'"
          }
        ]
      }
    ]
  }
}
```

📖 https://code.claude.com/docs/en/hooks

---

### Lesson 2 — Auto-Format Hook (Spotless/Checkstyle) (20 min)

Run Spotless after every Java file write:

```json
{
  "hooks": {
    "PostToolUse": [
      {
        "matcher": "Write(src/main/java/.*\\.java)",
        "hooks": [
          {
            "type": "command",
            "command": "mvn spotless:apply -q 2>&1 | tail -5"
          }
        ]
      }
    ]
  }
}
```

Now every file Claude writes is automatically formatted. No manual formatting step needed.

---

### Lesson 3 — Auto-Test Hook (20 min)

Run tests for the modified module after any Java write:

```json
{
  "hooks": {
    "PostToolUse": [
      {
        "matcher": "Write(src/.*\\.java)",
        "hooks": [
          {
            "type": "command",
            "command": "mvn test -q 2>&1 | tail -20"
          }
        ]
      }
    ]
  }
}
```

Claude sees the test output and can immediately fix failures.

---

### Lesson 4 — MCP Overview (15 min)

MCP (Model Context Protocol) connects Claude Code to external data sources and tools.

```
Claude Code ←→ MCP Server ←→ GitHub / PostgreSQL / Jira / Slack / ...
```

Add a server:
```bash
claude mcp add github npx @modelcontextprotocol/server-github
claude mcp add postgres npx @modelcontextprotocol/server-postgres
```

List connected servers:
```bash
/mcp
```

📖 https://code.claude.com/docs/en/mcp

---

### Lesson 5 — GitHub MCP (20 min)

```bash
claude mcp add github npx @modelcontextprotocol/server-github \
  --env GITHUB_TOKEN=ghp_your_token
```

Now you can:
```
List open PRs on this repo
/mcp__github__list_prs

Create a PR for feature/pet-search targeting main
/mcp__github__create_pr

What issues are labelled 'bug' and unassigned?
```

---

### Lesson 6 — Jira/Atlassian MCP (15 min)

```bash
claude mcp add jira npx @modelcontextprotocol/server-jira \
  --env JIRA_URL=https://yourcompany.atlassian.net \
  --env JIRA_TOKEN=your_token
```

```
What's in the current sprint?
Move PET-247 to In Progress and add a comment: "Working on this now"
Create a subtask under PET-100 for writing integration tests
```

---

## Milestone Checklist

- [ ] PostToolUse hook runs Spotless after Java writes
- [ ] PostToolUse hook runs `mvn test` after writes
- [ ] GitHub MCP connected and `/mcp__github__list_prs` works
- [ ] Settings committed to `.claude/settings.json`

---

## Resources

| Resource | URL |
|----------|-----|
| Hooks docs | https://code.claude.com/docs/en/hooks |
| MCP overview | https://code.claude.com/docs/en/mcp |
| MCP server registry | https://github.com/modelcontextprotocol/servers |

➡️ **Next:** [Module 07 — Advanced & Agentic Patterns](../module-07-advanced-agentic/README.md)
