# Coding Preferences — Learned from Human Edits

> This file is auto-updated by the /compound skill. Each rule was extracted from
> actual human refactoring of AI-generated code. Referenced by prompts via:
> "Follow all rules in .claude/memory/coding-preferences.md"

## NAMING

## ERROR_HANDLING

- Use `Optional<T>` return types for update/find methods that may not find an entity. Never return `null` from a service method — use `Optional.map()` to chain transformations instead of null-check-and-return-null patterns.
<!-- Last updated: 2026-02-20 from: ReviewService.java -->

## STRUCTURE

- Extract repeated string literals into `public static final String` constants at the top of the class. Apply to any repeated string — not just JPA criteria, but also map keys, status values, etc.
<!-- Last updated: 2026-02-20 from: CustomerSpecification.java, CustomerService.java -->
- Extract long method bodies into smaller private methods when a method has multiple independent blocks of logic or when a block of field-setting/mapping logic can stand alone. Each block should become its own method.
<!-- Last updated: 2026-02-20 from: SearchService.java, CustomerService.java -->
- Extract interfaces for service classes to define the public API contract separately from the implementation. Place the interface in the same package as the service.
<!-- Last updated: 2026-02-20 from: CustomService.java, CustomerService.java -->

## PATTERNS

- Use constructor injection with `private final` fields instead of `@Autowired` field injection. Define an explicit constructor that accepts all dependencies.
<!-- Last updated: 2026-02-20 from: ProductService.java, CustomerService.java -->

## FRAMEWORK

- Use Lombok's `@NonNull` annotation on return types of private helper methods that must never return null (e.g., `private @NonNull Customer getCustomer(...)`).
<!-- Last updated: 2026-02-20 from: CustomerService.java -->

## STYLE

- Use method references (e.g., `OrderResponse::ok`) instead of lambda wrappers (e.g., `order -> OrderResponse.ok(order)`) when the lambda simply delegates to a single method call.
<!-- Last updated: 2026-02-20 from: CustomerOrderService.java -->
- Use `var` for local variable declarations when the type is obvious from the right-hand side (e.g., `var result = new HashMap<String, Object>()` instead of `Map<String, Object> result = new HashMap<>()`).
<!-- Last updated: 2026-02-20 from: CustomerService.java -->
- Remove comments that merely restate what the method name already conveys (e.g., `// utility to check if email is valid` above `isValidEmail()`). Only keep comments that explain non-obvious *why* or *how*.
<!-- Last updated: 2026-02-20 from: CustomerService.java -->

