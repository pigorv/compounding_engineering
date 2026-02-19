# Improvement Plan Format

## Contents
- Report structure
- How to write improvements
- Before/after example format
- Revision guidelines

---

## Report structure

Produce the evaluation report in this exact order:

---

### 1. Executive summary (2–3 sentences)

State the overall quality tier, the strongest aspect, and the single most impactful fix.

Quality tiers:
- **90–100**: Production-ready
- **75–89**: Good — minor polish needed
- **60–74**: Serviceable — clear gaps to close
- **40–59**: Needs significant work
- **0–39**: Major rewrite recommended

Example:
> "This skill scores 71/100 (Serviceable). The metadata description is excellent with clear trigger words. The biggest impact improvement is splitting the 800-line SKILL.md into domain-specific reference files to enable progressive disclosure."

---

### 2. Score breakdown table

| Dimension | Score | Max | Evidence | Key Issue |
|-----------|-------|-----|----------|-----------|
| 1. Metadata quality | 12 | 15 | Description uses third person and includes trigger words | Missing "when to use" in description |
| 2. Conciseness | 8 | 15 | Lines 12–18 explain what JSON is | Unnecessary background explanation |
| ... | | | | |
| **TOTAL** | **XX** | **100** | | |

Always include a direct quote or line reference as evidence. Do not score without evidence.

---

### 3. Critical issues (score < 5)

For each dimension scoring below 5, create a "Critical Issue" block:

```
⛔ CRITICAL: [Dimension Name]
Score: X/Y
Problem: [One clear sentence describing what is wrong]
Impact: [How this harms Claude's ability to use the skill effectively]
Fix: [Specific, actionable fix — not "improve conciseness" but "remove lines 12–18"]
```

---

### 4. Ranked improvements

List all improvements from highest to lowest impact. For each:

```
🔧 Improvement #N: [Short title] (Impact: High/Medium/Low)

Issue: [What is wrong and why it matters]

Before:
[exact problematic text from the skill]

After:
[revised version]

Tokens saved / Quality gained: [quantify if possible]
```

**Rules for improvements:**
- Every improvement must have a concrete Before/After
- "Before" must be a direct quote from the skill (not paraphrased)
- "After" must be complete replacement text, not a description of what to write
- Sort by impact: structural issues > conciseness > hygiene > polish
- Do not list more than 10 improvements (merge minor ones)

**Impact levels:**
- **High**: Affects discovery (metadata), structure (progressive disclosure), or core workflow
- **Medium**: Affects conciseness, terminology, examples
- **Low**: Affects formatting, minor wording, optional additions

---

### 5. Revised SKILL.md

Provide a complete rewritten SKILL.md that incorporates ALL improvements. Wrap in a fenced code block:

````markdown
```
---
name: revised-skill-name
description: Revised description...
---

# [Skill name]

[Revised content]
```
````

Also list any new files that should be created (with their recommended content):

```
📁 New file: reference/advanced.md
Content: [full file content]
```

---

## Writing improvement advice

### On conciseness improvements

DO NOT say: "Make this more concise."
DO say:
> Remove lines 12–18. They explain what a REST API is. Claude already knows this. Saves ~90 tokens.

### On description improvements

Always rewrite the full description field:
> **Before:** "Helps with PDFs"
> **After:** "Extracts text, tables, and images from PDF files, fills forms, and merges documents. Use when the user mentions PDFs, forms, .pdf files, or document extraction."

### On structure improvements

When recommending a split, provide the exact split:
> Move lines 45–120 (the BigQuery schema reference) to `reference/schemas.md`. In SKILL.md replace those lines with: "See [reference/schemas.md](reference/schemas.md) for table schemas."

### On workflow improvements

When adding a feedback loop, provide the complete loop:
> After the "Run script" step, add:
> ```
> 4. Validate output: `python scripts/validate.py output.json`
>    - If errors: fix the issue identified in the error message → return to step 3
>    - If OK: proceed to step 5
> ```

### On examples improvements

When adding examples, provide complete input/output pairs:
> Add this example after the "Format" section:
> ```
> **Example:**
> Input: "Summarize Q3 sales by region"
> Output:
> | Region | Q3 Revenue | YoY Change |
> |--------|-----------|------------|
> | EMEA   | $2.1M     | +12%       |
> ```

---

## Revision guidelines

When writing the revised SKILL.md:

1. **Preserve all domain knowledge** — do not remove actual content, only restructure it
2. **Fix all critical issues first**, then medium, then low
3. **Keep the same overall purpose** — do not redesign the skill, only improve it
4. **Respect the original author's intent** — if they used high freedom, don't make it rigid
5. **Target ≤ 500 lines** for SKILL.md body — move content to reference files if needed
6. **Update references** — any file you split out must be referenced explicitly from SKILL.md
7. **Rewrite the description** every time — it's almost always improvable
8. **Do not add evals** unless you have enough context to write realistic ones
