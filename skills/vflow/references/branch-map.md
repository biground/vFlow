# Branch Map

## Current Local Meanings

- **[branch]** `ai/master` is the user's local personal integration branch. Treat casual "主分支" as this branch.
- **[branch]** `master`, `github.com/master`, or explicitly named upstream branches mean the upstream branch only when the user says so.

## Known Feature Branch Ownership

| Domain | Branch |
|---|---|
| Bluetooth device actions | `ai/pr/bluetooth-device-actions` |
| Location trigger, map picker, diagnostics | `ai/pr/location-trigger-map-diagnostics` |
| Trigger constraints | `ai/pr/trigger-constraints` |

## Integration Rule

Feature branch -> local verification -> merge into upstream sync/integration branch -> whole-app test/package/install -> upstream PR from the focused feature branch.

If a future task establishes a new long-lived feature branch, update this map and `rules/git-workflow.md` in the same change.
