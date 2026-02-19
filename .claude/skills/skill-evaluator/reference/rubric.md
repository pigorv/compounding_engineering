# Skill Evaluation Rubric

## Contents
- Scoring scale
- Dimension weights
- Dimension definitions with scoring anchors
- Red flags (auto-deductions)

---

## Scoring scale

| Score | Meaning |
|-------|---------|
| 9–10 | Exemplary — matches or exceeds best practices |
| 7–8  | Good — minor gaps only |
| 5–6  | Acceptable — noticeable gaps, usable but improvable |
| 3–4  | Poor — significant problems that reduce effectiveness |
| 0–2  | Critical failure — dimension essentially missing or broken |

---

## Dimension weights (total = 100 pts)

| # | Dimension | Weight |
|---|-----------|--------|
| 1 | Metadata quality | 15 |
| 2 | Conciseness | 15 |
| 3 | Structure & progressive disclosure | 12 |
| 4 | Degrees of freedom | 10 |
| 5 | Workflow clarity | 12 |
| 6 | Content hygiene | 8 |
| 7 | Examples & templates | 10 |
| 8 | Code & scripts (N/A if no code) | 8 |
| 9 | Testability / evals | 5 |
| 10 | Anti-pattern avoidance | 5 |

**If dimension 8 is N/A (skill has no executable code):** redistribute its 8 pts proportionally across dimensions 2, 5, 7.

---

## Dimension 1: Metadata quality (15 pts)

Evaluates `name` and `description` in YAML frontmatter.

**Name scoring:**
- Uses gerund form or clear noun phrase (+3)
- Lowercase letters/numbers/hyphens only (+1)
- ≤ 64 chars (+1)
- Descriptive (not `helper`, `utils`, `tools`) (+2)
- Does NOT contain "anthropic" or "claude" (+1)

**Description scoring:**
- Written in third person (+2)
- States WHAT the skill does AND WHEN to use it (+3)
- Includes key domain terms / trigger words (+2)
- ≤ 1024 chars, non-empty (+0 — baseline requirement)
- No XML tags (+0 — baseline requirement)

**Anchors:**
- 14–15: Third-person, gerund name, both what+when, rich trigger keywords
- 10–13: One of what/when missing, or first-person description
- 5–9: Vague description, missing triggers, or generic name
- 0–4: Missing frontmatter, name violates rules, or description is empty/one word

---

## Dimension 2: Conciseness (15 pts)

**Ask for each paragraph:** "Does Claude need this? Could Claude infer it?"

**Scoring anchors:**
- 13–15: Every sentence earns its tokens. No basic concept explanations (e.g., "PDFs are files that..."). No meta-commentary. Instructions are terse.
- 9–12: Minor verbosity — a few sentences that could be cut without information loss
- 5–8: Noticeable bloat — 20–40% of content is unnecessary explanation of things Claude already knows
- 0–4: Severe bloat — majority of content is background explanation, excessive hedging, or repetition

**Check specifically for:**
- Explaining what well-known tools/formats are (PDFs, JSON, git, etc.) → deduct
- Repeating the same instruction in different words → deduct
- Meta-commentary ("This skill will help you...") → deduct
- Content that belongs in a conversation, not a skill → deduct

---

## Dimension 3: Structure & progressive disclosure (12 pts)

**Scoring anchors:**
- 11–12: SKILL.md ≤ 500 lines, secondary details in linked files, links are one level deep, files named descriptively, directory organized by domain or function
- 8–10: SKILL.md slightly long OR minor structure issues (one level too deep, generic file names)
- 5–7: SKILL.md is the only file but content warrants splitting, OR references are 2+ levels deep
- 0–4: SKILL.md is monolithic (1000+ lines), no progressive disclosure at all, or all files named doc1.md / doc2.md

**Check specifically for:**
- SKILL.md line count (> 500 = problem)
- Reference chains: SKILL.md → file A → file B → content (bad — should be SKILL.md → file directly)
- Files named generically: `doc.md`, `ref.md`, `stuff.md`
- Long reference files (> 100 lines) lacking a table of contents

---

## Dimension 4: Degrees of freedom (10 pts)

Does the skill's level of specificity match the fragility / variability of the task?

**Evaluate:**
- High-risk operations (DB migrations, irreversible changes) → should be LOW freedom (exact commands, no variation)
- Creative / analytical tasks → should be HIGH freedom (heuristics, not rigid steps)
- Mixed tasks → should be MEDIUM freedom (pseudocode + parameters)

**Scoring anchors:**
- 9–10: Perfect match between task risk and instruction specificity
- 6–8: Slight mismatch — e.g., a creative task over-specified, or a fragile operation under-specified
- 3–5: Clear mismatch — rigid exact commands for a judgment task, or vague guidance for a destructive operation
- 0–2: No apparent awareness of freedom level; instructions are uniformly loose or uniformly rigid regardless of risk

---

## Dimension 5: Workflow clarity (12 pts)

**Scoring anchors:**
- 11–12: Clear sequential steps, feedback loops (run → validate → fix → repeat), checklists for complex tasks, conditional branches handled, no ambiguous "then do the right thing" handwaving
- 8–10: Mostly clear workflow with one missing feedback loop or one ambiguous branch
- 5–7: Steps present but no validation loops, or complex multi-path workflow without branches
- 0–4: No workflow structure; Claude must infer its own sequence

**Check specifically for:**
- Validation/feedback loop: does the skill tell Claude to check its own output and retry?
- Checklist provided for multi-step tasks?
- Conditional branches: "If X, do A; if Y, do B" for decision points?

---

## Dimension 6: Content hygiene (8 pts)

**Check each:**
- No time-sensitive info ("before August 2025...") → +2, or -3 if present
- Consistent terminology (pick one word per concept, use it everywhere) → +2
- No Windows-style paths (`\` backslashes) → +2
- Deprecated/legacy content isolated in "Old patterns" section (if any) → +2

**Scoring anchors:**
- 7–8: All four checks pass
- 5–6: One check fails (usually a minor inconsistency)
- 2–4: Two checks fail
- 0–1: Multiple violations or severe terminology inconsistency throughout

---

## Dimension 7: Examples & templates (10 pts)

**Scoring anchors:**
- 9–10: Concrete input/output example pairs for key operations, output templates with strict vs. flexible guidance clearly labeled, examples realistic (not toy/abstract)
- 6–8: Examples present but abstract, or only templates without examples, or examples cover only happy path
- 3–5: One thin example or template; edge cases absent
- 0–2: No examples or templates whatsoever

**Check specifically for:**
- At least one complete input → output pair for the main use case
- Template labeled "ALWAYS use this exact structure" vs. "use your judgment" (appropriate strictness)
- Edge cases or failure cases demonstrated

---

## Dimension 8: Code & scripts (8 pts) — Skip if no code

**Scoring anchors:**
- 7–8: Scripts handle errors explicitly (no bare `open(path).read()`), all "magic numbers" documented, utility scripts provided for deterministic operations, packages listed, execution intent explicit ("Run X" vs "Read X as reference")
- 5–6: Minor issues — one undocumented constant or one missing error handler
- 2–4: Scripts punt to Claude on errors, or undocumented constants throughout
- 0–1: Scripts are essentially placeholders; real logic deferred to Claude

**Check specifically for:**
- `try/except` or equivalent on all file I/O and network calls
- Every numeric constant has a comment explaining its value
- `pip install` or equivalent documented for all non-stdlib packages
- Each script: "run this" vs "read this as reference" — clearly stated

---

## Dimension 9: Testability (5 pts)

**Scoring anchors:**
- 5: At least 3 example evaluations in JSON format with `query`, `files`, `expected_behavior`; covers success and at least one edge case
- 3–4: Some evals but fewer than 3, or missing edge cases
- 1–2: Evals mentioned but not provided
- 0: No evals present

---

## Dimension 10: Anti-pattern avoidance (5 pts)

**Check each:**
- No "you can use library A, or B, or C, or D..." option overload → +2
- No reference nesting deeper than one level from SKILL.md → +2
- No "vague names" (helper, utils, tools, data) for files or the skill itself → +1

**Scoring anchors:**
- 5: All three checks pass
- 3–4: One minor anti-pattern
- 1–2: One significant anti-pattern (e.g., presenting 5+ library choices)
- 0: Multiple anti-patterns

---

## Red flags (automatic score caps)

If ANY of the following are present, cap the overall score at 60 (regardless of other scores):
- SKILL.md frontmatter is missing or malformed
- Description is in first person ("I will help you...")
- SKILL.md body exceeds 1000 lines without any referenced sub-files
- All references are nested 2+ levels deep (nothing links directly from SKILL.md to leaf content)
- Skill name violates format rules (uppercase, spaces, XML tags, reserved words)
