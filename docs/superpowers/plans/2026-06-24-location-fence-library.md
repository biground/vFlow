# 位置围栏库实施计划

> **给 AI 智能体工作者：** 必需子技能：使用 superpowers:subagent-driven-development（推荐）或 superpowers:executing-plans 逐任务实施此计划。步骤使用复选框（`- [ ]`）语法进行跟踪。

**目标：** 为位置触发器新增可管理的全局围栏库，并让触发器优先使用高德定位和高德地图选点。

**架构：** 新增独立的围栏模型、存储和解析器，运行时处理器只消费解析后的围栏配置。触发器 UI 和设置页共用同一份围栏库，旧触发器参数作为兼容快照保留。

**技术栈：** Kotlin、Android SharedPreferences、Gson、Material/Compose 设置页、高德地图与定位 SDK、JUnit4。

---

## 文件结构

- 创建 `app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/LocationFence.kt`：围栏数据模型和字段规范化。
- 创建 `app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/LocationFenceStore.kt`：围栏持久化、CRUD、upsert。
- 创建 `app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/LocationTriggerConfigResolver.kt`：从触发器参数和围栏库解析有效围栏。
- 创建 `app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/AmapLocationProvider.kt`：封装高德一次性和连续定位。
- 修改 `LocationTriggerModule.kt`：新增 `fence_id` 输入并在 summary 中显示围栏名称。
- 修改 `LocationTriggerUIProvider.kt` 和 `partial_location_trigger_editor.xml`：增加选择/保存围栏 UI，并用高德定位替换系统定位按钮。
- 修改 `LocationTriggerHandler.kt`：使用 resolver 读取围栏，使用高德定位 provider。
- 修改 `SettingsViewModel.kt`、`SettingsScreen.kt`、字符串资源：增加围栏设置入口与编辑弹窗。
- 创建测试 `LocationFenceStoreTest.kt`、`LocationTriggerConfigResolverTest.kt`。

## 任务 1：围栏模型与解析器

- [ ] **步骤 1：编写失败测试**

创建 `app/src/test/java/com/chaomixian/vflow/core/workflow/module/triggers/LocationTriggerConfigResolverTest.kt`，覆盖：

```kotlin
@Test
fun resolvesSnapshotNumbersFromMixedTypes() {
    val result = LocationTriggerConfigResolver.resolve(
        parameters = mapOf(
            "latitude" to "39.9042",
            "longitude" to 116.4074f,
            "radius" to 500
        ),
        fenceLookup = { null }
    )

    assertTrue(result is LocationTriggerFenceResolution.Valid)
}
```

- [ ] **步骤 2：运行测试验证失败**

运行：

```bash
JAVA_HOME=/Applications/Rider.app/Contents/jbr/Contents/Home ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest --tests 'com.chaomixian.vflow.core.workflow.module.triggers.LocationTriggerConfigResolverTest'
```

预期：编译失败，提示 `LocationTriggerConfigResolver` 不存在。

- [ ] **步骤 3：最小实现**

创建 `LocationFence.kt` 和 `LocationTriggerConfigResolver.kt`，实现 `LocationFence`、`ResolvedLocationFence`、`LocationTriggerFenceResolution` 和 `resolve(...)`。

- [ ] **步骤 4：运行测试验证通过**

运行同一条测试命令，预期 PASS。

## 任务 2：围栏存储

- [ ] **步骤 1：编写失败测试**

创建 `LocationFenceStoreTest.kt`，测试纯函数层：`normalizeFence` 修剪名称、限制半径大于 0、`upsertFromSnapshot` 复用同名近似坐标围栏。

- [ ] **步骤 2：运行测试验证失败**

运行 `LocationFenceStoreTest`，预期缺少实现。

- [ ] **步骤 3：最小实现**

在 `LocationFenceStore.kt` 中实现 SharedPreferences 持久化和不依赖 Android Context 的规范化/upsert 纯函数，便于单元测试。

- [ ] **步骤 4：运行测试验证通过**

运行 `LocationFenceStoreTest`，预期 PASS。

## 任务 3：触发器运行时接入

- [ ] **步骤 1：编写失败测试**

扩展 resolver 测试，覆盖 `fence_id` 命中优先于快照、`fence_id` 丢失时回退快照。

- [ ] **步骤 2：运行测试验证失败**

运行 resolver 测试，预期新用例失败。

- [ ] **步骤 3：修改 `LocationTriggerHandler.kt`**

用 `LocationTriggerConfigResolver.resolve` 替换 `as? Double` 读取；日志输出无围栏、围栏丢失、快照回退。

- [ ] **步骤 4：高德定位 provider**

新增 `AmapLocationProvider` 并在 `LocationTriggerHandler` 中优先使用高德连续定位和一次性定位。高德不可用时记录警告并回退系统 provider。

- [ ] **步骤 5：运行相关测试**

运行 resolver、preferences、schedule policy 测试，预期 PASS。

## 任务 4：触发器编辑器与设置页

- [ ] **步骤 1：修改触发器 UI**

在 `partial_location_trigger_editor.xml` 增加围栏选择按钮和当前围栏文本。`LocationTriggerUIProvider` 读取/写入 `fence_id`，地图选点或高德当前位置后自动 upsert 围栏。

- [ ] **步骤 2：修改设置页**

在设置页位置触发器区域增加“位置围栏”入口，弹窗展示围栏列表，支持新增、编辑、删除。

- [ ] **步骤 3：补字符串**

补中文和英文字符串，避免硬编码新增文案。

- [ ] **步骤 4：编译验证**

运行：

```bash
JAVA_HOME=/Applications/Rider.app/Contents/jbr/Contents/Home ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:assembleDebug
```

预期：BUILD SUCCESSFUL。

## 任务 5：最终验证

- [ ] **步骤 1：运行单元测试**

```bash
JAVA_HOME=/Applications/Rider.app/Contents/jbr/Contents/Home ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest
```

- [ ] **步骤 2：检查工作区**

```bash
git status --short
```

- [ ] **步骤 3：提交**

```bash
git add app/src/main/java app/src/main/res app/src/test/java docs/superpowers
git commit -m "feat(位置触发器): 增加可管理位置围栏"
```
