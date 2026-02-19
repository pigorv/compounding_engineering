#!/usr/bin/env bash
# Gets the relevant git diff for analysis.
# Tries unstaged changes first, then staged, then last commit.
# Exits with code 1 if no changes found.
# Usage: bash scripts/get-diff.sh [optional-file-path...]

set -euo pipefail

FILES=("$@")

get_diff() {
    if [ ${#FILES[@]} -gt 0 ]; then
        git diff HEAD -- "${FILES[@]}" 2>/dev/null
    else
        git diff HEAD 2>/dev/null
    fi
}

get_cached_diff() {
    if [ ${#FILES[@]} -gt 0 ]; then
        git diff --cached -- "${FILES[@]}" 2>/dev/null
    else
        git diff --cached 2>/dev/null
    fi
}

get_last_commit_diff() {
    if [ ${#FILES[@]} -gt 0 ]; then
        git diff HEAD~1 HEAD -- "${FILES[@]}" 2>/dev/null
    else
        git diff HEAD~1 HEAD 2>/dev/null
    fi
}

# Try uncommitted changes first, then staged, then last commit
DIFF=$(get_diff)

if [ -z "$DIFF" ]; then
    DIFF=$(get_cached_diff)
    if [ -n "$DIFF" ]; then
        echo "# Source: staged changes (git diff --cached)" >&2
    fi
else
    echo "# Source: unstaged changes (git diff HEAD)" >&2
fi

if [ -z "$DIFF" ]; then
    DIFF=$(get_last_commit_diff)
    if [ -n "$DIFF" ]; then
        echo "# Source: last commit (git diff HEAD~1 HEAD)" >&2
    fi
fi

if [ -z "$DIFF" ]; then
    echo "ERROR: No changes detected. Make edits first and re-run /compound." >&2
    exit 1
fi

# Report diff size to stderr for the skill to use
LINE_COUNT=$(echo "$DIFF" | wc -l | tr -d ' ')
FILE_COUNT=$(echo "$DIFF" | grep -c '^diff --git' || true)
echo "# Diff stats: ${LINE_COUNT} lines across ${FILE_COUNT} file(s)" >&2

if [ "$LINE_COUNT" -gt 500 ]; then
    echo "WARNING: Large diff (${LINE_COUNT} lines). Consider focusing on specific files." >&2
fi

# Output the diff to stdout
echo "$DIFF"
