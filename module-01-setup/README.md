# Module 01 — Setup & First Contact

> **Milestone:** Claude Code running on your Spring Boot project
> **Duration:** ~1 hour | **Level:** Beginner

---

## Lessons

### Lesson 1 — Install Claude Code (15 min)

**macOS:**
```bash
curl -fsSL https://claude.ai/install.sh | sh
# Or: brew install --cask claude-code
```
**Windows (PowerShell — requires Git for Windows first):**
```powershell
winget install Anthropic.ClaudeCode
```
**Linux:**
```bash
curl -fsSL https://claude.ai/install.sh | sh
```
Verify: `claude --version`

> Account required: Claude Pro ($20/mo), Max, Teams, or Enterprise.
> 📖 https://code.claude.com/docs/en/setup

---

### Lesson 2 — Open Your Spring Boot Project (10 min)

```bash
cd mastering-claude-code/petstore-starter
claude
```

Claude opens a browser OAuth flow on first launch. After login, try:
```
Explain the structure of this Spring Boot project
```
📖 https://code.claude.com/docs/en/quickstart

---

### Lesson 3 — Subscription vs API Key (10 min)

| | Subscription (Pro/Max) | API Key (Console) |
|---|---|---|
| Cost | $20–$200/mo flat | Pay per token |
| Best for | Daily development | CI/CD, scripts |
| Setup | OAuth login | `ANTHROPIC_API_KEY` env var |

```bash
export ANTHROPIC_API_KEY=sk-ant-...
claude
```
📖 https://code.claude.com/docs/en/setup#authentication

---

### Lesson 4 — Tour the UI Surfaces (25 min)

**Terminal CLI** — most complete interface:
```bash
claude                          # interactive session
claude "explain this file"      # one-shot prompt
!mvn test                       # run shell command inline
/help                           # list all slash commands
```

**VS Code Extension:**
1. Extensions (`Cmd+Shift+X`) → search "Claude Code" → Install
2. Click spark icon top-right to open panel
3. Features: inline diffs, @-mention files, Plan Mode

📖 https://code.claude.com/docs/en/vs-code

**JetBrains Plugin (IntelliJ / WebStorm / PyCharm):**
1. Settings → Plugins → Marketplace → "Claude Code" → Install
2. Open with `Cmd+Esc` (Mac) or `Ctrl+Esc` (Windows/Linux)

📖 https://plugins.jetbrains.com/plugin/27310-claude-code-beta-

**Web:** https://claude.ai/code (zero install, desktop browser)

---

## Milestone Checklist

- [ ] `claude --version` returns a version
- [ ] Session starts in `petstore-starter/` directory
- [ ] Claude describes the project structure when asked
- [ ] Tried at least one IDE surface (VS Code or JetBrains)

---

## Resources

| Resource | URL |
|----------|-----|
| Installation docs | https://code.claude.com/docs/en/setup |
| Quickstart | https://code.claude.com/docs/en/quickstart |
| VS Code extension | https://code.claude.com/docs/en/vs-code |
| JetBrains plugin | https://plugins.jetbrains.com/plugin/27310-claude-code-beta- |
| Troubleshooting | https://code.claude.com/docs/en/troubleshooting |
| CLI reference | https://code.claude.com/docs/en/cli-reference |

➡️ **Next:** [Module 02 — CLAUDE.md](../module-02-claude-md/README.md)
