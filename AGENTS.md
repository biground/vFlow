# vFlow Codex Entry

vFlow is a Kotlin Android visual automation app. Formal Codex project rules live under `skills/vflow/`.

Conflicts between loaded project instructions: `skills/vflow/SKILL.md` and files it routes to win over this thin shell.

<always-applicable>

Always read these before every task:

1. `skills/vflow/SKILL.md`
2. `skills/vflow/rules/project-rules.md`

Session discipline: for every new task, re-read `skills/vflow/SKILL.md`, match `skills/vflow/routing.yaml`, then read the route-specific files. Do this even if a previous task in the same session already loaded the skill.

Ambiguous request gate: if the request uses broad verbs such as "整理", "优化", "重构", "clean up", or "make it better" without a concrete module, file, or verifiable outcome, clarify scope before editing. If the user explicitly says to skip discussion or directly chooses a route, proceed with normal safety checks.

</always-applicable>

<task-routing>

Task routes live in `skills/vflow/routing.yaml`.

For each task:

1. Read `skills/vflow/routing.yaml`.
2. Match by task intent, `labels`, and `trigger_examples`.
3. Read the route's `required_reads` plus the Always Read files.
4. Follow the route's `workflow`.

</task-routing>

Auto-triggers:

- Before Gradle build, test, install, or packaging commands, apply `skills/vflow/rules/android-build.md`.
- Before branch creation, merge, packaging from a branch, commit, push, or PR work, apply `skills/vflow/rules/git-workflow.md`.
- Before declaring a non-trivial task done, run `skills/vflow/workflows/task-closure.md`.
