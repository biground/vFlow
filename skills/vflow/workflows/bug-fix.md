# Bug Fix Workflow

1. Route the task through `routing.yaml` and read `references/gotchas.md`.
2. Reproduce or localize the failure before editing when possible. Use tests, logs, stack traces, or direct code-path inspection as evidence.
3. Identify the owning feature branch using `rules/git-workflow.md`.
4. Make the narrowest fix that addresses the verified cause.
5. Add or update a regression test when practical. If no test is practical, state the reason and run the closest verification command.
6. Run verification with the pinned Android environment from `rules/android-build.md`.
7. Finish with `workflows/task-closure.md` and record any reusable pitfall only if it passes the recording threshold in `workflows/update-rules.md`.
