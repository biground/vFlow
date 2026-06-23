# Wi-Fi 信号变化触发器设计

## 背景

vFlow 已有 `vflow.trigger.wifi`，支持 Wi-Fi 连接/断开指定网络，以及 Wi-Fi 开启/关闭状态触发。现有实现由 `WifiTriggerModule` 定义参数和输出，由 `WifiTriggerHandler` 监听 `ConnectivityManager.NetworkCallback` 与 `WifiManager.WIFI_STATE_CHANGED_ACTION`。

本设计扩展现有 Wi-Fi 触发器，新增“指定 SSID 的信号档位变化”能力。目标场景是：即使手机没有连接该 Wi-Fi，也能根据附近扫描结果监控指定 SSID 的信号强弱变化，例如 0-4 档变化后触发工作流。

Android 对后台 Wi-Fi 扫描有限频和权限限制。官方 Wi-Fi 扫描文档说明，应用可以接收系统完整扫描完成后的广播，也可以请求主动扫描，但 Android 9 及以上会限制扫描频率。因此本功能需要明确区分省电但不实时的被动档，以及尽系统允许主动扫描的精确档。

## 目标

- 在现有 `vflow.trigger.wifi` 中新增触发类型：Wi-Fi 信号变化。
- 用户按 SSID 指定目标 Wi-Fi，不要求普通用户配置 BSSID。
- 从扫描结果中找到同名 SSID，取 RSSI 最强的一条作为该 SSID 的当前信号。
- 将 RSSI 转换为 0-4 档信号等级。
- 支持被动档和精确档：
  - 被动档只消费系统或其他来源完成的 Wi-Fi 扫描结果。
  - 精确档在被动监听基础上，尽系统允许主动请求扫描；失败或被系统限频时等待下一次机会。
- 只在档位、可见性或满足用户配置条件时触发工作流，避免 RSSI 抖动导致频繁执行。
- 输出足够的触发上下文，供后续动作使用。

## 非目标

- 不实现“每隔几秒强制扫描一次”的高频实时监控。
- 不为了精确档常驻前台服务通知。
- 不在第一版暴露 BSSID 作为普通配置项。
- 不保证 Android 后台一定按用户配置的频率完成主动扫描。
- 不主动连接或切换 Wi-Fi。

## 用户体验

Wi-Fi 触发器的触发类型新增“信号变化”。选择后显示以下配置：

- `SSID`：目标 Wi-Fi 名称，手动输入。后续可以复用当前 Wi-Fi 选择弹窗，但第一版不依赖扫描列表。
- `监控模式`：
  - `被动档`：省电，等待系统扫描结果。
  - `精确档`：被动监听加主动扫描尝试，受系统限频影响。
- `触发条件`：
  - `任意档位变化`
  - `变强到至少 N 档`
  - `变弱到至多 N 档`
  - `变为可见`
  - `变为不可见`
- `信号档位`：当触发条件需要阈值时显示，范围 0-4。
- `冷却时间`：默认 60 秒，防止临界档位抖动时重复触发。
- `精确扫描间隔`：仅精确档显示，默认 15 分钟。该值表示 vFlow 尝试主动扫描的最小间隔，不承诺系统一定执行。

摘要示例：

- `当 家里WiFi 信号档位变化时`
- `当 家里WiFi 信号变弱到 1 档或以下时`
- `当 家里WiFi 变为可见时`

## 参数模型

现有 Wi-Fi 参数继续保留，新增参数仅在 `trigger_type = signal` 时生效：

- `trigger_type = signal`
- `signal_ssid: String`
- `signal_mode: passive | precise`
- `signal_condition: any_change | level_at_least | level_at_most | became_visible | became_invisible`
- `signal_level_threshold: Number`
- `signal_cooldown_seconds: Number`
- `precise_scan_interval_minutes: Number`

为兼容旧工作流，已有 `connection` 和 `state` 类型的参数、摘要、动态输入和行为不变。

## 输出模型

Wi-Fi 触发器输出扩展为：

- `ssid: String`：目标 SSID。
- `bssid: String`：命中的最强扫描结果 BSSID。普通配置不依赖它，但输出给高级工作流使用。
- `rssi: Number`：当前最强 RSSI。不可见时输出 `0`。
- `signal_level: Number`：当前信号档位，0-4。不可见时输出 `-1`。
- `previous_signal_level: Number`：上一次记录的档位。此前不可见或未知时输出 `-1`。
- `is_visible: Boolean`：本次扫描是否发现目标 SSID。
- `previous_is_visible: Boolean`：上一次是否可见。
- `scan_mode: String`：`passive` 或 `precise`。
- `scan_source: String`：`broadcast`、`active_scan` 或 `active_scan_rejected`。

第一版可使用结构化触发数据承载这些字段，避免继续只传 `VString(ssid)` 导致 `bssid` 和信号数据无法可靠输出。

## 运行时设计

`WifiTriggerHandler` 扩展为同时管理三类监听：

- 网络连接回调：继续处理连接/断开事件。
- Wi-Fi 状态广播：继续处理开启/关闭事件。
- 扫描结果广播：注册 `WifiManager.SCAN_RESULTS_AVAILABLE_ACTION`，在系统完整扫描完成后读取 `WifiManager.scanResults`。

处理扫描结果时：

1. 读取所有启用的 `signal` 类型触发器。
2. 对每个触发器按 `signal_ssid` 过滤扫描结果。
3. 如果有多个同名 SSID，选择 RSSI 最大的一条。
4. 使用 `WifiManager.calculateSignalLevel(rssi, 5)` 转换为 0-4 档。
5. 与内存中的上一次状态比较。
6. 判断可见性变化、档位变化和阈值条件。
7. 检查冷却时间。
8. 满足条件时执行工作流，并更新状态。

精确档主动扫描策略：

- `WifiTriggerHandler` 启动后，为存在精确档触发器的 SSID 建立轻量调度。
- 到达 `precise_scan_interval_minutes` 后调用 `WifiManager.startScan()`。
- `startScan()` 返回 `false` 或抛出异常时，不执行工作流，不视为工作流失败，只记录诊断状态并等待下一次机会。
- 主动扫描成功后，仍通过 `SCAN_RESULTS_AVAILABLE_ACTION` 消费结果。
- 如果系统在主动扫描间隔之外产生被动扫描结果，精确档也照常消费，作为更早的状态更新。

状态存储：

- 运行时状态按 `workflowId + triggerId + ssid` 记录。
- 记录字段包括 `lastVisible`、`lastSignalLevel`、`lastRssi`、`lastTriggeredAt`、`lastScanAttemptAt`、`lastScanStatus`。
- 第一版可以只保存在 Handler 内存中；服务重启后重新学习初始状态，首次扫描只建立基线，不因“未知 -> 当前档位”触发任意档位变化。

## 权限与系统限制

现有 Manifest 已包含 `ACCESS_WIFI_STATE`、`ACCESS_NETWORK_STATE`、`ACCESS_FINE_LOCATION`、`ACCESS_COARSE_LOCATION` 和后台定位权限。由于项目 targetSdk 为 36，第一版实现时需要核对 Android 13+ 的附近 Wi-Fi 设备权限要求，并按需加入 `NEARBY_WIFI_DEVICES`。

用户未授予所需权限时：

- 触发器编辑器仍可保存配置。
- 诊断入口提示缺少权限。
- Handler 不应崩溃或反复请求扫描。

系统限频时：

- 精确档显示为“等待系统允许扫描”。
- 不把限频包装成工作流执行错误。
- 被动扫描结果仍可更新状态并触发条件。

## 诊断

触发器诊断扩展 Wi-Fi 信号变化检查：

- SSID 是否为空。
- 所需权限是否已授予。
- 当前最近一次扫描结果中是否发现目标 SSID。
- 当前 RSSI 和 0-4 档。
- 上一次档位和可见性。
- 精确档最近一次主动扫描尝试是否成功、失败或被拒绝。

诊断消息要直接说明 Android 后台扫描可能被系统限频，避免用户误以为 vFlow 没运行。

## 测试计划

- 单元测试信号结果选择：同名 SSID 多个 BSSID 时选择 RSSI 最强者。
- 单元测试 RSSI 到 0-4 档转换和不可见时 `-1` 输出。
- 单元测试触发条件：
  - 任意档位变化。
  - 变强到至少阈值。
  - 变弱到至多阈值。
  - 可见性变化。
  - 冷却时间阻止重复触发。
- 单元测试旧 Wi-Fi 连接/状态触发参数仍能正常归一化和摘要显示。
- 手动验证：
  - 被动档接收扫描结果后更新档位。
  - 精确档主动扫描失败时不崩溃，并等待下一次机会。
  - 缺少权限时诊断能给出明确提示。

## 验收标准

- 用户可以创建一个按 SSID 监控的 Wi-Fi 信号变化触发器。
- 被动档不会主动调用 Wi-Fi 扫描。
- 精确档会按配置尝试主动扫描，但被系统拒绝时不触发失败工作流。
- 同名 SSID 取最强扫描结果。
- 档位未变化时不触发“任意档位变化”工作流。
- 触发时输出 SSID、BSSID、RSSI、当前档位、上一次档位、可见性和扫描来源。
- 旧的 Wi-Fi 连接/断开、Wi-Fi 开/关触发器行为不回退。

## 风险

- Android 后台扫描限制会让精确档无法保证实时性。
- 不同厂商 ROM 可能对后台扫描结果广播和权限策略有额外限制。
- SSID 匹配无法区分同名不同地点或同名多个 AP；第一版按最强信号处理，符合本次确认的“用 SSID 就行”。
- 信号在阈值附近抖动时可能反复跨档；默认冷却时间用于降低噪音。
