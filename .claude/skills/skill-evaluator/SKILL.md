---
name: evaluating-skills
description: Evaluates the quality of any Claude Agent SKILL (SKILL.md file or skill directory) against Anthropic's official best practices. Produces a scored report and concrete improvement plan. Use when asked to review, audit, grade, evaluate, or improve a SKILL, or when checking skill quality before deployment.
---

# Skill Evaluator

Evaluates any SKILL against Anthropic's best practices and produces an actionable improvement plan.

## Activation triggers

Use this skill when the user:
- Shares a SKILL.md and asks for feedback, review, or improvement
- Asks "how good is my skill?" or "can you improve this skill?"
- Wants to audit a skill directory
- Asks for quality scoring or a gap analysis of a skill

## Workflow

Copy this checklist and check off items as you complete them:

```
Evaluation Progress:
- [ ] Step 1: Read the target skill (all files in the skill directory)
- [ ] Step 2: Score against the rubric (reference/rubric.md)
- [ ] Step 3: Generate improvement plan (reference/improvement-plan.md)
- [ ] Step 4: Present scored report + improved skill version
```

---

## Step 1: Read the target skill

Read the user's SKILL.md and any bundled files (e.g. reference/*.md, scripts/). If the user pasted skill content inline, use that.

If the skill is a directory, run:
```bash
find <skill-dir> -type f | sort
```
Then read SKILL.md first, then referenced files.

---

## Step 2: Score against the rubric

Read [reference/rubric.md](reference/rubric.md) for the complete scoring rubric.

Score each dimension 0–10. Record evidence (quotes from the skill) for each score. Do not infer good scores without evidence.

Dimensions:
1. **Metadata quality** – name, description clarity, discovery keywords
2. **Conciseness** – token efficiency, no bloat, assumes Claude's baseline knowledge
3. **Structure** – SKILL.md size, progressive disclosure, file organization
4. **Degrees of freedom** – appropriate specificity (high/medium/low freedom matched to task fragility)
5. **Workflow clarity** – steps, feedback loops, checklists
6. **Content hygiene** – no time-sensitive info, consistent terminology, no Windows paths
7. **Examples & templates** – concrete input/output pairs, output templates
8. **Code & scripts** – error handling, self-documenting constants, no "punt to Claude"
9. **Testability** – evals present, edge cases covered
10. **Anti-pattern avoidance** – no option overload, no nested references > 1 level deep

Calculate a **weighted total score out of 100**. See rubric.md for weights.

---

## Step 3: Generate improvement plan

Read [reference/improvement-plan.md](reference/improvement-plan.md) for the report format.

Produce:
1. **Executive summary** – 2–3 sentences, overall quality assessment
2. **Score breakdown** – table with dimension / score / evidence / issue
3. **Critical issues** (score < 5) – must fix before deployment
4. **Improvements** – ranked by impact, each with before/after example
5. **Revised SKILL.md** – a complete rewritten version incorporating all fixes

---

## Step 4: Present the results

Output the full report in this order:
1. Score summary table
2. Critical issues
3. Ranked improvements with before/after examples
4. Complete revised SKILL.md (in a code block)

Be specific. Do not give vague suggestions like "make it more concise". Instead say: "Remove lines 12–18 which explain what PDFs are — Claude already knows this. This saves ~80 tokens."
