# Exercise 04 — Automate the Git & PR Workflow

## Goal
Use Claude Code for the full git lifecycle: branch → develop → commit → PR → automated review.

## Steps

1. **Create a feature branch:**
   ```
   Create a new branch called feature/pet-search for adding search functionality
   ```

2. **Add a search endpoint** (use Claude to generate it):
   ```
   Add GET /pets/search?name=&status=&category= endpoint that supports
   optional filtering by any combination of name, status, and category.
   Use Spring Data JPA Specifications.
   ```

3. **Commit with Claude:**
   ```
   Stage and commit these changes with a conventional commit message
   ```

4. **Run a headless review:**
   ```bash
   git diff main | claude -p \
     "Review these Spring Boot changes for correctness, missing error handling,
      and test coverage gaps. Output as JSON with keys: issues, suggestions, verdict" \
     --output-format json
   ```

5. **Create the GitHub Actions workflow:**
   Copy `exercises/claude-review.yml` to `.github/workflows/` in your project.

6. **Open a PR** (if connected to GitHub):
   ```
   Push this branch and open a pull request titled "feat: add pet search endpoint"
   ```

## Expected Outcome
- Feature branch with clean commits
- Headless review JSON output
- GitHub Actions workflow ready for future PRs

## Files
- `claude-review.yml` — sample GitHub Actions workflow
