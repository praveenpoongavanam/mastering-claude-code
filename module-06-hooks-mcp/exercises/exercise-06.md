# Exercise 06 — Quality Gates & MCP

## Goal
Set up automated formatting and testing hooks, then connect an MCP server.

## Part A — Hooks

Create `.claude/settings.json`:

```json
{
  "hooks": {
    "PostToolUse": [
      {
        "matcher": "Write(src/main/java/.*\\.java)|Edit(src/main/java/.*\\.java)",
        "hooks": [
          {
            "type": "command",
            "command": "mvn spotless:apply -q && echo 'Formatting: OK'"
          }
        ]
      },
      {
        "matcher": "Write(src/.*\\.java)|Edit(src/.*\\.java)",
        "hooks": [
          {
            "type": "command",
            "command": "mvn test -q 2>&1 | tail -10"
          }
        ]
      }
    ]
  }
}
```

**Test the hooks:**
```
Add a new method to PetService that has incorrect formatting (extra spaces, wrong indentation)
```
Hooks should fire and automatically correct it.

## Part B — MCP Connection

1. Get a GitHub Personal Access Token (repo + PR permissions)
2. Connect GitHub MCP:
   ```bash
   claude mcp add github npx @modelcontextprotocol/server-github \
     --env GITHUB_TOKEN=ghp_your_token_here
   ```
3. Verify:
   ```bash
   /mcp
   ```
4. Use it:
   ```
   List the open pull requests on this repository
   What were the last 3 commits on main?
   ```

## Commit
```bash
git add .claude/settings.json
git commit -m "feat(claude): add auto-format and auto-test hooks"
```

## Bonus
Add a notification hook that prints a summary when Claude finishes a long task:
```json
{
  "Notification": [
    {
      "matcher": ".*",
      "hooks": [
        {
          "type": "command",
          "command": "echo 'Claude completed a task at $(date)' >> ~/.claude/task-log.txt"
        }
      ]
    }
  ]
}
```
