# 查找日历日程多关键词与模板实施计划

> **给 AI 智能体工作者：** 必需子技能：使用 superpowers:subagent-driven-development（推荐）或 superpowers:executing-plans 逐任务实施此计划。步骤使用复选框（`- [ ]`）语法进行跟踪。

**目标：** 让“查找日历日程”动作支持多搜索字符串、可自定义提醒文本模板，并在编辑器中提供占位符复制与预览。

**架构：** 将可测试行为放在 `CalendarEventReminderSupport`：搜索词解析、事件匹配、模板渲染和错误返回。`CalendarEventReminderModule` 只负责读取输入、执行查询、组装输出。模板预览和复制用日程专用 `CalendarEventReminderModuleUIProvider` 实现，避免改动通用编辑器控件。

**技术栈：** Kotlin、Android View、Material Components、JUnit4、vFlow `BaseModule` / `ModuleUIProvider`。

---

## 文件结构

- 修改 `app/src/main/java/com/chaomixian/vflow/core/workflow/module/system/CalendarEventReminderModule.kt`
  - 增加搜索词解析、模板渲染、命中关键词元数据。
  - 新增 `reminderTemplate` 输入和 `search_terms` 输出。
  - 绑定日程专用 UIProvider。
- 创建 `app/src/main/java/com/chaomixian/vflow/core/workflow/module/system/CalendarEventReminderModuleUIProvider.kt`
  - 复用标准参数行渲染 `keyword`、`includeDescription`、`reminderTemplate`。
  - 在模板输入下方提供占位符复制 chips 和预览文本。
- 修改 `app/src/main/res/values/strings_module.xml`
  - 增加中文参数名、提示、复制提示、预览、模板错误文案。
- 修改 `app/src/main/res/values-en/strings_module.xml`
  - 增加英文对应文案。
- 修改 `app/src/test/java/com/chaomixian/vflow/core/workflow/module/system/CalendarEventReminderSupportTest.kt`
  - 覆盖多关键词解析、去重匹配、模板渲染和错误处理。

## 任务 1：搜索词解析与匹配测试

**文件：**
- 测试：`app/src/test/java/com/chaomixian/vflow/core/workflow/module/system/CalendarEventReminderSupportTest.kt`

- [ ] **步骤 1：编写失败测试**

添加测试：

```kotlin
@Test
fun `parseSearchTerms supports multiline comma text and list values`() {
    assertEquals(
        listOf("下班后", "晚上"),
        CalendarEventReminderSupport.parseSearchTerms("下班后\n晚上")
    )
    assertEquals(
        listOf("下班后", "晚上", "记得"),
        CalendarEventReminderSupport.parseSearchTerms("下班后，晚上、记得")
    )
    assertEquals(
        listOf("下班后", "晚上"),
        CalendarEventReminderSupport.parseSearchTerms(VList(listOf(VString("下班后"), VString("晚上"))))
    )
}
```

添加测试：

```kotlin
@Test
fun `matchEvents matches multiple terms once and records matched term`() {
    val events = listOf(
        CalendarEventRecord(title = "下班后晚上拿快递", description = "", startMillis = 1000L, endMillis = 2000L),
        CalendarEventRecord(title = "晚上买菜", description = "", startMillis = 3000L, endMillis = 4000L)
    )

    val result = CalendarEventReminderSupport.matchEvents(
        events = events,
        searchTerms = listOf("下班后", "晚上"),
        includeDescription = false,
        reminderTemplate = ""
    ).getOrThrow()

    assertEquals(2, result.matchedEvents.size)
    assertEquals(listOf("下班后", "晚上"), result.matchedSearchTerms)
    assertEquals(listOf(0, 1), result.matchedSearchIndices)
    assertEquals(listOf("晚上拿快递", "买菜"), result.cleanedTitles)
}
```

- [ ] **步骤 2：运行测试验证失败**

运行：

```bash
JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.system.CalendarEventReminderSupportTest
```

预期：编译失败，提示 `parseSearchTerms` 或新 `matchEvents` 签名不存在。

## 任务 2：模板渲染测试

**文件：**
- 测试：`app/src/test/java/com/chaomixian/vflow/core/workflow/module/system/CalendarEventReminderSupportTest.kt`

- [ ] **步骤 1：编写失败测试**

添加测试：

```kotlin
@Test
fun `renderReminderText supports placeholders and reports template errors`() {
    val context = CalendarEventReminderTemplateContext(
        count = 2,
        searchTerms = listOf("下班后", "晚上"),
        cleanedTitles = listOf("拿快递", "买菜")
    )

    assertEquals(
        "找到 2 条 下班后 后提醒：\n1. 拿快递\n2. 买菜",
        CalendarEventReminderSupport.renderReminderText(
            template = "找到 {count} 条 {search[0]} 后提醒：",
            context = context
        ).getOrThrow()
    )
    assertTrue(
        CalendarEventReminderSupport.renderReminderText("找到 {foo}", context).isFailure
    )
    assertTrue(
        CalendarEventReminderSupport.renderReminderText("找到 {search[2]}", context).isFailure
    )
}
```

- [ ] **步骤 2：运行测试验证失败**

运行同任务 1 命令。

预期：编译失败，提示模板类型或函数不存在。

## 任务 3：实现支持层与模块执行逻辑

**文件：**
- 修改：`app/src/main/java/com/chaomixian/vflow/core/workflow/module/system/CalendarEventReminderModule.kt`
- 修改：`app/src/main/res/values/strings_module.xml`
- 修改：`app/src/main/res/values-en/strings_module.xml`

- [ ] **步骤 1：实现最小支持层**

在 `CalendarEventReminderSupport` 增加：

```kotlin
fun parseSearchTerms(value: Any?): List<String>
fun matchEvents(events: List<CalendarEventRecord>, searchTerms: List<String>, includeDescription: Boolean, reminderTemplate: String): Result<CalendarEventReminderMatch>
fun renderReminderText(template: String, context: CalendarEventReminderTemplateContext): Result<String>
```

`CalendarEventReminderMatch` 增加：

```kotlin
val searchTerms: List<String>
val matchedSearchTerms: List<String>
val matchedSearchIndices: List<Int>
```

- [ ] **步骤 2：接入模块输入输出**

在 `getInputs()` 增加折叠输入：

```kotlin
InputDefinition(
    id = "reminderTemplate",
    name = "提醒文本模板",
    staticType = ParameterType.STRING,
    defaultValue = "",
    acceptsMagicVariable = true,
    acceptsNamedVariable = true,
    supportsRichText = true,
    isFolded = true
)
```

执行时使用 `context.getVariable("keyword")` 解析多搜索词，使用 `context.getVariableAsString("reminderTemplate", "")` 读取模板。

- [ ] **步骤 3：运行测试验证通过**

运行任务 1 命令。

预期：`BUILD SUCCESSFUL`。

## 任务 4：模板复制与预览 UI

**文件：**
- 创建：`app/src/main/java/com/chaomixian/vflow/core/workflow/module/system/CalendarEventReminderModuleUIProvider.kt`
- 修改：`app/src/main/java/com/chaomixian/vflow/core/workflow/module/system/CalendarEventReminderModule.kt`
- 修改：`app/src/main/res/values/strings_module.xml`
- 修改：`app/src/main/res/values-en/strings_module.xml`

- [ ] **步骤 1：创建 UIProvider**

实现 `CalendarEventReminderModuleUIProvider : ModuleUIProvider`：

```kotlin
override fun getHandledInputIds(): Set<String> =
    setOf("keyword", "includeDescription", "reminderTemplate")
```

用 `LinearLayout` 作为根容器，调用 `StandardControlFactory.createParameterInputRow` 生成三个输入行。

- [ ] **步骤 2：添加复制 chips**

在模板行下方添加 `{count}`、`{search}`、`{search[0]}`、`{search[1]}`、`{matched}` chips。点击后：

```kotlin
val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
clipboard.setPrimaryClip(ClipData.newPlainText("vFlow calendar placeholder", placeholder))
Toast.makeText(context, R.string.msg_vflow_system_find_calendar_events_placeholder_copied, Toast.LENGTH_SHORT).show()
```

- [ ] **步骤 3：添加预览**

使用示例搜索词 `["下班后", "晚上"]` 和示例标题 `["拿快递"]` 调用 `renderReminderText`。若失败，显示错误文案。

- [ ] **步骤 4：读取自定义编辑器参数**

`readFromEditor` 通过 `StandardControlFactory.readValueFromInputRow` 读取三个输入行，并返回参数 map。

## 任务 5：验证、提交、合并和安装

**文件：**
- 全部变更文件

- [ ] **步骤 1：运行聚焦测试**

```bash
JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.system.CalendarEventReminderSupportTest
```

- [ ] **步骤 2：提交功能分支**

```bash
git add app/src/main/java/com/chaomixian/vflow/core/workflow/module/system/CalendarEventReminderModule.kt app/src/main/java/com/chaomixian/vflow/core/workflow/module/system/CalendarEventReminderModuleUIProvider.kt app/src/main/res/values/strings_module.xml app/src/main/res/values-en/strings_module.xml app/src/test/java/com/chaomixian/vflow/core/workflow/module/system/CalendarEventReminderSupportTest.kt
git commit -m "feat(日历日程): 支持多关键词和提醒模板"
```

- [ ] **步骤 3：合并到 `ai/master`**

在 `/Volumes/ExtremeSSD/WorkSpace/vFlow/.worktrees/sync-upstream-install`：

```bash
git merge --no-ff ai/pr/calendar-event-reminders -m "merge(日历日程): 合并多关键词提醒模板"
```

- [ ] **步骤 4：合并后测试与安装**

在 `ai/master` 工作树运行：

```bash
JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.system.CalendarEventReminderSupportTest
JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:installDebug
```

预期：测试和安装命令均以 exit 0 结束，`installDebug` 输出 `Installed on 1 device.`。
