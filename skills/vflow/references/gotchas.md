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
