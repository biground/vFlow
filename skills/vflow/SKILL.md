---
name: vflow
description: >
  This skill should be used when working in the vFlow Android automation app,
  especially for "开发 vFlow 功能", "修复 vFlow bug", "打包安装主分支",
  "提交上游 PR", or "整理项目规则". Activate for code, build, branch,
  packaging, documentation, or rule-maintenance work inside this repository.
primary: true
---

# vFlow

Codex project skill for vFlow development rules, branch discipline, Android build environment, and task closure.

<always-applicable>

## Always Read

Read these files before every task:

1. `rules/project-rules.md`
2. `routing.yaml`

## Session Discipline

Every new task must re-read this `SKILL.md`, re-match `routing.yaml`, and re-read all required files for that route. Context may have compressed, and different tasks may need different routes.

If a request is vague ("整理", "优化", "重构", "make it better") and lacks a concrete target or success criterion, clarify scope before editing unless the user explicitly asks to skip discussion.

</always-applicable>

<task-routing>

## Common Tasks

Route through `routing.yaml`; do not rely on memory.

- Feature or behavior change -> `workflows/feature-development.md`
- Bug fix or failing test -> `workflows/bug-fix.md`
- Build, test, install, or package -> `workflows/build-and-install.md`
- Branch, merge, PR, or upstream sync -> `workflows/git-integration.md`
- Update project rules or record a lesson -> `workflows/update-rules.md`
- Other task -> read route-specific rules if any, then use the closest workflow

</task-routing>

## Core Principles

1. **Branch intent comes first** — classify work to the correct feature branch before editing or packaging. ✓ Check: can you name the target branch and why this task belongs there?
2. **`主分支` means `ai/master` unless explicitly overridden** — do not interpret casual "主分支" as upstream `master`. ✓ Check: did the user explicitly say `master`, `github.com/master`, or upstream before touching those branches?
3. **Android commands use the pinned local environment** — Gradle work must set the vFlow JDK and Android SDK env vars. ✓ Check: does the command include `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk`?
4. **Final packages come from the merged integration branch** — do not ship an install package from a single feature branch as the final source. ✓ Check: was the feature branch merged into the current upstream sync/integration branch before packaging?
5. **Rules stay activated, not merely stored** — new lessons must be reachable from a route, workflow, or always-read rule. ✓ Check: where will the next Codex session encounter this rule without hunting?

## Known Gotchas

- "主分支" is local `ai/master` by default, not upstream `master`; see `rules/git-workflow.md`.
- Packaging from an unmerged feature branch creates misleading validation; merge into the current upstream sync/integration branch first.
- Gradle may pick the wrong JDK unless `JAVA_HOME` is set explicitly to OpenJDK 17.

## Rule Priority

1. `skills/vflow/SKILL.md`
2. `skills/vflow/rules/`
3. `skills/vflow/workflows/`
4. `skills/vflow/references/`
5. Root `AGENTS.md` thin shell
6. Project README and docs

## Project Boundaries

- Owns Codex collaboration rules for this repository only.
- Does not define instructions for Cursor, Claude, Gemini, or other AI harnesses.
- Does not replace upstream project contribution docs; it adds local branch/build discipline for Codex work.
