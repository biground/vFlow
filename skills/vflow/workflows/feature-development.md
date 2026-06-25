# Feature Development Workflow

1. Route the task through `routing.yaml` and read `rules/git-workflow.md`, `rules/android-build.md`, and `references/branch-map.md`.
2. Identify the owning feature branch before editing. If the branch is unclear and the change is upstream-facing, ask for confirmation or choose the closest existing branch by feature domain.
3. Inspect the relevant existing implementation before proposing code shape. Prefer local patterns, existing module registration, and current UI conventions.
4. Keep the change scoped to the requested behavior. Do not mix unrelated cleanup into the feature branch.
5. Add or update focused tests when behavior, parsing, execution, compatibility, or data contracts change.
6. Run the narrowest useful verification command with the pinned Android environment from `rules/android-build.md`.
7. Finish with `workflows/task-closure.md`.
