# Git Workflow Rules

## Branch Meaning

- **[branch]** In this repository, casual references to "主分支", "合并到主分支", or "装主分支包" mean the local personal integration branch `ai/master`.
- **[branch]** Only treat a request as upstream `master` when the user explicitly says `master`, `github.com/master`, upstream branch, or an equivalent precise name.
- **[branch]** Do not develop directly on `master`, `github.com/master`, or upstream sync/integration branches for upstream PR work.

## Feature Branch Ownership

- **[branch]** Classify all upstream-facing work to a feature branch before editing. Continue existing topic branches for later fixes in the same domain.
- **[branch]** Known topic branches:
  - Bluetooth device actions -> `ai/pr/bluetooth-device-actions`
  - Location trigger, map picker, and diagnostics -> `ai/pr/location-trigger-map-diagnostics`
  - Trigger constraints -> `ai/pr/trigger-constraints`
- **[branch]** If one fix spans multiple features, choose the main owning branch first. Split into separate fixes only when the change naturally belongs to multiple PR intents.
- **[branch]** Do not duplicate PR work already accepted upstream; handle only new fixes or incremental work on the latest upstream baseline.

## Integration And Packaging

- **[integration]** After feature-branch development and local verification, merge into the current upstream sync/integration branch for whole-app testing, packaging, and installation.
- **[integration]** Final install packages must come from the merged upstream sync/integration branch, not directly from a single feature branch.
- **[pr]** PR branches sent to the original author should each express one main feature intent.

## Commit Messages

- **[commit]** Commit messages must be Chinese and use Conventional Commits prefixes such as `feat`, `fix`, `chore`, `docs`, `refactor`, `test`, or `perf`.
- **[commit]** Avoid vague messages such as `update`, `fix bug`, or `misc`.
- **[commit]** A commit should express one main intent. Use the body for validation, risk, or migration details when needed.
