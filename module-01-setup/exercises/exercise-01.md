# Exercise 01 — First Contact with Petstore

## Goal
Get Claude Code running on the Petstore project and use it to explore the codebase.

## Steps

1. **Start Claude Code** in the `petstore-starter/` directory:
   ```bash
   cd petstore-starter
   claude
   ```

2. **Ask Claude to explain the project:**
   ```
   Explain the structure of this Spring Boot project. What layers does it use?
   ```

3. **List all REST endpoints:**
   ```
   List every REST endpoint in this project with its HTTP method, path, and what it does.
   ```

4. **Explore a specific class:**
   ```
   Explain the PetController class. What does each method do?
   ```

5. **Try the VS Code extension:**
   - Open the project in VS Code
   - Install the Claude Code extension
   - Ask the same questions from the panel

## Expected Outcomes
- Claude lists the layered architecture (controller → service → repository)
- Claude identifies at least 4 REST endpoints
- You understand the difference between terminal and IDE experience

## Bonus
Ask Claude: *"What are the most important things to know before modifying this codebase?"*
— this is a preview of what goes in CLAUDE.md (Module 02).
