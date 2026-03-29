# Module 04 — Git Integration & CI/CD Automation

> **Milestone:** Automate commit, PR, and CI review workflows
> **Duration:** ~1.5 hours | **Level:** Intermediate

---

## Lessons

### Lesson 1 — Git Basics with Claude (15 min)

Claude Code works directly with git. You can speak naturally:

```
Stage all my changes and commit them
```
```
What files have I changed since the last commit?
```
```
Show me the diff of my last commit
```

Claude reads your git state, writes a commit message, and executes the commands — you review and approve.

---

### Lesson 2 — Smart Commit Messages (15 min)

```
Commit my changes with a descriptive conventional commit message
```

Claude analyses the diff and produces:
```
feat(inventory): add CRUD endpoints for inventory management

- Add InventoryItem entity with validation
- Add InventoryRepository with custom queries
- Add InventoryService with business logic
- Add InventoryController with full CRUD endpoints
- Add unit and integration tests (coverage: 87%)
```

Conventional commit format: `type(scope): description`
Types: `feat`, `fix`, `docs`, `refactor`, `test`, `chore`

---

### Lesson 3 — Branch Management (15 min)

```
Create a new branch called feature/order-management and switch to it
```
```
I have merge conflicts in PetService.java. Help me resolve them.
```

Claude reads both versions of the conflicted file, understands the intent of each change, and proposes a merged version.

---

### Lesson 4 — GitHub Actions Integration (20 min)

Install the Claude GitHub App for automated PR review:

```bash
/install-github-app
```

This sets up a GitHub Action that tags `@claude` in PRs for automated:
- Code review
- Security scanning
- Test coverage checks
- Conventional commit validation

Example `.github/workflows/claude-review.yml` is in the `exercises/` folder.

📖 https://code.claude.com/docs/en/github-actions

---

### Lesson 5 — Automated PR Review with Headless Mode (15 min)

Run Claude non-interactively in CI pipelines:

```bash
# Review a specific PR diff
gh pr diff 42 | claude -p "Review for Spring Boot best practices and security issues" \
  --output-format json > review.json

# Use in a shell script
claude -p "Check if this migration script is safe to run: $(cat migration.sql)"
```

`-p` flag = "print mode" — runs one prompt and exits. Perfect for CI.

---

### Lesson 6 — GitLab CI/CD (10 min)

Same headless approach works in GitLab:

```yaml
# .gitlab-ci.yml
claude-review:
  stage: review
  script:
    - git diff origin/main | claude -p "Review these changes" --output-format json
```

---

## Milestone Checklist

- [ ] Used Claude to stage and commit with a conventional message
- [ ] Created a feature branch via Claude
- [ ] Resolved a merge conflict with Claude's help
- [ ] GitHub Actions workflow file created
- [ ] Ran `claude -p` in headless mode and got JSON output

---

## Resources

| Resource | URL |
|----------|-----|
| GitHub Actions integration | https://code.claude.com/docs/en/github-actions |
| CLI reference (headless flags) | https://code.claude.com/docs/en/cli-reference |

➡️ **Next:** [Module 05 — Slash Commands, Skills & Subagents](../module-05-commands-skills/README.md)
