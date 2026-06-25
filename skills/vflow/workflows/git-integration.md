# Git Integration Workflow

1. Read `rules/git-workflow.md` and `references/branch-map.md`.
2. Interpret branch names exactly:
   - Casual "主分支" -> `ai/master`
   - Explicit `master` / `github.com/master` / upstream -> that named branch
3. Before branch-changing operations, inspect current branch and dirty worktree. Do not discard user changes.
4. Keep upstream PR branches focused: one branch, one main feature intent.
5. Merge feature branches into the current upstream sync/integration branch for combined testing and packaging.
6. Use Chinese Conventional Commit messages if committing.
7. Finish with `workflows/task-closure.md` for non-trivial merges, commits, pushes, or PR preparation.
