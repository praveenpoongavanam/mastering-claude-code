# Exercise 03 — Ship a Full CRUD Resource

## Goal
Use Claude Code to add a complete `/inventory` resource to the Petstore — entity, repository, service, controller, validation, and tests — all in one session.

## Steps

1. **Generate the full resource:**
   ```
   Add a complete CRUD /inventory resource to this Spring Boot project.
   
   Requirements:
   - InventoryItem entity with fields: id (Long), petId (Long), quantity (Integer), location (String)
   - Validation: petId and quantity are required, quantity >= 0
   - GET /inventory — list all items
   - GET /inventory/{id} — get one item (404 if not found)
   - POST /inventory — create item (201 on success)
   - PUT /inventory/{id} — update item (404 if not found)
   - DELETE /inventory/{id} — delete item (204 on success)
   - Follow the same patterns as PetController/PetService/PetRepository
   ```

2. **Run the tests:**
   ```bash
   mvn test
   ```
   All tests must pass before moving on.

3. **Ask Claude to review its own work:**
   ```
   Review the inventory code you just created. Are there any edge cases
   not covered by the tests? Any Spring Boot best practices we're missing?
   ```

4. **Fix any issues Claude identifies**, then run tests again.

5. **Commit:**
   ```
   Commit these changes with a conventional commit message.
   ```

## Expected Outcome
- 5 working REST endpoints for inventory management
- Unit tests for InventoryService (Mockito)
- Integration test for InventoryController (@SpringBootTest)
- All tests green
- Clean commit with descriptive message

## Bonus
Ask Claude to add pagination to `GET /inventory` using Spring Data's `Pageable`.
