# Coding Preferences — Learned from Human Edits

> This file is auto-updated by the /compound skill. Each rule was extracted from
> actual human refactoring of AI-generated code. Referenced by prompts via:
> "Follow all rules in .claude/memory/coding-preferences.md"

## NAMING

## ERROR_HANDLING

- Use `Optional<T>` return types for update/find methods that may not find an entity. Never return `null` from a service method — use `Optional.map()` to chain transformations instead of null-check-and-return-null patterns.
<!-- Last updated: 2026-02-20 from: ReviewService.java -->

## STRUCTURE

- Extract repeated string literals used in JPA criteria/specification queries into `private static final String` constants at the top of the class.
<!-- Last updated: 2026-02-20 from: CustomerSpecification.java -->
- Extract long method bodies into smaller private methods when a method has multiple independent blocks of logic (e.g., separate search scopes in a global search). Each block should become its own method.
<!-- Last updated: 2026-02-20 from: SearchService.java -->

## PATTERNS

- Use constructor injection with `private final` fields instead of `@Autowired` field injection. Define an explicit constructor that accepts all dependencies.
<!-- Last updated: 2026-02-20 from: ProductService.java -->

## FRAMEWORK

## STYLE

- Use method references (e.g., `OrderResponse::ok`) instead of lambda wrappers (e.g., `order -> OrderResponse.ok(order)`) when the lambda simply delegates to a single method call.
<!-- Last updated: 2026-02-20 from: CustomerOrderService.java -->
- Use `var` for local variable declarations when the type is obvious from the right-hand side (e.g., `var result = new HashMap<String, Object>()` instead of `Map<String, Object> result = new HashMap<>()`).
<!-- Last updated: 2026-02-20 from: CustomerService.java -->

