# Wi-Fi 信号变化触发器实施计划

> **给 AI 智能体工作者：** 必需子技能：使用 superpowers:subagent-driven-development（推荐）或 superpowers:executing-plans 逐任务实施此计划。步骤使用复选框（`- [ ]`）语法进行跟踪。

**目标：** 在现有 `vflow.trigger.wifi` 中实现按 SSID 监控附近 Wi-Fi 0-4 档信号变化，支持被动档与尽系统允许主动扫描的精确档，并安装到用户手机。

**架构：** 新增纯 Kotlin 信号判定器承载可测试核心逻辑；扩展 `WifiTriggerModule` 参数、输出与摘要；扩展 `WifiTriggerHandler` 监听扫描结果广播并按精确档尝试主动扫描；扩展 XML 编辑器和中英文文案。旧的 Wi-Fi 连接/断开与开/关行为保持不变。

**技术栈：** Android Kotlin、JUnit4、Material XML UI、`WifiManager.SCAN_RESULTS_AVAILABLE_ACTION`、`WifiManager.startScan()`。

---

## 文件结构

- 创建 `app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/WifiSignalTriggerEvaluator.kt`：纯 Kotlin 数据模型与判定函数。
- 创建 `app/src/test/java/com/chaomixian/vflow/core/workflow/module/triggers/WifiSignalTriggerEvaluatorTest.kt`：覆盖同名 SSID 取最强、档位变化、阈值、可见性、冷却。
- 修改 `app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/WifiTriggerModule.kt`：新增 signal 参数、输出、摘要、结构化 triggerData 输出。
- 修改 `app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/handlers/WifiTriggerHandler.kt`：注册扫描结果广播，维护状态，精确档主动扫描，执行 signal 触发。
- 修改 `app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/WifiTriggerUIProvider.kt` 与 `app/src/main/res/layout/partial_wifi_trigger_editor.xml`：新增信号变化配置 UI。
- 修改 `app/src/main/res/values/strings_module.xml`、`app/src/main/res/values-en/strings_module.xml`、`app/src/main/res/values/strings.xml`、`app/src/main/res/values-en/strings.xml`：新增文案。
- 修改 `app/src/main/AndroidManifest.xml`：按 targetSdk 36 添加 `NEARBY_WIFI_DEVICES`。

## 任务 1：核心判定器 TDD

**文件：**
- 创建：`app/src/test/java/com/chaomixian/vflow/core/workflow/module/triggers/WifiSignalTriggerEvaluatorTest.kt`
- 创建：`app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/WifiSignalTriggerEvaluator.kt`

- [ ] **步骤 1：编写失败的测试**

测试用例包含：同名 SSID 选择最强 RSSI；任意档位变化触发；档位未变不触发；变强到阈值；变弱到阈值；可见/不可见变化；冷却阻止重复触发。

- [ ] **步骤 2：运行测试验证失败**

运行：`./gradlew :app:testDebugUnitTest --tests 'com.chaomixian.vflow.core.workflow.module.triggers.WifiSignalTriggerEvaluatorTest'`
预期：编译失败或测试失败，因为 `WifiSignalTriggerEvaluator` 尚不存在。

- [ ] **步骤 3：编写最小实现**

实现数据类 `WifiSignalScanEntry`、`WifiSignalState`、`WifiSignalEvaluation`、枚举式常量，以及 `selectBestEntry`、`calculateLevel`、`evaluate`。

- [ ] **步骤 4：运行测试验证通过**

运行同一测试命令，预期所有 evaluator 测试通过。

## 任务 2：模块定义与输出

**文件：**
- 修改：`app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/WifiTriggerModule.kt`
- 修改：`app/src/main/res/values/strings_module.xml`
- 修改：`app/src/main/res/values-en/strings_module.xml`

- [ ] **步骤 1：扩展参数**

新增 `TRIGGER_TYPE_SIGNAL`、`SIGNAL_MODE_PASSIVE`、`SIGNAL_MODE_PRECISE`、`SIGNAL_CONDITION_*` 常量，给 `trigger_type` 增加 signal 选项，新增 `signal_ssid`、`signal_mode`、`signal_condition`、`signal_level_threshold`、`signal_cooldown_seconds`、`precise_scan_interval_minutes` 输入。

- [ ] **步骤 2：扩展动态输入和摘要**

`getDynamicInputs` 在 signal 类型下返回信号参数；`getSummary` 生成“当 SSID 信号档位变化/变弱到 N 档”等摘要。

- [ ] **步骤 3：扩展输出**

输出增加 `rssi`、`signal_level`、`previous_signal_level`、`is_visible`、`previous_is_visible`、`scan_mode`、`scan_source`，并兼容旧 `VString(ssid)` triggerData。

## 任务 3：Handler 扫描结果与精确档调度

**文件：**
- 修改：`app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/handlers/WifiTriggerHandler.kt`
- 修改：`app/src/main/AndroidManifest.xml`

- [ ] **步骤 1：注册扫描广播**

在开始监听时注册 `WifiManager.SCAN_RESULTS_AVAILABLE_ACTION`，停止监听时注销。

- [ ] **步骤 2：处理被动扫描结果**

从 `WifiManager.scanResults` 映射到 `WifiSignalScanEntry`，对 signal 触发器调用 evaluator；满足条件时传 `VDictionary` 执行。

- [ ] **步骤 3：实现精确档尝试扫描**

启动轻量协程循环，按精确档触发器的最小扫描间隔尝试 `startScan()`；失败时仅记录 `active_scan_rejected` 状态，不触发工作流。

- [ ] **步骤 4：权限更新**

Manifest 添加 `android.permission.NEARBY_WIFI_DEVICES`，并保留现有定位权限。

## 任务 4：编辑器 UI

**文件：**
- 修改：`app/src/main/res/layout/partial_wifi_trigger_editor.xml`
- 修改：`app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/WifiTriggerUIProvider.kt`
- 修改：`app/src/main/res/values/strings.xml`
- 修改：`app/src/main/res/values-en/strings.xml`

- [ ] **步骤 1：XML 新增信号配置区**

RadioGroup 增加“信号变化”；新增 SSID 输入框、模式 ChipGroup、条件 Spinner、档位 Spinner、冷却时间和精确扫描间隔数字输入。

- [ ] **步骤 2：Provider 读写参数**

恢复当前参数到 UI；根据触发类型和条件切换可见性；`readFromEditor` 输出 signal 参数。

## 任务 5：验证与安装

**文件：**
- 所有修改文件

- [ ] **步骤 1：运行单元测试**

运行：`./gradlew :app:testDebugUnitTest --tests 'com.chaomixian.vflow.core.workflow.module.triggers.WifiSignalTriggerEvaluatorTest'`

- [ ] **步骤 2：构建 debug APK**

运行：`./gradlew :app:assembleDebug`

- [ ] **步骤 3：检查连接设备**

运行：`adb devices`

- [ ] **步骤 4：安装到手机**

运行：`adb install -r app/build/outputs/apk/debug/app-debug.apk`；若 ABI split 产生不同 APK，则选择 universal debug APK 或使用 Gradle install 任务。

- [ ] **步骤 5：提交实现**

提交信息：`feat(Wi-Fi触发器): 新增指定SSID信号变化监控`
