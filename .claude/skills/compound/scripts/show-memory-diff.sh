#!/usr/bin/env bash
# Shows what changed in the memory file after a /compound run.
# Compares current state against the last committed version.
# Usage: bash scripts/show-memory-diff.sh

set -euo pipefail

MEMORY_FILE=".claude/memory/coding-preferences.md"

if [ ! -f "$MEMORY_FILE" ]; then
    echo "Memory file does not exist yet — all rules are new."
    exit 0
fi

# Check if file is tracked by git
if git ls-files --error-unmatch "$MEMORY_FILE" &>/dev/null; then
    DIFF=$(git diff "$MEMORY_FILE" 2>/dev/null)
    if [ -z "$DIFF" ]; then
        echo "No changes to memory file."
    else
        echo "$DIFF"
    fi
else
    echo "Memory file is new (untracked). Full contents:"
    echo "---"
    cat "$MEMORY_FILE"
fi
