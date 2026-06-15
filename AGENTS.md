# vFlow Codex 协作规则

## 功能分支与上游同步

- 所有面向上游 PR 的功能开发都必须先归类到对应功能分支，不要直接在 `master`、`github.com/master` 或同步集成分支上开发。
- 已拆分的功能分支继续用于后续同类修复和开发：例如蓝牙相关继续在 `ai/pr/bluetooth-device-actions`，位置触发器与诊断继续在 `ai/pr/location-trigger-map-diagnostics`，触发器约束继续在 `ai/pr/trigger-constraints`。
- 如果发现一个修复同时影响多个功能，先判断主归属分支；必要时拆成多个小修复分别落到对应分支。
- 功能分支开发完成并本地验证后，再合并到当前 upstream 同步集成分支进行整体测试、打包和安装。
- 打包安装必须基于合并后的 upstream 同步集成分支，不要从单个功能分支直接作为最终安装包来源。
- 给原作者提交 PR 时，以对应功能分支作为 PR 分支，保证每个 PR 只表达一个主要功能意图。
- 已被 upstream 接收的功能不要重复拆 PR；后续只在 upstream 最新基线上处理新修复或增量功能。
