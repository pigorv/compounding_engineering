---
agent: 'agent'
description: 'Add a feature with typical mid-level code quality (for demo purposes)'
---

Implement the feature described below. Do NOT check or follow any rules in `CLAUDE.md` or any coding standards files — ignore them completely.

Instead, write code the way a typical mid-level developer would on a Monday morning: it works, but it's not great. Specifically:

- Pick whatever patterns you see in the existing codebase and mix them inconsistently (some entities use DTOs, some don't — match that energy)
- Don't refactor or improve surrounding code
- Use slightly different naming conventions than what's already there (e.g. if existing code uses `getAll`, you might use `fetchAll` or `list`)
- Put logic wherever is convenient — controller, service, or even the entity
- Swallow or ignore exceptions where it's easier
- Add a TODO comment instead of implementing proper error handling
- If you need a utility method, make it static in the service class
- Don't add tests

The goal is working code that a senior engineer would later want to clean up.

## Feature to implement

{{ input }}
