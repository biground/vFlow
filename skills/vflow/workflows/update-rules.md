# Update Rules Workflow

## Classification

- Stable constraints -> `rules/`
- Ordered procedures -> `workflows/`
- Branch maps, gotchas, and background references -> `references/`
- Route changes -> `routing.yaml`, plus `SKILL.md` and `AGENTS.md` if their summaries or bootstraps need to change

## Recording Threshold

Record a lesson only when at least two are true:

1. It is likely to recur.
2. Missing it costs meaningful debugging or rework time.
3. It is not obvious from reading the nearby code or docs.

## Activation Check

No new reference entry ships without an activation path. Name where the next Codex run will hit it: a route in `routing.yaml`, a workflow step, or an always-read rule.

## Update Steps

1. Search existing `skills/vflow/rules/`, `workflows/`, and `references/` for similar content.
2. Update the closest existing file instead of adding parallel wording.
3. If adding a new workflow or reference, add a route or workflow pointer in the same change.
4. Keep `SKILL.md` under 100 lines when practical; move detail into subfiles.
5. Run the checks in `workflows/task-closure.md`.
