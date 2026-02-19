#!/usr/bin/env bash
# Compounding Engineering — Auto-learn from human edits on commit
#
# This hook runs the /compound skill when:
# 1. The commit message contains [learn] tag
# 2. There are staged .java file changes
#
# Usage: git commit -m "[learn] refactored search endpoint to match our style"

set -euo pipefail

COMMIT_MSG_FILE="$1"
COMMIT_MSG=$(cat "$COMMIT_MSG_FILE")

# Only trigger on commits tagged with [learn]
if ! echo "$COMMIT_MSG" | grep -qi "\[learn\]"; then
    exit 0
fi

# Check if there are staged Java files
STAGED_JAVA=$(git diff --cached --name-only --diff-filter=M | grep '\.java$' || true)
if [ -z "$STAGED_JAVA" ]; then
    echo "ℹ️  [compound] No modified Java files in this commit, skipping."
    exit 0
fi

echo "🔄 [compound] Detected [learn] tag — analyzing your edits..."
echo "📝 Files: $STAGED_JAVA"

# Run Claude Code in headless mode with the compound skill
# Using --no-input to prevent interactive prompts
claude -p "/compound" --no-input 2>/dev/null || {
    echo "⚠️  [compound] Claude Code analysis failed (non-blocking). Your commit proceeds."
    exit 0
}

echo "✅ [compound] Preferences updated in .claude/memory/coding-preferences.md"
echo "💡 Next AI generation will use your updated preferences."

# Stage the updated memory file so it's included in this commit
if [ -f ".claude/memory/coding-preferences.md" ]; then
    git add .claude/memory/coding-preferences.md
fi

exit 0
