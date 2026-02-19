# 🔄 Compounding Engineering — Live Demo Guide

## The Story
Every time you fix AI-generated code, that knowledge disappears. Compounding Engineering captures
your corrections and feeds them back, so the AI gets permanently smarter with each interaction.

## Demo Flow (Part 1: Personal Style Learning)

### Act 1: "The Status Quo" (~3 min)
1. Show the existing Spring Boot app — point out the inconsistent code style
2. Open `.claude/prompts/add-feature-bad.md` — show the vague prompt
3. Run: `claude -p "$(cat .claude/prompts/add-feature-bad.md)"`
4. Show the generated code — it works, but doesn't match your style
5. **Key message:** "This is what 90% of engineers do — write a prompt, get code, and then spend time fixing it"

### Act 2: "The Human Fix" (~5 min)
1. Manually refactor the generated code to YOUR preferred style:
   - Change field injection → constructor injection
   - Add proper error handling with custom exceptions
   - Fix naming conventions
   - Add logging
   - Use proper response entities
   - Add validation
2. **Key message:** "You're already doing this work. The question is: does the AI learn from it?"

### Act 3: "The Compounding Moment" (~5 min)
1. Show the `/compound` skill — explain what it does
2. Run: `/compound`
3. Show the memory file — look at the extracted rules
4. **Key message:** "We just turned your 5 minutes of refactoring into permanent AI knowledge"

### Act 4: "The Payoff" (~3 min)
1. Show `.claude/prompts/add-feature-improved.md` — THE ONLY DIFFERENCE IS ONE LINE
2. Run: `claude -p "$(cat .claude/prompts/add-feature-improved.md)"`
3. Show the new generated code — it follows your style!
4. **Key message:** "Same prompt + memory reference = code that matches YOUR style"

### Act 5: "The Automation" (~2 min)
1. Show the git hook: `.claude/hooks/compound-on-commit.sh`
2. Install it: `cp .claude/hooks/compound-on-commit.sh .git/hooks/commit-msg && chmod +x .git/hooks/commit-msg`
3. Make a small edit and commit: `git commit -m "[learn] improved error handling pattern"`
4. Show the memory file was auto-updated
5. **Key message:** "Now it happens automatically. Every [learn] commit makes the AI smarter."

### The Slide
> "The cost of teaching AI your style has collapsed to zero.
> You're already doing the refactoring — just capture it."

## Troubleshooting
- If Claude Code takes too long, use `--max-turns 5` to limit
- If generated code is too different from expected, check memory file isn't empty
- Have a pre-recorded terminal backup (use `asciinema rec`) just in case
