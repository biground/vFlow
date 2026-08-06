# Gotchas

## **[branch]** "主分支" Is Not Upstream Master

In this repository, casual Chinese references to "主分支" mean local `ai/master`. Treating that as upstream `master` can put edits, merges, or packages on the wrong source.

Activation path: `rules/git-workflow.md`, `workflows/git-integration.md`, and `workflows/build-and-install.md`.

## **[package]** Final Packages Need The Merged Integration Source

Packaging directly from a feature branch can validate an incomplete combination of upstream-facing work. Final install packages should come from the merged upstream sync/integration branch unless the user explicitly asks for a feature-branch artifact.

Activation path: `rules/git-workflow.md` and `workflows/build-and-install.md`.

## **[env]** Gradle Can Use The Wrong JDK

vFlow builds are pinned to OpenJDK 17. Commands that rely on the ambient shell JDK may fail or behave differently.

Activation path: `rules/android-build.md` and `workflows/build-and-install.md`.

## **[startup]** Workflow Execution Can Start Outside MainActivity

Workflows can execute from cold-start entry points such as alarms, shortcuts, tiles, sharing, API calls, and background services. Shared execution dependencies must be initialized in `Application` or guarded at the singleton boundary, not only in `MainActivity`; otherwise `lateinit` singletons can crash before workflow steps run.

Activation path: `workflows/bug-fix.md` reads this file before crash fixes.

## **[calendar]** All-Day Event Dates Use UTC Midnight

Android calendar instances expose `BEGIN` and `END` as UTC milliseconds, and all-day events use UTC midnight boundaries. When checking whether an all-day event starts on the device's current date, compare the event's UTC calendar date with the target local date; comparing raw milliseconds with local midnight can include or exclude an adjacent day depending on the time zone.

Activation path: `workflows/bug-fix.md` reads this file before calendar behavior fixes.
