---
name: compound
description: Analyze human code edits to extract coding style preferences and update the project memory. Use after a developer has manually refactored AI-generated code to capture their patterns and preferences.
---

# Compound — Learn From Human Edits

## Purpose
You are a code style analyst. Your job is to compare AI-generated code with the human-refactored version, extract specific coding preferences, and append them to the project's memory file.

## Workflow

### 1. Identify what changed
Run `git diff HEAD` to see the human's edits. If there's no diff, check `git diff --cached` for staged changes.

### 2. Analyze the diff categories
For each change, classify it into one of these categories:
- **NAMING**: Variable/method/class naming preferences
- **ERROR_HANDLING**: Exception patterns, error response format
- **STRUCTURE**: Code organization, method length, abstraction level
- **PATTERNS**: Design patterns, dependency injection style, DTO mapping
- **SPRING_BOOT**: Framework-specific conventions (annotations, response types, etc.)
- **STYLE**: Comments, logging, formatting preferences

### 3. Extract concrete rules
For each category where you found changes, write a specific, actionable rule.

BAD rule: "Use good error handling"
GOOD rule: "Always use custom exceptions extending RuntimeException with HTTP status codes. Never catch generic Exception. Return ProblemDetail (RFC 7807) for all error responses."

BAD rule: "Use proper naming"
GOOD rule: "Prefix all query methods with 'find', mutation methods with 'create/update/delete'. Never use 'get' or 'fetch'."

### 4. Update the memory file
Append the new rules to `.claude/memory/coding-preferences.md`.

Rules for updating:
- If a rule already exists for the same topic, REPLACE it with the updated version (preferences evolve)
- Add a `<!-- Last updated: {date} from: {files changed} -->` comment after each rule
- Group rules under their category headers
- Keep each rule to 1-2 lines maximum
- Use imperative mood ("Use X", "Always Y", "Never Z")

### 5. Show a summary
After updating, display:
- Number of new rules added
- Number of rules updated
- The diff of the memory file changes
- A before/after code snippet showing how the NEXT generation would differ

## Memory File Format

The memory file at `.claude/memory/coding-preferences.md` should follow this structure:
```markdown
# Coding Preferences — Learned from Human Edits

> This file is auto-updated by the /compound skill. Each rule was extracted from
> actual human refactoring of AI-generated code. Referenced by prompts via:
> "Follow all rules in .claude/memory/coding-preferences.md"

## NAMING
<!-- Rules about naming conventions -->

## ERROR_HANDLING
<!-- Rules about exception handling and error responses -->

## STRUCTURE
<!-- Rules about code organization -->

## PATTERNS
<!-- Rules about design patterns and DI -->

## SPRING_BOOT
<!-- Rules about Spring Boot conventions -->

## STYLE
<!-- Rules about comments, logging, formatting -->
```

## Important Notes
- Be SPECIFIC. Vague rules are useless.
- Extract rules from what the human CHANGED, not from what they left alone.
- If the human added something that wasn't there before (e.g., added logging), that's a strong signal — capture it.
- If the human removed something (e.g., removed try-catch and replaced with @ControllerAdvice), capture the REPLACEMENT pattern, not just "don't use try-catch".
