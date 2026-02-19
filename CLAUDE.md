# Compounding Engineering Demo

## Project
Java Spring Boot 3.x REST API for product management. Uses H2 in-memory database.

## Build & Run
- Build: `./mvnw clean package`
- Run: `./mvnw spring-boot:run`
- Test: `./mvnw test`
- H2 Console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:demodb)

## Skills
- `/compound` — Analyze human code edits and extract coding preferences into memory

## Memory
- `.claude/memory/coding-preferences.md` — Learned coding style rules (auto-updated by /compound)

## Important
When generating code, ALWAYS check if `.claude/memory/coding-preferences.md` contains any rules.
If it does, follow ALL rules in that file. The rules represent the developer's actual preferences
learned from their manual refactoring.
