---
name: compound
description: Analyzes human refactoring of AI-generated code to extract coding style preferences and append them to project memory. Use after a developer has manually edited AI-generated code to capture their patterns.
---

# Learning From Human Edits

## Purpose
Compare AI-generated code with the human-refactored version. Extract specific coding preferences. Append them to `.claude/memory/coding-preferences.md`.

## Checklist
- [ ] Read diff
- [ ] Classify changes into categories
- [ ] Extract specific, actionable rules
- [ ] Update memory file
- [ ] Validate rules
- [ ] Show summary

## Workflow

### 1. Identify what changed
Run `git diff HEAD`. If empty, try `git diff --cached`.
If both are empty: tell the user "No changes detected — make edits first and re-run /compound" and **stop**.

### 2. Classify changes
For each change, classify into one of:
- **NAMING**: Variable/method/class naming preferences
- **ERROR_HANDLING**: Exception patterns, error response format
- **STRUCTURE**: Code organization, method length, abstraction level
- **PATTERNS**: Design patterns, dependency injection style, DTO mapping
- **FRAMEWORK**: Framework-specific conventions (annotations, response types, etc.)
- **STYLE**: Comments, logging, formatting preferences

### 3. Extract concrete rules
For each category with changes, write a specific, actionable rule.

**BAD:** "Use good error handling"
**GOOD:** "Always use custom exceptions extending RuntimeException with HTTP status codes. Never catch generic Exception. Return ProblemDetail (RFC 7807) for all error responses."

**BAD:** "Use proper naming"
**GOOD:** "Prefix all query methods with 'find', mutation methods with 'create/update/delete'. Never use 'get' or 'fetch'."

### 4. Update the memory file
If `.claude/memory/coding-preferences.md` does not exist, create it using the template in the "Memory File Format" section below.

Rules for updating:
- If a rule already exists for the same topic, **replace** it (preferences evolve)
- Add `<!-- Last updated: {date} from: {files changed} -->` after each rule
- Group rules under category headers
- Keep each rule to 1–2 lines max
- Use imperative mood ("Use X", "Always Y", "Never Z")

### 5. Validate rules
Re-read the updated memory file. For each new or changed rule, verify:
- Specific enough that another developer could follow it without seeing the original diff
- Uses imperative mood
- Does not duplicate an existing rule under a different heading

If any rule fails, revise it before proceeding.

### 6. Show summary
Display:
- Number of new rules added / updated
- The diff of the memory file changes
- A before/after code snippet showing how the NEXT generation would differ

## Example

**Diff input (abbreviated):**
```diff
- public ProductDTO getProduct(Long id) {
-     try { return repo.findById(id).map(this::toDTO).orElse(null); }
-     catch (Exception e) { return null; }
+ public ProductDTO findProduct(Long id) {
+     return repo.findById(id)
+         .map(this::toDTO)
+         .orElseThrow(() -> new ProductNotFoundException(id));
```

**Extracted rules:**
- NAMING: "Prefix query methods with `find`. Never use `get` or `fetch`."
- ERROR_HANDLING: "Throw domain-specific exceptions (e.g., `ProductNotFoundException`) instead of returning null. Never catch generic `Exception`."

## Memory File Format

`.claude/memory/coding-preferences.md` structure:

```markdown
# Coding Preferences — Learned from Human Edits

> Auto-updated by /compound. Each rule extracted from human refactoring of AI-generated code.

## NAMING
## ERROR_HANDLING
## STRUCTURE
## PATTERNS
## FRAMEWORK
## STYLE
```

## Important
- Extract rules from what the human **changed**, not what they left alone.
- If the human **added** something new (e.g., logging), capture it — strong signal.
- If the human **replaced** a pattern (e.g., try-catch → @ControllerAdvice), capture the replacement, not just "don't use X".
