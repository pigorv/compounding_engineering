#!/usr/bin/env bash
# Validates the coding-preferences memory file for structural correctness.
# Checks: required sections exist, no duplicate rules, imperative mood.
# Usage: bash scripts/validate-memory.sh
# Exit code 0 = valid, 1 = issues found

set -euo pipefail

MEMORY_FILE=".claude/memory/coding-preferences.md"
ERRORS=0

if [ ! -f "$MEMORY_FILE" ]; then
    echo "ERROR: Memory file not found at $MEMORY_FILE"
    exit 1
fi

# Check required section headers exist
REQUIRED_SECTIONS=("NAMING" "ERROR_HANDLING" "STRUCTURE" "PATTERNS" "FRAMEWORK" "STYLE")
for section in "${REQUIRED_SECTIONS[@]}"; do
    if ! grep -q "^## ${section}" "$MEMORY_FILE"; then
        echo "MISSING SECTION: ## ${section}"
        ERRORS=$((ERRORS + 1))
    fi
done

# Check for duplicate rules (identical lines under different sections)
DUPES=$(grep -v '^#' "$MEMORY_FILE" | grep -v '^>' | grep -v '^$' | grep -v '<!--' | sort | uniq -d)
if [ -n "$DUPES" ]; then
    echo "DUPLICATE RULES FOUND:"
    echo "$DUPES"
    ERRORS=$((ERRORS + 1))
fi

# Check that rules use imperative mood (heuristic: lines starting with common non-imperative words)
NON_IMPERATIVE=$(grep -n '^[A-Z]' "$MEMORY_FILE" | grep -v '^[0-9]*:#' | grep -v '^[0-9]*:>' | grep -vi '^\([0-9]*:\)\(Use\|Always\|Never\|Prefer\|Avoid\|Return\|Throw\|Wrap\|Extract\|Create\|Add\|Keep\|Apply\|Follow\|Include\|Ensure\|Set\|Map\|Define\|Write\|Name\|Prefix\|Suffix\|Handle\|Log\|Test\|Document\|Import\)' | grep -v '<!--' || true)
if [ -n "$NON_IMPERATIVE" ]; then
    echo "POSSIBLE NON-IMPERATIVE RULES (check manually):"
    echo "$NON_IMPERATIVE"
    # Not counted as hard error — just a warning
fi

# Summary
RULE_COUNT=$(grep -v '^#' "$MEMORY_FILE" | grep -v '^>' | grep -v '^$' | grep -v '<!--' | grep -c '[A-Za-z]' || true)
echo "---"
echo "Rules found: ${RULE_COUNT}"
echo "Errors: ${ERRORS}"

if [ "$ERRORS" -gt 0 ]; then
    exit 1
else
    echo "Memory file is valid."
    exit 0
fi
