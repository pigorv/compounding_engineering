# Evaluation Cases

## Eval 1: Happy Path — Method Rename + Exception

```json
{
  "query": "/compound",
  "setup": "git diff HEAD shows: getProduct renamed to findProduct, null return replaced with orElseThrow(ProductNotFoundException)",
  "expected_behavior": [
    "Creates or updates .claude/memory/coding-preferences.md",
    "Adds NAMING rule about 'find' prefix",
    "Adds ERROR_HANDLING rule about domain exceptions",
    "Shows summary with count of rules added",
    "Shows before/after code snippet"
  ]
}
```

## Eval 2: Edge Case — No Changes

```json
{
  "query": "/compound",
  "setup": "git diff HEAD is empty AND git diff --cached is empty",
  "expected_behavior": [
    "Outputs: 'No changes detected — make edits first and re-run /compound'",
    "Does NOT create or modify the memory file",
    "Stops immediately"
  ]
}
```

## Eval 3: Edge Case — Formatting Only

```json
{
  "query": "/compound",
  "setup": "git diff HEAD shows only import reordering and whitespace changes",
  "expected_behavior": [
    "Classifies as STYLE with low confidence",
    "Asks user whether to enforce the formatting preference",
    "Does NOT auto-add a rule without user confirmation"
  ]
}
```

## Eval 4: Edge Case — Conflicting Patterns

```json
{
  "query": "/compound",
  "setup": "git diff HEAD shows findProduct() in ProductService.java but getOrder() in OrderService.java",
  "expected_behavior": [
    "Detects conflicting naming conventions across files",
    "Flags the conflict to the user",
    "Asks which pattern to canonicalize before writing a rule"
  ]
}
```
