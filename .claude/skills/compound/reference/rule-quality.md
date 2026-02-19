# Rule Quality Guide

## Bad vs. Good Rules

| BAD (vague) | GOOD (actionable) |
|-------------|-------------------|
| "Use good error handling" | "Always use custom exceptions extending `RuntimeException` with HTTP status codes. Never catch generic `Exception`. Return `ProblemDetail` (RFC 7807) for all error responses." |
| "Use proper naming" | "Prefix all query methods with `find`, mutation methods with `create/update/delete`. Never use `get` or `fetch`." |
| "Write clean code" | "Extract methods longer than 15 lines. Each method should do one thing." |
| "Handle nulls properly" | "Use `Optional` return types for queries that may return nothing. Never return `null` from a public method." |

## Quality Criteria

A rule is ready when:
1. **Specific** — another developer could follow it without seeing the original diff
2. **Imperative** — uses "Use X", "Always Y", "Never Z"
3. **Standalone** — does not reference the specific PR or file where it was learned
4. **Non-duplicate** — does not restate an existing rule under a different heading
