# Project Rules

## Scope

- **[scope]** vFlow is a Kotlin Android visual automation app with `app` and `core` Gradle modules. Use project-local patterns before adding new abstractions.
- **[scope]** These rules are Codex-only. Do not create or maintain Cursor, Claude, Gemini, or other AI-harness shells unless the user explicitly asks.
- **[source]** Root `AGENTS.md` is a thin bootstrap. Formal rules live under `skills/vflow/`.

## Task Intake

- **[routing]** For each new task, re-read `skills/vflow/SKILL.md`, match `skills/vflow/routing.yaml`, then read route-specific files.
- **[clarity]** If a request is broad and risky, clarify scope. If the user explicitly says to proceed directly or selects a route, proceed with safety checks.
- **[ownership]** Keep edits scoped to the task's owning feature branch and related modules. Do not opportunistically refactor unrelated code.

## Logging And Diagnosability

- **[logging]** 所有新开发和修复都必须同步考虑诊断日志，目标是只看导出的日志也能定位问题发生在哪个阶段。
- **[logging]** 触发器、约束、工作流执行、后台服务、权限恢复、系统监听、外部服务连接、Core/Shizuku/Root、通知/无障碍/位置/蓝牙等关键链路必须记录入口、关键判断、阻断原因、派发结果和结束状态。
- **[logging]** 日志至少覆盖：触发时、触发后、过滤/匹配结果、触发器级约束、工作流级约束、权限检查与恢复、执行开始、执行结束/取消/超时/异常、关键生命周期创建/启动/停止/销毁。
- **[logging]** 高密度诊断日志必须受设置开关控制，默认关闭；优先使用 `DebugLogger.workflowDiagnostic(...)` 这类集中 helper，不要在业务代码里散落偏好读取逻辑。
- **[logging]** 日志内容要包含稳定标识，例如 `workflowId`、`triggerId`、模块 ID、handler 名、关键参数摘要和失败原因；长文本或敏感大字段必须截断或摘要化，避免日志爆炸。
- **[logging]** 新增诊断日志时要配套可运行的测试或最小验证命令，确保日志 formatter、开关状态、关键分支不会因重构失效。

## Verification

- **[closure]** Non-trivial tasks must finish through `workflows/task-closure.md`.
- **[rules]** If a task changes the meaning of project rules, update the route, workflow, or always-read pointer that activates the rule in the same change.
