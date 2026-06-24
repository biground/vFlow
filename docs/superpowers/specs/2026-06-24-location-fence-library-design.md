# 位置围栏库设计

## 背景

用户设置位置触发器后，位置日志持续显示“最近围栏=无可用围栏”，设置页也没有可管理的围栏入口。当前代码中位置触发器把 `latitude`、`longitude`、`radius` 和 `location_name` 直接保存在触发器参数里，运行时由 `LocationTriggerHandler` 遍历启用工作流的 `TriggerSpec.parameters` 计算软围栏。

证据：
- `app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/LocationTriggerModule.kt` 定义触发器参数为 `latitude`、`longitude`、`radius`、`location_name`。
- `app/src/main/java/com/chaomixian/vflow/core/workflow/module/triggers/handlers/LocationTriggerHandler.kt` 在 `findMinimumDistanceToAnyFence` 和 `checkGeofenceEvents` 中直接从触发器参数读取围栏。
- `app/src/main/java/com/chaomixian/vflow/ui/settings/SettingsScreen.kt` 只有位置触发器策略、定位间隔、高德 Key，没有围栏列表。
- `app/src/main/java/com/chaomixian/vflow/ui/workflow_editor/AmapLocationPickerActivity.kt` 已使用高德地图 SDK 选点。

## 目标

1. 设置页提供“位置围栏”管理能力，可查看、编辑和删除保存的围栏。
2. 位置触发器可选择已有围栏，也可通过高德地图选点或高德定位自动创建围栏。
3. 保存触发器后，系统自动保证存在可用围栏，避免有效触发器被日志显示为“无可用围栏”。
4. 运行时定位优先使用高德定位接口，不再把 Android `LocationManager` 作为主链路。
5. 兼容旧工作流：旧的经纬度半径参数继续有效；新触发器保存 `fence_id` 并保留参数快照。

## 设计

新增 `LocationFence` 数据模型和 `LocationFenceStore`。围栏字段包括 `id`、`name`、`latitude`、`longitude`、`radiusMeters`、`createdAt`、`updatedAt`。存储使用 SharedPreferences + Gson，跟现有设置类保持一致。

位置触发器参数新增 `fence_id`。运行时通过 `LocationTriggerConfigResolver` 解析触发器围栏：优先按 `fence_id` 从围栏库读取；找不到时回退到触发器参数快照；快照有效但无 `fence_id` 时可在编辑保存路径自动补建围栏。

触发器编辑 UI 增加“选择围栏”入口。用户可以从已保存围栏中选择，或继续使用高德地图选点/高德当前位置。地图选点或当前位置填入参数后，如果没有已有 `fence_id`，保存时自动创建围栏；如果已经选择了围栏，保存时同步更新该围栏的名称、坐标和半径。

设置页增加位置围栏管理入口。入口展示保存的围栏数量，进入后可新增、编辑、删除围栏。新增和编辑复用高德地图选点能力；获取当前位置使用高德定位接口。

运行时新增 `AmapLocationProvider` 封装高德定位。`LocationTriggerHandler` 使用高德 provider 请求连续定位和一次性粗定位；系统 `LocationManager` 只作为高德不可用时的兜底，并在日志中明确说明。

## 错误处理

- 未配置高德 Key：地图选点和高德定位给出已有的高德 Key 提示，不静默回退。
- 围栏库为空：日志显示“没有可用位置围栏，请在触发器或设置中创建围栏”。
- `fence_id` 指向的围栏被删除：运行时使用参数快照并记录警告。
- 参数类型为 `Int`、`Long`、`Float`、`String`：统一转换为 `Double`，不再只接受 `Double`。

## 测试

- `LocationFenceStoreTest` 覆盖围栏规范化、保存排序、删除、自动 upsert。
- `LocationTriggerConfigResolverTest` 覆盖 `fence_id` 优先、快照回退、数字类型兼容、无效参数跳过。
- `LocationTriggerSchedulePolicyTest` 保持通过，证明策略层不因围栏库变更退化。
- 编译验证 `:app:testDebugUnitTest` 和 `:app:assembleDebug`。
