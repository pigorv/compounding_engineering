# Compounding Engineering — Git Hook Setup

## Quick Install
```bash
# Copy the hook to your git hooks directory
cp .claude/hooks/compound-on-commit.sh .git/hooks/commit-msg
chmod +x .git/hooks/commit-msg
```

## How It Works

1. Write code → AI generates → you refactor to your liking
2. Commit with `[learn]` tag: `git commit -m "[learn] refactored controller to use our patterns"`
3. The hook automatically runs the `/compound` skill
4. Your preferences are extracted and saved to `.claude/memory/coding-preferences.md`
5. Next time AI generates code, it follows YOUR style

## When to use [learn]

Use `[learn]` when you've manually improved AI-generated code and want to teach the AI your preferences.
Skip `[learn]` for normal commits where you don't need the AI to learn anything.

## Alternative: Claude Code Hooks (no git hook needed)

Instead of a git pre-commit hook, you can use Claude Code's native hooks system.
Add to `.claude/settings.json`:
```json
{
  "hooks": {
    "PreToolUse": [
      {
        "matcher": "Bash",
        "hooks": [
          {
            "type": "command",
            "command": "if echo \"$CLAUDE_TOOL_INPUT\" | jq -r '.command' | grep -q '^git commit.*\\[learn\\]'; then claude -p '/compound' --no-input; fi",
            "timeout": 120
          }
        ]
      }
    ]
  }
}
```
