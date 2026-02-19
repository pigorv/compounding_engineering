# Coding Preferences — Learned from Human Edits

> This file is auto-updated by the /compound skill. Each rule was extracted from
> actual human refactoring of AI-generated code. Referenced by prompts via:
> "Follow all rules in .claude/memory/coding-preferences.md"

## NAMING

Use descriptive parameter names. Never use single-letter or abbreviated names like `q`, `cat`, `dto`. Prefer `query`, `category`, `orderData`.
<!-- Last updated: 2026-02-19 from: ProductController.java -->

## ERROR_HANDLING

## STRUCTURE

Remove unused imports immediately. Keep import sections clean and minimal.
<!-- Last updated: 2026-02-19 from: CustomerOrderService.java -->

Extract complex filtering logic into helper methods rather than inline loops in service methods.
<!-- Last updated: 2026-02-19 from: src/main/java/com/demo/compounding/service/SearchService.java -->

Prefer small predicate/helper methods (e.g., keyword match) to keep filter loops readable.
<!-- Last updated: 2026-02-19 from: src/main/java/com/demo/compounding/service/SearchService.java -->

## PATTERNS

Use class constants for status values and other string literals that appear multiple times. Define constants like `STATUS_PENDING`, `STATUS_CONFIRMED` at the top of the class. Never use inline string literals for statuses.
<!-- Last updated: 2026-02-19 from: CustomerOrderService.java -->

Use shared constants for entity type strings instead of repeating string literals.
<!-- Last updated: 2026-02-19 from: src/main/java/com/demo/compounding/service/SearchService.java -->

## SPRING_BOOT

Always use typed `ResponseEntity<T>` with explicit generic type parameters. Never use raw `ResponseEntity`. Example: `ResponseEntity<List<Product>>` not `ResponseEntity`.
<!-- Last updated: 2026-02-19 from: ProductController.java -->

## STYLE

Use `var` keyword for local variable declarations when the type is clear from the right-hand side. Example: `var response = new HashMap<String, Object>()` instead of `Map<String, Object> response = new HashMap<>()`.
<!-- Last updated: 2026-02-19 from: ProductController.java -->

Use `Optional.ofNullable(...).orElse(default)` when defaulting nullable inputs.
<!-- Last updated: 2026-02-19 from: src/main/java/com/demo/compounding/service/SearchService.java -->
