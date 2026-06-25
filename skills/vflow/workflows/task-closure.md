# Task Closure Workflow

Run this before saying a non-trivial task is complete.

1. Restate internally: original request, selected route, branch/source constraints, and forbidden shortcuts.
2. Run the relevant verification:
   - Code behavior changed -> focused tests or Gradle task with pinned Android env.
   - Build/install requested -> requested Gradle/install command.
   - Rule/docs-only change -> structure, link, and line-budget checks.
3. Check whether the work touched project rules:
   - If yes, ensure `routing.yaml`, `SKILL.md`, `AGENTS.md`, and route-specific workflows still agree.
   - Ensure any new reference entry has an activation path.
4. Run a 30-second AAR:
   - New undocumented pattern?
   - New high-cost pitfall?
   - Missing or outdated rule?
   - External tool fact that needs fresh verification?
5. Record only lessons that pass `workflows/update-rules.md` recording threshold.
6. Report what changed, what was verified, and any remaining risk.
