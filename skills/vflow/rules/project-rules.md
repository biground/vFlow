# Project Rules

## Scope

- **[scope]** vFlow is a Kotlin Android visual automation app with `app` and `core` Gradle modules. Use project-local patterns before adding new abstractions.
- **[scope]** These rules are Codex-only. Do not create or maintain Cursor, Claude, Gemini, or other AI-harness shells unless the user explicitly asks.
- **[source]** Root `AGENTS.md` is a thin bootstrap. Formal rules live under `skills/vflow/`.

## Task Intake

- **[routing]** For each new task, re-read `skills/vflow/SKILL.md`, match `skills/vflow/routing.yaml`, then read route-specific files.
- **[clarity]** If a request is broad and risky, clarify scope. If the user explicitly says to proceed directly or selects a route, proceed with safety checks.
- **[ownership]** Keep edits scoped to the task's owning feature branch and related modules. Do not opportunistically refactor unrelated code.

## Verification

- **[closure]** Non-trivial tasks must finish through `workflows/task-closure.md`.
- **[rules]** If a task changes the meaning of project rules, update the route, workflow, or always-read pointer that activates the rule in the same change.
