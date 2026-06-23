# 气压变化触发器实施计划

> **给 AI 智能体工作者：** 必需子技能：使用 superpowers:subagent-driven-development（推荐）或 superpowers:executing-plans 逐任务实施此计划。步骤使用复选框（`- [ ]`）语法进行跟踪。

**目标：** 按 `2026-06-23-pressure-change-trigger-design.md` 实现气压变化触发器、当前气压读取动作、设置阈值和首页实时气压开关。

**架构：** 将阈值规范化与气压变化判断抽为 Android 无关的核心类，传感器监听只负责低频注册、注销和读数转发。模块注册沿用 `ModuleRegistry`，自动触发器沿用 `TriggerHandlerRegistry` 与 `ListeningTriggerHandler`。

**技术栈：** Kotlin、Android SensorManager、Jetpack Compose、SharedPreferences、JUnit4。

---

### 任务 1：核心气压逻辑

**文件：**
- 创建：`app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/PressureTriggerPreferences.kt`
- 创建：`app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/PressureChangeDetector.kt`
- 测试：`app/src/test/java/com/chaomixian/vflow/core/workflow/module/triggers/PressureTriggerPreferencesTest.kt`
- 测试：`app/src/test/java/com/chaomixian/vflow/core/workflow/module/triggers/PressureChangeDetectorTest.kt`

- [ ] **步骤 1：写失败测试**

覆盖阈值裁剪、方向推断、冷却期抑制、触发后基准重置。

- [ ] **步骤 2：运行测试验证失败**

运行：`./gradlew testDebugUnitTest --tests '*Pressure*Test'`
预期：新增类未定义导致失败。

- [ ] **步骤 3：实现最小核心逻辑**

实现 `PressureTriggerPreferences.normalizeThresholdHpa()` 与 `PressureChangeDetector.onPressureSample()`，仅输出 `up/down/current/delta`。

- [ ] **步骤 4：运行测试验证通过**

运行：`./gradlew testDebugUnitTest --tests '*Pressure*Test'`
预期：气压核心测试通过。

### 任务 2：模块与触发器注册

**文件：**
- 创建：`app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/PressureChangeTriggerModule.kt`
- 创建：`app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/PressureChangeTriggerData.kt`
- 创建：`app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/handlers/PressureChangeTriggerHandler.kt`
- 创建：`app/src/main/java/com/chaomixian/vflow/core/workflow/module/system/GetPressureModule.kt`
- 修改：`app/src/main/java/com/chaomixian/vflow/core/module/ModuleRegistry.kt`
- 修改：`app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/handlers/TriggerHandlerRegistry.kt`
- 修改：`app/src/main/res/values/strings_module.xml`
- 修改：`app/src/main/res/values-en/strings_module.xml`

- [ ] **步骤 1：写注册测试或最小模块断言**

验证 `ModuleRegistry` 能注册 `vflow.trigger.pressure_change` 与 `vflow.system.get_pressure`，`TriggerHandlerRegistry` 能找到 handler factory。

- [ ] **步骤 2：实现模块**

触发器输入 `direction/cooldown_seconds`，输出 `direction/pressure/pressure_delta`；动作一次性监听 `TYPE_PRESSURE`，成功输出 hPa，缺传感器或超时返回失败。

- [ ] **步骤 3：实现 handler**

有监听触发器时注册 `Sensor.TYPE_PRESSURE` + `SENSOR_DELAY_NORMAL`，无触发器时注销，设备不支持时记录 `DebugLogger` 警告。

### 任务 3：设置页与首页显示

**文件：**
- 修改：`app/src/main/java/com/chaomixian/vflow/ui/viewmodel/SettingsViewModel.kt`
- 修改：`app/src/main/java/com/chaomixian/vflow/ui/settings/SettingsScreen.kt`
- 修改：`app/src/main/java/com/chaomixian/vflow/ui/settings/SettingsRoute.kt`
- 创建：`app/src/main/java/com/chaomixian/vflow/ui/home/HomePressureMonitorPreferences.kt`
- 创建：`app/src/main/java/com/chaomixian/vflow/ui/home/HomePressureSensorMonitor.kt`
- 修改：`app/src/main/java/com/chaomixian/vflow/ui/home/HomeScreen.kt`
- 修改：`app/src/main/res/values/strings.xml`
- 修改：`app/src/main/res/values-en/strings.xml`

- [ ] **步骤 1：设置页**

在位置触发器设置附近添加气压阈值滑块，范围 `0.05..5.00 hPa`，显示 `%.2f hPa`。

- [ ] **步骤 2：首页**

新增当前气压卡片，右侧开关持久化 `homePressureMonitorEnabled`；开启且首页 active 时注册传感器，关闭或离开首页时注销。

### 任务 4：验证

- [ ] **步骤 1：运行定向测试**

运行：`./gradlew testDebugUnitTest --tests '*Pressure*Test'`

- [ ] **步骤 2：运行编译或完整单测**

运行：`./gradlew testDebugUnitTest`

- [ ] **步骤 3：检查改动**

运行：`git status --short` 与 `git diff --stat`，确认只包含气压功能相关文件。
