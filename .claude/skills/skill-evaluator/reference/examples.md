# Evaluation Examples

## Contents
- Metadata examples (good vs bad)
- Conciseness examples
- Structure examples
- Workflow examples
- Anti-pattern examples

---

## Metadata examples

### Bad name + description
```yaml
---
name: helper
description: I can help you with documents and files and processing them.
---
```
Issues: Generic name, first-person description, no trigger words, no "when to use."
Score: 2/15

### Good name + description
```yaml
---
name: processing-spreadsheets
description: Analyzes Excel and CSV spreadsheets, generates pivot tables, charts, and summary reports. Use when working with .xlsx or .csv files, tabular data, or when the user asks for data analysis, aggregation, or visualization from a spreadsheet.
---
```
Score: 14/15

---

## Conciseness examples

### Bad (verbosity)
```markdown
## Working with JSON

JSON (JavaScript Object Notation) is a lightweight data format that is easy for
humans to read and write and easy for machines to parse and generate. JSON is
built on two structures: a collection of name/value pairs and an ordered list of
values. To parse JSON in Python, you can use the built-in `json` module...
```
Issue: Claude knows what JSON is. All of this is wasted tokens.

### Good (concise)
```markdown
## Parse JSON response

```python
import json
data = json.loads(response_text)
```
```
Saves ~100 tokens, no information lost.

---

## Structure examples

### Bad (no progressive disclosure)
A single SKILL.md with 800 lines covering every edge case inline.

### Good (progressive disclosure)
```
my-skill/
├── SKILL.md          ← 120 lines: overview + quick starts + links
├── reference/
│   ├── advanced.md   ← loaded only for advanced use cases
│   └── schemas.md    ← loaded only when schema lookup needed
└── scripts/
    └── validate.py   ← executed, not read into context
```

### Bad (nested references — 2 levels deep)
```
SKILL.md → "See advanced.md for details"
advanced.md → "See schemas.md for schema reference"
schemas.md → actual schema content
```
Claude may only preview `advanced.md` and miss `schemas.md` entirely.

### Good (one level deep)
```
SKILL.md → "See advanced.md for advanced features"
SKILL.md → "See schemas.md for schema reference"
```

---

## Degrees of freedom examples

### Wrong: Over-specified creative task
```markdown
## Write commit message

ALWAYS use EXACTLY this format:
`[TYPE]([SCOPE]): [DESCRIPTION]`
Where TYPE must be one of: feat, fix, docs, style, refactor, test, chore
And SCOPE must be one of: auth, api, db, ui, config
```
Issue: Commit messages need judgment, not rigid rules. Over-constraining creative work.

### Wrong: Under-specified destructive operation
```markdown
## Database migration

Run the migration script when ready. Make sure everything looks good first.
```
Issue: "Looks good" is not guidance for an irreversible operation.

### Correct: Tight spec for fragile op
```markdown
## Database migration

Run EXACTLY:
```bash
python scripts/migrate.py --verify --backup --env production
```
Do NOT add flags or modify arguments. The `--backup` flag creates a restore point.
```

---

## Workflow examples

### Bad (no feedback loop)
```markdown
## Process form
1. Extract fields
2. Fill in values
3. Save output
```
Issue: No validation between steps. Errors silently propagate.

### Good (with feedback loop)
```markdown
## Process form
1. Extract fields: `python scripts/extract.py input.pdf > fields.json`
2. Fill in values: edit `fields.json`
3. **Validate**: `python scripts/validate.py fields.json`
   - If errors: fix issues listed → return to step 2
   - If OK: continue
4. Save: `python scripts/fill.py input.pdf fields.json output.pdf`
5. **Verify**: `python scripts/verify.py output.pdf`
   - If verification fails: return to step 2
```

---

## Anti-pattern examples

### Bad: Option overload
```markdown
## PDF libraries

You can use pypdf, or pdfplumber, or PyMuPDF, or pdf2image, or pdfminer, or
pikepdf. Each has different strengths. pypdf is good for basic text, pdfplumber
is better for tables, PyMuPDF is fastest...
```
Issue: Claude must now decide which library. Decision fatigue and inconsistency.

### Good: Opinionated default with escape hatch
```markdown
## PDF library

Use `pdfplumber` for all text and table extraction:
```python
import pdfplumber
```

For scanned PDFs (no selectable text), use `pdf2image` + `pytesseract` instead.
```

### Bad: Time-sensitive content
```markdown
## API version

Before March 2025, use v1. After March 2025, use v2. The migration happened
because the old endpoint was deprecated.
```
Issue: Will confuse any reader in 2026+.

### Good: Version content without dates
```markdown
## API version

Use the v2 endpoint: `api.example.com/v2/messages`

<details>
<summary>Legacy v1 (deprecated)</summary>
The v1 endpoint `api.example.com/v1/messages` is no longer supported.
</details>
```
