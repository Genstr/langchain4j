# Copilot Guidelines (Supplement)

This file augments `.github/copilot-instructions.md` with any additional mandatory rules.

## Mandatory Windows Command Rule
- When providing Windows (cmd.exe) terminal commands, DO NOT chain commands with `&&` or `&`.
- Provide each command on its own line in a fenced code block so they can be executed independently.
- If ordering matters, number or comment each line instead of chaining.
- Rationale: Prevent lifecycle parsing issues (e.g., accidental `&&` interpreted as phase) and improve reliability in mixed shells/panels.

## Reference
For full project context, see `.github/copilot-instructions.md`.
