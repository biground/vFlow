# vFlow 仓库健康修复账本

> 本文件是持续性“仓库健康修复”目标的唯一恢复依据。每一批扫描、候选分类、修改和验证都必须在这里落账。

## 基线与工作区

- 目标开始时间：2026-08-06（Asia/Shanghai）
- 基线来源：detached HEAD，提交同时位于本地 `ai/master`
- 基线 HEAD：`632f060f6aeae0b0bda9953618ef860e5f6122bf`
- 当前分支：`ai/repository-health`
- 最新检查到的 HEAD：`1ace9970ecfdc9cff53795bd8c44a326716de4b0`（RH-001～RH-162 代码、测试与账本提交检查点）
- 用户原有改动：无；目标开始时 `git status --porcelain=v1 -uall`、暂存区 diff 和工作区 diff 均为空。
- 当前提交状态：RH-001～RH-162 的代码、测试和当时账本已分批提交；最新提交为 `1ace9970 fix(图像编辑器): 收敛相册编码异常日志`。下一行保留的是目标早期形成的历史改动范围摘要，不代表当前 diff。
- 当前权威未提交状态：RH-163 的逐视图异常隔离、最小回归测试与本账本收口记录；暂存区为空。
- 本目标产生的未提交改动：本账本文件；`app/build.gradle.kts` 关闭 AAB 语言资源拆分（RH-001）；Manifest 将收藏工作流悬浮面板 Service 改为仅应用内可启动（RH-002）；两代备份规则排除远程 API token SharedPreferences（RH-003）；core 并发排空 shell 子进程 stdout/stderr 并新增 JVM 回归测试（RH-004）；core 强停应用 wrapper 让反射失败真实返回失败并新增 JVM 回归测试（RH-005）；clipboard listener 在注册失败时正确终止已启动 HandlerThread（RH-006）；Bluetooth/NFC 状态探测恢复异常后的既有回退链（RH-007）；native 按键测试模式不再隐式派发正式工作流事件（RH-008）；App watcher 正确处理 pidof 缺失并用 ps 回退（RH-009）；Input/Power wrapper 将底层失败传播到既有 success 字段（RH-010）；ActivityTask 按 Android 公共字段契约解析任务信息并新增 JVM 回归测试（RH-011）；触摸回放拒绝会导致近乎永久休眠的非法速度并新增 JVM 回归测试（RH-012）；ROOT Core 启动脚本改为由子 shell 安全自删并新增 JVM shell 回归测试（RH-019）；工作流交互请求用内部 request ID 隔离并发结果并补充 JVM 回归测试（RH-020）；IME 与 Shizuku 日志改为只记录输入/命令长度（RH-021、RH-024）；App Root 与 Shizuku 子进程并发排空 stdout/stderr 并新增真实进程回归测试（RH-022、RH-023）；UiInspector 销毁复用逐视图清理并停止记录完整 selector（RH-025、RH-026）；Pointer overlay 复用绘制 RectF，并阻止已取消动画执行陈旧完成回调，附 JVM 门控测试（RH-027、RH-028）；VoiceTrigger 在 API 29 使用兼容的前台服务类型并新增 JVM 回归测试（RH-029）；仓库 API 的四条 HTTP 路径始终关闭 Response，并新增本地失败响应连接回收测试（RH-039）；GitHub Release 的 UTC 发布时间按正确 instant 解析并新增固定时区回归测试（RH-040）；版本历史以 100 条/页并跟随 GitHub next Link 取全 release，附两页本地 API 回归测试（RH-041）；GitHub Release 三个官方可空字段安全映射为空字符串并补充 null JSON 回归测试（RH-042）；工作流步骤失败不再被完成通知覆盖，未捕获异常不再被广播为 Finished，并新增终态判定 JVM 回归测试（RH-045）；工作流详细日志按 executionInstanceId 隔离并使用线程安全缓冲/时间格式，附隔离与并发追加测试（RH-046）；执行 Job 以 lazy 创建并在启动前注册，附零挂起协程时序测试（RH-047）；运行实例集合改为 workflow/instance 双层并发 map，附并发注册/注销/读取测试（RH-048）；execute 同步保护重入检查至实例注册，附 JVM 方法修饰符回归测试（RH-049）；Break 在跳过 Count/ForEach 尾模块前精确弹出所属循环状态，并补充嵌套循环栈回归测试（RH-050）；子工作流终止失败原样返回 CallWorkflow 模块并进入父步骤既有错误策略，附传播回归测试（RH-051）；子工作流使用与父步骤结构隔离的循环栈，并补充上下文隔离回归测试（RH-052）；执行工作目录仅用可信 UUID 命名并保持在 temp 根下，附路径边界回归测试（RH-053）；JavaScript Iterable 转换只物化一次集合并补充真实 Rhino JVM 回归测试（RH-056）；Lua Map 代理按需扫描后继键、不再为每次 pairs 推进复制全部键，并补充 JVM 回归测试（RH-057）；执行详细日志 formatter 使用稳定 ROOT locale，消除本目标引入的静态默认语言捕获（RH-059）；全局变量三条复合写入口在单例 monitor 上串行，并补充 JVM 并发契约测试（RH-060）；工作流整表四条写入口共用进程级 monitor，避免多实例/API 并发覆盖快照，并补充 JVM 并发契约测试（RH-061）；触发约束评估原样传播协程取消而普通异常仍 fail closed，并补充 JVM 回归测试（RH-063）；文件夹整表两条写入口共用进程级 monitor，避免 API/UI 多实例并发覆盖快照，并补充 JVM 回归测试（RH-064）；用户模块安装、预检和删除共用规范化直接子目录边界，阻止 manifest ID 逃出 modules 目录，并补充 JVM 路径回归测试（RH-065）；模块注册表读写和运行期整表重建共用进程级 monitor，避免后台执行观察空/部分注册表，并补充 JVM 并发契约测试（RH-066）；模块安装失败或成功提交后递归清理完整 staging 根，并补充 JVM 清理回归测试（RH-067）；冲突安装取消/跳过及提交失败共用显式会话 disposal，避免已准备 staging 失去引用，并补充 JVM 回归测试（RH-068）；模块提交现在检查源目录、旧目标清理、建目录、复制和即时加载结果，失败不再伪报安装成功，并补充 JVM 契约测试（RH-069）；用户脚本模块重新按 `magic_variable` flag 从原始/已解析变量来源取值，修复 VObject 迁移造成的禁用失效，并补充 JVM 回归测试（RH-071）；Lua bridge 以受限 userdata 保留 VImage/VFile，并按 manifest 输出 type hint 生成对应复杂 VObject，恢复官方脚本图像/文件链，附真实 Luaj 回归测试（RH-072）；用户模块加载在注册前预计算 inputs/outputs/permissions，拒绝会在惰性访问器崩溃的畸形 manifest（RH-073）；文档可选的 category/author/version 在 Gson 绕过 Kotlin 默认构造时仍回退既有默认值（RH-074）。

- 最近增量：省略 `magic_variable` 时按文档恢复默认启用，而显式 false 仍保持禁用（RH-075）；用户模块在产生 InstallSession 前完成现有 manifest 惰性访问器校验，失败不会再先覆盖磁盘目标（RH-076）；enum 输入按文档要求非空且不含 null 的字符串 options（RH-077）；弱等于在空字符串无法与另一值共同数字化时继续走既有文本比较，不再把任意非空文本判为相等（RH-083）；Else 复用同 pairing 的块导航，不再读取已闭合异类块内的内层 If 结果（RH-084）；Count Loop 的字符串、静态 Number 与运行时 VNumber 统一做精确 Long 转换，不再截断小数或接受非有限/越界数值（RH-085）；UI 事件等待不再把父协程取消当成可重试等待，恢复工作流停止/超时的结构化取消边界（RH-086）；Activity/悬浮窗在销毁调用栈同步发布现有 closed 事件，且晚到通知不再重建已注销 session tombstone（RH-087）；Activity 返回键事件在 `finish()` 前同步进入现有 session flow，固定其先于 closed 的既有事件顺序（RH-088）；当前时间模块对未知时区不再静默回退 GMT，静态与运行时共用严格且兼容 legacy/offset 的解析边界（RH-090）；ISO 时间携带所选时区真实 offset，星期名称也与同一时区的日期/数字保持一致（RH-091）；离散随机数步数改用 Long 范围，超过 Int 的合法上半区不再永久不可达（RH-092）；JSON 对象、数组与 null 在解析输出边界递归保留为现有 VObject 类型（RH-093）；文本拼接重新接受当前类型系统的 VList 并按元素文本值输出（RH-094）；字符提取先按剩余长度限制数量，避免超大正 count 溢出后误返回空文本（RH-095）；文件读取缓冲区按已声明范围归一（RH-096）；创建文件名重新受所选目录的单段名称边界约束（RH-097）；Shell 文件读取以私有 marker 区分空 payload 与通用成功文案（RH-098）；自定义编辑器重建前调用既有 holder cleanup（RH-100）；载入变量编辑器恢复 Copy 模式时同步显示对应帮助文案（RH-101）；调整图片编辑器的首次加载与滑杆预览统一归属 holder scope，并在现有 cleanup 生命周期取消（RH-102）；中值降噪保留未参与计算的输入边界，不再写出透明黑边框（RH-103）；调整图片的三个新 Bitmap 效果在替换后及时释放旧的自有全尺寸副本（RH-104）；调整图片的 10 个有符号滑杆恢复文档声明的 -100～100 下界，四个非负参数保持 0～100（RH-105）；四个图像变换模块不再把 Bitmap 编码失败的部分文件发布为成功 VImage（RH-106），且 Coil 图像加载的协程取消重新原样传播给执行器，不再误报普通模块失败（RH-107）；Rotate/Scale 统一按 Bitmap identity 只回收独立变换结果，identity 旋转不再回收 Coil 源图（RH-108）；Scale 在任何图像分配前拒绝非有限比例，正无穷不再饱和成最大 Int 尺寸并越过普通异常边界（RH-109）；保存图片从取得源输入流起就以完整保存事务归属标准 `use`，目标创建/打开失败、异常与成功均关闭源流（RH-111），Q+ 保存事务在未完成时删除新建 pending URI（RH-112），content URI 则按 provider MIME 与原 URI 扩展的可识别映射保持原始字节、MediaStore 类型和文件名扩展一致（RH-114）；HTTP 文件上传诊断不再把富文本、变量表达式或图像 URI 直写 Logcat，并统一受现有工作流诊断开关控制（RH-115）。network 全目录的 13 个生产文件与 4 个既有测试现已完整阅读；九条模块 OkHttp 请求通过共享可取消响应快照绑定工作流 Job，停止/超时会取消 Call、关闭响应并原样传播取消（RH-116）；HTTP/Discord/Bark/Webhook 的发送进度只显示请求 origin，不再复制 userinfo、路径凭据、查询或 fragment（RH-117）。RH-117 的强制全量验证还捕获 RH-048 registry 并发快照的单元素 `toList` 竞态，现已用一次允许的验证补救改为安全 collection snapshot 并完成全量复验；GetIp 的公网查询也已复用同一可取消 OkHttp 边界，不再让同步 HttpURLConnection 在取消后继续占用 Default worker（RH-119）。飞书未缓存令牌的同步网络请求与 cache monitor、授权码消费和清空操作共用同一事务边界，确认存在取消及 UI 等锁阻塞风险，但无局部方案能同时保持单航班刷新和缓存代际语义，已标记 RH-120 deferred。飞书素材上传的既有 20MB 上限现已在流读取边界生效，超限输入只消费到第一个多余字节，不再先完整物化到堆（RH-121）。
- 最近增量补充：飞书历史的静态 `page_size` 校验改为无损整数判定，不再把 Number 或数字文本小数截断后放行；合法 1～50 整数和无法静态解析的变量表达式保持原行为（RH-122）。网络模块的 follow-global 现在以无 override 表示，而 manual 即使为空也保持显式 override；手动地址为空或畸形会在发出请求前失败，不再静默使用全局代理，既有合法代理与 direct 直连保持不变（RH-123）。HTTP `file` 请求体完全无法构造时现在会在建网前返回既有参数 Failure，不再与 `none` 共用空字节兜底并伪装成已上传；合法 multipart 与多文件部分成功的既有 best-effort 规则保持不变（RH-124）。共享响应正文和通用 HTTP 上传仍分别存在无界完整物化风险，但大小限制、截断、流式或临时落盘都会改变既有精确 String 输出、可上传内容或请求体生命周期，已按 RH-125/RH-126 deferred。Operit 的工作流参数也已改用 VObject 业务文本，不再把 `VString(raw=...)` 等 data class 调试表示发给第三方 receiver，同时保留原有 Boolean/Int/Double 推断规则（RH-127）。Operit 等待结果时的协程取消现在会原样传回执行器，不再被记录并映射为“发送失败”，普通广播/receiver 异常、timeout 成功结果与协议保持不变（RH-128）。Operit 等待回传时现在先以 UNDISPATCHED 完成 receiver 注册与取消/timeout 初始化，再且仅再发送一次原请求；注册失败不发送、发送失败取消等待，不等待分支仍直接发送（RH-129）。等待型空 `request_id` 现在由 vFlow 生成内部 UUID 并随请求发送，结果 receiver 只接受精确相同的回传；显式 ID 与不等待空 ID 的原协议保持不变（RH-130）。正常回传和协程取消现在都会从主队列移除本次精确 timeout Runnable，不再让已结束请求继续保留闭包并在到期时重复注销 receiver、写入伪超时警告；真正 timeout 的时长、注销和 null 结果保持不变（RH-131）。

- 最近增量补充（二）：Operit 的匹配结果、真正 timeout 与协程取消现在共用一个 `AtomicBoolean.compareAndSet` 一次性 receiver 清理所有权；三条既有结束路径无论如何竞争都只执行一次真实注销，不再因合法取消竞态制造 already-unregistered 警告，结果、timeout、取消及 Intent 协议均保持不变（RH-132）。
- 最近增量补充（三）：Operit 的 EXTERNAL_CHAT 发送日志不再把已展开富文本/魔法变量后的完整 `message` 复制到 system log 与最近 200 条 crash buffer，只保留 `message_length` 和稳定 `request_id`；Intent 中的原始消息与发送/等待协议不变（RH-133）。
- 最近增量补充（四）：Operit 的 workflow-trigger 成功日志不再把任意 `workflow_extras` 字典的全部 key 与 VObject 值展开到 system log 和 crash buffer，只保留稳定 `workflowAction` 与 `extras_count`；Intent action、component、extra 类型和值均不变（RH-134）。
- 最近增量补充（五）：八条无障碍手势等待路径现在共用平台派发边界；`dispatchGesture` 同步拒绝时立即返回 false，不再永久等待平台不会触发的 callback，而接受后的 completed/cancelled 结果、手势内容与调用方既有回退/失败语义保持不变（RH-135）。
- 最近增量补充（六）：Gemini、Alipay 与 ColorOS 三条 shell 快捷方式现在共用 Root/Shizuku 已有结构化结果契约；任何 `success=false` 的非零退出都进入既有 Failure，不再依赖 `Error:` 文案前缀而把 Shizuku 的 `Error (code n)` 误报为成功（RH-136）。
- 最近增量补充（七）：Agent 的模型正文、工具 arguments 与远端错误正文不再无条件复制到 system log 和最近 200 条 crash buffer；三条诊断分别只保留正文长度、工具名/参数长度与 HTTP status/错误正文长度，LLM、工具和结果协议不变（RH-137）。
- 最近增量补充（八）：Agent/AutoGLM 的悬浮窗“结束”现在使用专用普通异常维持原模块 Failure，而父 Job 停止或超时的 coroutine cancellation 会穿透四个暂停检查点和两层真实挂起工具 catch，重新进入 WorkflowExecutor 既有 Cancelled/finally 边界；按钮、工具与错误协议不变（RH-138）。
- 最近增量补充（九）：Agent 的默认 provider/model 已迁移为 BigModel/`glm-4.6v-flash`，但同一 InputDefinition 遗留 DashScope base URL；新步骤会把三项默认值原样保存并执行，导致智谱模型名被发送到阿里云端点。现已把这一处默认 URL 补齐为当前 BigModel 映射使用的 `https://open.bigmodel.cn/api/paas/v4`，并以真实默认 tuple 回归测试及请求/UI 静态不变量完成 RH-139 验证。
- 最近增量补充（十）：虚拟屏幕不再为从未注册回调的 ImageReader 启动并保留专用 HandlerThread/Handler；同步 `acquireLatestImage()`、Shizuku create/destroy、首帧等待与 Agent/AutoGLM 结果保持不变，创建失败也不再留下空闲 Looper 线程（RH-140）。
- 最近增量补充（十一）：Agent/AutoGLM 的虚拟屏幕 acquisition 与随后 overlay Main dispatcher 切换现已纳入原有外层 `try/finally`；两条链都在调用 `startHeadlessSession` 前建立局部所有权，成功取得 display ID 时仍先清理顶层应用，而创建途中取消、失败或尚未返回 ID 时也会在 `NonCancellable` 中无条件释放已拥有的 manager 会话。主屏模式、Shizuku 早退、overlay、显示变量与结果协议保持不变（RH-141）。
- 最近增量补充（十二）：Agent/AutoGLM 的 package、component 与虚拟屏幕文本参数现已在进入 Root/Shizuku shell 前按 POSIX 单引号规则作为单一字面参数引用；模型输入中的 `$()`、反引号、分号、引号、反斜杠或换行不再被 shell 解释，合法启动、显示选择、文本空格转换和结果协议保持不变（RH-142）。
- 最近增量补充（十三）：AgentTools 的可达点击/OCR 诊断不再把模型从界面 XML 读取的精确目标文本或 OCR 失败正文重新复制到 system log 与最近 200 条 crash buffer；六个阶段只保留目标/错误长度、display、坐标和失败标题，无障碍/OCR 参数及返回给模型的完整结果保持不变（RH-143）。
- 最近增量补充（十四）：`AgentTools.pressKey` 的主屏无障碍分支现在消费 `AccessibilityService.performGlobalAction` 的 Boolean；true 保留原成功文案，false 返回明确 Failed 反馈，不再让 Agent/AutoGLM 基于未发生的界面状态变化继续规划。两项结果映射回归测试及聚焦、联合和强制全量验证均已完成（RH-144）。
- 最近增量补充（十五）：旧字符串 Shell API 现在在兼容边界按结构化 `success` 统一失败前缀；成功 stdout 与结构化 API 原样保留，Shizuku 的非零退出、权限拒绝和 service 异常不再被 AgentTools 及其他前缀调用方误判为成功（RH-145）。
- 最近增量补充（十六）：`AgentUtils.getCurrentUIInfo` 的 Shell probe 现在会在记录失败并进入无障碍回退前原样重抛协程取消；普通 Shell/解析异常仍保留既有 warning、Accessibility fallback 与 `Unknown UI` 结果，聚焦和强制全量验证均已完成（RH-146）。
- 最近增量补充（十七）：`AgentUtils` 的虚拟内存帧与 URI 两条 JPEG 路径现在都会消费 `Bitmap.compress` 的 Boolean，false 不再发布空或部分截图；URI 解码 Bitmap 也由同一事务的 `finally` 在成功与任意异常后回收。两项门控、41 项相关测试及强制全量 683 项验证均已通过（RH-147）。
- 最近增量补充（十八）：AutoGLM 的模型正文、回退/常规动作原文、Note/Call_API 参数与远端错误正文不再无条件复制到 system/crash logs，动作进度也只保留解析后的动作名，不再把完整指令写入执行详情和通知；overlay 的 think/接管、最终用户可见 Failure、Context 目标标识、请求与工具协议保持不变（RH-148）。
- 最近增量补充（十九）：AutoGLM 的九类真实 AgentTools 动作现在把工具返回的 `Success:`/`Failed:`/`Error:` 反馈原样写回下一轮模型历史，参数形状错误或未知动作等未实际执行分支则写入明确 failure；Note/Call_API/Interact/Take_over 自定义反馈、`role=user` 历史格式、parser、坐标换算、prompt、截图、overlay 与 finish 结果保持不变（RH-149）。
- 最近增量补充（二十）：`ClickModule` 的 view-ID fallback 现在只在节点具有正面积屏幕边界时才会于 ACTION_CLICK 失败后尝试中心手势；空/零宽/零高边界不再退化为 `(0,0)` 或其他无关坐标点击，而 ACTION_CLICK 成功、合法边界 fallback、Success+Boolean 输出与 RH-135 派发等待保持不变（RH-150）。
- 最近增量补充（二十一）：`FindElementModule` 的 `only_leaf_nodes` 现在直接沿真实无障碍树子调用传播“子树是否含匹配”，不再用深度与屏幕矩形包含关系猜测祖先；重叠兄弟分支不会互相删除，普通模式顺序与全部匹配/输出语义保持不变，同时移除了匹配快照之间的二次几何扫描（RH-151）。
- 最近增量补充（二十二）：`FindElementModule` 的 text/view ID/class 正则现在各自在进入无障碍树前最多编译一次，并沿现有匹配调用链复用；宽屏扫描不再为每个节点重复创建相同 Pattern，既有 case-insensitive `find()`、三类非法正则错误、非正则比较与全部输出保持不变（RH-152）。
- 最近增量补充（二十三）：`FindImageModule` 在模板解码成功后以单一 `try/finally` 归属模板与可选屏幕 Bitmap；外部截图加载失败、自动截图失败、进度异常、取消、匹配异常和正常结果现在都会按实际取得的所有权立即回收，截图来源、匹配算法、结果、进度与错误协议保持不变（RH-153）。
- 最近增量补充（二十四）：`FindImageModule.loadBitmap` 的失败日志不再复制完整 Base64 图片、URI 或可能重复输入的异常消息，只保留输入长度与异常类型；图片加载、失败映射和诊断阶段标识保持不变（RH-154）。
- 最近增量补充（二十五）：`OpenCVImageMatcher` 的五个主 Mat 与结果副本现在按实际取得的所有权由 finally 释放，OpenCV 任一步异常时会先清理 native 图像数据再运行既有 legacy fallback；成功匹配、阈值、颜色复核、排序和 fallback 结果保持不变（RH-155）。
- 最近增量补充（二十六）：legacy `ImageMatcher.quickCheck` 的五个固定采样点改为索引循环直接计算，每个滑窗不再创建 5 个 `Pair` 和临时列表；五点坐标、RGB 差值、阈值、步长和全部匹配结果保持不变（RH-156）。
- 最近增量补充（二十七）：legacy NMS 不再对剩余候选反复 `removeAt(0)`/`removeAll`，而是在相同稳定 diff 顺序中只检查当前空间单元及相邻单元；原严格 0.8 抑制边界、tie 顺序和结果列表保持不变（RH-158）。
- 最近增量补充（二十八）：FindImage 编辑器 holder 现在在既有 `onDestroy()` cleanup 契约中取消并清空自有 scope；相册编码或截图任务不再在编辑器销毁/重建后继续持有并更新旧 View，存活期间的选择、截图、编码与参数行为保持不变（RH-159）。
- 最近增量补充（二十九）：FindImage 编辑器的截图文件与相册输入现在共用同一 JPEG 编码事务；`Bitmap.compress=false` 不再发布空或部分 Base64，content 输入流以及原图/独立缩放图会在成功、异常和取消退出前按所有权关闭或回收，最大边 800、quality 80、NO_WRAP Base64、预览和参数协议保持不变（RH-160）。

## 扫描边界

纳入生产代码、测试代码、Gradle 配置、项目脚本以及影响运行行为的 manifest、资源和配置。扫描顺序按风险链路和目录分批推进：

1. 根目录与 Gradle/module 配置、Manifest、备份/网络/Provider 等运行配置。
2. `core/src/main` 与 `core/src/cpp` 自有代码。
3. `app/src/main/java/com/chaomixian/vflow/services`：后台入口、生命周期、监听器、协程与资源释放。
4. `app/src/main/java/com/chaomixian/vflow/data`：持久化、序列化、导入导出、更新与状态一致性。
5. 工作流执行、触发器、约束、模块注册与调度链路。
6. UI/ViewModel/Fragment/Activity：生命周期、状态同步、空值与越界。
7. 其余 app 自有 Kotlin/Java/C++ 生产代码及运行资源。
8. `app/src/test` 与 `app/src/androidTest`：失效测试、测试暴露的行为缺陷和高频维护问题。
9. `scripts/` 与签名、API、调试脚本。
10. 第二轮以不同方法复扫全部纳入范围：静态分析/测试结果反查、跨目录调用链和资源配对检查。

明确排除：`.git/`、`.gradle/`、`build/`、`.kotlin/`、其他 `.worktrees/`、二进制文件、自动生成代码、第三方或 vendored 代码（包括 `app/src/main/cpp/third_party/`、预编译 JNI/asset 二进制；`li/songe/selector` 在确认来源前只做边界识别，不修改）。文档仅作为设计意图证据，除非它本身影响运行或构建，否则不做措辞维护。

## 扫描进度

- 当前轮次：第 1 轮
- 已扫描范围：第 1 轮第 1 至第 4 批均已完成。第 2 批盘点并逐文件检查 `core` 的自有 Kotlin/C++/构建源（当前生产源约 6367 行），覆盖 VFlowCore、Master/Worker IPC、wrapper、common/utils、截图链、clipboard、Bluetooth/NFC、uinput、触摸回放和 native 自有代码；完成 RH-004 至 RH-012 九项修复，将六个边界发现分类为 RH-013 至 RH-018，并确认 NDK 输出目录受忽略、tracked assets 未被构建改写。第 3 批逐文件检查 `app/src/main/java/com/chaomixian/vflow/services`，覆盖 Core 启停、Trigger/Boot/PermissionGuardian/Voice/IME/Shizuku 服务、执行通知与交互 UI、WakeLock、UiInspector 和 pointer overlay；完成 RH-019 至 RH-029 十一项修复，将 RH-030 至 RH-038 九项边界发现全部分类。第 4 批逐文件检查 `app/src/main/java/com/chaomixian/vflow/data` 全部 5 个文件/486 行及 UI 调用方、线上 Raw 索引、GitHub REST/OpenAPI 契约；完成 RH-039 至 RH-042 四项修复，将无界下载标记 RH-043 deferred、畸形受控索引标记 RH-044 rejected。第 5 批的 `core/execution` 子批已完成并验证：盘点并逐文件阅读 15 个生产文件/约 2809 行、现有测试和关键调用方，完成 RH-045 至 RH-053、RH-056、RH-057、RH-059 十二项修复；脚本源码日志和同步解释器取消分类为 RH-054/RH-055 deferred，清理返回值分类为 RH-058 rejected；SharedFlow 背压、子工作流 Stop 标记和 Lua table 数组启发式均因现有调用无可见故障而低于初步候选门槛。`core/workflow` 顶层子批已完成 model、Manager、JSON parser、normalizer、enum migration、jump reference updater、reverse generator、visuals、permission recovery、触发协调与约束的生产代码、现有测试及调用方核对；完成 RH-060/RH-061/RH-063/RH-064，RH-062 rejected。`TileManager` 虽也是整表快照写入，但当前唯一生产写入口是单一 `WorkflowListRoute` UI 动作，TileService 只读，没有实际并发 writer 证据，低于候选门槛。Trigger coordinator 的自动权限恢复包含 suspend/broad-catch 线索，其根因还跨越 `PermissionManager` 和各 permission strategy，留到后续 permissions 目录批次完整追踪，未在此局部修改。模块子批已完成 `ModuleRegistry` 和 `ModuleManager` 的注册表重建、安装路径、staging 生命周期、提交错误传播及 UI 终态调用链检查，完成 RH-065 至 RH-069 五项修复。
- 已完成子批补充：scripted 模块的安装路径、registry 重建、staging/session 生命周期、提交错误传播、输入/输出桥接、manifest Gson 默认值与 schema、安装前验证时序及全部 UI/执行调用方已逐项核对；完成 RH-065～RH-077，RH-078 deferred，RH-079～RH-082 rejected。多 manifest 选择、`..` 过宽拒绝、重复/空字符串 options 等线索因无实际故障或额外契约低于初步候选门槛。
- 已完成子批补充：`core/workflow/module/logic`、内建 constraint、块导航/执行范围、编辑器结构调用方及 UI activity/float block/session 生命周期链已逐文件核对；完成 RH-083～RH-088，将取消后的 UI 宿主资源所有权记为 RH-089 deferred。其余 malformed block、同类 UI 嵌套和浮窗尺寸/透明度线索缺少可达故障或明确契约，低于初步候选门槛。
- `core/workflow/module/data` 当前进度：已完整检查 crypto support 与 AES/DES/RC4/SM4/Hash、Base64/URL、Comment、Get/Create/Load/Modify/Calculation/Math/Random variable、GetCurrentTime、ParseJson、ParseXml、TextProcessing、TextExtract/TextReplace/TextSplit 的生产代码、现有对应测试和关键调用方；完成 RH-090～RH-098。加密包装、Base64 固定图像输出、LoadVariables 共享语义、坐标/数字容错、ParseXml、TextReplace 与 TextSplit 当前行为均有现有类型或测试契约，未发现达到门槛的新问题。`FileOperationModule` 的输入/输出、参数切换、本地/content URI/Root/Shizuku 五种操作、资源关闭、路径解析、Shell quoting、错误传播、历史提交与调用方已全部核对；读取缓冲区、创建文件目标与 Shell 空文件读取边界分别修复并验证（RH-096～RH-098）。创建前 exists 与实际创建/写入间的外部并发竞态、超大 Shell 写入命令及写入界面显示未使用缓冲区字段均缺少可重复故障、大小契约或性能证据，低于初步候选门槛。`VariableModuleUIProvider` 的文件值选择与通用 `PickerType.FILE` 共享同一持久 URI 根因，已按历史交互契约和 Android 官方权限边界分类为 RH-099 deferred。
- `VariableModuleUIProvider` 剩余状态读取、类型切换、列表/字典/坐标编辑及 ActionEditor 确认/重建链已完成核对：保存入口会在验证前统一读取 adapter 与当前视图，类型切换也会读回新类型值，未发现状态丢失。沿通用编辑器生命周期边界完成 RH-100：重建自定义 UI 前释放旧 holder，确保 Sora CodeEditor 的既有 `release()` 契约可达。`LoadVariablesModuleUIProvider` 的工作流选择、自动收集全部命名变量、模式恢复与保存读取链已完成核对；修复 Copy 单选状态与初始帮助文案不一致（RH-101）。空命名变量由 CreateVariable 的可选名称契约允许且执行端会过滤，重复非空名称由现有 validate 拒绝；没有选择集合、全选/反选或 Magic Variable 回写 UI，不再按不存在的交互继续扫描。
- `core/workflow/module/data` 全目录现已完成，所有达到初步候选标准的发现均已修复、拒绝或延期，账本无该目录的开放 candidate。
- `core/workflow/module/file` 全目录现已完成：已完成 `ImportImageModule` 的导入请求/返回链核对，并完整阅读 `AdjustImageModule`、UI provider、`ApplyMaskModule`、`RotateImageModule`、`ScaleImageModule` 与 `SaveImageModule`；RH-102～RH-109、RH-111、RH-112、RH-114 已修复并验证，预览任务随 holder cleanup 取消，中值降噪边界保留原像素，三个新 Bitmap 效果在替换后释放旧的自有副本，10 个有符号滑杆恢复文档负下界，四个变换模块检查 PNG 编码 Boolean 并原样传播 Coil 取消，Rotate/Scale 按变换结果 identity 只回收独立中间 Bitmap，Scale 还会在加载图像前拒绝非有限比例；SaveImage 的源输入流覆盖整个目标创建、复制、发布与返回事务，Q+ 未完成 pending item 按平台失败模式删除，content URI 的 provider MIME 与可识别扩展共同保持原始字节、MediaStore 类型和文件名一致。publish `update` 返回计数因官方/AOSP 同类代码均以无异常为完成、且刚插入 URI 没有可达删除竞态，记为 RH-113 rejected；输出流 null 显式失败，复制/关闭/update 异常均传播，minSdk 29 又使 pre-Q 文件分支不可达，输出错误子项已关闭。`ApplyMaskModule` 的剩余输入、解码、软件位图 identity、蒙版输出所有权、正常回收和文档链已关闭：唯一 mask option 与实现一致，新蒙版独立分配，Coil 原图不回收，software copy 有 identity guard；异常后局部 Bitmap 的提前 recycle 只有无 profile/持续持有证据的 GC 时机差异，低于性能修复门槛。Gaussian blur 的外层 pass 会读取前一 pass 原地更新后的像素，并非重复同一计算，同样低于候选门槛。`RotateImageModule` 的剩余角度边界也已关闭：输入可到达 NaN、正负 Infinity 或由极端 Double 窄化得到的 Infinity，但 Android 29 与当前 AOSP 的 Skia/Bitmap 路径都会把非有限旋转映射为 NaN Rect、将宽高舍入为 0，并在任何 Bitmap 分配前抛出当前模块已捕获的 `IllegalArgumentException`；有限旋转的 sin/cos 又把目标尺寸限制在源图对角线量级。现有结果已是普通模块 Failure，额外有限性校验只改变错误文案，没有新的正确性、稳定性或资源收益，低于初步候选门槛。`ScaleImageModule` 的其余尺寸计算、1 像素下界、identity 所有权、编码和异常链均已核对；有限但极大比例的内存上限因缺少产品阈值记为 RH-110 deferred。该目录所有达到初步候选标准的发现均已修复、拒绝或延期，账本无开放 candidate。
- `core/workflow/module/network` 全目录现已关闭：完整阅读 13 个基线生产文件、4 个基线测试、进度消费者及飞书令牌刷新边界；完成 RH-115/RH-116/RH-117/RH-119/RH-121/RH-122/RH-123/RH-124，RH-118 rejected，RH-120/RH-125/RH-126 deferred。十条公网/外部 OkHttp 调用通过共享响应快照绑定取消并关闭响应，四条 credential-bearing 发送进度只保留 origin，飞书素材的既有 20MB 上限在流边界生效，飞书历史静态分页大小与运行时整数契约一致，手动模块代理无效值不再静默回退，HTTP file body 完全无法产生 multipart 时也会在建网前失败。共享响应仍会为十条调用完整物化正文（RH-125），通用 HTTP 单/多图上传仍会把全部 VImage 读入堆（RH-126），两项均缺少行为不变的局部方案。timeout 的负数/过大值由锁定 OkHttp 4.12 构建器异常进入既有 Failure，0 是 OkHttp 明确的无 timeout 且请求仍受工作流取消绑定；小数经通用 `getVariableAsLong` 窄化但项目没有声明网络 timeout 必须拒绝或支持小数。AI 文档 0～1 与实际 0～2 UI、custom provider 能力不一致，不能选定通用温度边界；Bark badge/volume 与 Telegram thread ID 自引入起就是可选字段，空值/不可解析值被省略且无失败契约。这些数值线索均低于初步候选门槛，不登记修改项。
- `core/workflow/module/integration` 已开始：`OperitModule.kt` 现有生产代码、VObject/ExecutionContext 边界、调用方、历史与全部日志字段已完成核对；RH-127～RH-134 八项均完成聚焦或强制全量验证。重复回传经 Android 10/当前 AOSP 的 receiver dispatcher `mForgotten` 路径确认在首次注销后不会再次进入 callback；结果与 timeout 同在主线程串行，该链的已发现生命周期/相关性问题均已闭环。result 日志只在 request ID 精确匹配后记录 `request_id`、Boolean success 与作为既有输入/输出的 `chat_id`，不记录 AI/error 正文或认证凭据；项目规则要求关键链路保留稳定标识，而仓库没有统一 ID 掩码契约，故该线索低于初步候选门槛，不登记修改项。Operit 文件扫描已关闭。
- `IThomeCheckInModule.kt` 剩余路径已关闭：文件没有 Bitmap、网络或流资源；启动异常进入现有 Failure，轮询 `delay`、进度回调与手势等待均不以 broad catch 吞取消。选中的 `AccessibilityNodeInfo` 在正常点击结果后回收，但若手势等待被取消或节点操作抛异常会跳过该次 `recycle()`。Android 10 与 Android 12 的官方 AOSP tag 源码均证明该方法只清空普通 Java 字段并把对象放回最多 50 项的对象池；Android 12 源码还明确写明多数场景池化无益且无需回收，API 33 起官方 API 又已停止池化并令 `recycle()` 无效果。当前跳过只可能发生在本次执行终止时，没有循环继续分配、native/FD 所有权、持续引用、profile 或内存故障证据；给 IThome/Click 增加 `finally` 只能改善 API 29～32 的一次可选对象复用，低于性能与资源修复门槛，未登记候选、未修改生产代码。证据：[`android-10.0.0_r47` AOSP 源码](https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-10.0.0_r47/core/java/android/view/accessibility/AccessibilityNodeInfo.java)、[`android-12.0.0_r34` AOSP 源码](https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-12.0.0_r34/core/java/android/view/accessibility/AccessibilityNodeInfo.java)、[Android API reference](https://developer.android.com/reference/android/view/accessibility/AccessibilityNodeInfo#recycle())。其余 view ID 选择、标准点击→手势回退、首屏签到→“我的”页回退、超时和显式 MainActivity 启动均有当前代码/历史意图且无失败样本，不猜测外部应用版本行为。
- `ClashMetaModule.kt` 已关闭：完整核对生产文件、唯一注册点、引入提交 `b3b4c7ee`、全部字符串/输出与三条实际模块调用边界。当前包名 `com.github.metacubex.clash.meta`、Activity `com.github.kr328.clash.ExternalControlActivity` 及 START/STOP/TOGGLE 三个 action 与官方自动化文档、exported Manifest intent-filter 和当前 Activity 分支逐字一致；官方 Activity 根据自身广播状态调用 start/stop、显示 Toast 后直接 `finish()`，没有 `setResult`、回调或可查询的请求 ID，因此 vFlow 现有 Success 只能且确实表示显式 `startActivity` 派发成功，不能在保持协议不变的局部补丁中验证最终服务状态。证据基线为官方 main `82b73a4bca24f1606e4b443bc9574cf1758c9693`：[README Automation](https://github.com/MetaCubeX/ClashMetaForAndroid/blob/82b73a4bca24f1606e4b443bc9574cf1758c9693/README.md#automation)、[ExternalControlActivity](https://github.com/MetaCubeX/ClashMetaForAndroid/blob/82b73a4bca24f1606e4b443bc9574cf1758c9693/app/src/main/java/com/github/kr328/clash/ExternalControlActivity.kt)、[Manifest](https://github.com/MetaCubeX/ClashMetaForAndroid/blob/82b73a4bca24f1606e4b443bc9574cf1758c9693/app/src/main/AndroidManifest.xml#L74-L103)。不存在 Bitmap、流、receiver 或异步资源；未安装/禁用/启动拒绝等同步异常已进入既有 Failure。`try` 内唯一 suspend 形态是进度 callback，但 WorkflowExecutor、Lua 与 JavaScript 三个实际调用方都只同步记录日志/更新通知且没有挂起或取消检查，`startActivity` 也是同步调用，因此当前没有可在 broad catch 内产生父 Job `CancellationException` 的生产路径；该线索与 RH-070 同样低于门槛。额外状态轮询、结果协议、删除 flags 或改变 action 输出都缺少契约，未登记候选、未修改生产代码。
- `FlClashModule.kt` 已关闭：完整核对生产文件、唯一注册/featured 入口、引入提交 `b3b4c7ee`、字符串/输出及三条实际模块调用边界。官方最新 release `v0.8.94` 和当前 main 均确认正式 application ID/namespace 为 `com.follow.clash`，exported `.TempActivity` 以 DEFAULT filter 接受 `${applicationId}.action.START/STOP/TOGGLE`，其实现精确匹配同三条 `QuickAction` 后在独立 coroutine 中调用现有 State handler 并立即 `finish()`；vFlow 的显式 component 与三个 action 因而逐字匹配。证据：[v0.8.94 README](https://github.com/chen08209/FlClash/blob/v0.8.94/README.md#android)、[v0.8.94 TempActivity](https://github.com/chen08209/FlClash/blob/v0.8.94/android/app/src/main/kotlin/com/follow/clash/TempActivity.kt)、[v0.8.94 Manifest](https://github.com/chen08209/FlClash/blob/v0.8.94/android/app/src/main/AndroidManifest.xml#L70-L88)、[v0.8.94 app build config](https://github.com/chen08209/FlClash/blob/v0.8.94/android/app/build.gradle.kts#L26-L40)。外部 Activity 没有结果 callback、`setResult` 或状态查询协议，故现有 Success 只能表示 `startActivity` 派发成功；未安装、组件禁用或启动拒绝会同步抛入既有 Failure。文件没有 Bitmap、流、receiver 或本地异步资源，broad catch 内的进度 callback 与 `startActivity` 在三个生产调用边界均无真实取消挂起点，分类与 ClashMeta/RH-070 相同。资源文案称“广播”而实现按官方契约启动 Activity，属于不影响运行、错误传播或数据的措辞不精确，低于健康修复门槛；增加安装预检、服务状态验证、兼容旧 `CHANGE`、删除 flags 或改变 action 输出都缺少当前契约/失败样本。未登记候选、未修改生产代码。
- Gemini、Alipay、ColorOS、WeChat 快捷方式余项已关闭，`core/workflow/module/integration` 全目录 9 个生产文件现已逐文件完成：Gemini 的 `android.intent.action.VOICE_COMMAND` 是 Android 官方标准 Activity action，官方同时明确提醒匹配 Activity 可能不存在；Google 官方又确认 Gemini 由 Google app 承载，且 Google app 是 Gemini 默认数字助理入口。当前命令把该标准 action 定向到 Google app，非零 `am` 结果已由 RH-136 进入 Failure。证据：[Android Intent.ACTION_VOICE_COMMAND](https://developer.android.com/reference/android/content/Intent#ACTION_VOICE_COMMAND)、[Gemini Android 入门](https://support.google.com/gemini/answer/14554984?co=GENIE.Platform%3DAndroid)、[Gemini Utilities](https://support.google.com/gemini/answer/15235441)、[Gemini 默认助理说明](https://support.google.com/gemini/answer/16938321)。Alipay 三个 appId、ColorOS 三个私有 service/activity 和 WeChat 的 `ShortCutDispatchAction`/`LaunchType` 没有在支付宝、OPPO 或微信官方开发域找到可作为当前稳定协议的精确公开文档；缺少官方契约不是失效证据。`git log -S` 证明 Gemini/Alipay/ColorOS 值从 `ab7da6bf` 引入、在 `e21c5775` 仅拆分文件，WeChat 相关值则由 `b4dd3610` 有意从旧显式内部 Activity 改为当前免 Root pay/scan 协议，再由 `e21c5775` 移动，且没有设备失败样本或相关代码变化，故不得猜改第三方私有目标。四个模块的 enum options、默认值、legacy map 与执行 map 一致，空值/未知值均进入既有 Failure；Base shell 路径和 WeChat `startActivity` 均没有 Bitmap、流、receiver 或长期资源。唯一 broad catch 内的进度 callback 在 WorkflowExecutor、Lua、JavaScript 三个实际调用方都只同步记日志/更新通知，随后 shell/startActivity 也是当前同步边界，没有能在 catch 内生成父 Job CancellationException 的生产挂起点；相关线索与 RH-070 同样低于门槛。快捷文件没有命令、Intent payload 或业务值日志，Shell/Shizuku 边界已按 RH-024 仅记录长度，不应新增会暴露私有目标的内容日志。`docs/wiki/shizuku.md` 的旧 WeChat 收款示例和 `gemini_assistant` ID，以及未使用的 WeChat receive 资源，是不影响运行/构建的陈旧文案，按扫描边界不做维护性修改。该批无新 RH 记录、无生产代码修改，integration 目录无开放 candidate。
- `core/workflow/module/interaction/AgentModule.kt` 与 `AgentModuleUIProvider.kt` 已完成：已完整阅读生产文件、现有测试、AgentTools/AgentUtils/overlay/logger/editor 调用边界及相关历史；完整 LLM 正文、工具参数与远端错误正文无条件进入 system/crash logs 的诊断根因已完成 RH-137，overlay 用户停止复用协程取消父类且两层真实挂起工具 catch 会吞父 Job 取消的结构化取消根因已完成 RH-138，默认 provider/model/base URL 不一致已完成 RH-139，虚拟屏幕无消费者线程已完成 RH-140，Agent/AutoGLM acquisition 位于清理边界外的生命周期根因已完成 RH-141，五项均通过对应聚焦、静态和强制全量验证。自定义 UI 只有 `ActionEditorSheet` 一个生产创建入口，该入口先写入 Agent 六个非空模块默认值、再以已有步骤参数覆盖，并把完整 effective parameters 交给 provider；因此 provider 内缺键时的 DashScope/10 兜底不进入受支持编辑链，不能据表面默认差异重新打开 RH-139。provider 在监听器注册前恢复服务商和已保存 URL/model，Custom 不重写二者，`readFromEditor` 写回六个 handled 参数；holder 只有普通 View/RichTextView 引用，没有协程、线程、receiver、Bitmap 或独立 cleanup 契约。布局把 max steps 限为 1～50，而执行端没有最大值；导入越界值时选择夹取、拒绝或扩展范围会形成不同产品规则，仓库没有测试/文档/失败样本确定其中之一，低于修改门槛，不猜测。
- `AgentTools.kt` 已关闭：RH-135、RH-138、RH-142～RH-145 覆盖该文件达到门槛的手势派发、取消传播、Shell 参数、敏感日志、按键结果和旧 Shell 失败兼容根因；RH-145 在共享字符串 API 一处修复了该文件 16 条前缀判断及其他调用方，不逐调用点打补丁。其余线索均低于门槛：force-stop 准备命令失败后继续尝试启动符合“最终启动结果决定反馈”的现有控制流；wait 已限制 1～60 秒且 delay 位于 broad catch 外；取消/异常时未 recycle 的无障碍节点在 API 29～32 只损失一次最多 50 项 Java 对象池复用、API 33+ 已为 no-op；可见区域中心、剪贴板恢复、非法坐标/时长没有唯一契约或失败样本；`waitForElementToDisappear` 无调用方；文件没有额外 Bitmap、receiver 或线程所有权。直接 callee `AgentUtils.captureScreen` 的 virtual bitmap 会在 `bitmapToScreenshotResult` 的 finally 回收，shell 截图以文件存在且非空为当前结果判据。后续 `AgentUtils.kt` 扫描需独立核对两个新线索：`captureShellScreenshot` 的 broad catch 是否吞父协程取消，以及 `bitmapToScreenshotResult` 忽略 `Bitmap.compress` Boolean；不得把它们包装成 AgentTools 修复。
- `AgentUtils.kt` 已从头完整阅读并关闭：`getCurrentUIInfo` 的 Shell probe 完成 RH-146；两条 JPEG 编码与 URI Bitmap 所有权完成 RH-147，false 分别进入虚拟路径既有异常边界和 URI 路径既有 null tuple 降级，成功字节/文件/尺寸不变。`captureShellScreenshot` 的 catch 位于其自身 `withContext(IO)` 内；Agent/AutoGLM/AgentTools 从 IO 返回 Default，Chat rerun、pending tool batch 与 benchmark 经 `viewModelScope` 返回 Main，全部真实调用都会经过 `withContext` 的 prompt-cancellation delivery check，父取消不会到达后续截图/UI/模型消费。该 catch 最多在退出时产生一条瞬时“Shell 截图异常”误导日志，单独增加重抛只消除该日志、没有独立正确性/稳定性/资源收益，低于修复门槛。`killTopAppOnDisplay` 仅由 RH-141 的 `NonCancellable` 清理调用；应用 ID 来自系统 ActivityRecord/package 语法，Shell 截图路径由可信 workDir/文件名生成；`SimpleDateFormat`、`viewId!!`、ByteArrayOutputStream close 和 API 29～32 可选 `AccessibilityNodeInfo.recycle` 等余项分别属于纯 warning/无须关闭/无持续资源或 profile 证据，均不登记候选。该文件没有开放 candidate。
- `AutoGLMModuleUIProvider.kt` 已关闭：完整核对 provider、共享 `partial_agent_editor`、`RichTextView`、模块输入默认值、`ActionEditorSheet` 的创建/变量插入/保存读回链及该 provider 的全部历史。保存按钮在验证前统一调用 `readFromEditor`，instruction 变量插入又直接修改同一个带 tag 的 RichTextView，因此缺少文本变化回调不会丢失持久值；AutoGLM 也没有依赖 instruction 实时重建的动态输入。服务商只允许 bigmodel/custom，编辑器上游会先做 enum normalization；unknown fallback 不进入受支持数据链。holder 只持有普通 View/RichTextView 引用，没有协程、线程、receiver、Bitmap、流或额外 cleanup 所有权。共享布局遗留的隐藏工具标题只属视觉留白；`max_steps` 的 1～50 Slider 与执行端无最大值仍缺少“夹取/拒绝/扩展”三者中的唯一产品契约，均低于健康修复门槛。该文件无生产 diff、无新 candidate。
- `FindElementModule.kt` 已关闭：完整读取生产文件、默认参数/执行上下文、Chat direct-tool 调用链、`VScreenElement` 快照边界及相关历史，完成 RH-151/RH-152。无条件扫描守卫在 VObject 默认值下已失去原阻断作用，但 Chat direct-tool 明确把无 text/ID/class 的 `all_elements` 宽扫描定义为当前能力，单独删除守卫只属清理；`checked` 对非 checkable 节点的语义、`depth_limit` 越界值处理均缺少可唯一选择的产品契约。child recycle 只影响 API 29～32 可选对象池且无持续引用/profile；中心距离 Int 平方溢出缺少真实屏幕坐标路径；完整快照/`all_text` 的大小限制会改变公开输出。以上均低于修复门槛，不修改或另立候选。
- `FindImageModuleUIProvider.kt` 剩余分类：截图外层 broad catch 在 holder 父 Job 取消时会先写一条误导 error，但随后同一已取消上下文的 `withContext(Main)` 会原样抛出取消，既有 RH-161 cleanup 也已执行；没有终态、UI 或资源偏差，单独消除一条日志低于门槛。Base64 预览 Bitmap 由当前 ImageView drawable 持有，替换 drawable 或销毁 View 后可由 GC 释放；没有持续静态引用、profile 或崩溃证据，手工 recycle 反而可能和绘制竞态，低于门槛。截图 `uriToBase64` 只处理 vFlow 自有 temp 文件，当前可抛编码门控也不含路径，异常日志暂无敏感输入证据；gallery `encodeImageToBase64` 的外部 content URI 异常日志已由 RH-162 收敛为异常类型摘要。该 provider 已关闭。
- 下一扫描位置：RH-163 已闭环；继续按 interaction 目录基线清单推进下一文件，不得重开 RH-161～RH-163，也不得混入裁剪编码、临时文件或 sibling overlay。
- 连续完整无新合格修复项扫描次数：0
- 最近一次账本核对：2026-08-25 RH-163 转绿后分支仍为 `ai/repository-health`、提交前 HEAD 为 `1ace9970ecfdc9cff53795bd8c44a326716de4b0`；当前未提交文件仅为 RH-163 的生产代码、测试与本账本，暂存区为空。目标开始时没有用户改动；账本 RH-001～RH-163 连续且无重复，状态为 127 fixed/21 deferred/15 rejected/0 candidate。

## 交付授权与提交检查点

- 用户于 2026-08-07 明确授权：把本目标修改分批 commit；目标满足终止条件后合并到本地个人主分支 `ai/master`，从合并后的主分支打包并安装到手机；安装新包前必须保存手机当前已安装包，确保可回滚。未授权 push 或 PR。
- 回滚包策略：最终安装前用 Android SDK 的 `adb shell pm path com.chaomixian.vflow` 解析当前安装的 base/split APK，逐个 `adb pull` 到仓库外的时间戳目录，同时保存 `dumpsys package` 版本信息与 SHA-256；只有备份完整且校验成功后才安装新包。2026-08-07 13:34 CST 的只读 `adb devices -l` 暂无设备，当前不把该暂时状态视为扫描阻碍；到最终安装门前重新检查。
- 主分支状态：`ai/master` 在独立工作树 `/Volumes/ExtremeSSD/WorkSpace/vFlow`，2026-08-07 13:34 CST 为干净 HEAD `d59551a031d065f74a85811ad49e56b946474bea`；与本目标共同 merge-base 为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`，当时主分支独有 2 个 commit、本目标独有 11 个 commit。最终合并前必须重新核对该工作树，不能覆盖后来用户改动。
- 已提交批次：
  - `49d292e1` `fix(应用配置): 修复语言资源与组件备份边界`
  - `2a3e6284` `fix(Core): 修复进程执行与系统包装边界`
  - `22012aee` `fix(服务与宿主): 修复异步生命周期和错误传播`
  - `cefd5464` `fix(数据更新): 修复响应资源与版本历史解析`
  - `d8a252e2` `fix(执行引擎): 修复并发终态与控制流状态`
  - `735aa2bb` `fix(脚本模块): 加固安装事务与类型边界`
  - `34919747` `fix(数据模块): 修复路径数值与类型转换边界`
  - `fe996f26` `fix(图像模块): 修复编码结果与位图资源所有权`
  - `d0c485a1` `fix(网络模块): 修复取消传播与请求资源边界`
  - `0a9bf648` `fix(外部集成): 修复命令结果与回传事务`
  - `b43d0e81` `fix(交互自动化): 修复代理与图像链路稳定性`
  - `7cef39dd` `docs(维护): 记录仓库健康修复进展`
  - `6ef84c09` `fix(截图悬浮层): 修复调用取消后的资源清理`
  - `1ace9970` `fix(图像编辑器): 收敛相册编码异常日志`

## 问题记录

稳定指纹格式：`模块 + 文件 + 符号 + 问题类别 + 根因摘要`。

### RH-001 — AAB 语言拆分破坏应用内语言切换

- 指纹：`app + app/build.gradle.kts + android.bundle.language + 正确性/打包配置 + 运行时支持中英文切换但 AAB 默认按安装设备语言拆分资源`
- 状态：`fixed`
- 证据与根因：`:app:lintDebug` 可重复报告 `AppBundleLocaleChanges`；`LocaleManager.SUPPORTED_LANGUAGES` 明确包含 `zh`、`en`，`SettingsRoute.showLanguageDialog` 允许用户在运行时切换，但仓库没有 `bundle.language.enableSplit = false` 或 Play Core 语言包下载逻辑。默认语言拆分因此可能让通过 AAB 安装的设备只获得安装时语言资源。
- 涉及文件和符号：`app/build.gradle.kts` 的 `android` 配置；证据链为 `LocaleManager.applyLanguage`、`LocaleManager.SUPPORTED_LANGUAGES`、`SettingsRoute.showLanguageDialog`。
- 预期不变量：继续支持既有中英文切换，APK 行为、公开 API、数据格式、权限和业务规则不变；只让 AAB 同时携带既有语言资源。
- 修改内容：在 app 的 `android.bundle.language` 配置中设置 `enableSplit = false`，未改运行时代码。
- 为什么不构成功能变更：修复打包结果对既有语言切换能力的偏离，不新增语言或交互。
- 修复前验证：`JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:lintDebug` 成功完成，但报告 `AppBundleLocaleChanges` 警告 1 条；这是配置类改动，按 TDD skill 无需新增独立单元测试。
- 修复后验证：同一 `:app:lintDebug` 命令再次成功（1m40s）；`rg "AppBundleLocaleChanges" app/build/reports/lint-results-debug.txt` 无匹配；`git diff --check` 通过。
- 当前 diff 摘要：`app/build.gradle.kts` 新增 6 行 bundle language 配置。
- 风险与重新打开条件：会增加 AAB 下发资源量；这是保证既有双语能力所需的直接代价。仅当后续打包验证失败、应用改用 Play Core 动态语言包，或不再支持运行时双语切换时重新打开。

### RH-002 — 悬浮工作流面板 Service 无必要地对外暴露

- 指纹：`app + app/src/main/AndroidManifest.xml + WorkflowsFloatPanelService + 安全/组件暴露 + 仅供应用内显式调用的悬浮窗服务声明 exported=true 且无权限保护`
- 状态：`fixed`
- 证据与根因：`:app:lintDebug` 稳定报告 `ExportedService`；全仓 `rg` 仅找到 `WorkflowListRoute` 两处以显式 class Intent 启动 `ACTION_SHOW`，没有 intent-filter、绑定接口、shell/helper、脚本、文档或其他跨 UID 调用契约。服务的 `ACTION_SHOW`/`ACTION_HIDE` 可直接创建/移除 overlay 并访问收藏工作流，当前 `exported=true` 允许其他应用调用。
- 涉及文件和符号：`app/src/main/AndroidManifest.xml` 的 `.ui.float.WorkflowsFloatPanelService` 声明；调用方 `WorkflowListRoute`；被调用方 `WorkflowsFloatPanelService.onStartCommand`。
- 预期不变量：应用内收藏悬浮面板的显示、隐藏、执行和停止流程保持不变；不改变公开 API，因为仓库没有定义该 Service 为外部接口。
- 修改内容：只把该 Service 的 `android:exported` 从 `true` 改为 `false`。
- 为什么不构成功能变更：保留全部仓内显式 Intent 调用，只关闭未声明、未使用且可绕过 UI/权限前置检查的跨应用入口。
- 修复前验证：RH-001 后的 `:app:lintDebug` 仍包含 `ExportedService` 1 条，定位到 Manifest 第 276 行；这是 manifest 配置改动，按 TDD skill 无需新增独立单元测试。
- 修复后验证：`JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:processDebugMainManifest :app:lintDebug` 成功（1m21s）；报告从 1618 降为 1617 warnings，`ExportedService` 与已关闭的 `AppBundleLocaleChanges` 均无匹配；`git diff --check` 通过。
- 当前 diff 摘要：`app/src/main/AndroidManifest.xml` 1 行属性值变更。
- 风险与重新打开条件：若后续出现已记录的跨应用集成方或该服务被正式定义为外部 API，使用新证据重新打开并评估签名级权限；当前无此契约。

### RH-003 — 有效远程 API 凭据被云备份和设备迁移复制

- 指纹：`app + app/src/main/res/xml/{backup_rules,data_extraction_rules}.xml + vflow_api_tokens.xml + 安全/状态一致性 + 默认全量备份会把绑定旧客户端的有效访问与刷新令牌恢复到另一设备`
- 状态：`fixed`
- 证据与根因：`AuthManager` 把 access/refresh token、旧客户端 `deviceId` 和过期时间写入 `vflow_api_tokens` SharedPreferences，并在初始化时无设备重绑定地加载仍有效的 token；access token 默认 7 天、refresh token 默认 30 天。现有两份 XML 是未定制模板，没有任何 exclude；Android 官方 [Auto Backup 指南](https://developer.android.com/identity/data/autobackup) 明确说明 SharedPreferences 默认备份、缺少特定模式规则时该模式对全部内容启用，并将设备特定标识文件列为典型排除项。当前 Android 12+ 配置还缺少 `device-transfer` 节点，因此 D2D 同样全量迁移。
- 涉及文件和符号：`app/src/main/res/xml/backup_rules.xml`、`app/src/main/res/xml/data_extraction_rules.xml`；数据生产/消费方 `AuthManager.saveTokens`、`AuthManager.loadTokens`。
- 预期不变量：工作流、设置和其他用户数据仍参与既有备份/迁移；API token 在原设备进程重启后仍持久化；只有跨备份恢复/设备迁移时不复制旧设备的远程访问凭据。
- 修改内容：在 Android 11 及以下的 `full-backup-content`，以及 Android 12+ 的 `cloud-backup` 与 `device-transfer` 中，仅排除 `sharedpref/vflow_api_tokens.xml`。
- 为什么不构成功能变更：不改变 token 格式、生命周期、认证 API 或正常持久化，只阻止设备边界外复制已有凭据，符合现有 deviceId 语义。
- 修复前验证：XML 静态检查确认两份规则中均无 `vflow_api_tokens.xml`，且 Android 12+ 无 `device-transfer` 节点；配置类改动按 TDD skill 无需新增独立单元测试。
- 修复后验证：固定环境下 `./gradlew :app:processDebugResources` 成功（3s）；`xmllint --noout` 同时验证两份 XML；确定性检查确认三处模式各有一条精确 exclude；`git diff --check` 通过。
- 当前 diff 摘要：`backup_rules.xml` 启用 1 条 exclude；`data_extraction_rules.xml` 为 cloud 和 D2D 各启用 1 条相同 exclude，移除未使用模板占位内容。
- 风险与重新打开条件：换机后旧 API 客户端需要重新授权，这是撤销跨设备凭据继承的必要安全结果。若产品文档未来明确承诺 token 随设备迁移，则以新契约重新打开并设计显式安全迁移，而不是恢复默认全量备份。

### RH-004 — Shell 子进程 stdout/stderr 顺序读取可永久死锁

- 指纹：`core + core/src/main/java/com/chaomixian/vflow/server/worker/BaseWorker.kt + executeCommand + 并发/资源流 + 父进程先读完 stdout 再读 stderr 导致写满 stderr 的子进程互相等待`
- 状态：`fixed`
- 证据与根因：`executeCommand` 在同一线程依次 `stdout.readText()`、`stderr.readText()`，之后才 `waitFor()`。OS 管道容量有限；命令若在关闭 stdout 前写入超过容量的 stderr，子进程阻塞等待父进程排空 stderr，而父进程阻塞等待 stdout EOF。调用链为 `CoreShellCommandModule` → `VFlowCoreBridge.execWithResult` → master route → `BaseWorker.processRequest`，会让该请求和持久 socket 无期限卡住。
- 涉及文件和符号：`BaseWorker.processRequest`、`ShellCommandExecutor.executeShellCommand`、`ShellCommandExecutorTest`、`core/build.gradle.kts`。
- 预期不变量：命令、权限模式、exitCode、成功判断和既有输出选择规则不变；只并发排空 stdout/stderr，保证大量任一输出不会阻塞另一条管道。
- 修改内容：把纯 JVM 命令执行逻辑提取为包内 helper，复用 worker 现有 cached executor 同时读取 stdout 和 stderr，等待子进程结束后再取得两个结果；命令、成功条件、exitCode 及输出选择规则保持原样。新增真实 `sh` 子进程回归测试，子进程向 stderr 写入 1 MiB，并设置 3 秒 alarm，使旧顺序读取实现确定性失败而不会无限挂住。
- 为什么不构成功能变更：不改变 shell 命令 API 或结果格式，修复偏离“命令最终返回结构化结果”的既有契约。
- 修复前验证：先新增测试并执行 `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :core:test --tests com.chaomixian.vflow.server.worker.ShellCommandExecutorTest`；生产 helper 尚不存在，`:core:compileTestKotlin` 以 `Unresolved reference 'executeShellCommand'` 失败，确认测试先红。
- 修复后验证：同一聚焦命令成功（2s）；随后 `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :core:check` 成功（1s），回归测试实际执行；`git diff --check` 通过。
- 当前 diff 摘要：`BaseWorker` 改为调用包内 helper 并删除原顺序读取实现；新增 33 行 helper、28 行测试和 JUnit test dependency。
- 风险与重新打开条件：并发排流复用 worker 的 cached executor，不新增常驻线程池；若后续出现 executor 饥饿、命令取消时子进程残留、测试失败或结果语义变化，以新证据重新打开。

### RH-005 — 强停应用反射失败仍报告成功

- 指纹：`core + core/src/main/java/com/chaomixian/vflow/server/wrappers/shell/IActivityManagerWrapper.kt + forceStopPackage + 错误处理/状态一致性 + 反射方法缺失或调用异常被吞掉而 handle 无条件返回 success=true`
- 状态：`fixed`
- 证据与根因：`forceStopPackage` 在 `serviceInterface`/方法为空时直接返回，并捕获所有反射异常后仅打印；`handle("forceStopPackage")` 无论实际调用结果都写入 `success=true`。`VFlowCoreBridge.forceStopPackage` 直接把该字段转换为 Boolean，`CoreForceStopAppModule` 据此选择“已停止”成功路径或失败结果，因此不是仅日志问题。
- 涉及文件和符号：`IActivityManagerWrapper.handle`、`IActivityManagerWrapper.forceStopPackage`；调用方 `VFlowCoreBridge.forceStopPackage`、`CoreForceStopAppModule.execute`。
- 预期不变量：反射调用成功时仍返回既有 `success=true`；服务、方法不可用或反射调用抛异常时返回 `success=false`；target、method、参数与 JSON 字段格式不变。
- 修改内容：将原来吞掉调用结果的私有方法替换为包内纯 JVM helper；helper 对 service/方法缺失、零参数异常签名和反射异常返回 false，仅在 `Method.invoke` 正常完成后返回 true，`handle` 将该结果写入原有 `success` 字段。
- 为什么不构成功能变更：只让已有 `success` 契约反映真实执行结果，不新增能力、参数或公开协议。
- 修复前验证：新增纯 JVM 测试后执行 `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :core:test --tests com.chaomixian.vflow.server.wrappers.shell.IActivityManagerWrapperTest`，`:core:compileTestKotlin` 因 `invokeForceStopPackage` unresolved reference 失败，确认测试先红。
- 修复后验证：同一聚焦测试成功（1s），覆盖正常反射与目标方法抛异常；随后 `:core:check` 成功（775ms），`git diff --check` 通过。
- 当前 diff 摘要：`IActivityManagerWrapper` 让 handler 使用 Boolean 调用结果并新增 16 行包内 helper；新增 42 行 JVM 回归测试。JUnit 依赖由 RH-004 已引入。
- 风险与重新打开条件：不尝试验证目标进程在 binder 返回后的最终状态，只修正当前确定可知的调用结果；若 Android 版本存在 void 调用成功仍抛出的兼容行为，以设备日志和测试新证据重新打开。

### RH-006 — 剪贴板监听器注册失败会泄漏 HandlerThread

- 指纹：`core + core/src/main/java/com/chaomixian/vflow/server/wrappers/shell/IClipboardWrapper.kt + ensureClipboardListener + 生命周期/资源泄漏 + HandlerThread 启动后直到注册成功才写入字段导致失败清理无法引用线程`
- 状态：`fixed`
- 证据与根因：`ensureClipboardListener` 先以局部变量启动 `HandlerThread`，之后执行隐藏构造器反射和 `addPrimaryClipChangedListener`，最后才赋值 `listenerThread`。上述中间步骤任一抛异常都会进入 catch，但 `listenerThread` 仍为 null，故 `listenerThread?.quitSafely()` 是空操作，已启动 Looper 线程在 worker 进程余生持续存活。
- 涉及文件和符号：`IClipboardWrapper.ensureClipboardListener`。
- 预期不变量：注册成功时线程、handler、manager 和 listener 行为不变；注册失败时终止本次已启动的线程，并维持原有 false 返回和错误响应。
- 修改内容：线程启动后立即保存到现有 `listenerThread` 字段，使后续任一步失败时现有 catch 都能调用 `quitSafely()` 并清空字段。
- 为什么不构成功能变更：不改变剪贴板事件、去抖、订阅协议或成功路径，只补全原本已写但不可达的失败清理。
- 修复前验证：确定性控制流检查确认线程在第 131 行启动，而 `listenerThread` 原在隐藏构造器和监听器注册完成后才赋值；这两个可抛异常步骤发生时 catch 无法引用局部 `thread`。Android `HandlerThread`/隐藏构造路径无法在本模块纯 JVM 测试运行，未新增伪造测试。
- 修复后验证：固定环境 `./gradlew :core:check` 成功（1s），包含 core 编译与现有两组 JVM 回归测试；`git diff --check` 通过，并核对 diff 只有一行赋值时序变更。
- 当前 diff 摘要：`IClipboardWrapper.ensureClipboardListener` 新增 1 行，将字段赋值提前到线程启动之后、其他可抛步骤之前。
- 风险与重新打开条件：若后续设备测试显示注册成功后字段提前可见导致并发启动问题，以并发日志重新打开；当前整个初始化仍处于 `synchronized(this)`。

### RH-007 — Bluetooth/NFC 状态反射异常会绕过既有回退链

- 指纹：
  - `core + core/src/main/java/com/chaomixian/vflow/server/wrappers/shell/IBluetoothManagerWrapper.kt + isEnabled + 错误处理/兼容性 + isEnabled 方法存在但调用异常时 catch 提前返回 false 导致 getState/dumpsys 不可达`
  - `core + core/src/main/java/com/chaomixian/vflow/server/wrappers/shell/INfcAdapterWrapper.kt + isEnabled + 错误处理/兼容性 + isEnabled 方法存在但调用异常时 catch 提前返回 false 导致 getState/dumpsys 不可达`
- 状态：`fixed`
- 证据与根因：两处实现都按“`isEnabled` → `getState` → dumpsys”写有明确注释和完整备用代码；但首段使用 `return try { ... } catch { ...; false }`。因此只要某 Android 版本公开了同名方法而当前默认参数不兼容或 binder 调用失败，函数立即返回 false，明确写下的后两级兼容路径不会运行。真实的首选调用返回 false 则应继续代表设备关闭，不能触发回退。
- 涉及文件和符号：`IBluetoothManagerWrapper.isEnabled`、`INfcAdapterWrapper.isEnabled`。
- 预期不变量：首选反射正常返回 true/false 时结果不变；只有首选调用抛异常时才继续现有 `getState`，其也失败/缺失时继续现有 dumpsys；协议和状态常量不变。
- 修改内容：两处 `isEnabled` 都将 `isEnabled` 与 `getState` 阶段改为普通 try/catch；每级正常得到状态时显式 return，异常时仅保留原日志并继续下一段，最终仍使用原 dumpsys 实现。
- 为什么不构成功能变更：不新增探测方式，只恢复原代码已经声明和实现的兼容回退顺序。
- 修复前验证：确定性控制流检查确认两个文件的 `isEnabled` 与 `getState` 阶段均使用 `return try/catch`，catch 的 false 会终止函数；后续注释明确写“失败尝试其他方法/最后备用”，且备用代码已存在。该路径依赖 Android binder/隐藏 API，未用不能代表真实 binder 行为的 JVM 假对象替代设备测试。
- 修复后验证：固定环境 `./gradlew :core:check` 成功（1s），core 编译仅保留既有 `BluetoothAdapter.getDefaultAdapter()` deprecated warning，现有 JVM 测试通过；`git diff --check` 通过。
- 当前 diff 摘要：Bluetooth 与 NFC 两个 `isEnabled` 各 4 行新增、7 行删除，仅调整两级反射异常后的控制流。
- 风险与重新打开条件：若设备日志证明某些异常必须等价于“明确关闭”而不能尝试只读回退，以对应系统版本证据重新打开。

### RH-008 — 按键测试模式会同时派发正式手势并执行工作流

- 指纹：`core + core/src/cpp/key_event_trigger_handler.cpp + main/GestureDetector + 状态隔离/错误派发 + --test 未携带正式手势标志时仍默认启用 click/double/hold`
- 状态：`fixed`
- 证据与根因：`KeyTesterActivity.startKeyListening` 仅以 `--test --package <app>` 启动 native binary；native 参数解析后只要没有 click/double/hold/press/slider 就无条件把 click、double、hold 全设为 true，随后 `enableTestMode()` 只是额外开启 DOWN/UP 的 `KEY_TEST_EVENT` 广播，没有禁用 `emitGesture`。因此测试按键时还会通过 `am start-service` 发送正式 `KEY_EVENT_RECEIVED`；`TriggerService` 把该 action 交给 `KeyEventTriggerHandler.handleKeyEventIntent`，与已注册 device/key/action 匹配时会执行工作流。
- 涉及文件和符号：`core/src/cpp/key_event_trigger_handler.cpp::main`；证据调用方 `KeyTesterActivity.startKeyListening`，正式接收方 `TriggerService.onStartCommand`、`KeyEventTriggerHandler.handleKeyEventIntent`。
- 预期不变量：`--test` 且未显式传正式手势标志时只发送既有 DOWN/UP 测试广播；生产进程显式传入的 `--click`/`--double`/`--hold`/`--press`/`--slider` 行为不变；非测试、无标志的命令行默认值仍为 click/double/hold。
- 修改内容：默认开启 click/double/hold 的条件增加 `!t`；显式正式手势标志仍可与其他模式组合，只有测试器当前的纯 `--test` 调用不再隐式开启正式手势。
- 为什么不构成功能变更：测试器本来有独立 `KEY_TEST_EVENT` 协议和 UI，只阻止测试动作泄漏到正式触发链；生产触发能力和参数不变。
- 修复前验证：确定性调用链核对 `KeyTesterActivity` 的纯 `--test` 命令、native 的无条件默认手势、`sendTestBroadcast` 与 `sendIntent` 两条并行派发，以及 `TriggerService` 正式处理 action 的路径；仓库无 native 单测框架，未为单条件修复引入新框架。
- 修复后验证：`ANDROID_HOME=$HOME/Library/Android/sdk ANDROID_SDK_ROOT=$HOME/Library/Android/sdk bash core/src/cpp/build.sh` 使用 NDK 28.2 成功构建 `vflow_shell_exec` 与 `key_event_trigger_handler` 的 armeabi-v7a、arm64-v8a、x86、x86_64 共 8 个二进制；固定环境 `./gradlew :core:check` 成功（413ms）；`git diff --check` 通过，生成物位于已排除的 `core/src/cpp/build/`，未部署或改写 tracked assets。
- 当前 diff 摘要：`key_event_trigger_handler.cpp::main` 仅 1 行条件增加 `!t`。
- 风险与重新打开条件：若未来明确要求测试器同时演练真实工作流，需由 UI/文档提供显式开关后以新契约重新打开，不能继续隐式执行。

### RH-009 — App watcher 在 pidof 不可用时误判进程死亡

- 指纹：`core + core/src/main/java/com/chaomixian/vflow/server/VFlowCore.kt + isAppProcessAlive + 错误处理/保活状态 + pidof 非零退出不会抛异常且备用命令把包名当成管道程序`
- 状态：`fixed`
- 证据与根因：当前只在启动/读取 `pidof -s` 抛异常时进入 ps fallback；Android shell 中命令不存在通常由 `sh` 正常启动并以 127 退出，代码忽略 exitCode 且对空 stdout 直接返回 false。fallback 本身是 `ps | $packageName`，shell 会尝试执行名为包名的程序，而不是过滤 ps。`startAppWatcher` 每 30 秒据此重启 `TriggerService`，连续误判会重复启动最多 10 次后放弃 watcher。
- 涉及文件和符号：`VFlowCore.isAppProcessAlive`、`VFlowCore.startAppWatcher`；设计证据为引入提交 `ff66c787` 的“双进程保活”目的。
- 预期不变量：`pidof` 命中时立即判活；命令缺失、非零退出或无匹配时再读取一次 `ps` 并按包名判断；两者均失败/无匹配才判死。检查周期、重启次数、服务组件和日志不变。
- 修改内容：提取包内可测试的进程探针；先以参数列表执行 `pidof -s <package>` 并检查 exitCode/非空输出，未命中或命令异常时执行 `ps` 并检查 exitCode/包名。实际命令 runner 使用 `redirectErrorStream(true)` 排空合并输出，不再拼接 shell 管道。
- 为什么不构成功能变更：恢复现有注释与双进程保活设计明确声明的 fallback，不改变何时重启的业务规则，只避免探测工具差异造成假阴性。
- 修复前验证：新增测试后执行固定环境 `./gradlew :core:test --tests com.chaomixian.vflow.server.ProcessProbeTest`，`:core:compileTestKotlin` 因 `isProcessAlive`/`ProcessCommandResult` unresolved reference 失败，确认测试先红。
- 修复后验证：同一聚焦测试成功（1s），覆盖 pidof 命中短路和 127 后 ps 命中；`:core:check` 成功（672ms）；`git diff --check` 通过。
- 当前 diff 摘要：`VFlowCore.kt` 以 21 行纯 JVM 探针替换原 26 行错误 shell fallback，watcher 调用点改 1 行；新增 43 行回归测试。
- 风险与重新打开条件：`ps` 输出仍按完整字符串包含包名判断，保持原有判据；若设备 ps 格式裁剪进程名，以对应输出样本重新打开并收紧解析。

### RH-010 — Input/Power wrapper 丢弃底层失败并返回 success=true

- 指纹：
  - `core + core/src/main/java/com/chaomixian/vflow/server/wrappers/shell/IInputManagerWrapper.kt + handle/tap/swipe/key/inputText/replaySequence + 错误处理/状态一致性 + inject Boolean 结果被丢弃且 handler 无条件成功`
  - `core + core/src/main/java/com/chaomixian/vflow/server/wrappers/shell/IPowerManagerWrapper.kt + handle/wakeUp/goToSleep + 错误处理/状态一致性 + 方法缺失或反射异常被吞掉且 handler 无条件成功`
- 状态：`fixed`
- 证据与根因：`IInputManagerWrapper.inject` 已把 service/方法缺失与反射异常归一为 false，但 tap、swipe、key、inputText 及 replaySequence 均忽略返回值，前四个 handler 分支固定写 true，replay 只要 JSON 循环完成就 true。Power 的 wake/sleep 私有方法同样在缺失时返回 Unit、异常时仅打印，handler 固定 true。`VFlowCoreBridge.performClick/performSwipe/inputText/pressKey/replayTouchSequence/wakeUp/goToSleep` 直接消费 success，Core 层模块据此进入成功 UI/执行结果。
- 涉及文件和符号：`IInputManagerWrapper` 上述操作、`IPowerManagerWrapper.wakeUp/goToSleep`；上层调用为 `VFlowCoreBridge` 与 Core input/wake/sleep 模块。
- 预期不变量：所有事件仍按原顺序发送并在失败后继续发送必要的 UP/后续事件；全部底层调用成功时仍为 true，任一 inject 失败、服务/方法缺失或 power 反射异常时为 false；现有 public Unit 方法、请求参数和 JSON 字段不变。
- 修改内容：Input handler 先拒绝不可用的 service/method；新增私有 Boolean 操作路径，现有 public Unit 方法仅委托以保持 JVM API。tap/key 汇总 DOWN 与 UP，swipe/replay 在不短路后续事件的前提下累计任一 false，inputText 累计所有 key event；Power wake/sleep 改为 Boolean 并在缺失/异常时 false，handler 直接写入结果。
- 为什么不构成功能变更：不改变输入/电源动作、时序或协议，只让已有 success 字段反映底层已经计算出的结果。
- 修复前验证：确定性调用图确认 `inject` 的 Boolean 在五条输入路径被丢弃，power 两条路径在 null/exception 后仍由 handler 固定 true；Bridge 和模块直接把 success 当动作结果。当前 core JVM 测试不能运行 Android `MotionEvent`、`KeyCharacterMap` 或 binder stub，未引入重量级 Robolectric 伪造设备行为。
- 修复后验证：固定环境 `./gradlew :core:check` 成功（1s），包含 core 编译与三组 JVM 回归测试；`git diff --check` 通过，并逐段核对失败聚合不会跳过 UP、后续 move 或 recycle。
- 当前 diff 摘要：`IInputManagerWrapper` 约 40 行机械式结果传播，保留全部 public 方法签名；`IPowerManagerWrapper` 6 行结果传播。
- 风险与重新打开条件：异步注入模式的 true 只表示 binder 接受请求，仍不承诺系统最终 UI 状态；若设备显示某类注入返回 false 但动作实际完成，以日志样本重新评估该 Android 版本的 binder 返回语义。

### RH-011 — ActivityTask 解析把公开字段误当方法导致任务恒被丢弃

- 指纹：`core + core/src/main/java/com/chaomixian/vflow/server/wrappers/shell/IActivityTaskManagerWrapper.kt + parseTaskInfo + 反射/数据解析 + 对 TaskInfo.taskId/topActivity/baseActivity 调 getDeclaredMethod 而实际契约为公开字段`
- 状态：`fixed`
- 证据与根因：本仓库 compileSdk 36 的 `android.jar` 经固定 JDK `javap` 验证：`android.app.TaskInfo` 声明 public `taskId`、`topActivity`、`baseActivity` 字段，无同名无参方法；`RunningTaskInfo` 另有兼容字段 `id`。当前解析第一步即 `getDeclaredMethod("taskId")`，必抛 `NoSuchMethodException`，外层 catch 返回空 JSONObject；`getRunningTasks` 随后跳过空对象，因此有任务时仍返回空数组，`getForegroundApp` 也不可用。架构文档将 `activity_task` 列为 Core 路由接口。
- 涉及文件和符号：`IActivityTaskManagerWrapper.parseTaskInfo`、`getRunningTasks`、`getForegroundApp`。
- 预期不变量：JSON 仍包含 `taskId`、`stackId`、`topActivity`、`packageName`；从公开字段读取，taskId 在新字段缺失时兼容 `id`，可选旧版 `stackId` 缺失时仍为 -1；单个异常任务仍被跳过。
- 修改内容：将 parser 提取为包内纯 JVM 函数，使用 `Class.getField` 读取包含继承成员的 public 字段；taskId 优先 `taskId` 后兼容 `id`，stackId 可选，Component 仍通过公开 getter 生成原字符串字段。
- 为什么不构成功能变更：恢复已有、已文档化任务查询接口的解析，不改变 endpoint、字段名或任务选择规则。
- 修复前验证：固定 JDK `javap` 明确列出 compileSdk 36 `TaskInfo` 的 public 字段且无同名方法；新增测试后执行 `./gradlew :core:test --tests com.chaomixian.vflow.server.wrappers.shell.ActivityTaskInfoParserTest`，因包内 parser 不存在而 unresolved reference 失败，确认先红。
- 修复后验证：同一聚焦测试成功（1s），覆盖标准字段、Component 字符串与 legacy `id`/缺失 `stackId`；`:core:check` 成功（691ms）；`git diff --check` 通过。
- 当前 diff 摘要：以 45 行字段 parser 替换原 54 行错误方法反射；新增 46 行纯 JVM 回归测试。
- 风险与重新打开条件：若厂商对象把字段改成非 public 或返回非 List 容器，需要以实际类名/日志重新打开；本次只修 compile SDK 明确契约，不猜测其他 binder 签名。

### RH-012 — 非法触摸回放速度可让 worker 休眠近乎永久

- 指纹：`core + core/src/main/java/com/chaomixian/vflow/server/wrappers/shell/IInputManagerWrapper.kt + replaySequence + 输入校验/阻塞 + speedMultiplier 非正或非有限时浮点除法转 Long.MAX_VALUE 并进入 Thread.sleep`
- 状态：`fixed`
- 证据与根因：`CoreTouchReplayModule` 的 speed 是无最小值约束的 NUMBER，并将用户值直接传给 Bridge/core。`replaySequence` 用 timestamp/speed 计算 eventTime 和相邻 sleep；Kotlin/JVM 中正数除以 `0f` 得到 Infinity，`Float/Double.toLong()` 饱和为 `Long.MAX_VALUE`，正间隔随后执行 `Thread.sleep(Long.MAX_VALUE)`，持久 socket 请求与 worker executor 线程近乎永久卡住。负数、NaN、Infinity 同样不是可执行速度。
- 涉及文件和符号：`IInputManagerWrapper.replaySequence`；调用方 `CoreTouchReplayModule.execute`、`VFlowCoreBridge.replayTouchSequence`。
- 预期不变量：所有有限正速度的事件时序和返回保持不变；非正或非有限速度立即返回原有 `success=false`，不注入事件、不休眠。
- 修改内容：新增包内纯 JVM 速度判定，只接受有限正数；`replaySequence` 在解析 JSON、注入事件和计算休眠前调用该判定，非法值直接返回 false。新增回归测试覆盖两个合法正数以及 0、负数、NaN、正负 Infinity。
- 为什么不构成功能变更：非法值没有可定义的回放语义，返回失败符合现有 Boolean 契约；不新增速度范围或改变合法业务规则。
- 修复前验证：固定环境聚焦执行 `:core:test --tests com.chaomixian.vflow.server.wrappers.shell.ReplaySpeedTest`，测试源因 `isValidReplaySpeed` 不存在而编译失败，确认测试先红；确定性数值推导确认 0 会产生 Infinity 并在转 Long 后饱和为 `Long.MAX_VALUE`。
- 修复后验证：同一聚焦测试成功；上下文恢复后以 `--rerun-tasks` 强制重跑，5 个相关 Gradle task 全部执行且成功（1s）。随后固定环境 `:core:check --rerun-tasks` 成功（1s，5 个 task 全部执行），仅保留 RH-007 已知的 `BluetoothAdapter.getDefaultAdapter()` deprecated warning；`git diff --check` 通过。
- 当前 diff 摘要：`IInputManagerWrapper` 新增 4 行共享判定和 1 行入口 guard；新增 19 行 `ReplaySpeedTest`。
- 风险与重新打开条件：极小但正的有限速度仍可能产生很长的用户请求，这是当前允许的明确倍率语义；只有出现产品侧最大时长契约时再按新证据限制。

### RH-013 — Core TCP Master 对所有网卡开放且无传输层认证

- 指纹：`core + core/src/main/java/com/chaomixian/vflow/server/{common/Config.kt,VFlowCore.kt} + Config.BIND_ADDRESS/runTcpMasterServer + 安全/信任边界 + TCP Master 绑定 0.0.0.0 并将未认证 JSON 请求路由到 shell/root worker`
- 状态：`deferred`
- 证据与根因：`Config.BIND_ADDRESS` 明确为 `0.0.0.0`，Master 接受连接后直接解析 target/method 并可路由至 input、activity、screenshot、uinput、system_root 等高权限接口，没有握手或调用方认证。同时这不是可断言为意外的实现：`docs/vFlow_Core_Architecture.md` 把“远程连接支持（绑定 0.0.0.0）”列为已完成特性，README 明示 TCP/Unix 两种传输；应用偏好 `core_unix_socket_enabled` 默认 false，因此 TCP 仍是默认现有能力。
- 涉及文件和符号：`Config.BIND_ADDRESS`、`VFlowCore.runTcpMasterServer`、`handleMasterClientLoop`、`Config.ROUTING_TABLE`、`VFlowCoreBridge.isUnixSocketEnabled`、`CoreLauncher.buildTransportArgs`。
- 未修改原因：改为 loopback、默认 Unix socket、增加共享密钥/握手或限制路由都会删除或重新定义已文档化的远程能力、默认传输或公开 JSON 协议，超出“保持功能不变”；不存在仅靠局部实现即可同时保留远程匿名访问和消除信任边界的方案。
- 验证与当前 diff：静态调用链核对了监听地址、默认偏好、请求路由和文档契约；本项无代码 diff、未声称安全问题已修复。
- 风险、遗留事项和重新打开条件：在不可信网络可达时，高权限路由可被直接调用。仅当产品明确取消远程 TCP，或定义了向后兼容的认证/授权与迁移方案后重新打开。

### RH-014 — 剪贴板流取消后可长期占用 Master/Worker 连接与线程

- 指纹：`core/app + IClipboardWrapper.handleStream/VFlowCore.relayStreamRequestToWorker/VFlowCoreBridge.streamClipboardEvents + 生命周期/资源泄漏 + 客户端取消只关闭客户端 socket 而 worker 无限等待剪贴板变化使 Master 无法观察断连`
- 状态：`deferred`
- 证据与根因：App 取消协程时 `bindStreamCancellation` 关闭 App→Master socket；Master 此时阻塞在 worker `readLine()`，只会在收到下一条 worker 事件后向 App 写入并通过 `checkError` 发现断连。Worker 的 `handleStream` 使用 `waitForClipboardChange(currentSequence, 0L)` 无限等待，且 Master→Worker socket 仍保持正常，所以没有剪贴板变化时两级处理线程和 socket 均不会退出；反复订阅/取消可累积资源。
- 涉及文件和符号：`VFlowCoreBridge.bindStreamCancellation`、`streamClipboardEvents`，`VFlowCore.relayStreamRequestToWorker`，`IClipboardWrapper.handleStream`、`waitForClipboardChange`。
- 未修改原因：Worker 看不到最终客户端连接；仅缩短 Worker wait 无法判断 Master 的下游是否断开。可靠修复需要流心跳/取消帧、Master 同时监控双向连接，或重构流中继生命周期，这会扩展协议并需要 Android TCP/LocalSocket 取消矩阵验证，不是安全的小补丁。
- 验证与当前 diff：按 App→Master→Worker 三段调用链逐行检查取消、阻塞和关闭时机；本项无代码 diff。
- 风险、遗留事项和重新打开条件：空闲剪贴板期间每次取消可能留下一个 Master 与一个 Worker handler，直到下一次有效剪贴板事件或进程退出。出现协议版本机制、可设备复现的 socket 生命周期测试，或产品允许新增内部心跳/取消协议时重新打开。

### RH-015 — 截图的首选 DisplayManager 路径在当前 API 契约下不可达

- 指纹：`core + core/src/main/java/com/chaomixian/vflow/server/common/utils/DisplayCaptureUtils.kt + initializeDisplayManager/createVirtualDisplay + 反射/兼容性 + 查找不存在的五参数 DisplayManager 实例方法并以 null receiver 调用`
- 状态：`deferred`
- 证据与根因：实现从 `android.hardware.display.DisplayManager` 查找五参数 `createVirtualDisplay(String, int, int, int, Surface)`，随后用 null receiver 调用；compileSdk 36 `javap` 实测只列出 config、六参数和八参数实例重载，没有五参数静态重载。因此首选路径必为 null，截图总是依赖隐藏 `SurfaceControl` fallback，与文件注释声明的优先路径不符。
- 涉及文件和符号：`DisplayCaptureUtils.initializeDisplayManager`、`createVirtualDisplay`，调用方 `IScreenshotWrapper.captureScreen`。
- 未修改原因：公开六/八参数 API 需要真实 `DisplayManager` 实例和 flags/callback 语义；Core 以独立 shell/root `app_process` 运行，没有现成 Activity/Service Context。改走 `DisplayManagerGlobal` 或新隐藏签名需要跨 Android 版本设备验证。当前 fallback 已存在，删除死路径只减少日志而不能证明改善截图行为。
- 验证与当前 diff：固定 JDK 对 compileSdk 36 `android.jar` 执行 `javap`，确认四个现有重载及实例签名；静态检查确认失败后进入 `SurfaceControl` fallback。本项无代码 diff。
- 风险、遗留事项和重新打开条件：受限系统版本若同时禁用隐藏 SurfaceControl，截图可能失败。出现设备失败日志/兼容矩阵，或确定可获得有效 DisplayManager/DisplayManagerGlobal 调用契约时重新打开。

### RH-016 — TriggerService 外部暴露是 shell 保活和按键派发的现有依赖

- 指纹：`app/core + app/src/main/AndroidManifest.xml + TriggerService + 安全/组件暴露 + exported 服务处理高影响 action 但 native 按键与 Core watcher 必须从 shell UID 以 am start-service 调用`
- 状态：`deferred`
- 证据与根因：Manifest 将 `TriggerService` 声明为 exported；服务可处理按键事件、触发器重载和工作流变更。与此同时 `key_event_trigger_handler.cpp::sendIntent` 与 `VFlowCore.restartApp` 都由 shell/root 进程执行显式 `am start-service`，依赖跨 UID 启动该组件；将 exported 直接改为 false 会破坏 RH-008 已确认的正式按键触发链和双进程保活契约。
- 涉及文件和符号：Manifest 的 `.services.TriggerService`，`TriggerService.onStartCommand`，native `GestureDetector.sendIntent`，`VFlowCore.restartApp`。
- 未修改原因：关闭导出、增加应用签名权限或校验调用方都会阻断现有 shell 调用；安全保留该能力需要受认证的代理、拆分外部/内部 action 或其他跨 UID 设计，属于权限语义和架构变更。
- 验证与当前 diff：核对 Manifest、两个 shell 调用点及 `onStartCommand` action 分派；本项无代码 diff。
- 风险、遗留事项和重新打开条件：持有可满足组件权限的外部调用方可能启动服务或构造 action。产品定义 shell 可信代理/签名授权方案，或移除 native/Core 外部启动依赖时重新打开。

### RH-017 — Uinput 交互进程赋值前的理论清理空窗

- 指纹：`core + core/src/main/java/com/chaomixian/vflow/server/wrappers/root/UinputWrapper.kt + startSessionLocked + 生命周期/资源泄漏 + 子进程启动后到 session 字段赋值前的异常无法由 closeSessionLocked 引用`
- 状态：`rejected`
- 证据与根因：`ProcessBuilder.start()` 后才创建 writer、queue、reader thread 和 `UinputSession`，catch 调用的 `closeSessionLocked()` 只处理已写入字段的 session；理论上中间异常可留下进程。但这些步骤在正常资源条件下仅做标准对象包装/线程启动，仓库没有失败日志、测试或可重复触发条件；赋值后的注册、同步超时和写入失败已有清理路径。
- 涉及文件和符号：`UinputWrapper.startSessionLocked`、`closeSessionLocked`。
- 未修改原因：当前只有 OOM、线程创建失败等泛化推测，未达到实际影响与可验证性门槛；为罕见分配失败扩展局部资源状态会增加清理分支而无可证明收益。
- 验证与当前 diff：逐语句核对进程创建至字段赋值的异常边界和后续已覆盖的失败路径；本项无代码 diff。
- 风险、遗留事项和重新打开条件：若出现 `Failed to start interactive uinput session` 同时残留 uinput 进程的设备日志、可注入失败测试或资源计数证据，以该新证据重新打开。

### RH-018 — Native 多设备手势状态按 keyCode 合并在现有生产调用中不可达

- 指纹：`core/app + core/src/cpp/key_event_trigger_handler.cpp + GestureDetector.key_states/handleTimeout + 状态隔离 + 多设备扫描时仅以 keyCode 建状态且超时事件使用首个设备路径`
- 状态：`rejected`
- 证据与根因：C++ 通用模式确实以 `map<int, KeyState>` 合并相同 keyCode，并在 timeout 使用 `device_paths.front()`；但生产 `KeyEventTriggerHandler` 先按 `(devicePath, keyCode)` 分组，再为每组启动带明确 `--device` 与 `--key` 的独立进程，因此每个进程只有一个设备。唯一不传 `--device` 的 `KeyTesterActivity` 使用纯 `--test`，RH-008 已使该模式不再运行 click/double/hold 状态派发，DOWN/UP 测试广播直接使用当前事件的 devicePath。
- 涉及文件和符号：native `GestureDetector.key_states`、`run`、`handleTimeout`；调用方 `KeyEventTriggerHandler.reloadKeyEventTriggers/startNativeProcess`、`KeyTesterActivity.startKeyListening`。
- 未修改原因：当前产品调用关系排除了错误正式事件；将状态键扩展为 device+key 只会修复没有实际调用场景的理论通用模式，低于门槛。
- 验证与当前 diff：核对 native 参数分支、生产分组启动命令和测试器纯 test 命令；本项无代码 diff。
- 风险、遗留事项和重新打开条件：未来若新增“不带 `--device` 且启用正式手势”的调用方，或设备日志出现手势归属错误，以调用关系变化重新打开。

### RH-019 — ROOT 启动命令会与后台 shell 竞速删除临时脚本

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/CoreLauncher.kt + buildLaunchCommand(ROOT) + 并发/启动可靠性 + 以 sh script 后台启动后父 shell 立即 rm 导致子进程打开脚本前文件可能消失`
- 状态：`fixed`
- 证据与根因：ROOT 分支生成包含 `app_process` 参数的临时脚本，返回命令 `sh <script> > log 2>&1 & rm -f <script>`。shell 的异步 list 在后台命令完成前继续执行后一个命令；父 shell 可以在后台子进程打开脚本前完成 unlink，随后 `sh` 以“文件不存在”退出。该命令由 `CoreLauncher.launch` 的 ROOT 路径直接执行，结果是已发送启动命令但 Core 不响应，现有 5 秒 ping 重试只能报告失败，无法恢复被删脚本。
- 涉及文件和符号：`CoreLauncher.buildLaunchCommand` ROOT 分支；调用方 `CoreLauncher.launch`。
- 预期不变量：ROOT 模式仍用同一 Dex、`vflow_shell_exec`、参数、日志和后台进程；临时脚本必须在子 shell 已成功打开后再删除，启动成功后不残留；Shizuku 和 fallback 命令不变。
- 修改内容：新增一个包内纯字符串 helper，生成“子 shell 先 `rm -f "$0"`，再执行原命令”的脚本；ROOT 分支用它写临时脚本，父 shell 命令只负责后台启动并将脚本/日志路径用现有 shell quoting 包裹，不再并发执行 `rm`。新增真实 `sh` 回归测试，脚本路径含空格，自删后继续写 marker，并断言退出码、marker 内容和脚本不残留。
- 为什么不构成功能变更：只消除现有启动命令的调度竞态，ROOT Core 的能力、权限、参数、协议与成功路径均不变。
- 修复前验证：首个测试版本还使用当前 app unit test 编译目标不提供的 `Files.writeString/readString`，与 helper 缺失一起编译失败；在写生产代码前改用 Kotlin `File` API并重跑，聚焦测试仅以 `buildSelfDeletingShellScript` unresolved reference 失败，得到有效红灯。
- 修复后验证：固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.services.CoreLauncherScriptTest` 成功（4s）；随后完整 `:app:testDebugUnitTest` 成功（1s，test task 实际执行）；`git diff --check` 通过，自动依赖的 `core:buildDex` 未改变 tracked `vFlowCore.dex` 或版本文件。
- 当前 diff 摘要：`CoreLauncher.kt` 新增 7 行脚本 helper，并以 12 行自删脚本构造替代 9 行父 shell 并发删除逻辑；新增 31 行 JVM shell 回归测试。
- 风险与重新打开条件：若 Android `/system/bin/sh` 在打开脚本后不能继续读取已 unlink 文件，以设备启动日志重新打开；Unix 文件描述符语义和 JVM shell 回归测试已覆盖该假设。

### RH-020 — 并行工作流交互请求共享单一 deferred 导致结果串线和挂起

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/ExecutionUIService.kt + inputCompletable/startActivityAndAwaitResult + 并发/状态隔离 + 每个请求覆盖同一静态 deferred 且 OverlayUIActivity 无请求标识地完成当前全局值`
- 状态：`fixed`
- 证据与根因：`WorkflowExecutor` 明确支持 `ALLOW_PARALLEL`，每个执行实例创建独立 `ExecutionUIService`；但 `startActivityAndAwaitResult` 每次都把新 deferred 写入 companion 单一字段。第二个请求会使第一个执行仍 await 已不可达的 deferred；任一 `OverlayUIActivity` 的图片、MediaProjection、完成或取消回调都只读取当时的全局字段，因此还会把较早 Activity 的结果交给较晚工作流。
- 涉及文件和符号：`ExecutionUIService.inputCompletable`、`startActivityAndAwaitResult`；`OverlayUIActivity` 的 ActivityResult 回调、`complete`、`cancel`、`finishWithError`；并行契约 `WorkflowExecutor.execute`。
- 预期不变量：每个交互 Intent 只完成创建它的工作流请求；两个并发请求可按任意顺序完成而不覆盖或串线；完成/取消后移除对应 pending 状态；现有请求类型、UI、返回值和启动回退流程不变。
- 修改内容：以 `ConcurrentHashMap` 保存 UUID→deferred；每个交互 Intent 携带内部 `execution_ui_request_id`，Activity 的所有结果/取消/错误路径按自身 Intent ID 原子移除并完成对应 deferred。deferred 因调用方取消或其他原因完成时再以 key+value 条件清理，避免晚到结果和新值误删。图片与 MediaProjection 回调复用同一完成入口；新增稳定 requestId 纯 JVM 测试覆盖乱序完成和取消后的晚到结果。
- 为什么不构成功能变更：只把既有结果路由回原调用方，恢复并行执行已经承诺的状态隔离；不新增交互、参数、公开 API 或业务规则。
- 修复前验证：固定环境聚焦 `ExecutionUIServiceTest` 在注册/完成 API 不存在时以六处 unresolved reference 编译失败，确认测试先红；静态调用图证实所有 Activity 回调都只访问同一全局字段。
- 修复后验证：同一聚焦测试成功（4s），包含现有 quick-view 测试与新增两个隔离测试；完整 `:app:testDebugUnitTest` 成功（1s，test task 实际执行）；`rg` 确认生产代码无 `inputCompletable` 残留且三个统一完成路径均按 request ID 路由；`git diff --check` 通过，tracked Core DEX/版本文件无变化。编译仅报告本批之前已存在的 `Bundle.get` 与 `getSerializableExtra` deprecated warning。
- 当前 diff 摘要：`ExecutionUIService` 以约 21 行请求映射/ID 注册替代单一字段；`OverlayUIActivity` 将两个 launcher 和三个完成路径统一到 ID 路由；`ExecutionUIServiceTest` 新增 25 行两项回归测试。
- 风险与重新打开条件：进程死亡仍会同时终止 workflow coroutine 和内存映射，与现状相同；若设备测试显示系统重建 Activity 时丢失原 Intent extra，以生命周期日志重新打开。

### RH-021 — IME 将完整输入载荷写入系统日志和崩溃缓冲区

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/VFlowIME.kt + inputReceiver/inputText + 可诊断性/敏感信息 + 将可逆 Base64 与提交原文直接写入系统日志且默认进入最近 200 条崩溃缓冲区`
- 状态：`fixed`
- 证据与根因：`VFlowImeManager.inputText` 将工作流输入编码为 Base64 后通过广播交给 IME；接收端在解码失败时记录完整 Base64，并在提交成功前记录完整明文。`DebugLogger.d/e` 总是调用 Android system log，且 `recordLog` 无论调试开关是否开启都会把消息加入最多 200 条的 `crashBuffer`；Base64 可逆，因此两条路径都可能把密码、令牌或其他任意输入内容带入日志与崩溃诊断。
- 涉及文件和符号：`VFlowIME.inputReceiver.onReceive`、`VFlowIME.inputText`；日志持久路径 `DebugLogger.d/e`、`recordLog`、`getRecentLogsForCrash`。
- 预期不变量：输入内容、Base64 解码、commitText、编辑器动作和按键派发完全不变；日志仍能说明失败阶段、载荷规模与 key action，但不得包含载荷本身。
- 修改内容：仅把 Base64 解码失败日志和提交日志中的完整载荷替换为字符数摘要；保留异常堆栈与 key action，不引入 helper、开关或新分支。
- 为什么不构成功能变更：只收敛诊断字段，不改变输入能力、广播协议、权限、交互、公开 API 或数据格式。
- 修复前验证：静态调用链确认 `VFlowImeManager` 发送可逆 Base64、IME 成功后持有明文，且两条日志的载荷在调试开关关闭时仍进入 system log 和 `crashBuffer`；该改动仅替换两条无分支日志字段，适用 TDD skill 的单行例外，未为字符串字面量引入生产 helper。
- 修复后验证：静态否定断言确认生产代码不再插值 `base64Text`/`text` 本身，正向断言确认保留两个 `length` 摘要及 key action；固定环境 `:app:testDebugUnitTest` 成功（4s），其中 `:app:compileDebugKotlin` 与 test task 实际执行；`git diff --check` 通过，tracked Core DEX/版本文件无变化。
- 当前 diff 摘要：`VFlowIME.kt` 仅修改 2 条日志消息，不改任何控制流。
- 风险与重新打开条件：长度仍可能透露粗粒度信息，但保留该字段对诊断截断/异常载荷有用且不包含内容；若未来日志规范要求连长度也隐藏，以明确规则重新打开。

### RH-022 — App Root shell 顺序读取 stdout/stderr 可永久死锁

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/ShellManager.kt + executeRootCommand + 并发/资源流 + 交互 su 进程先读完 stdout 再读 stderr导致写满 stderr 的命令互相等待`
- 状态：`fixed`
- 证据与根因：`ShellManager.executeRootCommand` 向持久到本次调用结束的交互 su shell 写入命令与 `exit`，随后在同一线程依次执行 `stdout.readText()`、`stderr.readText()`，最后才 `waitFor()`。若命令在关闭 stdout 前写入超过 OS 管道容量的 stderr，子进程阻塞等待父进程排空 stderr，而父进程阻塞等待 stdout EOF；Root 模式的所有 `execShellCommandWithResult` 调用都经过该路径。RH-004 已在独立 core 模块用真实 1 MiB stderr 测试证明相同管道模式，但 app 不依赖 core JVM 模块，当前实现仍未修复。
- 涉及文件和符号：`ShellManager.execShellCommandWithResult`、`executeRootCommand`、`createRootShellProcess`。
- 预期不变量：Root shell 启动参数、发送的命令、exitCode、success 与“成功优先 stdout、失败优先 stderr”的输出规则不变；只并发排空两个有限容量管道。
- 修改内容：用真实 `sh` 交互进程和 1 MiB stderr 建立回归测试；将交互进程执行提取为包内 suspend helper，以现有协程 IO 调度并发读取两条流，Root 私有入口继续创建 su 进程与记录异常。没有新增线程池、超时或结果类型。
- 为什么不构成功能变更：不改变 shell 权限模式、命令语言或结果协议，只保证既有调用在大错误输出下能够完成。
- 修复前验证：固定环境聚焦 `ShellManagerProcessTest` 在 helper 不存在时仅以 `executeInteractiveShellCommand` unresolved reference 编译失败，确认测试先红；相同测试中的 Python 子进程设置 3 秒 alarm，避免旧死锁模式无限占用测试。
- 修复后验证：同一聚焦测试成功（4s），真实命令向 stderr 写入 1 MiB 后正常返回 exitCode 0、success=true 和既有 `Success` 输出；随后完整 `:app:testDebugUnitTest` 成功（1s，test task 实际执行）；`git diff --check` 通过，tracked `vFlowCore.dex`/版本文件无变化。
- 当前 diff 摘要：`ShellManager.kt` 以约 34 行协程并发排流 helper 替代原 35 行顺序读取实现；新增 22 行 app JVM 回归测试。
- 风险与重新打开条件：本次不新增任意命令超时或取消时销毁进程的语义；若后续出现取消后的 su 子进程残留证据，以不同生命周期指纹重新打开。

### RH-023 — Shizuku 用户服务顺序读取 stdout/stderr 可永久死锁

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/ShizukuUserService.kt + execWithStructuredResult + 并发/资源流 + sh -c 子进程先读完 stdout 再读 stderr导致写满 stderr 的命令互相等待`
- 状态：`fixed`
- 证据与根因：`ShizukuUserService.execWithStructuredResult` 以 `ProcessBuilder("sh", "-c", command)` 启动任意用户命令，随后同步 `readStream(stdout)`、`readStream(stderr)`，最后 `waitFor()`；其有限管道死锁条件与 RH-004/RH-022 相同。该 Binder 方法是 `ShellManager.executeShizukuCommand` 的唯一结构化命令后端，卡住后调用工作流会永久等待 Binder 返回。
- 涉及文件和符号：`ShizukuUserService.execWithStructuredResult`、`readStream`；调用方 `ShellManager.executeShizukuCommand`。
- 预期不变量：`sh -c` 参数、逐行读取规则、exitCode、success，以及成功/失败文案和 stderr 优先规则不变；只并发排空 stdout/stderr。
- 修改内容：新增直接 `sh -c` 大 stderr 测试；从 RH-022 已验证的交互 helper 中提取共享 `ProcessOutput`/`awaitProcessOutput`，Root 和 Shizuku 均复用。Shizuku 的同步 Binder 方法以 `runBlocking` 等待 IO dispatcher 上的两个读任务，继续把原 `readStream` 作为读取器以保留逐行格式和异常文本。
- 为什么不构成功能变更：不改变命令、权限、Binder/AIDL 或输出格式，只移除会阻止原请求完成的管道等待环。
- 修复前验证：新增测试后，固定环境聚焦 `ShellManagerProcessTest` 仅因 `awaitProcessOutput` unresolved reference 编译失败，确认新测试先红；测试直接启动 `sh -c` 并由子进程 3 秒 alarm 限制旧模式的阻塞。
- 修复后验证：同一聚焦测试类成功（3s），两条真实进程测试分别覆盖交互 Root 形态和直接 Shizuku 形态，直接进程完整读取 1,048,576 字符 stderr；完整 `:app:testDebugUnitTest` 成功（1s，test task 实际执行）；`git diff --check` 通过，tracked Core DEX/版本文件无变化。
- 当前 diff 摘要：`ShellManager.kt` 将并发排流整理为 16 行共享 helper；`ShizukuUserService.kt` 以 7 行共享等待替换 7 行顺序读取/等待；现有测试文件新增 16 行直接进程用例。
- 风险与重新打开条件：命令本身无限运行仍会无限等待，这是既有任意 shell 语义；只有出现取消/超时产品契约或残留进程证据时按新指纹处理。

### RH-024 — Shizuku 用户服务将完整任意命令写入日志

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/ShizukuUserService.kt + execWithStructuredResult + 可诊断性/敏感信息 + 执行前两次记录完整 shell 命令且默认进入 system log 与崩溃缓冲区`
- 状态：`fixed`
- 证据与根因：`ShellCommandModule` 明确允许用户提交任意命令，`VFlowImeManager` 还会把待输入文本的可逆 Base64 拼进 `am broadcast` 命令；Shizuku 后端在 null 检查前和启动进程前分别把完整 `command` 传给 `DebugLogger.d`。该 logger 无条件写 Android system log，并无条件保留最近 200 条到崩溃缓冲区，因此命令中的密码、令牌、文本和路径参数会被复制到诊断数据；Root 后端没有对应完整命令日志。
- 涉及文件和符号：`ShizukuUserService.execWithStructuredResult`；生产输入方 `ShellCommandModule.execute`、`VFlowImeManager.inputText`；日志路径 `DebugLogger.d/recordLog`。
- 预期不变量：命令验证、`sh -c` 执行、输出、异常与 Binder 结果不变；日志仍记录请求和开始阶段及命令规模，但不得包含命令内容。
- 修改内容：仅把两条完整命令日志替换为字符数摘要，不增加 helper、控制流或开关。
- 为什么不构成功能变更：只减少诊断字段，不改变任意 shell 能力、输入协议、权限或结果格式。
- 修复前验证：静态调用链确认任意命令和 IME Base64 都到达 Shizuku Binder，且两条完整命令日志无条件进入 system log/`crashBuffer`；该改动仅替换两条无分支日志字段，适用 TDD skill 的单行例外。
- 修复后验证：静态否定断言确认两种 `$command` 完整插值均消失，正向断言确认请求/开始阶段都保留 `length`；固定环境 `:app:testDebugUnitTest` 成功（3s），`:app:compileDebugKotlin` 与 test task 实际执行；`git diff --check` 通过，tracked Core DEX/版本文件无变化。
- 当前 diff 摘要：`ShizukuUserService.kt` 仅修改 2 条日志消息，不改命令执行控制流。
- 风险与重新打开条件：长度保留粗粒度信息以区分空命令和异常大请求；若未来日志规范禁止该元数据，以明确规则重新打开。

### RH-025 — UiInspector 销毁时一次 removeView 异常会跳过其余 overlay 清理

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/UiInspectorService.kt + onDestroy/cleanupViews + 生命周期/资源释放 + 三个 removeView 共用单一 try导致首个未附着视图异常后其余 overlay 留存`
- 状态：`fixed`
- 证据与根因：`createFloatIcon` 和 `createSelectionFrame` 在 `addView` 失败时吞掉异常但保留非空字段；`onDestroy` 随后把 coordinate、icon、frame 三次 `removeView` 放在同一 try 中，任一个未附着字段触发 `IllegalArgumentException` 后，后续移除均被跳过。类内已有 `cleanupViews()`，恰好按相同顺序对每个视图独立 try/catch 并清空三个引用，`setupViews` 已把它作为重建前的规范清理入口。
- 涉及文件和符号：`UiInspectorService.createFloatIcon`、`createSelectionFrame`、`cleanupViews`、`onDestroy`。
- 预期不变量：服务关闭时仍移除相同三个 overlay，保留 inspect callback 移除和关闭 Toast；单个视图未附着或已移除时不影响其他视图清理。
- 修改内容：`onDestroy` 保留 callback 清理，直接调用现有 `cleanupViews()` 替换重复的单一 try 块；销毁与重建现在共用同一逐视图异常隔离路径。
- 为什么不构成功能变更：只让既有销毁清理覆盖部分创建/部分移除状态，不改检查器 UI、选择、复制或插入流程。
- 修复前验证：确定性控制流核对 `addView` 失败仍保留字段，而单一 try 的首个 `removeView` 异常会跳出后续语句；类内 `cleanupViews` 已提供逐项处理。该生产改动是用一次现有调用替换重复清理块，不新增分支，适用 TDD skill 的单行例外。
- 修复后验证：静态输出确认 `onDestroy` 先移除 inspect callback、再调用 `cleanupViews` 且无重复 remove 块；固定环境 `:app:testDebugUnitTest` 成功（3s），`:app:compileDebugKotlin` 与 test task 实际执行；仅报告该文件此前已有的 LocalBroadcastManager/Display/isChecked deprecated warning；`git diff --check` 通过，tracked Core DEX/版本文件无变化。
- 当前 diff 摘要：`UiInspectorService.onDestroy` 以 1 行现有 helper 调用替代 6 行重复 try/remove 逻辑。
- 风险与重新打开条件：系统 WindowManager 自身在进程退出时也会回收窗口；本修复处理服务仍在同一进程内关闭/重启的泄漏。若出现对话框窗口残留，则按独立 dialog 生命周期指纹重新打开。

### RH-026 — UI Inspector 将含控件文本的完整 GKD selector 写入日志

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/UiInspectorService.kt + generateGkdSelector + 可诊断性/敏感信息 + selector 拼入控件 text/desc 后完整写入 system log 与崩溃缓冲区`
- 状态：`fixed`
- 证据与根因：`buildConciseNodeSelector` 会把长度不超过 30 的 `AccessibilityNodeInfo.text` 和 `contentDescription` 原样转义后放入 selector，`generateGkdSelector` 随后用 `DebugLogger.d` 记录完整结果。该 logger 无条件写 system log，并无条件把最近 200 条保留到崩溃缓冲区；检查器可用于任意应用界面，因此 selector 可能复制账号、消息或其他 UI 内容。返回 selector 仍会按用户明确操作展示、复制或插入，本项只涉及后台诊断副本。
- 涉及文件和符号：`UiInspectorService.buildConciseNodeSelector`、`generateGkdSelector`；日志路径 `DebugLogger.d/recordLog`。
- 预期不变量：selector 生成、显示、复制与工作流插入值完全不变；开始/完成日志仍存在，但完成日志只记录 selector 长度。
- 修改内容：把一条完整 selector 日志替换为字符数摘要；生成结果本身不变。
- 为什么不构成功能变更：仅收敛诊断字段，不改变检查器产物、UI、广播或工作流数据。
- 修复前验证：静态调用链确认 `text`/`desc` 进入 selector 后被完整记录，且 `DebugLogger` 无条件进入 system log/`crashBuffer`；该改动只替换一条无分支日志字段，适用 TDD skill 的单行例外。
- 修复后验证：静态否定断言确认 `$result` 完整插值消失，正向断言确认完成阶段保留 `length`；固定环境 `:app:testDebugUnitTest` 成功（3s），`:app:compileDebugKotlin` 与 test task 实际执行；仅报告 RH-025 已记录的既有 deprecated warning；`git diff --check` 通过，tracked Core DEX/版本文件无变化。
- 当前 diff 摘要：`UiInspectorService.generateGkdSelector` 仅修改 1 条日志消息。
- 风险与重新打开条件：长度仍可用于诊断异常 selector 规模；若未来启用专门且用户明确授权的敏感诊断通道，再以新契约评估是否允许内容采样。

### RH-027 — 指针 overlay 在每次 onDraw 分配 RectF

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/ScreenOperationPointerOverlay.kt + PointerView.onDraw + 性能/多余分配 + 动画绘制热路径每帧构造新的 RectF`
- 状态：`fixed`
- 证据与根因：现有 `:app:lintDebug` 报告以 `DrawAllocation` 精确定位 `onDraw` 中传给 `canvas.drawBitmap` 的 `RectF(...)`；PointerView 的移动、press、release、pulse 都通过 ValueAnimator 在多个帧调用 `invalidate()`，因此不是无调用场景的理论分配，而是每个动画帧一次短命对象。
- 涉及文件和符号：`ScreenOperationPointerOverlay.PointerView.onDraw` 及其四条动画 invalidation 路径。
- 预期不变量：bitmap、目标边界、热点、缩放、Paint 和所有动画时序不变；同一 View 只复用一个仅在主线程绘制时更新的 RectF。
- 修改内容：在 PointerView 中预分配一个 RectF，`onDraw` 每帧调用 `set` 后传给现有 `drawBitmap`；不缓存坐标、不改绘制计算。
- 为什么不构成功能变更：仅消除 lint 已证明的逐帧临时对象，不改变视觉结果或产品交互。
- 修复前验证：固定环境新鲜 `:app:lintDebug` 成功（1m25s）并稳定在 `ScreenOperationPointerOverlay.kt` 的 inline `RectF(...)` 报告 `DrawAllocation`；这是直接针对生产热路径的自动化红灯，无需为 Android Canvas 引入 Robolectric 依赖。
- 修复后验证：同一 `:app:lintDebug` 成功（1m21s），报告中该文件 `DrawAllocation` 无匹配；仅余 `ObsoleteSdkInt` 纯冗余分支警告，低于修复门槛。完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）；`git diff --check` 通过，tracked Core DEX/版本文件无变化。
- 当前 diff 摘要：`PointerView` 新增 1 个 RectF 字段，`onDraw` 新增 1 次 `set` 并用该字段替换逐帧构造表达式。
- 风险与重新打开条件：View 绘制和动画均在主线程，复用矩形没有并发写入；若未来引入异步渲染路径，以线程模型变化重新打开。

### RH-028 — 取消旧指针动画仍执行完成动作并污染新操作状态

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/ScreenOperationPointerOverlay.kt + movePointer + 并发/动画状态 + cancel 后 doOnEnd 仍设置旧目标并执行旧 onEnd/scheduleHide`
- 状态：`fixed`
- 证据与根因：每个新操作进入 `movePointer` 时先 `moveAnimator?.cancel()`；Android 官方 [`Animator.cancel()` 契约](https://developer.android.com/reference/android/animation/Animator#cancel()) 明确按顺序发送 `onAnimationCancel` 后仍发送 `onAnimationEnd`。当前只注册 `doOnEnd`，所以被新操作取消的旧动画仍把指针跳到旧 target 并调用旧 `onEnd`。旧 swipe/click 的完成动作可在 `showPress` 已清除旧 hideRunnable 之后重新 `scheduleHide`，随后字段被新 hideRunnable 覆盖而旧 callback 无法移除，导致 overlay 在新动画/按压期间被旧任务移除。
- 涉及文件和符号：`ScreenOperationPointerOverlay.movePointer`、`showPress`、`scheduleHide`、`removeOverlay`。
- 预期不变量：自然结束的动画继续设置 target 并执行相同 onEnd；取消只停止旧视觉过渡，不得执行旧完成动作、跳旧坐标或排旧隐藏任务；实际屏幕操作、动画参数和延迟不变。
- 修改内容：为最小完成门控补充“已取消跳过、未取消执行”测试；移动动画登记局部 cancelled 标志和 AndroidX `doOnCancel`，现有 `doOnEnd` 仅通过门控执行原完成块。
- 为什么不构成功能变更：修复多个既有指针通知重叠时的陈旧回调，不新增动画、设置或交互，只恢复每个操作对自身状态的隔离。
- 修复前验证：官方 Animator API 文档明确确认取消后仍依次发送 cancel/end；新增两项门控测试后，固定环境聚焦测试仅因 `runIfAnimationCompleted` unresolved reference 编译失败，确认测试先红。
- 修复后验证：同一聚焦测试成功（3s），覆盖取消与自然结束；静态输出确认 `doOnCancel` 先登记取消标志、`doOnEnd` 的旧 target/onEnd 块全部位于门控内；完整 `:app:testDebugUnitTest` 成功（1s，test task 实际执行）；`git diff --check` 通过，tracked Core DEX/版本文件无变化。
- 当前 diff 摘要：`ScreenOperationPointerOverlay.kt` 新增 3 行门控 helper、1 个 cancel import 和约 6 行局部取消守卫；新增 24 行 JVM 测试。
- 风险与重新打开条件：依赖 Android 明确保证 cancel→cancel callback→end callback；若未来替换为不遵循 Animator 契约的自定义动画器，以实现变化重新打开。

### RH-029 — VoiceTrigger 在 API 29 无条件传入 API 30 的 microphone FGS 类型

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/VoiceTriggerService.kt + startForegroundSafely + 兼容性/服务启动 + minSdk29 上无条件使用 API30 ServiceInfo.FOREGROUND_SERVICE_TYPE_MICROPHONE`
- 状态：`fixed`
- 证据与根因：项目 `minSdk=29`，新鲜 `:app:lintDebug` 在该字段报告 `InlinedApi`，明确指出 `FOREGROUND_SERVICE_TYPE_MICROPHONE` 要求 API 30；`startForegroundSafely` 无版本分支地把它交给 `ServiceCompat.startForeground`。当前 catch 会记录失败并 `stopSelf()`，因此 API 29 对不支持类型位的拒绝会让已有语音触发服务直接停止；API 29 已支持三参数 startForeground，但不存在 microphone 类型语义。
- 涉及文件和符号：`VoiceTriggerService.startForegroundSafely`；构建契约 `app/build.gradle.kts defaultConfig.minSdk`。
- 预期不变量：API 30+ 继续声明 microphone 类型；API 29 以该版本支持的 `FOREGROUND_SERVICE_TYPE_NONE` 启动同一前台服务，通知、录音权限检查和语音识别流程不变。
- 修改内容：为 SDK 29/30 类型选择补纯 JVM 测试；新增包内函数选择 0 或现有 microphone 常量，调用点只替换最后一个参数。函数以窄范围 `SuppressLint("InlinedApi")` 标注其参数化版本守卫，未抑制调用文件或其他 API 检查。
- 为什么不构成功能变更：不新增语音能力或权限，只避免把未来 API 的类型位传给最低支持版本；30+ 行为完全不变。
- 修复前验证：新增测试后固定环境聚焦执行，仅因 `voiceTriggerForegroundServiceType` unresolved reference 编译失败，确认先红；fresh lint 已明确报告 API 30 字段在 minSdk 29 无守卫使用。
- 修复后验证：聚焦测试成功（3s），覆盖 API 29 返回 0、API 30 返回 microphone；固定环境 `:app:lintDebug` 成功（1m19s），该文件 `InlinedApi` 无匹配，仅余两个低于门槛的 `ObsoleteSdkInt`；完整 `:app:testDebugUnitTest` 成功（1s，test task 实际执行）；`git diff --check` 通过，tracked Core DEX/版本文件无变化。
- 当前 diff 摘要：`VoiceTriggerService.kt` 新增 8 行 SDK 类型选择并替换 1 个参数；新增 20 行 JVM 测试。
- 风险与重新打开条件：API 29 无 microphone 类型可声明，0 是平台兼容值；若后续 minSdk 升至 30，可删除分支作为纯清理，但不需提前改。

### RH-030 — IME 外部广播允许任意发送方向当前输入连接注入内容

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/VFlowIME.kt + inputReceiver/onCreate + 安全/信任边界 + exported 动态 receiver 无发送方认证即可 commitText 和派发 Enter/Tab`
- 状态：`deferred`
- 证据与根因：IME 激活时以 `RECEIVER_EXPORTED` 注册全局 action，接收端没有权限或调用方校验，随后可对当前其他应用的 `InputConnection` 提交文字并发送 Enter/Tab；任何应用都能构造同名广播。与此同时这不是可直接关闭的意外入口：`VFlowImeManager` 的唯一生产路径通过 Root/Shizuku 执行 `am broadcast`，依赖 shell/root 跨 UID 送达动态 receiver。
- 涉及文件和符号：`VFlowIME.onCreate/inputReceiver/inputText`；调用方 `VFlowImeManager.inputText`、`ShellManager.execShellCommand`。
- 未修改原因：改为 `RECEIVER_NOT_EXPORTED` 或应用签名权限会阻断现有 shell 调用；Android 29～33 缺少与新版本同等的公开可靠发送 UID API，而 shell/root 经 `am` 的实际 UID/权限矩阵需要设备验证。仅加可伪造 extra 或包名不构成认证。
- 验证与当前 diff：静态核对 receiver flag、无权限注册、全部发送方与 InputConnection 操作；RH-021/RH-024 已消除该链的日志载荷副本，本项无权限代码 diff。
- 风险、遗留事项和重新打开条件：恶意应用在 vFlow IME 为当前输入法时可注入文本/按键。产品定义受认证的 app↔shell↔IME 通道，或具备 API 29～36 的 sender UID/permission 设备矩阵后重新打开。

### RH-031 — 开机自动启动用普通 startService 拉起 CoreManagementService

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/BootReceiver.kt + onReceive core auto-start + 后台执行/服务启动 + BOOT_COMPLETED 中在异步 FGS 尚未就绪时调用普通 startService`
- 状态：`deferred`
- 证据与根因：BootReceiver 先调用 `startForegroundService(TriggerService)`，紧接着对不进入前台的 `CoreManagementService` 调用普通 `startService`。Android 官方 [后台执行限制](https://developer.android.com/about/versions/oreo/background) 说明后台应用创建服务应使用 foreground service；`startService` 在不允许创建后台服务时会抛 `IllegalStateException`。BOOT_COMPLETED 是启动前台服务的豁免，但 TriggerService 的 `onCreate/startForeground` 与下一行普通启动异步竞速，且 CoreManagementService 自身从不调用 `startForeground`。
- 涉及文件和符号：`BootReceiver.onReceive`、`TriggerService.onCreate`、`CoreManagementService` 生命周期。
- 未修改原因：直接改成 `startForegroundService(CoreManagementService)` 会因该 Service 未及时 `startForeground` 触发另一类系统失败，并新增通知语义；改由 TriggerService、JobScheduler/WorkManager 或 receiver `goAsync` 承担启动需要重新定义后台生命周期、超时与失败通知，不是小补丁。
- 验证与当前 diff：核对 target/min SDK、两个 Service 实现和官方限制/BOOT 豁免；当前无设备 boot log 能决定最佳迁移路径，本项无代码 diff。
- 风险、遗留事项和重新打开条件：冷启动开机时 Core 自动启动可能抛异常或丢失。出现 Android 29～36 boot 设备日志，或产品明确选择前台通知、TriggerService 内部派发或调度任务方案后重新打开。

### RH-032 — Core 启动/重启入口未序列化且停止结果不代表实际退出

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/{CoreManagementService.kt,CoreLauncher.kt,CoreManager.kt} + launch/stop/restart + 并发/状态一致性 + 多入口独立协程可同时启动且 stop 恒 true/forceRestart 不确认退出`
- 状态：`deferred`
- 证据与根因：CoreManagementService 为每个 start/restart Intent 启动独立协程并绕过 CoreManager；Boot、MainActivity、Bridge connect/restart 与 TriggerService watcher 都能发起请求。`CoreLauncher.launch` 没有互斥，两个调用可同时在 ping=false 后部署并启动，ROOT 临时脚本名还只用毫秒时间；`stop` 无论 shutdown 是否送达都返回 true，forceRestart 在旧 Core 仍响应时只再等待 1 秒后继续启动新进程。
- 涉及文件和符号：`CoreManagementService.onStartCommand`、`CoreLauncher.launch/stop/restart`、`CoreManager.ensureStarted/stop` 及上述调用方。
- 未修改原因：需要定义 start、stop、restart、自动恢复同时到达时的优先级、合并/取消规则和“停止成功”契约；仅加 Mutex 会把冲突请求排队但可能在一次 restart 后再次 restart，返回 shutdownSent 又会破坏幂等停止。安全修复已扩展到生命周期状态机与设备进程验证。
- 验证与当前 diff：静态调用图和状态转换核对；RH-019 已修复单次 ROOT 脚本自删竞态，但未声称串行化跨请求。本项无代码 diff。
- 风险、遗留事项和重新打开条件：并发入口可生成重复 Core、端口冲突或错误状态。出现可重复日志/测试，或产品确定操作优先级和幂等契约后重新打开。

### RH-033 — 并行执行共用固定进度通知 ID 和全局取消

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/ExecutionNotificationManager.kt + NOTIFICATION_ID/updateState/cancelNotification + 并发/用户状态 + ALLOW_PARALLEL 执行互相覆盖且任一结束后取消另一执行通知`
- 状态：`deferred`
- 证据与根因：WorkflowExecutor 明确支持不同工作流及同一工作流 `ALLOW_PARALLEL`，但所有 Running/Completed/Cancelled 状态都 notify 固定 ID 1998；每个执行 finally 等 3 秒后又全局 cancel 同一 ID。因此较早执行的完成状态会覆盖仍运行的状态，随后可移除另一执行的通知。Android 16 stop action 只携带 workflowId，对同一工作流的并行实例也没有单实例语义。
- 涉及文件和符号：`ExecutionNotificationManager.NOTIFICATION_ID/updateState/cancelNotification`、`WorkflowExecutor.execute` finally、`WorkflowActionReceiver`。
- 未修改原因：文件注释明确选择固定 ID，设置文案也是单数“执行进度通知”；改为每实例通知、每工作流聚合或一个全局摘要都会改变可见通知数量、完成展示和停止按钮语义。没有证据能在三个合理 UX 中确定既有意图。
- 验证与当前 diff：核对 ALLOW_PARALLEL 注册/注销、全部 notify/cancel 调用和 PendingIntent key；RH-020 只修交互结果隔离，本项无通知代码 diff。
- 风险、遗留事项和重新打开条件：并行执行期间通知可能错名、错进度或提前消失。产品明确“每实例/每工作流/全局聚合”方案及停止按钮范围后重新打开。

### RH-034 — 无调用旧截图 Bridge wrapper 使用不存在的方法名

- 指纹：`app/core + app/src/main/java/com/chaomixian/vflow/services/VFlowCoreBridge.kt + captureScreen + 死代码/协议漂移 + 发送 screenshot.capture 而 worker 只处理 captureScreen`
- 状态：`rejected`
- 证据与根因：无参数 `captureScreen()` 构造 method=`capture`，core screenshot wrapper 和正在使用的 `captureScreenEx` 均使用 `captureScreen`；全仓调用搜索只命中该定义，没有生产或测试调用方。
- 未修改原因：当前不存在实际故障路径；改名是没有调用场景的理论修复，删除 public object 方法又可能改变未在仓库内可见的 API。两者都不满足收益高于风险的门槛。
- 验证与当前 diff：核对 Bridge 两个方法、core handler switch 与全仓调用；本项无代码 diff。
- 风险、遗留事项和重新打开条件：若新增/发现调用方、API 测试或失败日志，以调用关系新证据重新打开并优先迁移至已工作的扩展 wrapper。

### RH-035 — 工作流 WakeLock 无超时但持续时长属于显式产品设置

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/WorkflowExecutionWakeLockManager.kt + acquireIfEnabled + 资源/电量 + acquire() 无 timeout 且 map 先 contains 后 put`
- 状态：`deferred`
- 证据与根因：fresh lint 报告 `WakelockTimeout`；每次执行在用户开启“工作流期间保持设备唤醒”后获取 PARTIAL_WAKE_LOCK。另一方面 workflow 的 `maxExecutionTime` 可为空，业务允许长任务；每个 executionInstanceId 是 workflowId+UUID，release 位于 `NonCancellable` finally，进程死亡时系统也释放锁。contains/put 的重复 key 竞态在现有 UUID 生产路径不可达。
- 涉及文件和符号：`WorkflowExecutionWakeLockManager.acquireIfEnabled/release`、`WorkflowExecutor.execute` 获取与 finally。
- 未修改原因：任意 10 分钟等超时会静默改变用户显式选择和合法长工作流；按 maxExecutionTime 设置也无法覆盖无上限流程。引入续租/前台服务或最大时长属于产品资源规则变更，不能为消除 lint 警告猜测。
- 验证与当前 diff：核对 lint、唯一 ID 生成、所有 acquire/release 调用及 finally；本项无代码 diff。
- 风险、遗留事项和重新打开条件：若执行 finally 因进程外异常未运行，锁持续到进程死亡；出现实际电量/持锁时间数据，或产品规定最大保持时间后重新打开。

### RH-036 — PermissionGuardian 外层恢复异常导致 scope 取消目前只有泛化推测

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/PermissionGuardianService.kt + checkAndGrantPermissions/serviceScope + 协程生命周期 + Job 父作用域下 recoverEligibleWorkflows 异常位于 per-permission catch 外`
- 状态：`rejected`
- 证据与根因：若最后的 `WorkflowPermissionRecovery.recoverEligibleWorkflows` 抛出，普通 Job 的子失败会取消父 scope，使后续 onStart 无法重新 launch；但沿调用链检查后，模块加载逐模块捕获，工作流 JSON 逐记录/全局捕获，SharedPreferences apply 异步，当前没有可重复异常、设备日志或失败测试。剩余触发条件主要是泛化 I/O/OOM/厂商异常。
- 涉及文件和符号：`PermissionGuardianService.serviceScope/startGuard/checkAndGrantPermissions`、`WorkflowPermissionRecovery.recoverEligibleWorkflows`、`ModuleManager.loadModules`、`WorkflowManager.getAllWorkflows/saveWorkflow`。
- 未修改原因：在缺少真实失败源时改 SupervisorJob 或额外 catch 只增加防御分支，且不能证明应继续轮询还是停止避免重复数据写入；低于修复门槛。
- 验证与当前 diff：逐段核对恢复链内部异常隔离；本项无代码 diff。
- 风险、遗留事项和重新打开条件：若日志出现 guard coroutine 因 recovery 异常终止，或可注入 recoverer 测试证明重启策略，以该新证据重新打开。

### RH-037 — UiInspector 的 accessibility overlay 失败回退被内部 catch 吞掉

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/UiInspectorService.kt + tryCreateWith/createFloatIcon/createSelectionFrame + 错误处理/回退 + addView 异常被内部吞掉使 tryCreateWith 仍返回 true`
- 状态：`deferred`
- 证据与根因：`setupViews` 明确在 accessibility overlay 创建失败时回退 TYPE_APPLICATION_OVERLAY；但 `createFloatIcon` 与 `createSelectionFrame` 各自捕获 addView 异常而不向 `tryCreateWith` 传播，后者因此可能在没有浮标/框时返回 true并跳过回退。部分 add 成功还会形成“仅坐标标签/仅浮标/无框”等状态。
- 涉及文件和符号：`UiInspectorService.setupViews/tryCreateWith/createFloatIcon/createSelectionFrame/cleanupViews`。
- 未修改原因：选择框失败时是否应保留仍可用的浮标，和是否应要求 SYSTEM_ALERT_WINDOW 回退，是可见交互与权限策略；把三个 view 改成全有或全无会删除当前部分可用状态。缺少设备失败样本和验收标准，不能猜测。
- 验证与当前 diff：确定性控制流检查；RH-025 已确保关闭时逐项清理，但未改变创建/回退语义。本项无额外代码 diff。
- 风险、遗留事项和重新打开条件：accessibility token/WindowManager 拒绝时检查器可能提示已创建但没有可操作浮标。获得失败日志并明确“全有或回退/允许部分 UI”后重新打开。

### RH-038 — Core 部署文件的 world-readable lint 信号符合现有跨 UID 路径

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/CoreLauncher.kt + deployDex/deployShellLauncher + 安全/文件权限 + lint SetWorldReadable 指向 shell/root 必须读取的部署资产`
- 状态：`rejected`
- 证据与根因：lint 在 Dex 和 native launcher 的 setReadable(true,false) 报警。Dex 位于明确用于 App/Shell 权限差异的 `/sdcard/vFlow/temp`，shell Core 必须读取；launcher 仅供 ROOT 启动路径，位于应用私有 files/bin 且父目录仍受应用沙箱保护，root 本身不受该 mode 位构成的新信任边界。
- 涉及文件和符号：`CoreLauncher.deployDex/deployShellLauncher/buildLaunchCommand`、`StorageManager.tempDir`。
- 未修改原因：收紧 Dex 会直接破坏 Shizuku/shell app_process 的 CLASSPATH；改 launcher mode 在 root 路径没有可证明安全收益。修 lint 需要重构跨 UID 文件传递或目录契约，且当前没有越权读取证据。
- 验证与当前 diff：核对文件位置、启动 UID 与命令；本项无代码 diff。
- 风险、遗留事项和重新打开条件：共享存储 Dex 可被读取但不含用户秘密；若威胁模型要求完整性/机密性或出现替换攻击证据，应设计校验/受控 FD 传递而非只改一位权限。

### RH-039 — 仓库 API 的 HTTP 失败响应未关闭

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/data/repository/api/RepositoryApiClient.kt + fetchWorkflowIndex/fetchModuleIndex/downloadWorkflowRaw/downloadModule + 生命周期/连接泄漏 + execute 返回的 Response 未 use 且非 2xx 分支不消费也不关闭响应体`
- 状态：`fixed`
- 证据与根因：四个方法都把 `client.newCall(request).execute()` 保存为局部 `response`，随后在 `!response.isSuccessful` 时直接返回失败，既不消费 response body，也不调用 close。OkHttp 的 Response/ResponseBody 是必须关闭的资源；同仓库 `UpdateChecker` 当前使用 `execute().use`，且引入提交 `0e193b33` 的提交意图和 diff 明确为“修复连接未释放的问题”，证明项目已有相同根因和既定修复模式。仓库页面刷新索引、下载失败或 GitHub 限流时均会进入未关闭分支。
- 涉及文件和符号：`RepositoryApiClient` 的四个公开 suspend 方法；调用方 `RepositoryScreen` 的工作流/模块加载和下载流程；同类正确实现 `UpdateChecker.getAllReleases`。
- 预期不变量：URL、超时、HTTP 状态错误文案、空 body、JSON/字节解析、Result 成败和调用方 UI 行为不变；每次 execute 返回的 Response 在任一路径退出前关闭，连接可回收到 OkHttp pool。
- 修改内容：四个方法都按现有 `UpdateChecker` 模式把 `execute()` 返回值包进 Kotlin `use`，原来的状态判断、body 消费、解析和 Result 返回原样保留；新增真实本地 HTTP/1.1 500 响应测试，服务器保持 socket 打开并从共享 client connection pool 观测调用完成后连接是否仍处于 active 状态。
- 为什么不构成功能变更：只补全网络资源生命周期，不改变仓库内容、远程 API、错误契约或可见交互。
- 修复前验证：固定环境聚焦执行 `RepositoryApiClientTest`，公开下载方法收到本地 500 后正常返回 failure，但 connection pool 的 connectionCount=1、idleConnectionCount=0，测试在“调用不得保留 active 连接”的断言处失败，确认资源泄漏红灯而非编译错误。
- 修复后验证：同一聚焦测试成功（5s），证明失败响应退出后连接已回到 idle pool；完整 `:app:testDebugUnitTest` 成功（4s，test task 实际执行）；静态计数确认四个 `execute()` 均受 `use` 保护；`git diff --check` 通过，tracked Core DEX/版本文件无变化。
- 当前 diff 摘要：`RepositoryApiClient.kt` 四处仅增加标准资源作用域与对应缩进；新增 72 行无第三方测试依赖的本地 HTTP 资源生命周期回归测试。
- 风险与重新打开条件：测试通过反射只读既有共享 client 的 pool 统计，未改变生产可见性；若 OkHttp 升级改变 pool 观测 API，可把测试迁移到官方 MockWebServer，但生产 `use` 契约仍应保留。出现错误文案或解析结果回归时以新测试重新打开。

### RH-040 — GitHub UTC 发布时间被按设备本地时区解析

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/data/update/GitHubRelease.kt + getFormattedDate/getRelativeTime + 时间解析/状态错误 + SimpleDateFormat 把格式中的字面 Z 当普通字符且未设置 UTC 时区`
- 状态：`fixed`
- 证据与根因：GitHub Release 的 `published_at` 以 `yyyy-MM-dd'T'HH:mm:ssZ` 语义提供，末尾 `Z` 表示 UTC；当前 pattern 使用单引号 `'Z'`，因此 SimpleDateFormat 不解析时区，而是按设备默认时区解释前面的年月日时分秒。设备在 Asia/Shanghai 时会把真实 instant 提前 8 小时，导致 `getRelativeTime` 的天数边界错误；`getFormattedDate` 又用设备时区输出，跨本地午夜的 UTC 发布时间仍显示 UTC 日期而不是实际本地日期。
- 涉及文件和符号：`GitHubRelease.getFormattedDate/getRelativeTime`；数据来源 `UpdateChecker.GitHubReleaseItem.published_at`；可见调用方 `ChangelogActivity.ChangelogCard`。
- 预期不变量：合法 GitHub UTC 时间戳解析为正确 instant，再由现有设备默认时区生成中文日期/相对时长；无效字符串仍原样返回，公开模型与文案规则不变。
- 修改内容：两处现有输入 `SimpleDateFormat` 都只增加 `timeZone = UTC`；输出 formatter 继续使用设备默认时区。新增固定 Asia/Shanghai 的纯 JVM 测试，分别覆盖跨本地午夜的日期换算与 20 小时相对时间边界。
- 为什么不构成功能变更：恢复时间戳自身携带的时区语义，不改变更新源、日期格式、相对时间规则或交互。
- 修复前验证：固定环境聚焦 `GitHubReleaseTest` 实际执行；旧实现把 `2026-01-01T20:00:00Z` 显示为 1 月 1 日而非 Asia/Shanghai 的 1 月 2 日，并把真实 20 小时前误算为“昨天”，两项 ComparisonFailure 均按根因失败。
- 修复后验证：同一聚焦测试成功（17s），两项时区边界均通过；完整 `:app:testDebugUnitTest` 成功（5s，test task 实际执行）；`git diff --check` 通过，tracked Core DEX/版本文件无变化。
- 当前 diff 摘要：`GitHubRelease.kt` 新增 1 个标准库 import 和两处 2 行 UTC formatter 配置；新增 49 行纯 JVM 回归测试。
- 风险与重新打开条件：本项刻意保留现有“今天/昨天”按整 24 小时差计算的规则；若产品改为日历日语义，应以明确 UX 契约另开指纹。无效时间戳仍捕获异常并原样显示。

### RH-041 — 版本历史只读取 GitHub Releases 第一页

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/data/update/UpdateChecker.kt + getAllReleases/checkUpdate + 数据完整性/分页 + 名为 getAll 的请求忽略 GitHub Link next 且默认只返回 30 条`
- 状态：`fixed`
- 证据与根因：`getAllReleases` 只请求一次 `/releases`，不传 `per_page` 也不读取响应 `Link`。2026-08-06 对应用实际公开端点的只读请求显示仓库有 53 个 release；默认请求响应 header 明确包含 `rel="next"`/`rel="last"` 指向第 2 页，而 `per_page=100` 请求返回 53 条。`ChangelogActivity` 直接把该方法结果当作完整“版本历史”列表，因此当前稳定漏掉第 31～53 条。GitHub 官方[分页文档](https://docs.github.com/en/rest/using-the-rest-api/using-pagination-in-the-rest-api)说明大结果集默认分页、应跟随 Link；release endpoint 的 `per_page` 最大 100。
- 涉及文件和符号：`UpdateChecker.getAllReleases/checkUpdate`；调用方 `ChangelogActivity.ChangelogScreen`、`SettingsViewModel.refresh`。
- 预期不变量：release 顺序、字段映射、稳定版筛选、HTTP/解析失败 Result 契约和现有 UI 不变；首请求使用最大 100 条，存在 `rel="next"` 时按响应顺序取完后续页，返回完整列表。
- 修改内容：公开 `getAllReleases` 继续在 IO dispatcher 执行，但委托给一个包内分页函数；首 URL 通过 OkHttp 原生 HttpUrl builder 设置 `per_page=100`，每页保留原请求头、响应关闭、错误与 Gson 映射，并只提取官方 Link header 中 `rel="next"` 的 URL 循环。新增 JDK 本地两页 HTTP server 测试，无外部网络与新依赖。
- 为什么不构成功能变更：恢复方法名、注释和版本历史界面已经声明的“所有 releases”能力；不新增页面、筛选或远程 API。
- 修复前验证：固定环境聚焦 `UpdateCheckerPaginationTest` 因 `fetchAllReleasePages` 不存在而 unresolved reference 失败，确认测试在分页能力缺失处先红；线上默认响应同时证明现有公开方法只会得到第一页。
- 修复后验证：同一聚焦测试成功（18s），断言依次合并 v2/v1 两页、请求总数为 2、首请求包含 `per_page=100`；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）；`git diff --check` 通过，tracked Core DEX/版本文件无变化。
- 当前 diff 摘要：`UpdateChecker.kt` 以约 55 行局部分页循环替代约 30 行单页请求，公开方法签名不变；新增 65 行本地 HTTP 分页回归测试。
- 风险与重新打开条件：后续页任一失败维持整体 failure，避免把不完整历史伪装为成功；Link 只按 GitHub 官方 `rel="next"` 格式处理。若 GitHub 更改格式或响应出现循环 Link，以真实 header 样本重新打开，不扩展成通用分页框架。

### RH-042 — GitHub Release 可空字段会让整页版本历史解析失败

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/data/update/UpdateChecker.kt + GitHubReleaseItem/toGitHubRelease + 空值/远程模型 + 官方 nullable name/body/published_at 被声明为非空并传入 Kotlin 非空构造器`
- 状态：`fixed`
- 证据与根因：GitHub 官方 REST OpenAPI 的 `release` schema 将 `name`、`body`、`published_at` 均标为 `nullable: true`；当前 Gson DTO 把三者声明为 `String`，Gson 可绕过 Kotlin 构造器产生字段实际为 null 的对象，`toGitHubRelease` 再把 null 传给非空 data class 构造器，触发 Kotlin null check。分页函数捕获后把整页变为 `Result.failure("解析releases失败")`；Changelog 显示加载失败，Settings 静默失去更新结果。当前线上 53 条暂时非 null，不否定官方允许且可由空 release 名称/正文触发的契约。
- 涉及文件和符号：`UpdateChecker.GitHubReleaseItem`、`toGitHubRelease`、RH-041 的 `fetchAllReleasePages`；消费方 `GitHubRelease.getRelativeTime` 与 `ChangelogCard` 的 body 检查。
- 预期不变量：非空字段映射完全不变；API 的 null/缺失 name、body、published_at 映射为空字符串，沿用现有“空正文不显示”和“无效日期原样返回”路径，其他必填字段与失败契约不变。
- 修改内容：仅把 DTO 的 `name`、`body`、`published_at` 改为 `String?`，在现有 `toGitHubRelease` 唯一映射点分别调用 `orEmpty()`；在 RH-041 的本地 HTTP 测试中新增 null JSON 页，断言三个公开模型字段均为空字符串。
- 为什么不构成功能变更：兼容官方已有响应范围，避免可选展示字段使整个数据集失败；不新增默认标题、日期或正文内容。
- 修复前验证：固定环境聚焦 `UpdateCheckerPaginationTest` 实际执行，两页分页用例继续通过，null 字段用例在 `getOrThrow` 得到 `IOException`，cause 为 Kotlin `NullPointerException`，确认官方响应范围会使整页失败。
- 修复后验证：同一聚焦测试类成功（16s），分页与三个 null 归一断言同时通过；完整 `:app:testDebugUnitTest` 成功（3s，test task 实际执行）；`git diff --check` 通过，tracked Core DEX/版本文件无变化。
- 当前 diff 摘要：`UpdateChecker.kt` 3 个类型增加 nullable 标记、3 个赋值增加 `orEmpty()`；现有分页测试新增约 45 行 null 响应用例。
- 风险与重新打开条件：`tag_name`、`html_url` 仍按官方 required/non-null 契约处理；若 API 允许更多当前必填字段为空，以新的 schema/响应样本另开指纹，不在本项泛化全部字段。

### RH-043 — 仓库下载把完整远程内容一次性载入内存

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/data/repository/api/RepositoryApiClient.kt + downloadWorkflowRaw/downloadModule + 内存/无界响应 + ResponseBody.string/bytes 无大小上限且模块随后才写入临时文件`
- 状态：`deferred`
- 证据与根因：工作流下载用 `body.string()`，模块下载用 `body.bytes()`，两者都在响应体大小未知时一次性分配完整内容；模块调用方随后才 `File.writeBytes` 到 cache，故超大或持续增长的远程文件可造成显著堆压力乃至 OOM。下载 URL 来自可更新的远程索引，OkHttp 默认也允许 HTTP redirect；当前公开索引只有 15 个工作流、3 个模块，抽查模块 ZIP 仅约 KB 级，没有当前内存故障数据。
- 涉及文件和符号：`RepositoryApiClient.downloadWorkflowRaw/downloadModule`；调用方 `WorkflowImportHelper.importFromJson`、`RepositoryScreen.prepareStoreModuleInstall`。
- 未修改原因：工作流最终必须形成 String 供既有 parser 消费，模块则可改为流式临时文件，但这会改变当前 `Result<ByteArray>` API 和下载/安装职责边界。仓库没有工作流/模块最大字节数契约，任意拒绝阈值都会重新定义可导入内容；仅查看 Content-Length 也不能覆盖 chunked/错误 header。缺少实际大文件、内存分析或产品上限时不猜测。
- 验证与当前 diff：逐段核对响应 materialization、调用方临时文件写入和当前线上 Content-Length；本项无代码 diff，RH-039 已确保所有响应路径关闭，但不声称限制大小。
- 风险、遗留事项和重新打开条件：远程索引或重定向目标异常增大时仍可能 OOM。产品定义最大工作流/模块大小，或出现 heap profile/OOM 日志后重新打开；模块优先改为边下载边写入受控 cache 文件，工作流按明确上限读取。

### RH-044 — 受控仓库索引的畸形根对象目前只有理论失败路径

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/data/repository/api/RepositoryApiClient.kt + fetchWorkflowIndex/fetchModuleIndex + 空值/远程模型 + Gson 对 JSON null 可返回 null 而 Result.success 接受平台类型`
- 状态：`rejected`
- 证据与根因：从类型机制可推导根 JSON 为字面 `null` 时 Gson 可能返回 null，平台类型可被包装成声明为 `Result<RepoIndex>`/`Result<RepoModuleIndex>` 的 success，调用方随后解引用会失败；缺字段/字段 null 也可能绕过 Kotlin 非空构造器。但该索引来自项目自有固定 Raw GitHub 仓库，2026-08-06 线上两份索引均为有效对象，`total_count` 分别与 15/3 条列表一致，仓库无失败日志或可重复发布窗口。
- 涉及文件和符号：`RepositoryApiClient.fetchWorkflowIndex/fetchModuleIndex`、两组 Repo model；调用方 `RepositoryScreen.loadWorkflows/loadModuleStore`。
- 未修改原因：只拦截根 null 不能解决字段级 null、重复 ID、非法 URL 或计数不一致；完整 schema 验证会引入一套尚无产品契约的规则。当前只有人工构造畸形受控文件的理论场景，部分防御收益低于维护与错误拒绝风险，不达到修复门槛。
- 验证与当前 diff：核对 Gson 平台类型、调用方解引用和实际公开索引；本项无代码 diff。
- 风险、遗留事项和重新打开条件：若线上/测试出现 `null`、缺字段或解析后 NPE，或仓库定义正式 JSON Schema，应按真实失败字段新增最小验证并重新打开，而不是一次猜测全部规则。

### RH-045 — 工作流失败或未捕获异常会被外层收尾改报成功

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/WorkflowExecutor.kt + execute/executeWorkflowInternal + 状态一致性/错误传播 + 外层仅排除 timeout 就写 Completed 且 finally 未记录未捕获异常而发布 Finished`
- 状态：`fixed`
- 证据与根因：默认停止策略或重试耗尽时，`executeWorkflowInternal` 已写入失败通知、登记 `failedExecutions[executionInstanceId]`、发布 `ExecutionState.Failure` 并返回 null；外层把这个 null 当作正常返回，只检查 `!isTimeout`，随即以同一固定通知 ID 覆盖为 `Completed("执行完毕")`。另一条可达路径是触发器模块返回 Failure 时 `seedTriggerOutputs` 明确抛出 `IllegalStateException`；外层 catch 写“执行异常”通知，但 finally 只检查 timeout、协程取消和已由步骤失败处理的 marker，因此发布 `ExecutionState.Finished`。`ExecutionLogger` 将 Finished 持久化为 `LogStatus.SUCCESS`，`ChatAgentModuleExecutor` 也只以 Finished 判定临时工作流 SUCCESS，故不是内部文案差异。
- 涉及文件和符号：`WorkflowExecutor.execute` 的完成通知、Exception catch 与 finally 终态广播；`executeWorkflowInternal` 的 Failure 分支；消费者 `ExecutionLogger.initialize`、`ChatAgentModuleExecutor.buildTemporaryWorkflowResult`。
- 预期不变量：正常完成与 Stop 信号继续发布 Finished 并显示“执行完毕”；超时和手动取消继续发布 Cancelled；步骤 Failure 只保留已发布的 Failure，不得再覆盖完成通知；未捕获异常不得发布 Finished，且沿用当前“执行异常”取消通知/Cancelled 终态，不新增状态类型或改变模块错误策略。
- 修改前工作区核对：目标基线无用户改动；当前 `WorkflowExecutor.kt` 没有本目标或用户 diff，本项不会覆盖既有修改。
- 修改内容：新增一个包内纯 Boolean 终态判定，只有未超时、未取消、未上报 Failure 且无未捕获异常时才允许报告完成；完成通知和 finally 的 Finished/Cancelled 分支共用该判定。Exception catch 只新增局部 marker；既有 Failure 分支仍自行广播 Failure，finally 读取并移除原 marker 后不重复广播。
- 修复前验证：新增 `WorkflowExecutionTerminalOutcomeTest` 后运行固定环境聚焦测试，`:app:compileDebugUnitTestKotlin` 仅在缺失的 `shouldReportExecutionFinished`/最初终态类型引用处失败，确认测试在生产判定入口不存在时先红；静态调用链同时证明触发器 Failure 可到达 outer catch、步骤 Failure 可正常返回 outer block。
- 修复后验证：Ponytail 收缩实现后，固定环境聚焦测试实际执行并成功（12s），覆盖正常完成、已上报步骤 Failure、timeout、手动取消和未捕获异常；随后完整 `:app:testDebugUnitTest` 实际执行并成功（1s）；`git diff --check` 通过，tracked Core DEX/版本资产无变化。
- 为什么不构成功能变更：只阻止失败路径被伪装为成功，保留现有 Failure/Cancelled/Finished 类型、通知文案、错误策略、交互与公开 API。
- 当前 diff 摘要：`WorkflowExecutor.kt` 增加 1 个 6 行纯判定、1 个局部异常 marker，并让两处既有分支调用它（生产 diff 27 行增加、14 行删除）；新增 56 行 JVM 测试，无依赖和公开 API 变更。
- 风险与重新打开条件：未捕获异常继续沿用既有“执行异常”通知和 Cancelled 类型，而不是发明没有步骤索引的 Failure；若产品以后为准备阶段异常定义独立终态，可用明确契约重新打开。若出现 Failure 后仍有 Completed/Finished 的日志样本，需检查 marker 生命周期并以新证据补救一次。

### RH-046 — 同一工作流并行实例共用详细日志缓冲区

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/WorkflowExecutor.kt + executionLogs/DebugLogger/execute + 并发/状态隔离 + ALLOW_PARALLEL 实例以 workflowId 共用可变 StringBuilder 且任一实例收尾可移除共享映射`
- 状态：`fixed`
- 证据与根因：`WorkflowReentryBehavior.ALLOW_PARALLEL` 是可持久化且由编辑器公开选择的既有模式，每次 execute 也生成唯一 `executionInstanceId`；但日志 buffer 的创建、协程 ThreadLocal、逐条追加、失败/结束快照和 remove 全以 `workflow.id` 为键。两个同工作流实例因此确定写入同一日志，两个终态得到交叉内容；先结束的实例在最后一个 active 判定/失败分支中还可能移除另一个实例仍需写入的映射，使后续日志丢失。初始 header 只有局部 synchronized，逐条 `StringBuilder.append` 没有同步；共享 `SimpleDateFormat` 也不是线程安全类型，执行 scope 明确可在多个 Default dispatcher 线程并行。
- 涉及文件和符号：`WorkflowExecutor.executionLogs/currentRootWorkflowId/DebugLogger.appendToLog/execute/executeWorkflowInternal`；并行契约 `WorkflowReentryBehavior.ALLOW_PARALLEL` 与 `EditorMoreOptionsSheet`。
- 预期不变量：每个 executionInstanceId 的 Finished/Cancelled/Failure 只携带该实例从 header 到终态前的详细日志；子工作流日志继续归入发起它的根执行实例；同一实例的并发子协程追加不得损坏或丢失完整条目；全局 DebugLogger 与用户可见执行行为不变。
- 修改前工作区核对：`WorkflowExecutor.kt` 仅含刚完成并已落账的 RH-045 diff，本项将在其上做不重叠的日志键与缓冲区修改；无用户原有改动。
- 修改内容：用约 17 行包内 `ExecutionLogStore` 封装 `ConcurrentHashMap<String, StringBuffer>` 的 start/append/snapshot/remove；每条日志先构造成一个 String 后单次追加。execute 在生成实例 ID 后立即以该 ID 建 buffer，协程 ThreadLocal 携带根 executionInstanceId，失败与 finally 都从实例 buffer 取快照，finally 只删除自身实例；子工作流在同一协程中继承根 ID。共享 `SimpleDateFormat` 替换为线程安全 `DateTimeFormatter`。
- 修复前验证：固定环境聚焦 `ExecutionLogStoreTest` 在生产存储尚不存在时，`:app:compileDebugUnitTestKotlin` 仅以两处 `ExecutionLogStore` unresolved reference 失败，确认先红；全仓读写搜索同时证明原实现七个点均使用 workflowId。
- 修复后验证：同一聚焦测试实际执行并成功（8s），两个相同工作流前缀的实例内容/清理相互独立，4 个线程共 4000 次单字符追加长度完整；完整 `:app:testDebugUnitTest` 实际执行并成功（1s）；静态否定检查确认生产代码不再以 workflow.id 访问 executionLogs，且无旧 ThreadLocal/SimpleDateFormat；`git diff --check` 通过，tracked Core DEX/版本资产无变化。
- 为什么不构成功能变更：只把既有 executionInstanceId 隔离契约应用到诊断副本，不改变工作流执行、并行策略、公开状态类型、数据格式或日志文字内容。
- 当前 diff 摘要：`WorkflowExecutor.kt` 将日志 map、workflow ThreadLocal 和非线程安全 formatter 替换为实例存储、根实例 ThreadLocal 和 `DateTimeFormatter`，并调整创建/快照/删除点；新增 54 行 JVM 测试。该文件当前 numstat 80/53 同时包含已落账 RH-045，无法仅用工作树 numstat拆分两项。
- 风险与重新打开条件：日志 entry 在 remove 与迟到 append 竞态时后者会被丢弃，但 finally 只在根 job 已结束后清理，现有结构无合法迟到子协程；若出现结构化并发之外的后台模块日志或实例日志缺失样本，以新证据重新打开。固定通知 ID 的并行 UX 仍按 RH-033 deferred，不在本项扩大。

### RH-047 — 执行协程可能在注册前完成并留下永久运行假象

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/WorkflowExecutor.kt + execute/registerExecution/unregisterExecution + 并发/生命周期 + executorScope.launch 先调度执行而 runningWorkflows 在 launch 返回后才注册`
- 状态：`fixed`
- 证据与根因：`execute` 当前先调用 `executorScope.launch { ... finally unregisterExecution(...) }`，在函数末尾才 `registerExecution`。默认 launch 会立即把协程调度到多线程 Default dispatcher，调用线程与执行线程没有“注册先于 block”顺序保证。`Workflow.steps` 可为空且已有模型测试构造空步骤工作流，未初始化通知路径、无 wakelock设置和空循环均可快速返回；若 finally 先 unregister（map 尚无条目），随后调用线程注册已完成 Job，该条目再无任何清理路径。`isRunning` 将长期 true，BLOCK_NEW 永久拒绝后续执行，stop 只 cancel 已完成 Job 也不会触发新 finally。
- 涉及文件和符号：`WorkflowExecutor.execute` 的 launch/末尾 register；`registerExecution`、`unregisterExecution`、`isRunning`、`stopExecution`；空步骤合法性 `Workflow.steps` 默认 emptyList。
- 预期不变量：每个执行实例必须在 block 第一条语句前已可由 isRunning/stop 查到；无论执行多快，finally unregister 都能删除已存在条目；返回 executionInstanceId、dispatcher、取消、并行策略和执行内容不变。
- 修改前工作区核对：`WorkflowExecutor.kt` 当前只有已落账 RH-045/RH-046 修改，无用户原有改动；本项只调整同一 launch/register 边界。
- 修改内容：新增 8 行包内 `CoroutineScope.launchRegistered`：以 `CoroutineStart.LAZY` 创建 Job，同步调用 register callback，随后 start 并返回 Job；execute 用该 helper 注册现有 ActiveExecution，删除 launch block 之后的旧 register 调用。dispatcher、Job 父 scope 与 block 原样保留。
- 修复前验证：固定环境聚焦 `RegisteredCoroutineLauncherTest` 在 helper 不存在时，`:app:compileDebugUnitTestKotlin` 仅以 `launchRegistered` unresolved reference 失败，确认先红。
- 修复后验证：同一聚焦测试实际执行并成功（8s），零挂起 block 的事件序列严格为 registered→started；完整 `:app:testDebugUnitTest` 实际执行并成功（2s）；静态检查确认 execute 只通过 launchRegistered 的 callback 注册，函数末尾无重复注册；`git diff --check` 通过，tracked Core DEX/版本资产无变化。
- 为什么不构成功能变更：只建立原注册/清理代码隐含但未保证的 happens-before，不改变重入规则、任务调度器、公开 API、通知或工作流结果。
- 当前 diff 摘要：`WorkflowExecutor.kt` 新增 8 行 helper并用三行 registered launch 替换普通 launch/末尾 register；新增 23 行 JVM 时序测试。该生产文件的累计 numstat 93/55 同时含 RH-045/RH-046。
- 风险与重新打开条件：register callback 当前不抛异常；若未来 register 获得可失败验证，helper 需保证失败时不启动 Job。BLOCK_NEW check/register 原子性和普通 MutableList 读取仍未解决，按后续独立指纹处理。

### RH-048 — 并发 map 内存放普通 MutableList 使运行状态读写不安全

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/WorkflowExecutor.kt + runningWorkflows/isRunning/stopExecution/registerExecution/unregisterExecution + 数据结构/并发 + ConcurrentHashMap value 为普通 ArrayList 且锁外读复制与 compute 内修改并发`
- 状态：`fixed`（一次验证驱动补救已使用完）
- 证据与根因：外层 ConcurrentHashMap 只保护 key/value 引用与 compute，不会使 value 的普通 `MutableList` 自动线程安全。register/unregister 在 compute 回调里执行 add/removeAll，而 `isRunning` 在锁外读 `isNotEmpty`，`stopExecution` 在锁外执行 `toList()`；执行 finally 位于 Default dispatcher，stop 可由 UI/Receiver 调用，多个触发器各有 coroutine scope，故同一 workflow value 存在真实并发读写。结果可能是运行状态可见性错误、复制过程中结构变化，或停止遗漏/重复观察实例。
- 涉及文件和符号：`WorkflowExecutor.runningWorkflows`、`isRunning`、`stopExecution`、`registerExecution`、`unregisterExecution`；并发入口 `BaseTriggerHandler.triggerScope`、TriggerService/TimeTriggerReceiver/UI/API。
- 预期不变量：按 workflowId 查询是否有实例、取得待停止 Job 快照、按 instanceId 注册/注销均可并发安全；同一实例注册后仅有一项，最后一项移除后外层 key 消失；停止仍取消该工作流当前快照中的全部 Job。
- 修改前工作区核对：`WorkflowExecutor.kt` 现有改动均为已落账 RH-045 至 RH-047，本项替换其原始 ActiveExecution/map 私有实现，无用户改动。
- 修改内容：新增包内 `ActiveExecutionRegistry`，以双层 `ConcurrentHashMap<workflowId, instanceId→Job>` 提供 isRunning、Job 快照、register 和 unregister；WorkflowExecutor 删除 ActiveExecution data class、普通 MutableList map 与两个包装函数，四个入口直接委托 registry。
- 修复前验证：固定环境聚焦 `ActiveExecutionRegistryTest` 在类型不存在时，`:app:compileDebugUnitTestKotlin` 仅以两处 unresolved reference 失败，确认先红。
- 修复后验证：同一聚焦测试实际执行并成功（7s），覆盖两个实例的注册/逐项注销，以及 4 writers 共 8000 次 register/unregister 与 reader 并行查询，未捕获异常且最终 key/jobs 为空；完整 `:app:testDebugUnitTest` 实际执行并成功（4s）；静态否定检查确认旧 runningWorkflows、MutableList/ActiveExecution 与包装 register/unregister 全部消失；`git diff --check` 通过，tracked Core DEX/版本资产无变化。
- 为什么不构成功能变更：只使既有运行实例集合在实际线程模型下满足原 API 语义，不改变并行数量、重入策略、取消范围或公开接口。
- 当前 diff 摘要：`WorkflowExecutor.kt` 用约 19 行双层 registry 替换约 28 行 data class/map/包装逻辑；新增 85 行并发 JVM 测试。BLOCK_NEW check/register 原子性仍未改变，另开指纹。
- 风险与重新打开条件：Job 快照是调用瞬间的 values copy，快照后新注册实例不会被本次 stop 取消，这与原 stopExecution 语义一致；若产品要求 stop 与并发新启动原子互斥，应由重入策略指纹定义。出现 registry 状态残留或重复实例 ID（UUID 冲突）证据时重新打开。
- 新验证证据：RH-117 的固定环境 `:app:testDebugUnitTest --rerun-tasks` 强制全量运行 641 项时，`ActiveExecutionRegistryTest.reads remain safe while instances register and unregister` 在第 81 行失败；并发 reader 捕获到真实 `java.util.NoSuchElementException`，其余 640 项通过。紧接着单独强制重跑该测试类成功，说明这是需要特定调度窗口的并发故障，而非确定性编译或环境失败。
- 新根因：RH-048 的 `jobs()` 对内部 `ConcurrentHashMap.values` 调用 Kotlin `toList()`。锁定 `kotlin-stdlib-2.3.20.jar` 的 `javap -c -p` 输出证明该函数把 `Collection.size()==1` 特判为 `collection.iterator().next()`；唯一实例可在 size 读取与 next 之间被 `unregister` 移除，于是弱一致 iterator 合法变空并抛出本次异常。外层/内层 ConcurrentHashMap 本身没有失效，问题是把会并发变化的 collection view 交给需要 size/元素原子一致的单元素优化。
- 补救预期不变量：`jobs(workflowId)` 在注册/注销并发时只能返回调用期间观察到的弱一致 Job 快照，不得抛异常；空表、单实例、多实例、最终注销、stop 的当前快照取消范围和所有 registry API 保持不变。
- 补救内容：只把 `values.toList()` 改为标准库 `values.toMutableList()`，让其通过 `ArrayList(Collection)`/collection snapshot 路径复制，不触发 size=1 后再取首元素的优化；registry 结构、方法签名与其他读写路径未改。
- 补救后验证：固定环境强制重跑 `ActiveExecutionRegistryTest` 成功（2 tests/0 failures/0 errors），其中并发项执行 4 个 writer 共 8000 次注册/注销和 reader 8000 次 isRunning/jobs 快照；随后固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个任务全部实际执行并成功，XML 汇总为 142 suites/641 tests/0 skipped/0 failures/0 errors。`git diff --check`、暂存区与 tracked assets 检查均通过。
- 补救后风险与重新打开条件：快照仍按 ConcurrentHashMap 的弱一致迭代语义观察调用期间的 Job，这与原 stop 当前快照语义一致；本指纹的唯一补救额度已用完。若再次出现快照异常、遗漏导致的可重复 stop 故障或相关实现变化，先标记 deferred 并重新评估 snapshot/registry 设计，不再叠加局部补丁。

### RH-049 — BLOCK_NEW 的检查与注册不是原子操作

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/WorkflowExecutor.kt + execute reentry check/launchRegistered + 并发/业务规则 + 两个调用线程可同时观察未运行并各自注册 BLOCK_NEW 实例`
- 状态：`fixed`
- 证据与根因：`execute` 先按 `workflow.reentryBehavior` 调用 `isRunning`，之后才创建实例、日志并通过 launchRegistered 注册。多个 `BaseTriggerHandler` 各有 coroutine scope，TimeTriggerReceiver、UI、API 等也可并行调用；两个同 workflow BLOCK_NEW 请求可以同时读到 false，再分别注册。该结果直接违反枚举名、编辑器文案与现有 blocked 日志声明的“阻止新执行”。RH-047 只保证每个调用内部 register 先于自身 block，不序列化两个调用的 check/register 区间。
- 涉及文件和符号：`WorkflowExecutor.execute`、`ActiveExecutionRegistry.isRunning/register`、`WorkflowReentryBehavior.BLOCK_NEW`；并发入口 `BaseTriggerHandler.executeTrigger` 等。
- 预期不变量：同一时刻针对 execute 的重入决策与该调用的实例注册必须串行；首个 BLOCK_NEW 调用注册后，第二个必须返回空 ID；STOP_CURRENT/ALLOW_PARALLEL 的判断顺序保持，实际已启动 Job 继续在 Default dispatcher 并行执行；不同工作流的同步派发只短暂串行，不串行执行体。
- 修改前工作区核对：`WorkflowExecutor.kt` 现有改动均为已落账 RH-045 至 RH-048，无用户改动；本项预计只增加方法同步修饰。
- 修改内容：仅在公开 `execute` 方法增加 Kotlin/JVM `@Synchronized`；临界区覆盖重入检查、实例/日志建立以及 RH-047 的 lazy Job 注册/启动，Job block 本身被调度到 Default dispatcher，不在 monitor 内等待。
- 修复前验证：固定环境聚焦 `WorkflowExecutorConcurrencyContractTest` 实际执行，编译成功并在 `Modifier.isSynchronized(execute.modifiers)` 断言处失败，得到行为契约红灯而非缺失符号红灯。
- 修复后验证：同一聚焦测试实际执行并成功（8s），证明编译后 execute 带 JVM synchronized flag；完整 `:app:testDebugUnitTest` 实际执行并成功（1s）；源码核对只有 execute 带该修饰，`git diff --check` 通过，tracked Core DEX/版本资产无变化。
- 为什么不构成功能变更：恢复 BLOCK_NEW 已定义的重入业务规则，不改变可配置策略、返回值、公开签名或工作流执行内容。
- 当前 diff 摘要：`WorkflowExecutor.execute` 仅新增 1 行注解；新增 20 行 JVM reflection 回归测试。
- 风险与重新打开条件：全局 object monitor 是刻意的最小临界区方案，execute 仅同步做检查、轻量日志初始化、lazy Job 注册/启动，不等待执行体。若 profiler/trace 证明高频不同工作流派发在该 monitor 争用，再按数据升级为 per-workflow lock；没有数据时不增加锁 registry。

### RH-050 — Break 跳过循环尾模块但没有清理对应循环状态

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/WorkflowExecutor.kt + ExecutionSignal.Break/loopStack + 状态一致性/嵌套控制流 + Break 直接跳过 EndLoop/EndForEach 且未弹出由循环开始模块压入的状态`
- 状态：`fixed`
- 证据与根因：`LoopModule.execute` 和 `ForEachModule.execute` 分别把 `CountLoopState`、`ForEachLoopState` 压入共享 `loopStack`；正常完成时由 WorkflowExecutor 的 `LoopAction.END` 分支或 `EndForEachModule.execute` 弹出。`ExecutionSignal.Break` 分支却把程序计数器直接设为匹配结束块之后，明确跳过这两个唯一正常弹栈点，且自身没有清理。嵌套循环中，内层 Break 后遗留的内层状态仍位于栈顶；外层 `EndLoopModule`/`EndForEachModule` 随后会读取错误类型而失败，或在同类型嵌套时推进错误的循环实例。引入 Break 的提交 `e42e6ff9` 从首次实现起即只有跳转、没有状态清理，排除近期改动回归。While 与 DoWhile 不压入 `loopStack`，不能无条件弹栈。
- 涉及文件和符号：`WorkflowExecutor.executeWorkflowInternal` 的 `ExecutionSignal.Break` 分支；`LoopModule.execute`、`EndLoopModule.execute`、`ForEachModule.execute`、`EndForEachModule.execute`；循环状态模型 `LoopState`。
- 预期不变量：成功定位匹配结束块时，Break 退出固定次数循环或 ForEach 必须只移除该循环的栈顶状态，保留外层循环状态；退出 While/DoWhile 不得改变栈；没有与当前循环种类匹配的栈顶状态时不得误删外层状态。跳转目标、Continue 行为、循环输出、错误策略和公开模块协议不变。
- 修改前工作区核对：`WorkflowExecutor.kt` 只有已落账 RH-045 至 RH-049 的目标改动，本项将在 Break 分支附近追加不重叠的最小状态清理；无用户原有改动。
- 修改内容：新增 9 行包内 `discardLoopStateForBreak`，只在 pairing ID 与栈顶状态类型分别匹配 Count/ForEach 时弹出一帧；Break 成功找到匹配结束块后、修改程序计数器前调用该 helper。While/DoWhile、空栈和类型不匹配均保持原样。新增 4 项纯 JVM 测试，覆盖同类型嵌套 Count/ForEach 只弹内层、条件循环不动外层状态及类型不匹配保护。
- 修复前验证：固定环境聚焦 `WorkflowBreakLoopStateTest` 在 helper 尚不存在时，`:app:compileDebugUnitTestKotlin` 仅以五处 `discardLoopStateForBreak` unresolved reference 失败，确认测试先红。
- 修复后验证：同一聚焦测试实际执行并成功（14s），四项栈不变量均通过；完整 `:app:testDebugUnitTest` 实际执行并成功（2s）；静态检查确认 helper 只在 Break 找到结束块后调用一次，`git diff --check` 通过，tracked Core assets 无变化。
- 为什么不构成功能变更：Break 的模块说明和既有信号语义均是“立即终止当前循环”；清理被终止循环的内部状态只是恢复该语义，不改变可见能力、交互、数据格式或业务规则。
- 当前 diff 摘要：`WorkflowExecutor.kt` 新增 9 行清理 helper 和 Break 分支 1 行调用；新增 64 行 `WorkflowBreakLoopStateTest.kt`。不修改 LoopState 模型、模块协议或循环跳转算法。
- 风险与重新打开条件：运行时失败策略若跳过一个未成功压栈的状态型循环开始模块，内部块仍可能执行，这是独立的错误策略/控制块语义，不在本项猜测；helper 的类型匹配可避免 Count 与 ForEach 互相误删。若出现同类型嵌套且内层未压栈后 Break 误删外层的可重复用例，应按新证据重新打开并评估给栈帧标记所属步骤，不能继续增加启发式判断。

### RH-051 — 子工作流终止失败被调用模块改报成功

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/WorkflowExecutor.kt + executeSubWorkflow/executeWorkflowInternal failure branch + 错误传播/状态一致性 + 子工作流 Failure 以 workflowId 登记后返回 null 且 CallWorkflowModule 无条件包装为 Success`
- 状态：`fixed`
- 证据与根因：停止策略或重试耗尽时，`executeWorkflowInternal` 登记 `failedExecutions[executionInstanceId]`、发布 Failure 后返回 null；主工作流传入唯一 executionInstanceId，外层 finally 能移除标记。`executeSubWorkflow` 却传入子 `workflow.id`，内部返回后既不检查失败标记也不区分 null 返回值，始终构造 `SubWorkflowResult`；`CallWorkflowModule.execute` 随后始终返回 `ExecutionResult.Success`。因此父工作流会继续执行，CallWorkflow 步骤配置的 STOP/RETRY/SKIP 失败策略完全不可达；子 workflowId 标记也不会被根 executionInstanceId 收尾移除，并发布一个没有真实实例 ID 的子 Failure 状态。该实现自子工作流引入提交 `769b380a` 起即把内部 Failure 的 break/null 当普通返回，不是本目标已有 diff 引入。
- 涉及文件和符号：`WorkflowExecutor.executeSubWorkflow`、`executeWorkflowInternal` 的非 SKIP Failure 分支、`failedExecutions`；`CallWorkflowModule.execute`；`SubWorkflowResult`。
- 预期不变量：子工作流在 STOP 或重试耗尽的步骤失败时，CallWorkflow 模块必须返回原始 `ExecutionResult.Failure`，由父步骤现有错误策略统一决定停止、重试或跳过；子失败不得提前写入根执行之外的终态/marker。子工作流正常完成、Stop/Return、命名变量输出、递归保护、触发器初始化、主工作流失败上报和公开方法签名保持不变。
- 修改前工作区核对：`WorkflowExecutor.kt` 当前目标 diff 为已关闭 RH-045 至 RH-050，`CallWorkflowModule.kt` 与 `SubWorkflowResult.kt` 无任何工作区 diff；无用户原有改动。
- 修改内容：新增内部 `SubWorkflowExecutionException` 与 6 行传播 helper；`executeWorkflowInternal` 增加默认 false 的私有参数，只有 `executeSubWorkflow` 以 true 调用。非 SKIP Failure 在任何取消通知、UI、marker 或 Failure state 上报前按该标志抛回；`CallWorkflowModule` 只捕获这个内部异常并原样返回其中的 `ExecutionResult.Failure`。主执行两个调用点继续使用默认 false，原上报逻辑不变；`SubWorkflowResult` 和公开方法签名未改。
- 修复前验证：固定环境聚焦 `SubWorkflowFailurePropagationTest` 在传播类型/入口不存在时，`:app:compileDebugUnitTestKotlin` 因 `SubWorkflowExecutionException` 与 `propagateSubWorkflowFailure` unresolved reference 失败，确认测试先红。
- 修复后验证：同一聚焦测试实际执行并成功（4s），证明子作用域抛出并携带同一个 Failure、根作用域不抛；完整 `:app:testDebugUnitTest` 实际执行并成功（1s）；静态核对传播调用位于所有终态副作用之前且 CallWorkflow 原样返回，`git diff --check` 通过，tracked Core assets 无变化。
- 为什么不构成功能变更：CallWorkflow 是一个普通模块，项目的统一 `ExecutionResult.Failure` 与每步错误策略已定义失败处理规则；本项只让被调用步骤的真实失败进入这条既有规则，不新增状态、交互、API 或业务策略。
- 当前 diff 摘要：`WorkflowExecutor.kt` 新增约 12 行内部传播类型/helper、1 个默认参数和子调用命名参数，并在原 Failure 分支增加 1 行；`CallWorkflowModule.kt` 增加 1 个 import 与 5 行 try/catch；新增 27 行 JVM 测试。未修改持久化模型或公开返回类型。
- 风险与重新打开条件：内部异常仅作为同步 suspend 调用栈上的失败载体，并由 CallWorkflow 立即捕获；CancellationException、Stop、Return、SKIP 和成功路径均不经过它。若出现父策略未收到原始错误、子失败仍发布伪实例终态，或重试时异常类型被改写，以新日志/测试重新打开。

### RH-052 — 子工作流与父工作流共享循环状态栈

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/WorkflowExecutor.kt + executeSubWorkflow context copy/loopStack + 状态隔离/嵌套控制流 + 替换 allSteps 为子步骤时仍沿用与父步骤结构绑定的同一个循环栈`
- 状态：`fixed`
- 证据与根因：`ExecutionContext.loopStack` 文档定义为“管理嵌套循环状态”的栈，Count/ForEach 帧由当前工作流的开始/结束块按 `allSteps` 配对维护。`executeSubWorkflow` 通过 `parentContext.copy` 替换 `allSteps` 与 workflowStack，却没有替换 loopStack，因而父子同时操作同一个可变 Stack。确定性可达场景：父 Count 循环中调用子工作流；子 Count/ForEach 压栈后在尾模块前执行“停止并返回”，子执行正常返回但不会弹帧；父恢复后循环变量注入和 EndLoop/EndForEach 都读取子帧，同类型时推进错误实例并错算迭代，异类型时直接 Failure。RH-051 后，子失败配合父步骤 SKIP/RETRY 也会留下相同污染或重复压栈。
- 涉及文件和符号：`WorkflowExecutor.executeSubWorkflow` 的 `parentContext.copy`；`ExecutionContext.loopStack`；`LoopModule`/`ForEachModule` 压栈、尾模块与 RH-050 Break 清理；`StopAndReturnModule`。
- 预期不变量：每次子工作流调用必须从空的独立 loopStack 开始，子 Count/ForEach/Break/Return/Failure 不能读取或修改父循环帧；递归 workflowStack 仍复制父链并追加子 ID，namedVariables 继续按现有注释共享，services、triggerData 与 workDir 保持继承，子步骤和返回输出不变。
- 修改前工作区核对：`WorkflowExecutor.kt` 当前目标 diff 为已关闭 RH-045 至 RH-051；本项只重用现有子上下文构造块并增加 loopStack 隔离，不覆盖用户改动。
- 修改内容：把现有子上下文 copy 提取为 11 行包内 `createSubWorkflowContext`，原有 allSteps 替换和 workflowStack 复制/追加逻辑保持不变，只新增 `loopStack = Stack()`；`executeSubWorkflow` 调用该工厂。新增 JVM 测试从带父 Count 帧的上下文创建子上下文，验证栈对象不同、子栈初始为空且向子栈压入 ForEach 帧不改变父帧。
- 修复前验证：固定环境聚焦 `SubWorkflowContextTest` 在工厂不存在时，`:app:compileDebugUnitTestKotlin` 仅以 `createSubWorkflowContext` unresolved reference 失败，确认测试先红。
- 修复后验证：同一聚焦测试实际执行并成功（10s）；完整 `:app:testDebugUnitTest` 实际执行并成功（2s）；静态核对工厂只改变 allSteps、loopStack、workflowStack，`git diff --check` 通过，tracked Core assets 无变化。
- 为什么不构成功能变更：循环状态是执行器内部临时状态，且必须与当前工作流的步骤结构一致；隔离它只恢复子程序边界，不改变工作流文件、模块 API、循环规则、返回值或命名变量传递能力。
- 当前 diff 摘要：`WorkflowExecutor.kt` 以 1 行工厂调用替换原 8 行内联 copy，并新增 11 行同等构造逻辑，其中唯一语义增加为新 Stack；新增 45 行 `SubWorkflowContextTest.kt`。其他 ExecutionContext 字段继续由 data class copy 继承。
- 风险与重新打开条件：子工作流的未正常弹栈帧会随子上下文丢弃，这正是隔离边界；父命名变量仍共享。若出现子循环无法正常迭代、父循环帧仍变化或明确的跨工作流 loopStack 契约，以新证据重新打开。

### RH-053 — 外部工作流 ID 可让执行工作目录逃出 temp 根目录

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/WorkflowExecutor.kt + execute workDir construction + 路径边界/资源清理 + 将可导入 workflow.id 原样嵌入 File child 允许内含分隔符和 .. 改变规范化父目录`
- 状态：`fixed`
- 证据与根因：执行实例 ID 为 `${workflow.id}_${UUID}`，工作目录直接用 `File(StorageManager.tempDir, "exec_$executionInstanceId")`。`WorkflowJsonImportParser` 与 WorkflowManager 加载只要求 ID 非空，WorkflowImportHelper 保留无冲突的外部 ID；没有字符集或 UUID 约束。前缀 `exec_` 只能固定第一个片段，不能阻止 ID `x/../../Download/job` 中后续路径片段使规范化目录逃出 `/sdcard/vFlow/temp`。模块把图片、剪贴板等临时产物写入 `context.workDir`，finally 对该目录递归删除；随机 UUID 会附着叶名、降低覆盖既有精确叶目录的概率，但仍会在 temp 外创建/写入/删除随机目录，违反 StorageManager 明确的临时文件边界。
- 涉及文件和符号：`WorkflowExecutor.execute` 的 executionInstanceId/workDir 创建及 finally 清理；`StorageManager.tempDir`；`WorkflowJsonImportParser.parseWorkflowObject/sanitizeWorkflow`、`WorkflowImportHelper`；多个消费 `ExecutionContext.workDir` 的文件/图片模块。
- 预期不变量：executionInstanceId 继续包含 workflow.id 与 UUID，运行 registry、状态总线、日志和停止语义不变；工作目录名称只使用同一次生成的可信 UUID，规范化后的直接父目录始终是 StorageManager.tempDir；模块得到的独立目录、生命周期和清理时机不变。
- 修改前工作区核对：`WorkflowExecutor.kt` 当前目标 diff 为已关闭 RH-045 至 RH-052；本项只拆分现有 UUID 局部值并替换 workDir 构造，不覆盖用户改动。
- 修改内容：把原内联 `UUID.randomUUID()` 保存为 UUID 类型 `executionToken`，executionInstanceId 继续按 `${workflow.id}_$executionToken` 生成；新增两行 `createExecutionWorkDir`，只以 tempRoot 与 UUID token 生成 `exec_<uuid>`，工作协程改用该目录。新增纯 JVM 测试以固定 UUID 断言工作目录规范化直接父目录为 tempRoot、叶名为精确 token。
- 修复前验证：固定环境聚焦 `ExecutionWorkDirectoryTest` 在工厂不存在时，`:app:compileDebugUnitTestKotlin` 仅以 `createExecutionWorkDir` unresolved reference 失败，确认测试先红。
- 修复后验证：同一聚焦测试实际执行并成功（10s）；完整 `:app:testDebugUnitTest` 实际执行并成功（1s）；静态核对 executionInstanceId 格式仍含 workflow.id、workDir 只消费 UUID，`git diff --check` 通过，tracked Core assets 无变化。
- 为什么不构成功能变更：工作目录名称是执行期内部实现且最终删除；保留所有公开实例 ID 和工作流 ID，只恢复已声明的 temp 存储边界，不改变模块输出、文件格式或业务规则。
- 当前 diff 摘要：`WorkflowExecutor.kt` 新增 2 行路径工厂，把 1 个内联 UUID 拆为局部 token，并替换 1 行 workDir 构造；新增 20 行 `ExecutionWorkDirectoryTest.kt`。公开 executionInstanceId 未变，磁盘叶名从 `exec_<workflowId>_<uuid>` 收敛为 `exec_<uuid>`。
- 风险与重新打开条件：诊断中仍可通过 executionInstanceId 关联 workflow，不依赖目录名；当前仓内没有磁盘名消费者。若模块或外部调试契约以后明确需要 workflow ID 出现在叶名，应使用固定编码/哈希而不是重新拼接原值，并以新契约重开。

### RH-054 — Inline JavaScript 源码会进入系统日志、崩溃缓冲区和执行详细日志

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/{InlineScriptEvaluator.kt,WorkflowExecutor.kt} + InlineScriptExecutionException/buildMessage/失败日志 + 可诊断性/敏感信息 + 用户脚本首个非空行嵌入统一错误消息后被多条日志原样复制`
- 状态：`deferred`
- 证据与根因：`InlineScriptEvaluator.buildMessage` 把用户脚本的首个非空行完整附到异常 message；现有 `VariableResolverTest` 明确断言错误消息包含 `脚本: missingCall()`，证明该内容同时是用户可见诊断契约。参数解析失败会把同一 message 直接交给 WorkflowExecutor 本地 logger，模块异常路径还把携带该 message 的 throwable 连同堆栈记录，统一 Failure 分支再次记录 `errorMessage`。本地 logger 又同时转发全局 `DebugLogger` 和实例 detailedLog；全局 logger 无论开关均写 system log 与最近 200 条 crashBuffer。脚本首行可包含任意字面凭据且当前无长度上限；Rhino 错误还可能在 `lineSource` 中再次携带源行。
- 涉及文件和符号：`InlineScriptEvaluator.InlineScriptExecutionException/buildMessage`、`JsExecutor.execute` 的 RhinoException 分支、`WorkflowExecutor` 的参数解析/模块异常/Failure 日志、全局 `DebugLogger.recordLog`；契约测试 `VariableResolverTest.resolve throws inline script error with JavaScript message`。
- 未修改原因：同一个字符串同时承担用户错误详情和日志诊断；直接删除/摘要脚本会破坏已测试的用户错误契约，只在某一 catch 截断又会被后续 Failure 或 throwable 堆栈重新复制。可靠的小边界需要给执行异常/Failure 区分用户消息与安全诊断消息，或定义统一脚本源码脱敏策略；当前 ExecutionResult 只有一个 `errorMessage`，盲目扩展会影响全部模块错误契约。
- 验证与当前 diff：静态追踪了源码 → 异常 message → 三处 WorkflowExecutor 日志 → 全局 crashBuffer/实例 detailedLog 的完整路径，并核对现有测试对源码片段的明确断言；本项无生产代码或测试 diff。
- 风险、遗留事项和重新打开条件：失败的 inline script 可能把首行敏感内容写入导出日志和崩溃报告。出现独立 `diagnosticMessage`/结构化错误字段、明确的源码脱敏与长度规范，或允许调整用户错误展示契约时重新打开。

### RH-055 — CPU 密集型 JavaScript/Lua 不响应工作流停止和最大执行时间

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/{JsExecutor.kt,LuaExecutor.kt,WorkflowExecutor.kt} + evaluateString/chunk.call/withTimeout + 取消/资源占用 + 同步解释器循环没有协程挂起或取消观察点且模块桥接另起 runBlocking`
- 状态：`deferred`
- 证据与根因：WorkflowExecutor 用 `withTimeout(maxExecutionTime)` 实现编辑器和 API 已公开的最大执行时间，并由 `stopExecution` 取消注册 Job；两者都依赖协作式取消。Rhino `context.evaluateString` 与 Luaj `chunk.call()` 在当前 Default dispatcher 线程同步运行，纯 `while(true)` 不包含协程挂起点或 Job 检查，因此 timeout/stop 只能把父 Job 标为取消，不能让调用返回；脚本调用 vFlow 模块时，两种 wrapper 还用新的 `runBlocking` 等待 suspend 模块，没有继承父 Job。仓库锁定的 Rhino 1.9.0 类契约虽提供 instruction observer hook，但当前 `Context.enter()` 未安装；Luaj `standardGlobals()` 同样没有应用级取消 hook。
- 涉及文件和符号：`WorkflowExecutor.execute` 的 `withTimeout` 和 `stopExecution`；`JsExecutor.execute`/`JsModuleWrapperFunction.call`；`LuaExecutor.execute`/`ModuleWrapperFunction.call`；文档/API 的 `maxExecutionTime`、`timeout` 和停止执行契约。
- 未修改原因：`runInterruptible` 本身不能保证两个解释器观察线程中断，而且 InlineScriptEvaluator/VariableResolver 当前是同步调用链；固定指令上限会重新定义合法脚本能力。可靠修复需要分别为 Rhino/Luaj 建立可测试的指令观察、deadline/Job 传播或进程隔离，并定义脚本内同步模块调用的取消语义，已经超出安全局部补丁。
- 验证与当前 diff：静态核对 timeout/stop 到两个同步解释器和两个 `runBlocking` bridge 的调用链；用本地依赖 JAR 的 `javap` 确认 Rhino 存在但当前未使用 `setInstructionObserverThreshold/observeInstructionCount`。为避免把测试 worker 永久卡死，未在现有进程内运行无限循环；本项无代码 diff。
- 风险、遗留事项和重新打开条件：恶意或错误脚本可永久占用 Default dispatcher worker，执行 registry/finally 清理也不会完成。具备隔离进程测试、解释器取消适配器、明确的 deadline 传播契约，或引擎升级提供可取消执行 API 时重新打开。

### RH-056 — JavaScript Iterable 转换完整复制并遍历同一集合两次

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/JsValueConverter.kt + coerceToJs Iterable branch + 性能/多余分配 + 分别为数组长度和元素转换调用两次 toList`
- 状态：`fixed`
- 证据与根因：`coerceToJs` 的 `Iterable` 分支先用 `value.toList().size` 创建 Rhino 数组，再对第二个 `value.toList()` 遍历写值；对普通 Collection 会确定分配并复制两份列表，对单次迭代 Iterable 还可能让两次结果不一致。该分支不是无调用场景的泛化工具：JS 模块 wrapper 会递归转换所有模块 `ExecutionResult.Success.outputs`，现有 OCR、UiSelector、FindElement 等模块直接输出 Kotlin `List<VString>`。
- 涉及文件和符号：`JsValueConverter.coerceToJs`；调用方 `JsModuleWrapperFunction.call`；现有直接列表输出 `OCRModule`、`UiSelectorModule`、`FindElementModule`。
- 预期不变量：任意可重复 Iterable 转成相同长度、顺序和值的 Rhino NativeArray；一次转换最多取得一个 iterator/生成一个中间列表；Map、VList、Array 与反向转换分支完全不变。
- 修改前工作区核对：`JsValueConverter.kt` 当前无用户或本目标 diff；预期只修改 Iterable 分支并新增纯 JVM 回归测试，不接触 RH-045～RH-055 已关闭实现。
- 修改内容：新增真实 Rhino Context 的纯 JVM 测试，以计数 Iterable 同时断言一次 iterator、NativeArray 长度/顺序/值；生产 Iterable 分支只新增局部 `items = value.toList()`，数组长度与遍历共用该列表。
- 为什么不构成功能变更：可重复 Iterable 的 JavaScript 数组长度、顺序和值完全不变；只删除第二次完整物化。单次迭代实现从原先“第一次算长度、第二次可能为空”恢复为同一快照，符合一次转换的确定性。
- 修复前验证：固定环境聚焦 `JsValueConverterTest` 编译并实际执行；旧实现的 Rhino 数组内容断言可通过，但 `iteratorCalls` 期望 1、实际 2，在测试第 23 行失败，得到针对重复遍历的有效红灯。
- 修复后验证：同一聚焦测试实际执行并成功（7s）；完整 `:app:testDebugUnitTest` 实际执行并成功（1s）；静态检查确认分支仅有一次 `value.toList()`，`git diff --check` 通过，tracked Core assets 无变化。
- 当前 diff 摘要：`JsValueConverter.kt` 的 Iterable 分支新增 1 个局部列表并用它替换两次调用；新增 31 行 `JsValueConverterTest.kt`，无依赖或公开 API 变更。
- 风险与重新打开条件：仍需为任意 Iterable 建立一个列表以便在创建 NativeArray 前确定长度；若 profiling 证明超大列表转换仍有压力，再评估 Rhino 的对象数组构造或受控大小契约，不在本项引入猜测性流式桥接。

### RH-057 — Lua Map 代理每次 next 都复制全部键

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/LuaProxyTables.kt + MapProxy.next/VObjectMapProxy.next + 性能/多余分配 + pairs 每推进一个键都先把 backingMap.keys 完整 toList`
- 状态：`fixed`
- 证据与根因：两个代理的 `next` 每次都执行 `backingMap.keys.toList()`，再在列表上 `indexOf` 当前 key；Lua `pairs()` 对 n 个元素会调用 next 约 n+1 次，因而确定复制 Θ(n²) 个 key 引用并分配 Θ(n) 个完整列表。该路径由 `LuaExecutor` 对每次脚本固定注入的 `inputs`、`sys`、`vars` 使用，脚本文档也公开 table 遍历能力，不是无调用的通用代码。
- 涉及文件和符号：`MapProxy.next`、`VObjectMapProxy.next`；调用方 `LuaExecutor.execute` 和 Lua `pairs` 标准迭代。
- 预期不变量：按 backingMap 当前迭代顺序返回首项和当前 key 的后继项；末项返回 NIL；保持现有“传入不存在的 key 时从首项重新开始”行为；值仍在返回时从 backingMap 动态读取，两个 proxy 的读写/len 语义不变。单次 next 不得为全部 key 创建列表，并在找到后继时立即停止扫描。
- 修改前工作区核对：`LuaProxyTables.kt` 当前无用户或本目标 diff；本项只替换两个同构 next 的键选择逻辑并新增纯 JVM 测试，不接触 RH-054/RH-055 deferred 边界。
- 修改内容：新增 12 行包内 `nextMapKey`，在当前 key set 上记住首项并扫描到后继即返回，找不到当前 key 时仍返回首项；两个 proxy 的 next 共用它并在得到 key 后按原方式动态读取 value。新增计数 keys iterator 测试及两个代理的首项/后继/末项/未知 key 语义测试。
- 为什么不构成功能变更：返回键的顺序与边界行为、value 转换、可写代理和 len 全部保持不变；只删除每次 next 的完整 key 快照及后续 list indexOf。
- 修复前验证：固定环境聚焦 `LuaProxyTablesTest` 编译并实际执行；旧实现正确返回 `beta=2`，但为寻找 alpha 后继访问了全部 4 个 key，测试在期望访问 2 个的断言处失败；另一个兼容语义测试通过。
- 修复后验证：同一聚焦测试类两项均实际执行并成功（5s）；完整 `:app:testDebugUnitTest` 实际执行并成功（1s）；静态检查确认 `keys.toList()` 在文件中归零且两个 proxy 只调用共享 helper，`git diff --check` 通过，tracked Core assets 无变化。
- 当前 diff 摘要：`LuaProxyTables.kt` 新增一个标准集合扫描 helper，并以各 7 行无快照实现替换各 16 行 list/indexOf 实现；新增 72 行 `LuaProxyTablesTest.kt`，无依赖或公开 API 变更。
- 风险与重新打开条件：Lua next 的无状态接口决定最坏情况仍需从首项扫描到当前 key，故 pairs 的比较复杂度仍可为 O(n²)，但不再分配 n 份完整列表；只有 profiler 证明大变量表的比较成本显著时，才评估支持并发/嵌套 pairs 与 backingMap 动态修改的迭代状态设计。

### RH-058 — 工作目录删除返回 false 时仍记录清理成功

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/WorkflowExecutor.kt + execute finally workDir.deleteRecursively + 可诊断性/资源清理 + 忽略 Boolean 返回值并无条件写已清理日志`
- 状态：`rejected`
- 证据与根因：Kotlin `File.deleteRecursively()` 以 Boolean 表示是否删除成功；当前 finally 只捕获异常，存在目录时忽略返回值并无条件写“已清理工作目录”。文件系统以 false 报告而不抛异常时日志会失真，目录也会残留。
- 涉及文件和符号：`WorkflowExecutor.execute` 的 NonCancellable finally 工作目录清理；目录创建边界由 RH-053 已修复。
- 未修改原因：当前工作区、测试和日志没有任何 `exec_` 残留或清理失败证据；仅根据 Boolean 理论分支改一条成功/警告日志不会解决残留资源，增加重试、延迟清理或存储扫描又需要生命周期与文件占用证据。为制造不可删除目录引入文件系统 seam 的成本也高于当前可证明收益，未达到实际影响与验证门槛。
- 验证与当前 diff：核对 stdlib 返回契约、finally 调用与 StorageManager temp 边界；本项无代码 diff，RH-053 仅保证路径不逃逸，不声称删除永远成功。
- 风险、遗留事项和重新打开条件：若设备日志/文件盘点出现执行结束后残留 `exec_<uuid>` 目录、删除 false 的可注入测试或存储占用数据，重新打开并先记录失败，再决定重试或启动时清扫策略。

### RH-059 — 执行详细日志 formatter 静态捕获可变默认 Locale

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/WorkflowExecutor.kt + DebugLogger.timeFormatter + 可诊断性/运行时语言 + final static DateTimeFormatter 以 Locale.getDefault 创建且不会响应后续语言变化`
- 状态：`fixed`
- 证据与根因：关闭 `core/execution` 子批时 fresh `:app:lintDebug` 成功但新增精确 `ConstantLocale` warning，定位到 RH-046 引入的 `DateTimeFormatter.ofPattern("HH:mm:ss.SSS", Locale.getDefault())`。formatter 存在于 object 静态字段，vFlow 支持运行时语言切换，后续默认 Locale 变化不会重建它；该日志 pattern 只包含数字时间与固定分隔符，本身不需要 UI 语言语义。
- 涉及文件和符号：`WorkflowExecutor.DebugLogger.timeFormatter`；验证报告 `app/build/reports/lint-results-debug.txt`。
- 预期不变量：每条 detailedLog 继续使用 `HH:mm:ss.SSS` 24 小时格式、同一线程安全 formatter 和原日志内容；格式不依赖应用运行时语言，也不新增 formatter 分配。
- 修改前工作区核对：该行是本目标 RH-046 引入的目标改动，不是用户改动；本项是 fresh 静态分析驱动的一次补救，不重开 RH-046 的日志隔离或并发存储语义。
- 修改内容：仅把静态 formatter 的第二个参数从 `Locale.getDefault()` 改为 `Locale.ROOT`；没有新增函数、分支或分配。
- 为什么不构成功能变更：详细日志仍使用同一数字时间 pattern，只把与 UI 语言无关的机器诊断格式固定化；工作流、公开 API、数据格式和用户交互均不变。
- 修复前验证：RH-056/RH-057 后 fresh `:app:lintDebug` 成功（1m45s），报告以 `ConstantLocale` 精确定位 `WorkflowExecutor.kt:156`，为本目标新 formatter 的有效静态红灯。
- 修复后验证：第二次 fresh `:app:lintDebug` 成功（2m14s），报告不再包含 `WorkflowExecutor.kt:156`，warnings 从 1615 降为 1614；剩余三条 ConstantLocale 位于尚未扫描的其他文件。完整 `:app:testDebugUnitTest` 实际执行并成功（4s）；`git diff --check` 通过，tracked Core assets 无变化。
- 当前 diff 摘要：`WorkflowExecutor.DebugLogger.timeFormatter` 仅 1 个标准库常量替换；无测试文件或依赖变更。
- 风险与重新打开条件：Locale.ROOT 对当前纯数字 pattern 产生稳定日志；若未来 pattern 加入月份/星期等人类语言字段，应由明确的日志国际化契约重新评估，而不是改回可变默认 Locale 的静态快照。

### RH-060 — 全局变量复合写入可并发覆盖彼此快照

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/GlobalVariableStore.kt + put/remove/replaceAll + 并发/状态一致性 + 单例 mutator 各自读取完整 JSON 快照再覆盖保存且没有共享临界区`
- 状态：`fixed`
- 证据与根因：三个 mutator 都先 `getAll()` 读取整张变量表，在内存修改后用同一个 `variables_json` 覆盖保存；SharedPreferences 的单次方法线程安全不能使这段 read-modify-write 原子。WorkflowExecutor 明确支持 `ALLOW_PARALLEL`，Create/Modify/Calculation/Math/Random 等模块都经 ExecutionContext 调用 `GlobalVariableStore.put`；两次并行写不同 key 可同时从相同旧快照出发，后提交者确定丢掉前者的 key。设置页 `replaceAll` 和工作流 put/remove 也存在同类覆盖。
- 涉及文件和符号：`GlobalVariableStore.put/remove/replaceAll/getAll/save`；调用边界 `ExecutionContext.setGlobalVariable/removeGlobalVariable`、全局变量模块与 `GlobalVariableConfigActivity`；并行契约 `WorkflowReentryBehavior.ALLOW_PARALLEL`。
- 预期不变量：进程内每个全局变量复合写入必须串行读取最新已提交快照；不同 key 的并发写入都保留，同一 key 仍维持最后进入临界区者覆盖的现有规则；无变化值仍不写入/不通知，change listener 的 old/new 值、同步 commit、存储 JSON 和公开 API 不变。
- 修改前工作区核对：`GlobalVariableStore.kt` 当前无用户或本目标 diff；该 object 是全进程唯一实例，方法级 monitor 足以覆盖所有仓内调用，不需要锁 registry 或新依赖。
- 修改内容：仅在 `put`、`remove`、`replaceAll` 各增加一个 `@Synchronized`；由于 GlobalVariableStore 是 Kotlin object，三者共享同一个进程级 monitor，整个读取、比较、保存和通知序列受保护。
- 为什么不构成功能变更：变量类型、JSON、commit 时机、事件内容和公开方法不变；只保证并发调用按某一实际进入顺序执行，恢复每个 read-modify-write 都基于最新快照的基本状态语义。
- 修复前验证：固定环境聚焦 `GlobalVariableStoreConcurrencyContractTest` 编译并实际执行，旧实现第一个 mutator 的 JVM synchronized modifier 断言失败，确认没有共享 monitor。
- 修复后验证：同一聚焦测试实际执行并成功（6s），证明三个公开 mutator 都带 synchronized modifier；完整 `:app:testDebugUnitTest` 实际执行并成功（2s）；静态核对只有三条 mutator 获得注解，`git diff --check` 通过，tracked Core assets 无变化。
- 当前 diff 摘要：`GlobalVariableStore.kt` 只增加 3 行注解；新增 22 行 `GlobalVariableStoreConcurrencyContractTest.kt`，无依赖、数据格式或 API 变更。
- 风险与重新打开条件：同一 key 的最后写入者仍覆盖前者，这是现有规则；跨“先 get 后计算再 put”的业务级复合操作并未变成原子事务。若出现 listener 重入导致长锁持有、跨进程访问或必须支持原子增量的明确契约，以新证据重新打开并设计专用 update API，不扩展本项。

### RH-061 — 工作流整表写入可并发覆盖彼此快照

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/WorkflowManager.kt + saveWorkflow/deleteWorkflow/saveAllWorkflows/clearAllWorkflows + 并发/状态一致性 + 多实例 mutator 各自读取完整 workflow_list 后覆盖保存且没有进程级共享临界区`
- 状态：`fixed`
- 证据与根因：`saveWorkflow`、`deleteWorkflow` 与 `saveAllWorkflows` 都先读取完整 `workflow_list`，在内存修改后覆盖同一 JSON；`clearAllWorkflows` 也与这些写入竞争。SharedPreferences 单次 get/edit/apply 的线程安全不能使整段 read-modify-write 原子。API 服务器把同一个 WorkflowManager 放进 `ApiDependencies`，NanoHTTPD 2.3.1 的本地依赖字节码确认 `DefaultAsyncRunner.exec` 为每个 ClientHandler 创建并启动独立 Thread；两个并发保存/删除请求因此可从相同旧快照出发，后写者丢掉前写者的新增、更新或删除。仓库另有 UI、TriggerService、权限恢复、Chat 等多个独立 WorkflowManager 实例，故只给实例方法加 synchronized 不能覆盖全部写入者。
- 涉及文件和符号：`WorkflowManager.saveWorkflow/deleteWorkflow/saveAllWorkflows/clearAllWorkflows`；并发入口 `ApiServer.serve`、`ApiDependencies.workflowManager`、`WorkflowHandler`/`FolderHandler`/`ImportExportHandler`，以及全仓多个 WorkflowManager 构造点。
- 预期不变量：进程内所有 workflow_list 写入必须串行基于最新已提交内存快照；不同 ID 的并发新增/修改不得互相丢失，删除、全量排序保存和清空仍按实际进入临界区的顺序保持现有最后操作语义；JSON、modifiedAt、normalization、TriggerService 通知、公开方法签名与可见交互不变。
- 修改前工作区核对：`WorkflowManager.kt` 当前无用户或本目标 diff；基线与当前 HEAD 一致，所有已有未提交改动均已在 RH-001 至 RH-060 落账，暂存区为空。
- 修改内容：在 WorkflowManager companion 增加 3 行 `@Synchronized` 泛型临界区入口；`saveWorkflow`、`deleteWorkflow`、`saveAllWorkflows`、`clearAllWorkflows` 仅改为在该唯一 companion monitor 内执行原方法体。没有给每个 manager 实例增加独立锁，也没有改读取方法、JSON 或通知逻辑。
- 为什么不构成功能变更：只给既有整表写入建立确定顺序，恢复每次更新基于最新快照的持久化基本语义；不改变工作流能力、数据格式、通知内容、权限或业务规则。
- 修复前验证：新增 `WorkflowManagerConcurrencyContractTest` 后执行固定环境聚焦测试，`:app:compileDebugUnitTestKotlin` 仅因两处 `withWorkflowListMutationLock` unresolved reference 失败，确认测试在共享进程级入口缺失处先红。
- 修复后验证：同一聚焦测试实际执行并成功（21s），两线程证明第二个 mutation 在第一个释放前无法进入；完整 `:app:testDebugUnitTest` 实际执行并成功（2s）；静态检查确认 workflow_list 的 3 个 putString 与 1 个 remove 全部位于四条共享锁入口，`git diff --check` 通过，tracked Core DEX/版本资产无变化。
- 当前 diff 摘要：`WorkflowManager.kt` 新增 5 行 companion 同步入口，四个 mutator 各有 1 行函数头调整；新增 43 行 `WorkflowManagerConcurrencyContractTest.kt`，无依赖、公开 API 或数据格式变更。
- 风险与重新打开条件：进程级短临界区会串行 JSON 解析/序列化与现有通知调用；这是避免整表覆盖所需的最小一致性边界。若测试表明通知重入或 profiler 证明锁持有造成显著阻塞，应在不放松快照原子性的前提下把纯通知移出锁；跨进程 SharedPreferences 写入不在当前单进程应用调用证据范围内。

### RH-062 — “测试触发器”启动工作流与较早诊断设计冲突

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/TriggerExecutionCoordinator.kt + executeTriggerTest + 产品契约/行为边界 + 测试入口在约束通过后调用 WorkflowExecutor 而较早设计文档要求只诊断不执行`
- 状态：`rejected`
- 证据与根因：2026-05-14 的 `trigger-map-picker-and-diagnostics-design.md` 确实写明诊断按钮不得执行动作，且仓库保留独立 `TriggerDiagnosticRunner`；但当前编辑器列表按钮不是该旧诊断入口。后续提交 `63abdf34`（2026-06-15，`feat(触发器约束): 增加触发链路测试入口`）同时新增 `executeTriggerTest`、WorkflowEditorActivity 调用、执行跟踪、`WorkflowExecutor.execute` 以及中英文“测试触发已通过，开始执行工作流/Trigger test passed; workflow started”文案，明确把该新入口定义为真实触发链测试。git blame 证明执行调用、UI 跟踪和文案均来自同一后续功能提交，而非偶然漂移。
- 涉及文件和符号：`TriggerExecutionCoordinator.executeTriggerTest`、`WorkflowEditorActivity.testTriggerFromEditor`、`TriggerTestLogMessages.workflowStarting`、两套 `editor_toast_trigger_test_started` 字符串；历史证据提交 `63abdf34` 与较早设计文档。
- 未修改原因：最新、可执行且自洽的代码/提交/可见文案契约明确要求通过后启动工作流；删除执行会改变现有交互和产品能力，不能用较早且针对另一诊断入口的文档覆盖后续功能决策。
- 验证与当前 diff：核对当前调用链、独立 TriggerDiagnosticRunner、git log/blame 和提交完整 diff；本项无代码或测试 diff。
- 风险、遗留事项和重新打开条件：同一界面同时遗留未接线的旧诊断布局可能造成概念混淆，但纯清理和 UX 统一均不属于健康修复。仅当产品明确恢复“只诊断不执行”，或新提交/测试改变该后续契约时重新打开。

### RH-063 — 约束评估把协程取消降级为普通阻断

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/constraints/TriggerConstraintEvaluator.kt + evaluateConstraints + 取消/错误传播 + runCatching 捕获 CancellationException 并转换为 ConstraintResult.blocked`
- 状态：`fixed`
- 证据与根因：`ConstraintModule.evaluateConstraint` 是 suspend API；`evaluateConstraints` 用 Kotlin `runCatching` 包住调用，而该函数捕获所有 Throwable，包括协程 `CancellationException`，随后统一生成“约束评估失败”。实际调用由 `BaseTriggerHandler.triggerScope.launch` 发起，handler `stop` 明确执行 `triggerScope.cancel()`；停止/重载若发生在约束挂起期间，取消因此被伪装为业务约束失败并写入阻断诊断，而不是沿结构化并发边界传播。仓库其他执行关键路径已显式重新抛出 CancellationException，证明取消不是普通模块错误。
- 涉及文件和符号：`TriggerConstraintEvaluator.evaluateConstraints`；接口 `ConstraintModule.evaluateConstraint`；调用链 `BaseTriggerHandler.executeTrigger/stop` → `TriggerExecutionCoordinator.executeTrigger`。
- 预期不变量：约束模块正常返回 allowed/blocked 时结果不变；普通异常继续按现有文案 fail closed 为 blocked；CancellationException 必须原样传播，不生成约束失败结果、不继续触发链。未知/禁用/成本过滤和 AND 顺序不变。
- 修改前工作区核对：`TriggerConstraintEvaluator.kt` 和现有测试当前无用户或本目标 diff；RH-061 已闭环，暂存区为空。
- 修改内容：把包住单次 `evaluateConstraint` 的 runCatching 展开为最小 try/catch；CancellationException 单独原样抛出，其余 Throwable 继续生成完全相同的 `ConstraintResult.blocked` 文案，后续 allowed/blocked 流程不变。
- 为什么不构成功能变更：恢复协程 API 的既有取消契约，只避免把生命周期停止误记成业务阻断；不改变任何约束条件、触发规则、数据格式或用户配置。
- 修复前验证：固定环境聚焦 `TriggerConstraintEvaluatorTest` 编译并实际执行；新增 fake constraint 抛出 CancellationException，旧实现返回 blocked，`assertThrows` 在测试第 126 行失败，得到针对取消吞噬的有效红灯。
- 修复后验证：同一聚焦测试类 7 项实际执行并成功（7s）；完整 `:app:testDebugUnitTest` 实际执行并成功（3s）；静态检查确认 evaluator 不再用 runCatching 包住 suspend constraint，`git diff --check` 通过，tracked Core DEX/版本资产无变化。
- 当前 diff 摘要：`TriggerConstraintEvaluator.kt` 新增 1 个 import，以 7 行显式异常边界替换 5 行 runCatching；现有测试文件新增 1 项取消测试并让 fake module 可选抛错，共约 25 行，无新依赖或公开 API。
- 风险与重新打开条件：调用方 coroutine 已取消时将更早退出且不再留下误导日志，这是预期；若现有调用方明确依赖把用户取消显示为约束失败，需以测试或产品文案新证据重新打开。

### RH-064 — 文件夹整表写入可并发覆盖彼此快照

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/FolderManager.kt + saveFolder/deleteFolder + 并发/状态一致性 + 多实例 mutator 各自读取完整 folder_list 后覆盖保存且没有进程级共享临界区`
- 状态：`fixed`
- 证据与根因：`saveFolder` 与 `deleteFolder` 都读取完整 `folder_list`、修改列表后经 `saveAllFolders` 覆盖同一 JSON。ApiService 把一个 FolderManager 放进同一并发 NanoHTTPD `ApiDependencies`，FolderHandler 的创建、更新和删除端点分别直接调用这两个 mutator；RH-061 已用本地依赖字节码证明每个客户端使用独立请求线程。因此两个不同文件夹的并发 API 操作可从相同旧快照出发并丢掉一个新增、更新或删除。UI 与导入流程还会另建 FolderManager，实例级锁同样不足。
- 涉及文件和符号：`FolderManager.saveFolder/deleteFolder/saveAllFolders`；调用方 `FolderHandler.handleCreateFolder/handleUpdateFolder/handleDeleteFolder`、WorkflowListRoute、WorkflowImportHelper；并发派发 `ApiServer`/NanoHTTPD DefaultAsyncRunner。
- 预期不变量：进程内 folder_list 的每次复合写入串行基于最新快照；不同 ID 的并发操作都保留，same-ID 仍按实际进入临界区的最后操作生效；JSON、folder model、公开方法、API 响应和 UI 交互不变。
- 修改前工作区核对：`FolderManager.kt` 当前无用户或本目标 diff；RH-063 已闭环，暂存区为空。
- 修改内容：在 FolderManager companion 新增 3 行 `@Synchronized` 泛型临界区入口，saveFolder/deleteFolder 仅改为在该唯一 monitor 内执行原方法体；私有 saveAllFolders 和普通读取保持不变。
- 为什么不构成功能变更：只建立既有文件夹写入的确定顺序，避免持久化丢失；不改变文件夹能力、层级、格式、API 或业务规则。
- 修复前验证：新增 `FolderManagerConcurrencyContractTest` 后执行固定环境聚焦测试，`:app:compileDebugUnitTestKotlin` 仅因两处 `withFolderListMutationLock` unresolved reference 失败，确认共享入口缺失的红灯。
- 修复后验证：同一聚焦测试实际执行并成功（10s），证明第二写事务在第一事务释放前不能进入；完整 `:app:testDebugUnitTest` 实际执行并成功（6s）；静态检查确认 folder_list 唯一写点只由两条受锁入口到达，`git diff --check` 通过，tracked Core DEX/版本资产无变化。
- 当前 diff 摘要：`FolderManager.kt` 新增 5 行 companion 同步入口，两个 mutator 各 1 行函数头调整；新增 43 行 `FolderManagerConcurrencyContractTest.kt`，无依赖、公开 API 或格式变更。
- 风险与重新打开条件：锁只覆盖低频 JSON 读改写，不锁普通读取；跨文件夹与工作流的 API 级联仍不是事务，本项不扩大业务原子性。若出现跨进程写入或 profiler 证明锁竞争，以新证据重新打开。

### RH-065 — 用户模块 ID 可让安装与删除路径逃出 modules 目录

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/scripted/ModuleManager.kt、ui/repository/RepositoryScreen.kt + commitInstall/deleteLocalModule + 路径边界/数据破坏 + manifest.id 仅校验非空后直接作为 File child 并在复制前递归删除目标`
- 状态：`fixed`
- 证据与根因：用户可从系统文件选择器导入任意 ZIP，仓库商店下载也走相同 `prepareInstall`/`commitInstall`；`prepareInstall` 对 `manifest.id` 只检查 `isBlank`。`commitInstall` 随后执行 `File(StorageManager.modulesDir, id)`，若目标存在先 `deleteRecursively()` 再复制；确定性路径推导中 `modulesDir=/sdcard/vFlow/modules`、ID=`../backups` 的规范路径为 `/sdcard/vFlow/backups`，可在没有覆盖确认的情况下删除备份目录。手动放入 modules 的清单也会被 `loadSingleModule` 注册，设置页删除同样以模块 ID 构造并递归删除目标。项目用户模块指南只定义点分唯一 ID（示例 `user.my_first_module`、建议 `user.` 前缀），没有目录层级或越界语义。
- 涉及文件和符号：`ModuleManager.prepareInstall/commitInstall/loadSingleModule`、`RepositoryScreen.deleteLocalModule`；路径根 `StorageManager.modulesDir`；公开导入调用 `installModuleLauncher`、`prepareStoreModuleInstall`。
- 预期不变量：合法单段模块 ID 继续映射为 modules 目录的直接子目录，安装、覆盖确认、即时注册和删除流程不变；任何规范化后不是该目录直接子项的 ID 必须在首次文件删除/复制前失败，不能读写 modules 外路径；不改变 manifest 格式或点分 ID。
- 修改前工作区核对：`ModuleManager.kt`、`RepositoryScreen.kt` 与 scripted 测试目录当前均无用户或本目标 diff；现有未提交修改均已在 RH-001 至 RH-064 落账，暂存区为空。
- 修改内容：新增 6 行包内 `resolveModuleDirectory`，规范化 modules 根和目标后只允许目标的直接父目录仍等于根目录；导入预检先调用它以尽早返回失败，提交安装和设置页删除都用其返回值替代原始 `File(root, id)`。没有增加 manifest 字段、命名正则或新依赖。
- 修复前验证：新增 `ModuleInstallPathTest` 后执行固定环境聚焦测试，`:app:compileDebugUnitTestKotlin` 仅因两处 `resolveModuleDirectory` unresolved reference 失败，确认共享边界函数缺失的红灯；固定 JDK 路径推导同时确认 `../backups` 会规范化到 modules 外的同级目录。
- 修复后验证：同一聚焦测试实际执行并成功（11s），覆盖合法点分 ID 和 traversal 拒绝；完整 `:app:testDebugUnitTest` 实际执行并成功（3s）；静态检查确认预检、提交和删除三处均经过 helper，两个破坏性入口不再直接用 ID 构造路径；`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 为什么不构成功能变更：路径分隔符和 `..` 从未是文档化模块 ID 能力；补丁只阻止外部元数据越过既有 modules 存储边界，不改变合法模块能力、脚本执行、数据格式或 UI。
- 当前 diff 摘要：`ModuleManager.kt` 新增 6 行纯路径 helper、预检 1 行并替换提交路径 1 行；`RepositoryScreen.kt` 新增 1 个 import 并替换删除路径 1 行；新增 33 行 `ModuleInstallPathTest.kt`。
- 风险与重新打开条件：helper 读取 canonical path，也会拒绝通过嵌套目录或符号链接指向其他位置；项目文档只定义点分单段 ID。若出现经文档/测试证明的合法分层目录契约，需设计独立、安全编码映射而不是放宽规范路径边界。目录名与 manifest ID 不一致的手工部署仍可能造成 modules 内错误目标，这是后续独立调用关系检查，不扩大本项。

### RH-066 — 模块注册表重建期间并发读取会观察到空表或部分表

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/ModuleRegistry.kt、ui/repository/RepositoryScreen.kt + modules/reset/initialize/getModule + 并发/状态一致性 + 用户模块删除在 IO 线程清空并逐项重建普通 MutableMap 而后台执行/API 同时读取`
- 状态：`fixed`
- 证据与根因：`ModuleRegistry` 是进程级 object，但底层为无锁 `mutableMapOf`；`reset` 立即 clear，`initialize` 逐项注册全部内建模块，随后 `ModuleManager.loadModules(force=true)` 再逐目录注册脚本模块。设置页 `deleteLocalModule` 明确在 `Dispatchers.IO` 执行这三步；与此同时 WorkflowExecutor 在 Default dispatcher 每个步骤调用 `getModule`，TriggerService/Voice、聊天与 NanoHTTPD 请求线程也持续读取。因三个重建调用之间和逐项注册期间均无共同临界区，运行工作流可稳定观察到 null 并沿现有“模块未找到”分支跳过合法步骤；values 迭代还可能与写入并发。Application 启动初始化不能排除运行期删除路径。
- 涉及文件和符号：`ModuleRegistry.modules/register/getModule/getAllModules/getModulesByCategory/reset/initialize`；`RepositoryScreen.deleteLocalModule`；`ModuleManager.loadModules/loadSingleModule`；并发消费者 `WorkflowExecutor.executeWorkflowInternal`、API `ModuleHandler` 及后台服务。
- 预期不变量：注册表的单次读取/注册/重置/初始化必须线程安全；运行期“重置内建模块并重新加载用户模块”对所有读取者表现为一个不可穿透的事务，读取者可短暂等待但不能观察空/部分 registry；重复 ID 的后注册覆盖、加载顺序、模块对象、公开查询结果和删除 UI 不变。
- 修改前工作区核对：`ModuleRegistry.kt` 当前无用户或本目标 diff；`RepositoryScreen.kt` 仅有刚关闭 RH-065 的路径 helper import/调用，本项只包裹其相邻 registry 重建三行，不覆盖用户改动；暂存区为空。
- 修改内容：ModuleRegistry 增加一个受 `@Synchronized` 保护的包内 registry transaction 入口，并让 register、三条查询、reset、initialize 共用 object monitor；设置页删除把 reset、initialize、强制加载三个原调用包进同一事务。保留所有方法体、注册顺序和覆盖语义，仅增加同步边界；按 Ponytail 规则标明只有 profiling 证明争用时才升级为原子快照。
- 修复前验证：新增 `ModuleRegistryConcurrencyContractTest` 后执行固定环境聚焦测试，`:app:compileDebugUnitTestKotlin` 仅因 `withRegistryMutationLock` unresolved reference 失败，确认原 registry 没有可覆盖整段重建的共享边界。
- 修复后验证：同一聚焦测试实际执行并成功（14s），第二线程已开始 `getModule` 后在事务释放前不能完成、释放后正常完成；完整 `:app:testDebugUnitTest` 实际执行并成功（2s）；静态检查确认 6 条 registry 读写/初始化方法受同一 monitor 保护，删除的三段重建位于单一事务内；`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 为什么不构成功能变更：只阻止后台执行看到内部重建中间态；模块集合、覆盖规则、脚本格式、删除能力、公开 API 和业务行为均保持，唯一时序差异是极少发生的删除重建期间读取等待。
- 当前 diff 摘要：`ModuleRegistry.kt` 新增 1 个 4 行同步事务入口和 6 个同步注解；`RepositoryScreen.deleteLocalModule` 用 1 层事务包裹原 3 个调用；新增 40 行 `ModuleRegistryConcurrencyContractTest.kt`。
- 风险与重新打开条件：进程级 monitor 的常态读锁极短，文件 I/O 只在低频用户删除触发的显式重建事务内阻塞读取；不改变重复 ID 或脚本覆盖规则。若 profiler 证明 getModule 争用显著，应在保持原子快照语义的前提下升级为 copy-on-write/原子发布；出现重建中“模块未找到”日志或死锁测试时可按新证据补救一次。

### RH-067 — 模块安装失败和嵌套 ZIP 成功后会永久遗留 staging 目录

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/scripted/ModuleManager.kt + prepareInstall/commitInstall/InstallSession + 生命周期/存储泄漏 + 解压根不随失败清理且会话只保存嵌套 moduleRoot`
- 状态：`fixed`
- 证据与根因：`prepareInstall` 在 `/sdcard/vFlow/temp/install_<millis>` 解压完整外部 ZIP；创建目录之后，缺 manifest、缺 script、空 ID 三条路径直接返回 failure，Zip Slip/解析/文件异常则进入 catch，四类路径都不删除 staging。`StorageManager.clearOldTempFiles` 全仓无调用，且即使调用也只对顶层执行非递归 `delete()`，不能删除含解压文件的目录，因此任意畸形/超大导入可永久累积内容。代码还明确支持嵌套 manifest，但 `InstallSession.tempDir` 保存的是 `moduleRoot`；提交成功只删除该子目录，外层 `install_<millis>` 也会留下。仓库存在本地文件选择器和远程商店两条真实入口。
- 涉及文件和符号：`ModuleManager.InstallSession/prepareInstall/commitInstall`；调用方 `RepositoryScreen.installModuleLauncher/prepareStoreModuleInstall/commitLocalModuleInstall`；无效的兜底 `StorageManager.clearOldTempFiles`。
- 预期不变量：准备成功且尚待用户确认时 staging 内容必须保留；准备失败时递归删除整个已创建的 staging 根；提交成功后无论 ZIP 是否有外层目录都删除同一 staging 根。manifest 查找、嵌套 ZIP 支持、复制内容、错误 Result、覆盖确认和模块注册行为不变。
- 修改前工作区核对：`ModuleManager.kt` 当前仅含已关闭 RH-065 的路径 helper/三处接入；本项会在不重叠的 InstallSession 与准备/提交清理点修改。scripted 测试目录只有 RH-065 新测试和既有 manifest 测试，无用户改动；暂存区为空。
- 修改内容：新增 4 行包内 `failedModuleInstall`，递归删除可空 staging 根后保留原 Throwable 返回 failure；prepareInstall 保存 staging 根，三个结构校验失败出口与 catch 共用 helper。InstallSession 在原 moduleRoot 之外携带 stagingRoot，commit 成功从只删嵌套 moduleRoot 改为删除完整 stagingRoot。打开输入流失败发生在 staging 创建前，保持原直接 failure。
- 修复前验证：新增 `ModuleInstallStagingTest` 后执行固定环境聚焦测试，`:app:compileDebugUnitTestKotlin` 仅因 `failedModuleInstall` unresolved reference 失败，确认缺少统一失败清理入口。
- 修复后验证：首次聚焦测试成功（6s）但测试自身 nullable parent 调用产生编译 warning；绿灯后只把该测试准备语句改为 `requireNotNull`，重跑聚焦测试成功（1s）且输出干净，嵌套文件与 staging 根均消失。完整 `:app:testDebugUnitTest` 实际执行并成功（2s）；静态检查确认 staging 创建后的三个 early failure 与 catch 均清理、成功提交删除 stagingRoot 而非 moduleRoot；`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 为什么不构成功能变更：staging 是安装期内部临时数据，成功复制后或失败时都不再有消费者；只补齐生命周期，不改变合法 ZIP 内容、安装结果、模块数据格式、UI 或脚本能力。
- 当前 diff 摘要：`ModuleManager.kt` 新增 4 行失败 helper、InstallSession 增加 1 个 staging 字段、prepare 记录根并让 4 条失败路径清理、commit 改 1 行清理目标；新增 24 行 `ModuleInstallStagingTest.kt`。
- 风险与重新打开条件：准备成功且等待覆盖确认时仍保留 staging，这是必要会话数据；取消确认时 UI 当前没有显式 session disposal，属于另一条生命周期边界，需先确认 Compose 状态替换/页面退出契约再处理。不增加下载/解压大小上限（缺少产品阈值），也不修改通用 temp 清扫策略。若删除返回 false 的设备证据出现，再按文件占用/权限根因处理。

### RH-068 — 冲突安装取消或提交失败会遗弃已准备的 staging 会话

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/ui/repository/RepositoryScreen.kt、core/workflow/module/scripted/ModuleManager.kt + pending module conflict dialogs/commitInstall + 生命周期/存储泄漏 + 成功 prepare 后取消只清空状态且 commit catch 不释放会话目录`
- 状态：`fixed`
- 证据与根因：本地导入发现任意已注册同 ID 后把 InstallSession 放入 `pendingLocalModuleInstall`；系统返回/点外部和取消按钮均只赋 null。商店冲突对话框的 onDismiss/跳过只删下载 archive 并清空 pending，同样不删 session staging。确认覆盖时两条路径都会在开始提交前清空或提交后无条件清空 pending；`commitInstall` catch 保留 staging，因此复制/目录/注册前异常后 UI 只显示失败 toast、没有重试入口，目录失去引用。RH-067 新增的 stagingRoot 使该资源边界可由一个显式 disposal 入口可靠处理。
- 涉及文件和符号：`ModuleManager.InstallSession/commitInstall`；`RepositoryScreen` 的 store/local conflict `onDismissRequest`、dismiss button 和 confirm；`commitLocalModuleInstall`。
- 预期不变量：等待用户决定时会话保持；明确取消、跳过或 commit 返回（成功/失败）后完整 staging 根递归删除；商店 archive 的原清理、toast、覆盖确认、提交结果和注册行为不变。不得在确认提交读取 staging 之前提前删除。
- 修改前工作区核对：`ModuleManager.kt` 含已关闭 RH-065/RH-067，`RepositoryScreen.kt` 含 RH-065/RH-066；本项只增加会话 disposal、把现有成功清理移入 finally，并在四条对话框取消出口调用，不覆盖用户改动；暂存区为空。
- 修改内容：ModuleManager 新增显式 `discardInstall`，递归删除 session 的 stagingRoot；commit 删除原成功分支清理并在 finally 调用该入口，所以异常与正常返回都释放。商店冲突对话框的系统 dismiss/跳过、本地冲突对话框的系统 dismiss/取消均在把 pending 设空前调用同一入口；确认路径不提前清理，由 commit finally 负责。
- 修复前验证：在现有 staging 测试中新增真实嵌套 InstallSession disposal 用例，固定环境聚焦执行时 `:app:compileDebugUnitTestKotlin` 仅因 `ModuleManager.discardInstall` unresolved reference 失败，确认成功 prepare 后没有资源释放 API。
- 修复后验证：同一聚焦测试类实际执行并成功（5s），失败 cleanup 与显式 discard 都递归删除 staging；完整 `:app:testDebugUnitTest` 实际执行并成功（2s）；静态核对四条可见取消出口均按 discard→state null 顺序，两个 confirm 都由 commit finally 清理且不会提前删除；`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 为什么不构成功能变更：staging 是内部安装会话资源，取消或提交返回后没有产品消费者；只完成资源所有权，不改变任何合法模块、确认交互、错误文案、格式或脚本行为。
- 当前 diff 摘要：`ModuleManager.commitInstall` 将 1 行成功清理迁到 finally 并新增 3 行 disposal 方法；`RepositoryScreen` 四个 dismiss/cancel 块各增加 1 行；现有 `ModuleInstallStagingTest` 增加 21 行显式会话清理用例。
- 风险与重新打开条件：页面在冲突状态仍存时被导航销毁也会丢失内存引用，但 Compose onDispose 不能安全执行潜在大目录同步删除，临时启动无所有者线程也不可靠；本项覆盖全部显式终态。若出现页面退出残留计数或引入持久安装会话 owner，再以该证据处理销毁边界，不在本项阻塞主线程。

### RH-069 — 模块文件复制或加载失败仍返回安装成功

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/scripted/ModuleManager.kt + commitInstall/loadSingleModule + 错误传播/状态一致性 + 忽略文件操作 Boolean 且 loader 吞异常返回 Unit`
- 状态：`fixed`
- 证据与根因：commit 覆盖安装时忽略 `deleteRecursively()`、`mkdirs()` 和 `copyRecursively()` 的 Boolean，随后调用 `loadSingleModule`；该 loader 在 manifest/script 缺失时静默返回，在 JSON/读取/构造/注册异常时仅记录日志并吞掉，调用方无法知道失败，最终固定返回 `Result.success("安装成功")`。准备与冲突确认之间 staging 位于共享存储且存在真实时间窗口；源目录丢失时复制可失败，目标缺文件仍走 loader 静默分支。磁盘满、权限或旧目录无法删除也进入同一现有失败信号。UI 直接以 Result 显示成功 toast 并刷新列表，因此不是仅日志差异。
- 涉及文件和符号：`ModuleManager.commitInstall/loadSingleModule/loadModules`；消费方 `commitLocalModuleInstall`、商店确认分支；文件 API `deleteRecursively/mkdirs/copyRecursively`。
- 预期不变量：合法源目录继续覆盖复制、立即注册并返回原成功文案；任一目标准备/复制失败或复制后模块无法加载时 commit 返回 failure，沿用现有失败 toast；启动时批量加载仍逐目录容错并记录失败，不因单模块中断。脚本内容、覆盖确认和 registry 语义不变。
- 修改前工作区核对：`ModuleManager.kt` 当前目标 diff 为已关闭 RH-065/RH-067/RH-068；本项只抽取并检查其原 commit 文件操作、让 loader 返回结果，不覆盖用户改动；暂存区为空。
- 修改内容：新增包内 `installModuleFiles`，在任何目标删除前先确认 source 是目录，并检查旧目标递归删除、目标建目录和递归复制的 Boolean；失败统一抛入 `commitInstall` 现有 Result catch。`loadSingleModule` 从吞掉失败的 private Unit 改为包内 Boolean，缺文件和异常返回 false、成功注册后返回 true；commit 以 `check` 要求即时加载成功，批量 `loadModules` 继续逐目录调用并容错。
- 修复前验证：新增 `ModuleCommitContractTest` 后运行固定环境聚焦测试，`:app:compileDebugUnitTestKotlin` 因 `installModuleFiles` 不存在、`loadSingleModule` 为 private Unit 而编译失败，确认测试在缺失错误契约处先红。测试分别规定缺失 source 必须在删除旧 target 前失败，以及不完整模块目录不得被报告为已加载。
- 修复后验证：固定环境聚焦 `ModuleCommitContractTest` 实际执行并成功（4s）；完整 `:app:testDebugUnitTest` 实际执行并成功（2s，32 个 task 中 test task 执行）；静态核对 success 只在 `installModuleFiles` 与 `check(loadSingleModule(...))` 之后产生，批量加载仍忽略单目录 false 并继续；`git diff --check`、暂存区为空和 tracked Core 资产无变化检查均通过。
- 为什么不构成功能变更：只让已有 Result 与 UI 反映真实安装结果，不改变成功路径、文件布局、模块格式、脚本能力或错误交互。
- 当前 diff 摘要：`ModuleManager.kt` 新增约 13 行标准文件检查 helper，commit 用它替换无检查的删除/建目录/复制并验证 loader Boolean；loader 成功/失败分支增加明确返回值；新增 42 行 `ModuleCommitContractTest.kt`，无依赖或公开 API 变更。
- 风险与重新打开条件：source 缺失现在会保留现有 target；但 target 删除成功后若后续复制失败，本项不实现旧版本回滚，因为那需要原子目录交换与迁移契约。若出现已确认的数据丢失设备日志，可用新证据评估 staging target/backup rename；当前先停止伪报成功并保留最小补丁。

### RH-070 — ScriptedModule 的通用 Exception catch 理论上可吞协程取消

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/scripted/ScriptedModule.kt + execute catch + 取消/错误传播 + suspend 方法用 Exception 包住 progress 与同步 Lua 执行且未单独重抛 CancellationException`
- 状态：`rejected`
- 证据与根因：`execute` 的确把两个 suspend progress callback 与同步 `LuaExecutor.execute` 包在 `catch (Exception)` 中；WorkflowExecutor 外层又明确单独重抛 CancellationException，因此接口形态存在吞取消线索。但完整调用关系确认三个实际 callback（WorkflowExecutor、Lua wrapper、JavaScript wrapper）都只同步写日志/通知，没有挂起点或主动取消检查；当前 Lua 执行本身是不可协作取消的同步调用，且 Lua/JS wrapper 另起 `runBlocking` 的边界已由 RH-055 deferred 覆盖。仓内没有能在该 catch 内从当前父 Job 产生 CancellationException 的生产路径、失败日志或测试。
- 涉及文件和符号：`ScriptedModule.execute`；调用方 `WorkflowExecutor.executeWorkflowInternal`、`LuaExecutor.ModuleWrapperFunction`、`JsExecutor.JsModuleWrapperFunction`；外层取消契约 `WorkflowExecutor` 的 CancellationException catch。
- 未修改原因：只根据 suspend 签名添加重抛分支会修复一个当前不可达的理论路径，不满足实际影响门槛；也不能解决 RH-055 的同步解释器/独立 runBlocking 取消缺陷，容易把同一根因重新包装成小改动。
- 验证与当前 diff：逐一核对三个调用方 callback、Lua/JS bridge 和外层执行器取消边界；本项无生产或测试 diff。
- 风险、遗留事项和重新打开条件：若 progress callback 后续加入真实挂起调用、Lua 执行改为继承父 Job，或出现 ScriptedModule 把 CancellationException 转为 Failure 的可重复测试/日志，以新调用关系重新打开并增加单独重抛。

### RH-071 — 用户模块禁用魔法变量后仍收到已解析值

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/scripted/ScriptedModule.kt + execute input collection + 状态/输入解析 + VObject 迁移后两种 flag 分支都调用优先读取 magicVariables 的 getVariable`
- 状态：`fixed`
- 证据与根因：用户模块文档明确 `magic_variable=false` 表示不支持魔法变量，且脚本 `inputs` 是按该定义提供的参数。迁移前实现先分别读取 `context.variables` 与 `context.magicVariables`：flag=true 才优先已解析值，false 始终传原值。提交 `bc3bdb205` 将两者替换成 `context.getVariable`，该方法固定优先 magicVariables；当前 false 分支因此也拿到解析值。WorkflowExecutor 会为字符串参数统一填充 magicVariables，故配置为 false 的真实工作流步骤仍会把 `{{...}}`/`[[...]]` 替换后交给脚本。迁移还留下 `vObj is VString` 位于 `vObj !is VNull` 的 else-if 中，确定不可达，进一步证明来源区分在迁移中丢失。
- 涉及文件和符号：`ScriptedModule.execute` 输入收集；`ExecutionContext.getVariable`；`WorkflowExecutor.executeWorkflowInternal` 参数预解析；契约文档 `docs/wiki/README.md` 的 `magic_variable` 与 `inputs` 说明；历史提交 `bc3bdb205` 前后实现。
- 预期不变量：flag=true 时继续优先使用 WorkflowExecutor 已写入的解析值，缺少解析值时使用原参数；flag=false 时始终使用原参数，即使同 key 存在 magicVariables；两者都只向 Lua 暴露原 VObject 的 raw 值。manifest 格式、UI 开关、变量语法、脚本和其他模块不变。
- 修改前工作区核对：`ScriptedModule.kt` 当前没有用户或本目标 diff；scripted 测试目录仅含 RH-065/RH-067/RH-069 及既有 manifest 测试，暂存区为空。
- 修改内容：新增包内 `resolveScriptedModuleInput`，flag=true 时只在存在同 key 已解析值时优先 magicVariables，否则回退原 variables；flag=false 时只读取原 variables；两种来源统一解包 raw。`execute` 的输入循环调用该函数，删除不再需要的 VariableResolver import 和原来逻辑互斥、实际同源的分支。
- 修复前验证：固定环境聚焦 `ScriptedModuleInputResolutionTest` 在输入选择入口不存在时，`:app:compileDebugUnitTestKotlin` 仅以两处 `resolveScriptedModuleInput` unresolved reference 失败，确认测试先红。两项测试分别固定启用时使用 resolved、禁用时保留 `{{source.value}}` 原文。
- 修复后验证：同一聚焦测试实际执行并成功（4s，生产与测试均重新编译）；完整 `:app:testDebugUnitTest` 实际执行并成功（4s，test task 执行）；静态核对 ScriptedModule 不再用 `getVariable(inputDef.id)` 或 VariableResolver，helper 两条来源与 flag 一一对应；`git diff --check`、暂存区为空和 tracked Core 资产无变化检查均通过。聚焦编译重报该文件基线已有的 `No cast needed` warning，和本项无关且无行为影响，未顺手清理。
- 为什么不构成功能变更：恢复 manifest 已公开开关和迁移前实现的输入语义，不新增解析方式、字段或脚本能力。
- 当前 diff 摘要：`ScriptedModule.kt` 新增 11 行输入来源 helper，以 1 行调用替换原 14 行错误分支并删除 1 个 import；新增 42 行 `ScriptedModuleInputResolutionTest.kt`，无依赖、公开 API 或 manifest 格式变更。
- 风险与重新打开条件：本项不改变 WorkflowExecutor 对所有步骤参数的统一预解析，只在用户模块边界尊重其显式 flag；启用时已解析值存在便不做二次解析，保持迁移前语义并避免把解析结果里的字面变量语法再次展开。若后续文档正式取消 false 的字面保留语义，以新契约重新打开。

### RH-072 — Lua 用户模块链会把 image/file 类型降成字符串

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/execution/LuaValueConverter.kt、core/workflow/module/scripted/ScriptedModule.kt + coerceToLua/coerceToKotlin/wrapToVariable + 类型边界/正确性 + manifest 声明复杂 VType 但 Lua bridge 与最终包装均走字符串兜底`
- 状态：`fixed`
- 证据与根因：`JsonOutput.toOutputDefinition` 从提交 `68b12e31a` 起把 `image` 映射为 `VTypeRegistry.IMAGE`，提交 `6c672aa73` 又加入 `file`；用户模块指南明确把 image 列为输出类型，并给出 `ImportImage -> AdjustImage -> ApplyMask -> return final.image` 的完整 Lua 示例。内建图像模块实际输出 `VImage`，但 `LuaValueConverter.coerceToLua` 只特殊处理基础 VObject、VScreenElement/VCoordinate，VImage/VFile 落入 `value.toString()`；反向转换也没有 userdata 分支。Lua wrapper 把该字符串转回 VString，`AdjustImageModule.getVariableAsImage` 因此失败。即使脚本最终返回，`ScriptedModule.wrapToVariable` 没有 image/file 分支，仍生成 VString，与自身 OutputDefinition 类型契约冲突。
- 涉及文件和符号：`LuaValueConverter.coerceToLua/coerceToKotlin`；`LuaExecutor.ModuleWrapperFunction`；`ScriptedModule.wrapToVariable`；`JsonOutput.toOutputDefinition`；`ImportImageModule`/`AdjustImageModule`；文档 `docs/wiki/README.md` 与 `docs/wiki/file.md` 完整示例。
- 预期不变量：VImage/VFile 经过 Kotlin→Lua→Kotlin 边界必须保留同一 VObject 类型和值，使脚本能把内建模块输出传给下一个模块；manifest image/file 输出必须生成对应 VImage/VFile，已经是该类型时不得重复或字符串化。字符串、数字、布尔、list/dictionary、VCoordinate/VScreenElement 和未知 userdata 的既有转换不变。
- 修改前工作区核对：`LuaValueConverter.kt` 当前无用户或本目标 diff；`ScriptedModule.kt` 只有刚关闭 RH-071 的输入来源 helper/调用，本项修改其独立输出包装分支；暂存区为空。
- 修改内容：`LuaValueConverter` 对 VImage/VFile 使用现有 Luaj `CoerceJavaToLua` userdata，反向遇到 userdata 时只恢复这两类对象，其他 userdata 继续字符串化。`ScriptedModule` 将现有输出包装提取为包内函数并增加 image/file 分支：已有对象原样保留，URI 字符串按显式 type hint 包装；原 list 分支同时删除编译器已证明恒成功的可空 cast，不改变元素。
- 修复前验证：真实 `LuaComplexTypeBridgeTest` 编译并执行，旧实现的 VImage/VFile 两项都在 identity 断言处失败，证明它们实际被字符串化。桥接修复绿灯后再新增 `ScriptedModuleOutputTypeTest`，在输出包装入口缺失时四处 unresolved reference 编译失败，分别约束 image/file 的既有对象与 URI 返回值。
- 修复后验证：桥接测试单独成功（3s）；桥接与四项输出测试联合实际执行并成功（3s，生产/测试重新编译且无 warning）；完整 `:app:testDebugUnitTest` 实际执行并成功（2s，test task 执行）。静态调用链确认 `ModuleWrapperFunction` 的输出/参数和脚本最终 result 分别经过双向 converter 与 `wrapScriptedModuleOutput`，image/file OutputDefinition 与消费方类型一致；未知 userdata 仍走 `value.toString()`；`git diff --check`、暂存区为空和 tracked Core 资产无变化检查均通过。
- 为什么不构成功能变更：恢复 manifest 类型映射和官方脚本示例已经承诺的能力，不增加新类型、Lua API、字段或业务流程。
- 当前 diff 摘要：`LuaValueConverter.kt` 增加 3 个 import、1 个正向分支和 1 个受限反向 userdata 分支；`ScriptedModule.kt` 的原私有包装逻辑移为包内函数并增加 2 个复杂类型分支；新增 30 行 `LuaComplexTypeBridgeTest.kt` 与 42 行 `ScriptedModuleOutputTypeTest.kt`，无依赖、manifest 或公开 API 变更。
- 风险与重新打开条件：只允许 VImage/VFile 保持 userdata；其他 Java userdata 继续沿用字符串兜底，避免扩大脚本对象暴露面。URI 字符串按 manifest 显式类型包装，不验证实际文件内容，延续现有 VImage/VFile 的惰性资源语义。若 Luaj 升级改变 userdata identity 或出现序列化失败，以真实测试重新打开。

### RH-073 — 畸形用户模块 manifest 在注册成功后才触发字段崩溃

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/scripted/{ModuleManager.kt,ScriptedModule.kt} + loadSingleModule/getInputs/getOutputs/requiredPermissions + 输入校验/崩溃 + Gson 可注入坏集合元素而 loader 未触发现有惰性转换就先注册并返回 true`
- 状态：`fixed`
- 证据与根因：本地文件选择器允许导入任意 ZIP。Gson 可在 Kotlin 声明的 `List<JsonInput>`、`List<JsonOutput>`、`List<String>` 中注入 JSON null；`loadSingleModule` 解析后只构造 ScriptedModule，构造器不迭代这三张表，随即注册并返回 true，commit 因而显示安装成功。随后 RepositoryScreen 的模块详情直接调用 `getInputs()`，ActionPicker 直接遍历 `requiredPermissions`，API/编辑器也有多处无保护 `getInputs/getOutputs`；null 元素会在 `toInputDefinition`、`toOutputDefinition` 或 `startsWith` 处确定抛异常。当前仅 RepositoryScreen 的 outputs/permission 部分入口有局部 runCatching，不能保护其 inputs 和其他调用方。
- 涉及文件和符号：`ModuleManager.loadSingleModule/commitInstall`；`ScriptedModule.getInputs/getOutputs/requiredPermissions`；消费方 `RepositoryScreen` 模块详情、`ActionPickerSheet`、`ActionEditorSheet`、`ModuleHandler`、`ToolSchemaGenerator`。
- 预期不变量：合法 manifest 继续构造、注册和安装；inputs/outputs/permissions 的现有访问器若会抛异常，必须在注册前由同一加载 Result 捕获并返回 false，不能把无效模块发布到全局 registry。optional 列表缺失/null 继续按空列表支持；不新增字段规则或改变合法未知 type 的现有 fallback。
- 修改前工作区核对：`ModuleManager.kt` 只有 RH-065/RH-067～RH-069 已关闭修改；`ScriptedModule.kt` 只有 RH-071/RH-072 已关闭修改。本项只调整 loader 构造点并新增包内工厂，不覆盖用户改动；暂存区为空。
- 修改内容：新增包内 `createValidatedScriptedModule`，构造 ScriptedModule 后依次访问 `getInputs()`、`getOutputs()`、`requiredPermissions`，三者均成功才返回；`loadSingleModule` 改为调用该工厂，并保持 `ModuleRegistry.register` 位于验证之后。没有添加新的 schema、循环或字段规则。
- 修复前验证：固定环境聚焦测试在工厂不存在时先以 `createValidatedScriptedModule` unresolved reference 失败；接入工厂后再次实际执行，`inputs:[null]`、`outputs:[null]`、`permissions:[null]` 三项均按预期抛出并通过拒绝断言，证明现有惰性访问器在注册前被触发。第四项合法 manifest 暴露的 category NPE 属于 Gson 默认值绕过的独立 RH-074，未通过补测试字段掩盖。
- 修复后验证：RH-074 修复后同一聚焦测试 4 项全部成功（4s），三项畸形拒绝没有回归；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）。静态顺序确认工厂第 44～46 行预计算三个访问器、loader 第 191 行才注册；`git diff --check`、暂存区为空和 tracked Core 资产无变化检查均通过。
- 为什么不构成功能变更：把已有字段转换失败提前到现有安装/加载 failure 边界，不定义新 schema、不改变合法 manifest、UI、格式或脚本能力。
- 当前 diff 摘要：`ModuleManager.kt` 新增 10 行验证工厂并让 loader 构造点调用它；新增 55 行 `ScriptedModuleManifestValidationTest.kt`（同时覆盖 RH-074 默认值）。该生产文件 numstat 与 RH-065/RH-067～RH-069 累计，不能从工作树统计单独拆分。
- 风险与重新打开条件：本项只保证当前三个公开惰性访问器可安全调用，不发明 options 内容、ID 字符集或未知类型拒绝规则；若出现其他具体字段导致已注册模块崩溃，以真实 JSON 样本扩展同一验证入口一次。

### RH-074 — Gson 绕过 Kotlin 默认构造导致可选模块元数据为 null

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/scripted/{ModuleManifest.kt,ScriptedModule.kt} + ModuleManifest category/author/version + 空值/兼容性 + Gson 缺失字段不调用 Kotlin 默认参数并把文档可选元数据注入为运行期 null`
- 状态：`fixed`
- 证据与根因：用户模块指南的 manifest 表明确把 `category`、`author`、`version` 标为非必填；`ModuleManifest` 虽为三者声明 Kotlin 默认值，但生产使用 Gson 反射构造，缺失字段不会调用 Kotlin 默认参数。RH-073 的合法“只含必填字段”测试实际执行后，`ScriptedModule` 构造在把运行期 null `category` 传给非空 `ActionMetadata` 时稳定抛出 NPE，完整堆栈定位 `ScriptedModule.kt:64`；即使只局部修 category，author/version getter 也会以声明为非空但实际 null 的值向 UI/API 返回，属于同一反序列化根因。
- 涉及文件和符号：`ModuleManifest.category/author/version`；`ScriptedModule.metadata/author/version`；解析入口 `ModuleManager.prepareInstall/loadSingleModule`；文档 `docs/wiki/README.md` manifest 字段表；验证 `ScriptedModuleManifestValidationTest.missing optional lists remain valid`。
- 预期不变量：省略或显式传 null 的三项可选元数据分别使用现有默认值 `用户脚本`、`Unknown`、`Unknown`；显式非空值原样保留；必填 id/name/description、manifest JSON 格式、注册/安装流程、分类映射和公开模块行为不变。
- 修改前工作区核对：`ModuleManifest.kt` 当前没有用户或本目标 diff；`ScriptedModule.kt` 仅含已关闭 RH-071/RH-072 修改；`ModuleManager.kt` 含已关闭 RH-065/RH-067～RH-069 与进行中的 RH-073 工厂。本项只校正外部 JSON 数据模型的真实可空性并在唯一 ScriptedModule 消费边界回退，不覆盖用户改动；暂存区为空。
- 修复前验证：固定环境聚焦 `ScriptedModuleManifestValidationTest` 实际执行 4 项；三项畸形集合拒绝通过，合法省略可选字段用例在 `ActionMetadata.<init>` 的非空 category 检查处失败，得到真实行为红灯而非编译错误。该用例将继续断言三项默认值，不能通过向测试 JSON 补字段规避失败。
- 修改内容：把 `ModuleManifest.category/author/version` 如实声明为 nullable，同时保留 Kotlin 直接构造时的原默认参数；`ScriptedModule` 用一个局部 category 值和两个 getter 在唯一消费边界分别回退 `用户脚本`、`Unknown`、`Unknown`。没有新 DTO、Gson adapter 或解析层。
- 修复后验证：扩充合法用例以同时断言 category/author/version 默认值后，固定环境聚焦测试仍在同一 category NPE 处失败，确认红灯没有被测试修饰掩盖；生产修复后同一 4 项测试成功（4s），完整 app 单测成功（2s）。编译输出干净，`git diff --check`、暂存区为空和 tracked Core 资产无变化检查均通过。
- 为什么不构成功能变更：只兑现文档已经声明的可选字段语义和源码已经写下的默认值，不新增 manifest 字段、分类、作者/version 规则或脚本能力。
- 当前 diff 摘要：`ModuleManifest.kt` 三个类型各增加 nullable 标记；`ScriptedModule.kt` 新增 1 个 resolved category 局部值并在三处消费增加原默认值回退；与 RH-073 共用同一测试文件的合法用例增加 3 个断言。
- 风险与重新打开条件：本项不猜测必填字段缺失时的默认值，也不扩展到 inputs/outputs 内部子字段；若具体合法 manifest 样本证明其他文档可选字段仍因 Gson 默认值绕过失败，以新 JSON 和调用栈另行登记。

### RH-075 — 省略 magic_variable 会被 Gson 静默解释为 false

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/scripted/ModuleManifest.kt + JsonInput.acceptsMagicVariable/toInputDefinition + 默认值/输入语义 + Gson 缺失 primitive Boolean 不调用 Kotlin 默认参数而写入 false`
- 状态：`fixed`
- 证据与根因：用户模块指南明确把 `magic_variable` 标为非必填且默认 true；快速开始及多个正式 manifest 示例都省略该字段。`JsonInput` 虽声明 `Boolean = true`，但生产 Gson 反射构造不会调用 Kotlin 默认参数，缺失 primitive Boolean 会保留 JVM 默认 false；`toInputDefinition` 直接把该值同时传给 `acceptsMagicVariable` 与 `acceptsNamedVariable`。WorkflowExecutor 会准备已解析值，而 RH-071 已证明 ScriptedModule 根据该 flag 选择原始/已解析来源，因此省略字段的真实模块会静默得到与文档相反的原始字面值。
- 涉及文件和符号：`ModuleManifest.kt` 的 `JsonInput.acceptsMagicVariable/toInputDefinition`；消费 `ScriptedModule.resolveScriptedModuleInput`；契约 `docs/wiki/README.md` 字段表、快速开始和示例 manifest。
- 预期不变量：JSON 省略 `magic_variable` 时得到 true；显式 false 继续得到 false，显式 true 继续得到 true；InputDefinition 的 magic/named 两个既有开关保持同步，manifest 格式、变量语法和脚本能力不变。
- 修改前工作区核对：`ModuleManifest.kt` 只有刚关闭 RH-074 的三个 nullable 标量类型修改；`ScriptedModule.kt` 含已关闭 RH-071/RH-072/RH-074；现有 `ModuleManifestTest` 无工作区 diff。本项只改 JsonInput 单一字段的外部表示和现有映射，不覆盖用户改动；暂存区为空。
- 修改内容：把外部 JSON 字段 `acceptsMagicVariable` 如实声明为 nullable，同时保留 Kotlin 直接构造的默认 true；`toInputDefinition` 在唯一消费点以 true 回退，并让 magic/named 两个既有开关继续使用同一 resolved 值。没有添加 Gson adapter 或新解析层。
- 修复前验证：固定环境聚焦 `ModuleManifestTest` 实际执行 3 项；既有输出类型与显式 false 用例通过，省略字段用例在 `acceptsMagicVariable` 期望 true、实际 false 的断言处失败，得到与文档偏差的真实行为红灯。
- 修复后验证：同一聚焦 3 项成功（4s）；scripted 包全部测试成功（1s，test task 实际执行），包含 RH-071 的显式 true/false 输入来源测试；完整 `:app:testDebugUnitTest` 成功（1s，test task 实际执行）。测试 XML 为 3 tests/0 failures，静态确认两个 InputDefinition 开关共用回退值；`git diff --check`、暂存区为空和 tracked Core 资产无变化检查均通过。
- 为什么不构成功能变更：恢复文档和源码已经承诺的默认值，不新增字段、解析方式或变量能力；显式配置的 true/false 行为不变。
- 当前 diff 摘要：`ModuleManifest.kt` 的单个 Boolean 增加 nullable 标记并新增 1 个回退局部值，两处赋值改用该值；现有 `ModuleManifestTest.kt` 新增 2 项真实 Gson 回归测试及必要 imports。
- 风险与重新打开条件：本项不为 enum options 或其他输入子字段发明校验规则；若 Gson 升级开始调用 Kotlin 构造器，nullable 回退仍保持相同可见语义。仅在新测试或文档改变默认值时重新打开。

### RH-076 — 畸形模块在验证失败前已覆盖磁盘目标

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/scripted/ModuleManager.kt + prepareInstall/commitInstall/createValidatedScriptedModule + 验证时序/数据一致性 + prepare 只校验结构与 ID 而 commit 先破坏性复制后才触发 manifest 惰性校验`
- 状态：`fixed`
- 新证据与根因：RH-073 新增的 `inputs:[null]`、`outputs:[null]`、`permissions:[null]` 可重复证明 manifest 能通过当前 prepare 的文件/ID/path 检查，但会在 `createValidatedScriptedModule` 失败。两条真实导入入口都以 prepare success 创建会话；若 ID 已存在，用户确认覆盖后 `commitInstall` 先由 `installModuleFiles` 删除旧目标并复制新内容，随后 `loadSingleModule` 才触发校验并返回 false。结果虽已由 RH-069 正确报告 failure，却已经丢失原有效磁盘模块并留下畸形目标；进程内旧 registry 还会暂时保留旧对象，重启后消失，形成磁盘/运行状态不一致。RH-073 只保证“注册前验证”，没有覆盖“破坏性复制前验证”，本项以新 JSON/调用关系建立不同指纹。
- 涉及文件和符号：`ModuleManager.prepareInstall/commitInstall/installModuleFiles/loadSingleModule/createValidatedScriptedModule`；UI 两条调用链 `installModuleLauncher`、`prepareStoreModuleInstall` 及冲突覆盖对话框。
- 预期不变量：只有通过现有 ScriptedModule 三个访问器校验的源模块才能产生 InstallSession；畸形 manifest 必须在任何冲突提示、目标删除或复制前由 prepare failure 返回。合法 ZIP、覆盖确认、目标布局、提交时再次从磁盘加载注册及错误文案保持不变；不新增 schema。
- 修改前工作区核对：`ModuleManager.kt` 含已关闭 RH-065/RH-067～RH-069/RH-073；`ModuleManifest.kt` 含 RH-074/RH-075；现有目标均属于本目标且暂存区为空。本项只把 RH-073 已有验证入口接到 prepare 的会话构造边界，不改 installModuleFiles 或已关闭错误传播逻辑。
- 修改内容：新增包内 `createValidatedInstallSession`，复用原 ID 非空、规范化目标路径检查和 RH-073 的 `createValidatedScriptedModule`，三者成功后才构造原 InstallSession；`prepareInstall` 保存现有 scriptFile 并用其内容调用该入口。`commitInstall` 仍从复制后的磁盘重新加载并注册，不缓存预检对象。
- 修复前验证：新增 `ModuleInstallPreflightTest` 后运行固定环境聚焦测试，`:app:compileDebugUnitTestKotlin` 仅因两处 `createValidatedInstallSession` unresolved reference 失败，确认 prepare 尚无可测试的验证会话边界。
- 修复后验证：同一聚焦测试 2 项成功（3s），证明 RH-073 畸形 manifest 无法产生会话、合法会话保留原 manifest/moduleRoot/stagingDir；scripted 包全部测试成功（757ms），完整 `:app:testDebugUnitTest` 成功（1s），test task 均实际执行。静态调用顺序确认 prepare 第 133 行进入 preflight、第 157 行的 destructive copy 只在后续 commit；`git diff --check`、暂存区为空和 tracked Core 资产无变化检查均通过。
- 为什么不构成功能变更：只把相同合法性判定提前到安装事务的安全边界，避免失败安装破坏旧数据；合法模块、可见确认流程、脚本能力、公开 API 与数据格式不变。
- 当前 diff 摘要：`ModuleManager.kt` 新增 12 行 preflight helper，prepare 保存 scriptFile、用约 9 行调用替换原 ID/path/session 直返；新增 59 行 `ModuleInstallPreflightTest.kt`。该生产文件 numstat 与 RH-065/RH-067～RH-069/RH-073 累计。
- 风险与重新打开条件：prepare 会比原来多读一次 script，commit 仍从复制后的磁盘重新读取以防会话期间源变化；模块导入是低频路径，正确性收益明确高于该重复读取。若后续引入原子目录交换，可用新证据处理复制中途失败，但不在本项扩大为回滚架构。

### RH-077 — enum 输入缺失或含 null options 仍被注册

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/scripted/ModuleManifest.kt + JsonInput.options/toInputDefinition + 输入校验/UI 正确性 + 文档要求 enum options 为非空字符串数组但转换把缺失与坏元素直接发布到 InputDefinition`
- 状态：`fixed`
- 证据与根因：用户模块指南的字段表明确写明 `options` 虽通常可选，但 `type="enum"` 时必填，值必须是字符串数组。当前 `toInputDefinition` 对 enum 的 null/缺失 options 直接替换为空列表；ActionEditor/StandardControlFactory 随后构建无项目 dropdown，用户无法选择合法值。Gson 还可向声明为 `List<String>` 的字段注入 `options:[null]`，当前转换不会迭代元素，RH-073/RH-076 的访问器预检因此也不会拒绝，并把运行期 null 发布给多个假设 `List<String>` 的 UI/补全调用方。
- 涉及文件和符号：`ModuleManifest.kt` 的 `JsonInput.options/toInputDefinition`；消费方 `ActionEditorSheet`、`StandardControlFactory.createChipGroup/bindDropdown`、`InputDefinition.normalizeEnumValueOrNull`；契约 `docs/wiki/README.md` 的 inputs 字段表与 enum 示例；安装前置校验 RH-076。
- 预期不变量：非 enum 输入省略/null options 继续映射为空列表；enum 必须提供至少一个非 null 字符串选项；合法选项顺序和值保持原样。失败由现有 prepare/load Result 边界捕获，不新增 manifest 字段、控件或默认选项。
- 修改前工作区核对：`ModuleManifest.kt` 只有已关闭 RH-074/RH-075 修改，现有 `ModuleManifestTest` 只有 RH-075 新用例；`ModuleManager` 的 RH-076 preflight 已会调用 `getInputs`。本项只校正 JsonInput 外部 options 元素可空性与现有转换验证，不覆盖用户改动；暂存区为空。
- 修改内容：把外部 `JsonInput.options` 元素如实声明为 nullable；`toInputDefinition` 先拒绝任意显式 null 元素，再要求 enum 的过滤后列表非空，并把保序的非空字符串列表传给原 InputDefinition。非 enum 的缺失/null options 继续得到空列表。
- 修复前验证：固定环境聚焦 `ModuleManifestTest` 实际执行 6 项；原三项继续通过，合法 enum 保真通过，enum 缺失 options 与 `options:[null]` 两项都因旧实现没有抛异常而在 `assertThrows` 处真实失败。
- 修复后验证：同一聚焦 6 项成功（4s）；scripted 包全部测试成功（832ms），完整 `:app:testDebugUnitTest` 成功（2s），test task 均实际执行。测试 XML 为 6 tests/0 failures；静态确认 `createValidatedInstallSession` → `createValidatedScriptedModule` → `getInputs` 会在产生会话前到达两条 require；`git diff --check`、暂存区为空和 tracked Core 资产无变化检查均通过。
- 为什么不构成功能变更：执行文档已经声明的 manifest 有效性规则，只拒绝无法形成既有 enum 交互的无效数据；合法模块格式、选项、UI 和脚本语义不变。
- 当前 diff 摘要：`ModuleManifest.kt` 的 options 元素类型增加 nullable 标记，转换新增约 6 行标准库验证/过滤并替换 1 个赋值；现有 `ModuleManifestTest.kt` 新增 3 项 enum 回归测试与 1 个 import。
- 风险与重新打开条件：不新增重复选项、空字符串或 defaultValue 必须属于 options 等尚未明确的额外规则；若文档以后允许动态/空 enum，再以新契约重新打开。

### RH-078 — 用户模块 ZIP 解压没有展开大小或条目上限

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/scripted/ModuleManager.kt + prepareInstall ZipInputStream loop + 资源/无界增长 + 任意本地或仓库 ZIP 逐项 copyTo 公共 staging 且不限制展开字节、条目数或深度`
- 状态：`deferred`
- 证据与根因：本地文件选择器允许用户选择任意 ZIP，远程商店下载也调用同一 prepare；解压循环对每个 entry 直接 `zip.copyTo(file.outputStream())`，随后 `walkTopDown` 全量搜索 manifest，没有压缩大小、累计展开字节、条目数或深度边界。畸形/压缩炸弹可长时间占用 IO 并填满 `/sdcard/vFlow/temp`；RH-067/RH-068 能在正常异常/取消终态清理 staging，但无法在存储耗尽或进程被杀时保证回收。另一方面用户模块指南没有定义任何大小/文件数上限，RH-043 对当前公开商店样本的核对仅见 KB 级文件且无 OOM/磁盘故障数据。
- 涉及文件和符号：`ModuleManager.prepareInstall` 的 ZipInputStream 循环与 `walkTopDown`；本地/商店入口 `installModuleLauncher`、`prepareStoreModuleInstall`；临时根 `StorageManager.tempDir`。
- 未修改原因：可靠修复必须同时定义压缩包大小、累计展开字节、条目数/深度及超过限制时的用户错误契约；只信任 entry size 或 Content-Length 不能覆盖未知值、chunked/压缩炸弹，任取 10/50/100 MiB 都会改变当前可安装内容。没有产品阈值或资源数据时不猜测，也不把通用磁盘配额架构塞进局部循环。
- 验证与当前 diff：逐行核对两条输入链、ZipInputStream 解压、staging 清理和现有文档；本项无生产或测试 diff，RH-076 只前移 manifest 校验，不声称限制资源规模。
- 风险、遗留事项和重新打开条件：恶意或误打包 ZIP 仍可耗尽公共存储/IO。产品定义明确上限，或出现展开字节统计、磁盘耗尽日志/测试后重新打开；实现时应按实际复制字节累计并在同一失败清理边界终止，而不是只看元数据。

### RH-079 — 用户模块可用重复 ID 覆盖内建模块

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/{ModuleRegistry.kt,scripted/ModuleManager.kt} + register/isModuleInstalled + 模块覆盖/产品契约 + 用户模块后注册同 ID 会替换内建对象`
- 状态：`rejected`
- 证据与根因：ModuleRegistry 对重复 ID 记录 warning 后按明确的 map 赋值语义用后注册对象覆盖；启动顺序是先 initialize 内建模块、再 load 用户模块，因此覆盖可跨重启持续。该行为并非无提示破坏：本地和商店两条安装链都用同一 registry 的 `isModuleInstalled` 检测任意现有 ID，随后分别显示“检测到 ID 已存在，是否覆盖安装”和“模块冲突，如何处理”的明确确认，只有用户点击覆盖才提交。用户模块指南把 ID 定义为唯一并“建议”以 `user.` 开头，没有声明该前缀强制或禁止内建 ID。
- 涉及文件和符号：`ModuleRegistry.register/initialize`、`ModuleManager.isModuleInstalled/loadModules`；`RepositoryScreen` 两个 conflict dialog；中英文 `dialog_module_exists_message/dialog_module_conflict_message`；`docs/wiki/README.md` ID 规则。
- 未修改原因：拒绝内建 ID、把重复注册变成 failure 或为用户模块加命名空间都会改变用户明确确认后的现有覆盖能力及持久模块解析，属于产品规则/API 语义变更。当前没有测试、文档或失败日志证明覆盖只应限于用户模块之间。
- 验证与当前 diff：核对启动注册顺序、两条导入/确认链、双语文案和文档字段表；本项无代码 diff。RH-076 保证坏模块不能进入覆盖会话，但不限制合法重复 ID。
- 风险、遗留事项和重新打开条件：用户确认后脚本模块可替代同 ID 内建行为；删除该用户模块会经现有 reset/initialize 恢复内建模块。仅当产品明确禁止内建覆盖、增加命名空间规则或出现绕过确认的调用方时重新打开。

### RH-080 — 手工模块目录名与 manifest ID 不一致时删除目标错误

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/scripted/ModuleManager.kt、ui/repository/RepositoryScreen.kt + loadSingleModule/deleteLocalModule + 路径归属/删除正确性 + loader 以任意目录注册 manifest ID 而删除按 ID 重新构造目录`
- 状态：`rejected`
- 证据与根因：`loadModules` 会扫描 modules 下任意目录并以其中 manifest ID 注册，设置页删除 ScriptedModule 时则用 `resolveModuleDirectory(modulesDir, module.id)` 构造目标；若外部手工放置目录名为 `folderA`、manifest ID 为 `user.module`，删除会检查不存在的 `modules/user.module`，随后 reset/reload 又从 `folderA` 注册原模块并仍显示“已删除”。但应用内唯一生产安装路径 `commitInstall` 始终以经过 RH-065 校验的 manifest ID 创建目标目录，用户模块指南也只文档化“打包 ZIP→模块管理→导入模块”，没有直接向公共目录部署或任意目录名契约。
- 涉及文件和符号：`ModuleManager.loadModules/loadSingleModule/commitInstall`、`RepositoryScreen.deleteLocalModule`、`resolveModuleDirectory`；`docs/wiki/README.md` 安装步骤。
- 未修改原因：当前所有受支持生产入口都维持目录名=ID，不存在可达故障。为未声明手工状态修复需要让 ScriptedModule 携带来源目录、建立 ID→目录索引或扫描删除候选，都会增加持久/运行状态并可能删除含重复 ID 的错误目录，风险高于理论收益。
- 验证与当前 diff：对照 loader、commit、delete 和文档安装路径；本项无代码 diff，RH-065 只保证按 ID 构造的破坏路径不越界。
- 风险、遗留事项和重新打开条件：用户直接操作 `/sdcard/vFlow/modules` 并使用不匹配目录名时，UI 删除无效。若文档/产品正式支持手工部署、出现设备日志或增加返回 sourceDir 的 loader 契约，以该新证据重新打开并优先记录真实来源而非猜测扫描目标。

### RH-081 — ModuleManager.hasLoaded 的无锁检查可能重复加载

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/scripted/ModuleManager.kt + hasLoaded/loadModules + 并发/重复工作 + Boolean 检查与置位未同步使两个调用可同时扫描注册`
- 状态：`rejected`
- 证据与根因：Application、TriggerService、VoiceTriggerService、权限恢复和 MainActivity 都调用 loadModules，`hasLoaded` 是普通 Boolean；理论上两个非 force 调用能同时看到 false 并重复扫描。完整生命周期核对显示 Android 同进程创建任何组件前必先执行 VFlowApplication.onCreate，其中已顺序 initialize/load；常态服务和权限恢复随后只会观察 true。MainActivity 明确传 force=true 进行一次主动重载，删除路径的 force load 则位于 RH-066 的 registry transaction 内。即使非常规并发首次调用发生，两边只把相同目录的同 ID ScriptedModule 重复赋值到已同步 registry，不 clear、不追加集合，也没有对象 identity 消费契约。
- 涉及文件和符号：`ModuleManager.hasLoaded/loadModules/loadSingleModule`；调用方 VFlowApplication、TriggerService、VoiceTriggerService、MainActivity、WorkflowPermissionRecovery、RepositoryScreen；`ModuleRegistry.register/withRegistryMutationLock`。
- 未修改原因：当前最多是低频重复 I/O/对象构造，没有状态丢失、崩溃、资源泄漏或可见结果证据；给 hasLoaded 再加锁不能消除显式 force 重载，且若单独锁它还会与 registry monitor 引入新的锁顺序。无性能数据时不增加同步层。
- 验证与当前 diff：核对全部六类调用、Application/Service 初始化顺序和 registry 覆盖语义；本项无代码 diff。
- 风险、遗留事项和重新打开条件：非常规测试/入口可能重复读取同一目录并重复 warning。出现重复加载耗时 trace、不同对象 identity 被缓存导致错误、或绕过 Application 的进程模型后重新打开；修复时应统一整个 load transaction，而不是只把 Boolean 改为 volatile。

### RH-082 — staging 与商店归档使用毫秒时间戳命名

- 指纹：`app + ModuleManager.prepareInstall、RepositoryScreen.prepareStoreModuleInstall + install_<millis>/repo_module_<millis>.zip + 并发/路径碰撞 + 同一毫秒的两个导入会复用文件或目录`
- 状态：`rejected`
- 证据与根因：prepare 的 staging 目录和商店下载 archive 均只用 `System.currentTimeMillis()` 命名；若同一进程两个对应调用在同一毫秒启动，会命中相同路径，prepare 还会先递归删除已存在目录。不过两条入口均由模块管理页面的文件选择/下载确认交互驱动，仓库没有自动批量导入、并发测试、碰撞日志或残留样本；商店字节下载完成时序与本地系统 picker 返回也没有可重复的同毫秒条件。
- 涉及文件和符号：`ModuleManager.prepareInstall` 的 tempDir；`RepositoryScreen.prepareStoreModuleInstall` 的 archiveFile；两条 UI scope 调用。
- 未修改原因：目前只有概率推演，未证明实际影响；把命名改 UUID 会修改已通过验证的临时路径而没有行为红灯，违反“理论优化/修复不处理”门槛。RH-067/RH-068 已覆盖有证据的 staging 生命周期，不以新包装重复打开。
- 验证与当前 diff：核对两处时间戳命名及全部调用方；本项无代码 diff。
- 风险、遗留事项和重新打开条件：未来增加批量/自动并发安装或测试能稳定造成同路径时，以新调用关系重开并统一使用 UUID；单纯代码审美不重开。

### RH-083 — 弱等于把不可数字化的非空文本当成空字符串

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/logic/ConditionEvaluator.kt + looseEquals 空字符串回退 + 正确性/条件判断 + 空值分支用 OR 合并使任一空字符串与不可数字化非空文本相等`
- 状态：`fixed`
- 证据与根因：`looseEquals` 在任一 `asString()` 为空且双方不能同时转数字时，计算两个 empty 标志后返回 `empty1 || empty2`。空字符串一侧因此已足以让结果恒 true，`"" == "hello"`。同一函数的公开规则写明双方不能转数字时应回退文本比较，测试注释也声明不可数字化字符串应按文本比较。VList/VDictionary 始终可按长度转数字，新增边界测试确认非空集合当前不会进入错误回退，故不把冗余类型子句扩大为实际根因。该错误来自 VObject 迁移提交 `bc3bdb205` 的同一实现，不是本目标已有修改。
- 涉及文件和符号：`ConditionEvaluator.looseEquals/isEmptyValue`；真实消费方为 If/While/DoWhile 及内建值比较约束，操作符由编辑器公开为弱类型“等于/不等于”。
- 预期不变量：空字符串与数值 0 继续按现有弱类型规则相等；空字符串与空列表/字典继续相等；空字符串与不可数字化非空文本必须不等；非空列表/字典与空字符串继续不等；其他数字、布尔、严格等于、文本和存在性操作符不变。
- 修改前工作区核对：`ConditionEvaluator.kt` 与现有 `ConditionEvaluatorTest.kt` 当前均无用户或本目标 diff；分支/HEAD 未漂移、暂存区为空，现有工作区改动均已在 RH-001～RH-082 记录。
- 修复前验证：在现有纯 JVM 测试加入空字符串对非空文本、非空列表/字典及两种空容器的边界断言；固定环境聚焦测试实际执行 70 项，只有 `empty string does not equal non-empty text` 在第 386 行失败，集合与空值不变量通过。
- 修改内容：删除双方不能共同数字化时按 empty flag 提前返回的 6 行；代码自然继续到原有数字/布尔尝试及最终忽略大小写的文本比较。没有新增 helper、分支、类型规则或日志；逐次条件判断是高频纯函数，回归测试比记录每次比较值更可诊断且不会泄漏用户数据。
- 为什么不构成功能变更：只恢复函数注释、现有测试说明及编辑器弱类型语义已声明的“不能数字化则比较文本”；空字符串与 0、空容器、数字/布尔转换及其他操作符保持不变。
- 修复后验证：固定环境同一聚焦测试成功（4s，70 tests/0 failures）；完整 `:app:testDebugUnitTest` 成功（1s，test task 实际执行）；`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 当前 diff 摘要：`ConditionEvaluator.kt` 仅删除 6 行错误短路；现有 `ConditionEvaluatorTest.kt` 新增 3 项边界测试共 18 行，无依赖或公开 API 变更。
- 风险与重新打开条件：本项不重新定义全部 PHP/Shortcuts 弱类型矩阵，只修有明确内部契约的空字符串文本比较。若新测试或产品文档明确要求空字符串等于任意非空文本，或其他弱类型边界出现可重复偏差，以对应证据另开指纹。

### RH-084 — 外层 Else 会读取已闭合异类块内的内层 If 结果

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/logic/IfModule.kt + ElseModule.findPreviousStepInSameBlock + 控制流/块配对 + 反向扫描对其他 pairing 的 start/end 使用相反计数方向使已闭合块内的 If 看似同层`
- 状态：`fixed`
- 证据与根因：Else 反向扫描同一 IF pairing 时按 `EndIf -> nestingLevel++`、`If -> nestingLevel--` 正确跳过已闭合内层 If；但遇到其他 pairing 却执行 `BLOCK_END -> nestingLevel--`、`BLOCK_START -> nestingLevel++`。合法结构 `outer If / Loop / inner If / EndIf / EndLoop / outer Else / EndIf` 从 outer Else 向后依次得到 Loop End=-1、inner EndIf=0，随后把 inner If 当作 nestingLevel 0 的所属条件并立即返回。若 outer=true、inner=false，Else 会错误进入本应跳过的分支。历史提交 `c5e028a2` 明确为修复“内嵌循环时 ELSE 异常触发”加入该计数，证明预期是读取配对外层 If，而当前混合嵌套仍偏离该意图。
- 涉及文件和符号：`ElseModule.execute/findPreviousStepInSameBlock`；配对模型 `BlockBehavior.pairingId/type`；执行输入 `ExecutionContext.stepOutputs`。编辑器和 AI metadata 均允许 If、Loop 的一般嵌套，没有禁止“循环内再含 If”的结构。
- 预期不变量：Else 只读取同一 IF pairing 中最近一个尚未被 EndIf 闭合的 If；已闭合的内层 If 无论位于 Loop/While/ForEach/DoWhile 等其他块内外都必须跳过。简单 If/Else、If 内含无内层 If 的循环、直接嵌套 If、无匹配结构的既有结果保持不变。
- 修改前工作区核对：`IfModule.kt` 当前无用户或本目标 diff；RH-083 只修改 ConditionEvaluator 及其测试，暂存区仍为空。
- 修复前验证：通过 `ElseModule.execute` 的公开入口构造上述 7 步合法结构，分别给 outer/inner 写入 true/false 结果；固定环境聚焦测试实际执行 1 项，旧实现返回 Success 并在“应为 Signal”断言处失败。仓库已有 `BlockNavigator.findBlockStartPosition` 正是按同一 pairing 反向匹配 start/end，计划让 Else 复用它并删除重复错误扫描，再运行聚焦与完整 app 单测。
- 修改内容：Else 直接复用既有 `BlockNavigator.findBlockStartPosition` 得到同一 IF pairing 的所属起点，并删除 33 行重复反向扫描；通过位置安全取得步骤 ID 后沿用原 stepOutputs/跳转逻辑。没有增加新抽象或日志；现有步骤级执行诊断已记录 Else 进入/跳过结果，测试固定配对算法即可定位该纯控制流错误。
- 为什么不构成功能变更：If/Else 的既有契约就是 Else 读取自己的配对 If；补丁只恢复合法嵌套结构的归属，不改变块格式、跳转目标、编辑交互或公开模块 API。
- 修复后验证：固定环境同一聚焦测试成功（4s，1 test/0 failures）；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）；`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 当前 diff 摘要：`IfModule.kt` 用 2 行既有 BlockNavigator 调用替换 1 行私有调用并删除 33 行错误 helper；新增 59 行 `ElseModuleTest.kt`，无依赖或数据格式变更。
- 风险与重新打开条件：共享 navigator 已被循环尾、Break 和执行范围等路径使用，其同 pairing 嵌套算法有现有验证；若出现 malformed block 的新行为差异，应先由 normalizer/编辑器契约确定如何处理，不能为无效交叉结构恢复混合计数启发式。

### RH-085 — 数字型循环次数会把小数静默截断

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/logic/LoopModule.kt + validate/execute count conversion + 输入校验/循环正确性 + String 路径要求可无损转 Long 而 Number/VNumber 直接 toLong 截断小数`
- 状态：`fixed`
- 证据与根因：`parseLoopCountFromString` 明确只接受 Long 或能无损等于 Long 的有限 Double，因此 `"2.5"` 被拒绝、`"3.0"` 被接受；但静态 Number 校验只看 `count.toLong() > 0`，执行的 VNumber 分支也直接 `raw.toLong()`。同一个值 2.5 因来源类型不同会分别“参数无效”与“静默执行 2 次”。模块描述为固定“次数”，AI input hint 明确写 literal integer，历史提交 `20c27752` 又专门加入无损整数解析以兼容 `3.0`，证明截断不是设计规则。
- 涉及文件和符号：`LoopModule.parseLoopCountFromString/validate/execute`；输入可来自编辑器 Number、命名/魔法变量经 WorkflowExecutor 包装为 VNumber；状态消费 `CountLoopState.totalIterations`。
- 预期不变量：正整数的 Byte/Short/Int/Long/Float/Double、整数样式字符串及 `3.0` 字符串继续得到相同 Long 次数；小数、非有限值、超出 Long 范围、非数字、0 和负数必须在压栈前失败，不能截断或饱和；循环输出与迭代时序不变。
- 修改前工作区核对：`LoopModule.kt` 与现有 `LoopModuleTest.kt` 当前无用户或本目标 diff；RH-083/RH-084 修改位于其他生产/测试文件，暂存区为空。
- 修复前验证：在现有测试分别约束静态校验和运行时执行；首轮固定环境聚焦测试实际执行 4 项，原有两项整数样式字符串用例通过，新增小数两项失败。随后把同一输入域扩为 `2.5`、`Infinity`、`1.0E20` 并聚合失败详情，旧实现的两条测试都报告 `accepted=[2.5, Infinity, 1.0E20]`，证明三类非法 Number 在校验与执行路径均被接受，不是编译或环境错误。
- 修改内容：现有 String 解析入口改用标准库 `BigDecimal.longValueExact()`，精确拒绝小数、非有限文本和 Long 范围外值；静态 Number 与运行时 VNumber 只把原值转换为字符串并复用同一入口。没有新增转换 helper、最大次数或超时规则。
- 为什么不构成功能变更：固定次数循环及 AI 输入契约本来要求整数；合法正整数与整数样式字符串继续得到相同 Long 次数，只阻止无法无损表示为 Long 的值被截断或饱和。
- 修复后验证：固定环境同一聚焦测试成功（3s，4 tests/0 failures），覆盖原有 `"3.0"` 静态/运行时成功以及三类非法数值在两条路径被拒绝且不压栈；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）；`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 当前 diff 摘要：`LoopModule.kt` 10 行增加、9 行删除，统一三条输入来源的精确 Long 转换；现有 `LoopModuleTest.kt` 新增 42 行两项回归测试，无依赖、公开 API 或数据格式变更。
- 风险与重新打开条件：本项刻意不限制合法 Long 的最大循环次数，仍由现有工作流停止/超时设置管理；若产品以后允许小数舍入或定义较小上限，须以明确业务契约重新打开，不能恢复隐式 `toLong()` 截断。

### RH-086 — UI 事件等待吞掉工作流取消并在已取消 Job 上重试

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/ui/UiSessionBus.kt + waitForEvent CancellationException catch + 取消/生命周期 + session 活跃时吞取消并在已取消 Job 上立即再次调用 flow.first`
- 状态：`fixed`
- 证据与根因：Activity 与悬浮窗的 Show 模块都直接挂起在 `UiSessionBus.waitForEvent`；工作流手动停止会 cancel registry 中的 Job，最大执行时间则由 `withTimeout` 取消同一执行协程。`waitForEvent` 捕获 `CancellationException` 后仅在 session 已关闭时返回，否则继续 while；但父 Job 已处于 cancelled 状态，下一次 `flow.first()` 会立即再次抛出 CancellationException，于是继续吞掉并重试，执行 Job/finally 无法完成且可形成紧密异常循环。引入该分支的提交 `65890da2` 旨在修复事件启动时序，没有定义取消应脱离结构化并发。
- 涉及文件和符号：`UiSessionBus.waitForEvent`；调用方 `ShowActivityModule.execute`、`ShowFloatWindowModule.execute`；取消入口 `WorkflowExecutor.stopExecution` 与 `withTimeout(maxExecutionTime)`。
- 预期不变量：挂起等待中的父协程被取消时必须原样传播 CancellationException，使执行器进入既有取消/finally 路径；正常事件仍返回原事件，已关闭/不存在的 session 仍返回 null，其他异常仍按现有日志返回 null。不得把取消转换为 UI 关闭事件或新增会话/产品语义。
- 修改前工作区核对：`UiSessionBus.kt` 与现有 boundary 测试没有用户或本目标 diff；RH-085 已在其他文件闭环，分支/HEAD 未漂移、暂存区为空。
- 修复前验证：首版直接 coroutine 测试被 local JVM 的 `android.util.Log` mockable stub 以 `Method d not mocked` 干扰，属于测试环境错误，未作为行为红灯；未全局开启 `returnDefaultValues` 或增加模拟框架。随后把原样重抛策略收敛为计划由 catch 调用的包内入口，固定环境聚焦测试仅以 `rethrowUiSessionCancellation` unresolved reference 编译失败，得到生产传播边界尚不存在的有效红灯。
- 修改内容：新增一条包内两行取消传播边界，`waitForEvent` 的 CancellationException catch 在保留一次阶段日志后调用它；删除按 session 活跃状态返回 null 或继续循环的 6 行分支。事件、closed/null 与普通异常处理均保持原样。
- 为什么不构成功能变更：协程取消是执行器停止与超时机制，不是 UI 事件或业务结果；原样传播只恢复现有结构化并发契约，不新增关闭动作、界面交互、会话状态或公开 API。
- 修复后验证：固定环境聚焦 `UiSessionBusCancellationTest` 成功（4s，1 test/0 failures），证明传播边界抛回同一个 CancellationException；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）；`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 当前 diff 摘要：`UiSessionBus.kt` 5 行增加、8 行删除（含补齐基线缺失文件末尾换行），新增 21 行 JVM 测试；无依赖、公开 API 或数据格式变更。
- 风险与重新打开条件：本项不主动关闭可见 Activity/悬浮窗，也不替执行器定义 `destroy_on_exit` 语义；若设备日志或资源计数证明取消后宿主/会话残留，应以两种宿主的真实生命周期证据登记独立资源所有权问题。若未来出现不是父 Job 取消却由 `flow.first()` 抛出的 CancellationException 样本，再按对应 Flow 契约重开。

### RH-087 — UI 宿主关闭通知依赖正在销毁的 scope 且会重建已注销 tombstone

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/{core/workflow/module/ui/UiSessionBus.kt,ui/common/DynamicUiActivity.kt,ui/float/DynamicFloatWindowService.kt} + notifyClosed/onDestroy/closeFloatWindow + 生命周期/状态泄漏 + closed 事件异步派发到即将取消的 scope 且 map 下标赋值重建已 unregister session`
- 状态：`fixed`
- 证据与根因：DynamicUiActivity 注释明确 onDestroy 必须通知总线“防止工作流无限等待”，但先调用 `super.onDestroy()`，再用随 Lifecycle DESTROY 取消的 `lifecycleScope.launch` 执行 emit/notify；Float Service 的 close 同样先 `serviceScope.launch`，随后 `stopSelf()`，onDestroy 又在同一调用栈 cancel 该 scope，closed 协程可在执行前被取消。正常 EndActivity/EndFloatWindow 还会先 `unregisterSession` 再关闭宿主；宿主晚到的 `notifyClosed` 使用 `activeSessions[id] = false`，因此在删除后重新插入无清理路径的 false tombstone，每次正常 UI 会话都可增长 map。
- 涉及文件和符号：`UiSessionBus.notifyClosed/registerSession/unregisterSession`；`DynamicUiActivity.onDestroy`；`DynamicFloatWindowService.closeFloatWindow/onDestroy`；清理调用方 `EndActivityModule.execute`、`EndFloatWindowModule.execute`。
- 预期不变量：宿主关闭必须同步向仍注册的 session 尝试发布一次现有 `type="closed"` 事件并标记 inactive，使已在 `flow.first()` 等待的工作流可继续；已注销 session 的晚到关闭不得重新创建 activeSessions 条目。已有 event 字段、End 模块 unregister、Activity/Service 关闭动作和 UI 交互不变。
- 修改前工作区核对：上述三个生产文件中只有 `UiSessionBus.kt` 含刚关闭 RH-086 的取消传播 diff，Activity/Float Service 无用户或目标 diff；本项将在独立闭包通知与宿主调用点追加最小改动，暂存区为空。
- 修复前验证：第一项固定环境测试直接执行真实 register→unregister→notifyClosed，并通过反射只读 `activeSessions`；旧实现因 key 被重建而在 `assertFalse` 真实失败。随后加入订阅真实 session event flow 的同步关闭测试，聚焦编译仅因 `UiSessionBus.closeSession` unresolved reference 失败，确认总线尚无可供两个宿主可靠调用的同步 closure 边界。
- 修改内容：`notifyClosed` 改用 `ConcurrentHashMap.replace`，只更新仍存在的 session；新增包内 `closeSession`，在当前销毁调用栈以现有 event flow 的 `tryEmit` 发布同字段 closed UiEvent，再标记 inactive。Activity onDestroy 和 Float Service close 都直接调用该入口，删除两个易被各自生命周期取消的 launch。
- 为什么不构成功能变更：closed 事件、组件值、宿主关闭时机、End 模块注销和 UI 操作均未改变；补丁只让注释已经要求的关闭通知可靠完成，并阻止已删除内部状态重新出现。
- 修复后验证：固定环境聚焦 `UiSessionBusLifecycleTest` 成功（3s，2 tests/0 failures），真实 SharedFlow 订阅收到 sessionId/type/组件值一致的 closed 事件且状态关闭，unregister 后晚到 notify 不再产生 key；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）。`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化；编译仅重报两个宿主基线已有的 Parcelable API deprecated warning。
- 当前 diff 摘要：RH-087 在 `UiSessionBus.kt` 增加同步 closure 并将 1 处赋值改为 replace，Activity 1 行调用替换 5 行 launch，Float Service 2 行替换 6 行 launch；新增 69 行两项真实总线状态/事件测试。`UiSessionBus.kt` 工作树累计 numstat 13/9 同时包含 RH-086，不能仅按文件统计拆分。
- 风险与重新打开条件：`tryEmit` 在当前 flow 配置（额外容量 50、DROP_OLDEST）不会挂起；有订阅者时直接唤醒，尚无订阅者时 inactive 状态使后续 wait 返回 null。若以后把 event flow 改为零容量且要求关闭事件必达，应以新流配置测试重开；主动取消宿主所有权仍不在本项。

### RH-088 — Activity 返回键事件在立即销毁时可能被生命周期取消或被 closed 抢先

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/ui/common/DynamicUiActivity.kt、core/workflow/module/ui/UiSessionBus.kt + handleBackPress/emitEvent + 事件交付/生命周期 + lifecycleScope 异步投递 back_pressed 后立即 finish 使销毁取消投递且 closed 可先到达`
- 状态：`fixed`
- 证据与根因：交互 Activity 的 `handleBackPress` 先以 `lifecycleScope.launch(Dispatchers.IO)` 异步调用 `emitEvent(back_pressed)`，但不等待该 Job 开始就立即 `finish()`；Activity 销毁会取消 lifecycleScope，因而 back_pressed 没有先于销毁完成的 happens-before。RH-087 又按原注释要求在 `onDestroy` 当前调用栈同步发布 closed，使原有竞态更清晰：closed 可先进入同一 session flow，异步 back_pressed 也可能在销毁时直接被取消。ShowActivityModule 明确在 `destroy_on_exit=false` 时不把 back_pressed 当作退出，而是把它写入当前事件并继续执行块内监听模块，证明该事件不是可丢弃的诊断通知。
- 涉及文件和符号：`DynamicUiActivity.handleBackPress/onDestroy`；`UiSessionBus.emitEvent/closeSession`；消费方 `ShowActivityModule.execute` 的 `destroyOnExit && event.type == "back_pressed"` 分支。
- 预期不变量：物理返回键发生时，back_pressed 必须在调用 `finish()` 和随后发布 closed 之前同步进入已注册 session 的现有事件流；closed 通知、Activity 实际关闭、destroy_on_exit 的既有分支、组件值和其他 UI 事件保持不变。
- 修改前工作区核对：`DynamicUiActivity.kt` 与 `UiSessionBus.kt` 只有已关闭 RH-086/RH-087 的目标 diff，无用户改动；本项只会增加一个同步非挂起投递入口并替换返回键的一处异步 launch，暂存区为空。
- 修复前验证：在真实 UiSessionBus flow 上先启动订阅，再依次调用计划中的同步事件入口与 RH-087 的 closeSession，固定环境聚焦测试仅因 `UiSessionBus.tryEmitEvent` unresolved reference 编译失败，确认当前没有能在 `finish()` 前完成投递的非挂起边界。
- 修改内容：UiSessionBus 新增两行包内 `tryEmitEvent`，直接复用现有 SharedFlow 的 `tryEmit`；RH-087 的 closeSession 也改为复用它。Activity 返回键处理在主线程收集组件值后直接投递 back_pressed，再执行原 `finish()`；删除易被销毁取消的 IO launch。没有改变返回键是否关闭 Activity。
- 为什么不构成功能变更：back_pressed 事件、finish、closed 和 destroy_on_exit 分支均已存在；只建立代码意图要求的发送顺序，不新增交互、事件类型、公开 API 或业务规则。
- 修复后验证：固定环境同一聚焦测试成功（4s，3 tests/0 failures），真实 flow 依次收到 `back_pressed`、`closed`，RH-087 的状态/清理两项同时保持通过；完整 `:app:testDebugUnitTest` 成功（1s，test task 实际执行）。`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化；编译只重报 Activity 基线已有的 Parcelable API deprecated warning。
- 当前 diff 摘要：RH-088 在 `UiSessionBus.kt` 新增两行同步投递入口并让 closeSession 复用；Activity 2 行直接调用替换 5 行异步 launch；现有未跟踪的 `UiSessionBusLifecycleTest.kt` 新增约 25 行顺序用例。两个生产文件累计 diff 同时含 RH-086/RH-087，不能仅按文件 numstat拆分。
- 风险与重新打开条件：当前 flow 有活跃订阅者和 50 项额外容量时可按调用顺序接收；若以后改为零容量、返回键允许不关闭 Activity，或出现按键早于订阅者的设备证据，以新流配置/产品契约重新打开。本项不处理工作流取消后的宿主所有权，见 RH-089。

### RH-089 — 工作流取消会跳过 UI End 模块并失去宿主/session 所有权

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/{core/execution/WorkflowExecutor.kt,core/workflow/module/ui/blocks/CreateActivityModule.kt,CreateFloatWindowModule.kt,core/workflow/module/ui/UiSessionBus.kt} + cancellation/finally/EndActivity/EndFloatWindow + 生命周期/资源所有权 + 取消从 waitForEvent 退出整个执行而唯一关闭与 unregister 位于不会再执行的 End 模块`
- 状态：`deferred`
- 证据与根因：RH-086 使手动 stop 与 maxExecutionTime 的 CancellationException 正确从 ShowActivity/ShowFloatWindow 的 `waitForEvent` 传播；该异常直接离开 `executeWorkflowInternal`，不会运行块尾 EndActivity/EndFloatWindow。两条 End 模块是唯一会发送 close 命令并 `unregisterSession` 的工作流路径；WorkflowExecutor 的 NonCancellable finally 只释放 wakelock、工作目录、registry、日志和通知，且 `initialContext` 局限于 try 内，没有 UI 资源清单。因而取消时两个 ConcurrentHashMap flow、activeSessions 条目及可见 Activity/悬浮窗都可脱离已结束执行而继续存在。
- 涉及文件和符号：`WorkflowExecutor.execute` 的 CancellationException/finally；`ShowActivityModule.execute`、`EndActivityModule.execute`；`ShowFloatWindowModule.execute`、`EndFloatWindowModule.execute`；`UiSessionBus.registerSession/unregisterSession/sendCommand`。
- 未修改原因：仅 unregister 会让仍可见宿主失去命令流并不断向不存在的事件流发送；仅在 Show 的 catch 清理又覆盖不了取消发生在块内监听模块期间。可靠修复需要执行上下文拥有可枚举的 session 资源及宿主类型，并在 NonCancellable finally 定义关闭/脱离策略；当前 Activity 没有 session 定向的外部关闭 Intent，command SharedFlow 又是 replay=0，宿主订阅前发送 close 可丢失。更关键的是 `destroy_on_exit` 只定义返回键分支，没有说明用户停止/超时后宿主应关闭还是脱离工作流继续显示；两种选择都会改变可见行为。
- 验证与当前 diff：逐段核对 stop/timeout→RH-086 传播→execute catch/finally、两条 End 唯一清理入口、context 可见范围和 command flow 配置；本项无生产或测试 diff，RH-087/RH-088 只修宿主主动销毁与返回事件顺序，不声称执行取消会回收宿主。
- 风险、遗留事项和重新打开条件：取消等待中 UI 的工作流可留下三个 session map 条目和可见宿主直到用户自行关闭/进程退出。产品明确“停止/超时必须关闭”或“宿主脱离后继续独立存在”的语义，并提供 Activity/Service 可确认的 session owner/close 协议及设备生命周期测试后重新打开；不得用部分 map 清理作为替代。

### RH-090 — 非法时区 ID 被静默当成 GMT 执行

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/data/GetCurrentTimeModule.kt + validate/execute timezone resolution + 输入校验/时间正确性 + 期待 getTimeZone 抛错但 Java 对未知 ID 静默返回 GMT`
- 状态：`fixed`
- 证据与根因：模块输入提示要求 IANA 时区并实现了“无效的时区”验证分支，但 `TimeZone.getTimeZone("Asia/Shanghi")` 不抛异常而返回 ID=`GMT`，所以现有 catch 永远无法拒绝这种拼写错误。execute 重复调用同一宽松 API，即使动态变量、导入或 API 绕过编辑器验证，也会把未知 ID 当 GMT 成功输出，与用户请求时区产生确定偏差。固定 JDK 对 `Asia/Shanghai`、UTC/GMT/常见 GMT offset 与错误 ID 的实测确认了该回退契约。
- 涉及文件和符号：`GetCurrentTimeModule.validate/execute`；输入 `timezone`；输出 time、日期分量与 weekday。
- 预期不变量：空时区继续使用设备默认；合法 IANA、UTC/GMT、现有 Java legacy ID 和标准 offset 继续解析；未知 ID 在静态 validate 返回 invalid，在运行时返回现有 Failure 类型，绝不能静默使用 GMT。格式选择与合法时区输出不变。
- 修改前工作区核对：`GetCurrentTimeModule.kt` 与现有测试无用户或本目标 diff；当前其他未提交改动均已在 RH-001～RH-089 落账，暂存区为空。
- 修复前验证：在现有模块测试中用 `Asia/Shanghi` 约束 validate 与 execute，并以六种合法形式作兼容保护；固定环境聚焦实际执行 4 项，原时间戳和合法形式通过，错误 ID 的两项分别因实际 validate=true、execute=Success 而失败。
- 修改内容：新增包内标准库 `resolveTimeZone`：空值返回设备默认，优先用 `ZoneId.of` 支持 IANA/GMT/offset，再兼容 Java available legacy IDs；无法解析返回 null。execute 在计算任何时间前返回现有 Failure，随后所有 Calendar/formatter 共用解析结果；validate 调用同一入口。删除重复且宽松的 `getTimeZone(String)` 分支。
- 为什么不构成功能变更：源码、错误文案和输入提示已经声明非法时区应失败；只让现有失败契约可达，不改变任何合法时区、格式、API 或业务规则。
- 修复后验证：固定环境同一聚焦测试成功（4s，4 tests/0 failures），明确覆盖 `Asia/Shanghai`、UTC、GMT、GMT offset、PST legacy 与纯 offset；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）。`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 当前 diff 摘要：`GetCurrentTimeModule.kt` 新增约 9 行解析入口，以一个 timezone 对象替换 execute 的重复分支，并将 validate 收敛为同一判定；现有 `GetCurrentTimeModuleTest.kt` 新增 3 项测试并提取测试上下文构造。无依赖、公开 API 或持久格式变化。
- 风险与重新打开条件：大小写错误的非标准 ID 现在按源码已有意图失败；六类现有/标准合法形式有回归保护。若 Android 设备的 available IDs 与 JDK 测试集合差异导致已记录合法 ID 被拒绝，以设备 ID 样本重新打开；不能恢复未知值→GMT 回退。

### RH-091 — ISO 8601 与星期名称没有一致表达所选时区

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/data/GetCurrentTimeModule.kt + ISO/weekday formatting + 时间/输出一致性 + 本地时间附加字面 Z 且星期 formatter 未设置请求时区`
- 状态：`fixed`
- 证据与根因：格式选项明确命名 `iso_8601`，但实现使用 pattern `yyyy-MM-dd'T'HH:mm:ss.SSS'Z'`；单引号使 Z 成为固定字符，同时 formatter 又被设置为设备或用户请求时区，因此 Asia/Shanghai 的本地 08:00 会被输出为 `08:00...Z`，其中 Z 按 ISO 8601 声明 UTC，表示了错误 instant。相同 execute 中 year/month/day 与 `weekday_number` 从请求时区 Calendar 取得，而 `SimpleDateFormat("EEEE", Locale.getDefault())` 没有设置 timezone，故跨日期边界时 `weekday` 文本可与数字及日期互相矛盾。
- 涉及文件和符号：`GetCurrentTimeModule.execute` 的 FORMAT_ISO_8601 分支与 weekdayName；timezone 输入及 time/weekday/weekday_number 输出。
- 预期不变量：ISO 输出必须保留当前 instant 和所选时区，UTC 可使用 Z、非 UTC 必须携带真实 numeric offset；weekday 名称必须按同一个所选时区和现有设备 locale 格式化。timestamp、日期数字、其余格式与语言规则不变。
- 修改前工作区核对：`GetCurrentTimeModule.kt` 与测试仅有刚关闭 RH-090 的目标 diff，无用户改动；本项只会提取两条可固定 instant 测试的 formatter 边界并替换原两处表达式，暂存区为空。
- 修复前验证：用 epoch instant + Asia/Shanghai 约束 ISO 为 `1970-01-01T08:00:00.000+08:00`，用同一 instant + America/Los_Angeles/Locale.US 约束星期为 Wednesday；固定环境聚焦测试仅因 `formatIso8601Time`/`formatWeekdayName` unresolved reference 编译失败，确认当前两条不可独立验证且生产表达式仍含上述错误。
- 修改内容：新增两个各 4 行的包内 formatter：ISO pattern 使用标准 `XXX` offset 并显式设置所选时区；weekday formatter 保留调用方 locale 并显式设置同一时区。execute 的原 ISO 分支和 weekday 表达式分别改为调用它们，其余 Calendar/格式分支不动。
- 为什么不构成功能变更：修复标准格式名、timezone 输入及同一输出对象内部已经承诺的语义冲突，不新增格式、字段或交互；其他输出保持原样。
- 修复后验证：固定环境同一聚焦测试成功（3s，6 tests/0 failures），RH-090 的四项同时无回归；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）。`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 当前 diff 摘要：`GetCurrentTimeModule.kt` 新增两个小型格式函数并替换两处原表达式；现有测试新增 2 项固定 instant/timezone/locale 回归。该文件累计 diff 同时包含 RH-090，不能仅按 numstat 拆分。
- 风险与重新打开条件：UTC 下 `XXX` 仍输出 Z，非 UTC 输出 `±HH:mm`，均为同一 ISO offset 契约；weekday 语言仍随设备 locale。若外部消费者错误依赖旧的伪 Z 字符串，需要以明确 API 兼容证据重新评估迁移，但不能继续把本地时间标为 UTC。

### RH-092 — 大离散随机范围被 Int 饱和截断

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/data/RandomVariableModule.kt + execute numeric stepped range + 数值溢出/随机范围正确性 + 离散步数先转 Int 使超过 Int.MAX_VALUE 的合法上半区永久不可达`
- 状态：`fixed`
- 证据与根因：数字模式把 max 明确定义为“上限（包含）”、step 定义为步进值，四个输入均为 NUMBER、允许运行时变量且没有最大范围约束；执行却用 `(max - min) / step` 后直接 `toInt()`。JVM 浮点转 Int 对超范围值饱和，因此 `min=0`、`max=4294967294`、`step=1` 会得到 `stepsCount=2147483647`，`randomStep` 永远不超过该值，合法且精确可表示的 `2147483648..4294967294` 整段永远不会生成。当前范围小于等于 Int.MAX_VALUE 时算法本身不受该根因影响。
- 涉及文件和符号：`RandomVariableModule.execute` 的 range/stepsCount/randomStep 计算；输入定义 `min/max/step`；输出 `randomVariable`。
- 预期不变量：任何可由 Double 精确表达、离散步数低于 Long 安全转换边界的有限合法范围都必须从完整 `0..stepCount` 选择索引，不能因 Int 窄化丢掉上半区；现有小范围、包含上下界、步进对齐、整数模式输出和错误 Result 语义保持不变。非有限或连 Long 都无法表示的步数不得再静默饱和为部分范围。
- 修改前工作区核对：`RandomVariableModule.kt` 与对应测试路径当前均无用户或本目标 diff；分支/HEAD 与账本一致，暂存区为空，现有未提交修改均已映射到 RH-001～RH-091。
- 修复前验证：新增纯 JVM 步数边界测试，要求 0～4294967294、步长 1 得到 4294967294L，同时约束小数步长和非有限/超 Long 范围；固定环境聚焦测试仅因 `calculateRandomStepCount` unresolved reference 编译失败，确认旧实现没有保留完整步数的可测试边界。
- 修改内容：新增 4 行包内步数计算，只接受有限、顺序正确、正步长且低于 Long 安全转换边界的范围；execute 用该 Long 结果和标准库 `LongRange.random()` 替换 IntRange，非法范围返回现有参数错误类型及新增双语具体原因。随机算法、合法小范围公式与整数模式包装均保持原样。
- 修复后验证：固定环境同一聚焦测试成功（5s，3 tests/0 failures）；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）。`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 为什么不构成功能变更：候选只恢复现有“上限包含+指定步长”的范围语义，不新增随机类型、参数、交互、格式或业务规则。
- 当前 diff 摘要：`RandomVariableModule.kt` 新增 6 行纯边界函数并以 LongRange 替换原 4 行 IntRange 计算；新增 28 行 `RandomVariableModuleTest.kt`；中英文资源各新增 1 条非法范围原因。无依赖或公开 API 变更。
- 风险与重新打开条件：Double 的离散步数达到 `Long.MAX_VALUE.toDouble()` 时无法再区分 Long 上界相邻整数，因此明确失败而不截断；这远高于 Double 可精确区分的整数范围。若出现合法小范围分布、包含上界或错误 Result 回归，以新测试重新打开；不为更大范围实现自定义大整数随机算法。

### RH-093 — JSON 对象与 null 被降级为普通字符串

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/data/ParseJsonModule.kt + execute result conversion + 类型边界/解析正确性 + org.json 容器与 NULL sentinel 直接交给 VObjectFactory 后落入字符串兜底`
- 状态：`fixed`
- 证据与根因：路径命中对象时 `navigateJson` 返回 `JSONObject`，命中 JSON null 时返回非 Kotlin null 的 `JSONObject.NULL` sentinel；execute 直接把两者交给 `VObjectFactory.from`。该工厂只递归支持 Kotlin Collection/Map，并将未知对象转换成 `VString(value.toString())`，所以对象输出变为 JSON 文本、null 变为普通字符串 `"null"`。模块的 `first_value` 明确声明为 ANY，工厂注释要求保留类型，项目又有 VDictionary/VList/VNull 供后续属性和空值判断消费，因此这会让合法 JSON 结构无法按现有类型系统继续处理。
- 涉及文件和符号：`ParseJsonModule.execute/navigateJson`；`VObjectFactory.from`；输出 `first_value/all_values`。
- 预期不变量：JSONObject、JSONArray 及其嵌套值在模块输出边界分别递归映射为 VDictionary、VList 和对应基础 VObject，`JSONObject.NULL` 映射为 VNull；标量值、路径解析、数组终点的既有展开规则、通配符收集顺序、first/all 输出结构及错误 Result 保持不变。
- 修改前工作区核对：`ParseJsonModule.kt` 与对应测试路径当前无用户或本目标 diff；RH-092 已闭环且修改其他文件，暂存区为空。
- 修复前验证：首版通过模块 execute 的测试被本地 Android mockable stub 的 `JSONObject.has()` 以 `Method ... not mocked` 干扰，未到达类型断言，明确作废且未作为行为红灯。撤回尚未验证的生产映射后，改用只覆盖 `keys/get/length` 的假 JSONObject/JSONArray 测试真实转换边界；固定环境聚焦测试仅以 `jsonValueToVObject` unresolved reference 编译失败，得到有效红灯。
- 修改内容：在 ParseJson 本地新增递归转换边界：以 identity 识别 `JSONObject.NULL` 为 VNull，JSONArray 映射 VList，JSONObject 按现有 key 顺序映射 VDictionary，标量继续委托 VObjectFactory。execute 的 first/all 两个输出只改为共用该入口；没有改解析器、导航或 VObjectFactory 全局行为。
- 修复后验证：第一次实现用 `when` 常量比较 sentinel，Kotlin 会调用被转换 JSONArray 的 `equals`，本地 Android stub 因而失败；这是一次验证驱动补救，改为语义更准确的 `=== JSONObject.NULL` 后同一聚焦测试成功（2s，2 tests/0 failures）。完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）；静态确认 first/all 都经过 helper，`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。编译仅重报该文件基线已有的两条非尾递归 warning，未顺手修改。
- 为什么不构成功能变更：候选只把合法 JSON 已有类型映射到项目既有 VObject 类型，不增加路径语法、输出字段、解析格式或业务规则。
- 当前 diff 摘要：`ParseJsonModule.kt` 增加 21 行局部转换入口并替换 2 行输出包装；新增 52 行 `ParseJsonModuleTest.kt`，使用无依赖的最小假容器验证嵌套对象/数组/null。无依赖、公开 API 或路径格式变化。
- 风险与重新打开条件：本项已使用允许的一次验证失败补救，同一指纹如再次出现测试失败应停止并 deferred，而不是继续改写。对象 key 顺序沿用 JSONObject iterator，数组终点仍按原逻辑展开；只有新的类型回归测试、解析结果或相关代码变化才能重新打开。

### RH-094 — 文本拼接拒绝当前类型系统中的所有合法列表

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/data/TextProcessingModule.kt + executeJoin + VObject 迁移/类型边界 + getVariable 固定返回 VObject 但拼接分支只判断 Kotlin String/List 使 VList 恒被拒绝`
- 状态：`fixed`
- 证据与根因：`ExecutionContext` 的类型契约和 `bc3bdb20` 迁移提交都明确规定 variables、magicVariables、namedVariables 及 `getVariable()` 统一使用/返回 `VObject`；`getVariableAsList()` 已是规范的 VList 入口。`executeJoin` 却仍检查 `rawList is String`，否则只做 `rawList as? List<*>`；VList 既不是 String 也不是 Kotlin List，所以任何当前列表输入都会得到 null 并返回“需要列表”。该 join 逻辑在 VObject 迁移时未被更新。模块 InputDefinition 只接受 LIST，AI metadata、`docs/wiki/data.md` 参数表及多个 Lua 示例都明确把拼接合法列表定义为现有能力，故这是可达功能回归而非新增语义。
- 涉及文件和符号：`TextProcessingModule.executeJoin`；类型契约 `ExecutionContext.getVariable/getVariableAsList`、`VList.raw`；注册入口 `ModuleRegistry.initialize`；文档与脚本调用示例 `docs/wiki/data.md`。
- 预期不变量：合法 VList 必须按原前缀、分隔符、后缀和列表顺序生成 VString；每个 VObject 元素继续使用既有文本表示。非列表仍返回原输入错误，split/replace/regex、参数解析、输出 ID、公开模块 API 和数据格式不变。
- 修改前工作区核对：TextProcessing 生产文件与现有测试没有用户或本目标 diff；分支/HEAD 与基线一致，暂存区为空，现有工作区改动均已由 RH-001～RH-093 落账。
- 修复前验证：在现有 TextProcessingModuleTest 通过公开 execute 路径传入 `VList(VString("alpha"), VNumber(2))`，要求输出 `[alpha|2]`。固定环境聚焦实际执行 5 项，原有 4 项通过，新增用例以 AssertionError 失败且测试 XML 为 failures=1/errors=0；消息显示合法 VList 进入“需要列表”错误分支后访问了未注入的 appContext。编译器同时把 `rawList is String` 报告为恒 false，和类型契约推导一致。
- 修改内容：删除旧 String/List 双分支，直接通过现有 `context.getVariableAsList("join_list")?.raw` 读取规范 VList；拼接时显式对每个 VObject 调用 `asString()`，前缀、分隔符、后缀和 Success/Failure 结构保持原样。未新增 helper、依赖或抽象。
- 验证驱动补救：第一次只接入 VList 后，聚焦测试已进入 Success，但精确结果为 `[VString(raw=alpha)|VNumber(raw=2)]`，说明 Kotlin data class 的 `toString()` 并不等于模块所需的 VObject 文本契约；按本目标允许的一次补救，在同一 joinToString 增加 `it.asString()`。本指纹已用完补救次数，如再次失败应 deferred。
- 修复后验证：固定环境同一聚焦测试成功（2s，5 tests/0 failures/errors）；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）。静态检查确认恒假 String/List 分支和重复 resolveValue 均消失；`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 为什么不构成功能变更：恢复 InputDefinition、AI metadata、文档和 VObject 迁移前已经定义的列表拼接能力；不新增操作、输入、输出、格式、交互或业务规则。
- 当前 diff 摘要：`TextProcessingModule.kt` 用 1 行现有 VList getter 替换 7 行失效分支，并在原 joinToString 增加元素文本转换；现有 `TextProcessingModuleTest.kt` 新增 1 项 30 行公开 execute 回归测试。
- 风险与重新打开条件：非列表仍沿用原错误；VObject 元素文本以各类型既有 asString 契约为准。该项已使用一次验证失败补救，除非出现新测试失败、相关类型代码变化或真实输出日志，否则不重新打开；再次失败必须直接 deferred。

### RH-095 — 超大字符提取数量发生 Int 溢出并返回空文本

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/data/TextExtractModule.kt + extractCharAt endIndex + 数值溢出/范围正确性 + actualIndex 与正 count 先做 Int 加法再截到 length 使溢出后端点变负`
- 状态：`fixed`
- 证据与根因：字符模式的 count 是无最大值约束、支持魔法变量的 NUMBER，说明与英文资源都定义为 Character Count；执行可把 `Int.MAX_VALUE` 精确解析为 Int。`extractCharAt("abc", index=1, count=Int.MAX_VALUE)` 当前先计算 `1 + 2147483647`，按 JVM Int 语义溢出为 `Int.MIN_VALUE`，随后 `minOf(负数, 3)` 仍为负数，最终因 actualIndex>=endIndex 返回空串。相同模块的 prefix/suffix 对超大正 count 会由标准库截到文本长度，且“提取指定数量”在剩余字符少于 count 时本就应返回剩余文本。
- 涉及文件和符号：`TextExtractModule.execute/extractCharAt`；输入 `index/count`；NUMBER 编辑器允许直接数值和动态变量且 InputDefinition 无上限。
- 预期不变量：字符模式从规范化索引开始最多提取 count 个字符，count 超过剩余长度时返回到文本末尾，任何正 Int 都不能因端点计算溢出而减少结果；现有负索引、非正 count、越界 index、substring/prefix/suffix、输出 ID 与错误结果不变。
- 修改前工作区核对：TextExtractModule 没有用户或本目标 diff，当前新 TextProcessing diff 已由 RH-094 关闭；分支/HEAD 未漂移、暂存区为空。
- 修复前验证：新增公开 execute 回归测试，以 `text="abc"`、mode=`char`、index=1、count=Int.MAX_VALUE 断言结果 `bc`；固定环境聚焦实际执行 1 项，旧实现以 expected `bc` / actual 空串的 ComparisonFailure 失败，测试 XML 为 failures=1/errors=0。
- 修改内容：只把 `minOf(actualIndex + count, length)` 改为先以 `length - actualIndex` 限制 count、再与 actualIndex 相加；由于 actualIndex 已规范到 0..length 且 count<=0 已提前返回，端点始终处于 actualIndex..length，不可能溢出。没有新增 helper、分支或参数限制。
- 修复后验证：固定环境同一聚焦测试成功（3s，1 test/0 failures/errors）；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）。`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 为什么不构成功能变更：只恢复现有 Character Count 在超过剩余长度时截到文本末尾的自然语义，与 prefix/suffix 既有行为一致；不改变模式、输入范围、负值/越界处理、输出格式或公开 API。
- 当前 diff 摘要：`TextExtractModule.extractCharAt` 仅替换 1 行端点计算；新增 43 行 `TextExtractModuleTest.kt` 公开执行路径回归测试。
- 风险与重新打开条件：本项不重新定义小数 NUMBER 的取整/错误策略，也不改变过小负索引的现有夹取规则；只有新测试、调用契约或相关代码变化时重新打开。

### RH-096 — 零长度读取缓冲区使文件读取永久空转

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/data/FileOperationModule.kt + execute/executeRead/executeReadContentUri buffer_size + 输入范围/阻塞与分配 + 运行时未应用已声明 1024..65536 范围并把零值直接用于 CharArray`
- 状态：`fixed`
- 证据与根因：`buffer_size` 是折叠区普通 NUMBER 输入，编辑器的标准数字文本框会把 `"0"` 保存为 Long 0；FileOperationModule 没有覆盖 `validate`，执行又直接 `(Number).toInt()` 并传给本地文件和 content URI 两条读取路径。两处都创建 `CharArray(bufferSize)` 并以 `reader.read(buffer) != -1` 循环；固定 OpenJDK 17 的 `StringReader("abc").read(CharArray(0))` 连续两次实测均返回 0，因此零值会形成不消费输入、也不到 EOF 的永久空转。负值会在分配时抛 `NegativeArraySizeException`，超大值可直接申请超大字符数组。InputDefinition 已写明 `sliderConfig(1024, 65536, 1024)`，但缺少运行时边界且当前控件不是 Slider，不能依赖 UI 约束。
- 涉及文件和符号：`FileOperationModule.execute` 的 `buffer_size` 读取、`executeRead`、`executeReadContentUri`；输入保存链 `StandardControlFactory.createTextInputLayout`、`ActionEditorViewStateReader.convertValue`；声明范围 `FileOperationModule.getInputs`。
- 预期不变量：读取内容、编码、进度、输出字段、本地/content URI/shell 模式及所有处于 1024～65536 的既有缓冲区值保持不变；缺失/非数字值继续使用默认 8192。超出已声明范围的数值只归一到最近边界，不能导致零进展循环、负数组或超大单次分配；不改变文件大小/内容语义。
- 修改前工作区核对：`FileOperationModule.kt` 和现有路径测试均无用户或本目标 diff；当前分支/HEAD 与账本一致，暂存区为空，现有未提交改动全部已由 RH-001～RH-095 记录。
- 修改内容：新增一条包内纯数值边界，把缺失/非 Number 继续映射为 8192，并用标准库 `coerceIn(1024, 65536)` 归一所有数值；execute 的原始 `(Number).toInt()` 读取只改为调用该边界，本地文件和 content URI 两条已有读取循环自然共用。没有改 UI、Reader、文件路径、内容或输出。
- 为什么不构成功能变更：缓冲区只影响一次读取分配和循环粒度，不影响文件内容或公开结果；1024～65536 及默认 8192 完全不变，边界外值按已声明 slider 范围归一，只消除无进展、负数组和异常大分配。
- 修复前验证：固定 OpenJDK 17 `jshell` 实测同一个非空 `StringReader` 对零长字符数组连续两次均返回 0；新增纯 JVM 边界测试后执行固定环境聚焦命令，`:app:compileDebugUnitTestKotlin` 仅因六处 `resolveFileReadBufferSize` unresolved reference 失败，确认运行时边界缺失的有效红灯。
- 修复后验证：固定环境同一聚焦测试成功（4s，1 test/0 failures/errors），覆盖默认值、负数、0、合法 2048、Int/Long 超大值；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）。静态确认两条 `CharArray(bufferSize)` 的唯一执行值来自共享边界；`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 当前 diff 摘要：`FileOperationModule.kt` 新增 2 行纯边界函数并替换 1 行参数读取；新增 18 行 `FileOperationModuleBufferSizeTest.kt`，无依赖、资源、公开 API 或数据格式变更。
- 风险与重新打开条件：不顺带改变当前仅由读取使用、却在写入/追加 UI 中显示的字段；该 UI 线索没有稳定性故障，低于本指纹范围。若合法范围内内容/编码回归、边界值仍触发停滞或相关参数契约变化，以新测试重新打开。

### RH-097 — 创建模式的文件名可逃出所选目录

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/data/FileOperationModule.kt + executeCreateWithFileApi/executeCreateViaShell target construction + 路径边界/错误写入 + 将独立 file_name 直接作为 File child 允许 ../ 解析到 directory_path 外`
- 状态：`fixed`
- 证据与根因：创建能力从提交 `6db33319` 起把目录路径与“文件名（含扩展名）”定义为两个独立输入，最初由 `DocumentFile.createFile(directory, displayName)` 在所选目录内创建；`19e8a3d5`/`5da854bd` 改为 File API 后直接 `File(directory, fileName)`，没有恢复 display-name 边界。固定 JDK 17 实测 `File("/tmp/vflow-selected", "../escape.txt")` 的 absolute path 含 `..`，canonical path 为所选目录同级的 `/tmp/escape.txt`。本地路径会在目标不存在时直接 writeText/createNewFile；ADB 路径同样把 `File(normalizedDirectoryPath, fileName).absolutePath` 交给 shell，shell 会解析 `..`。file_name 支持富文本/魔法变量，因此并非只能由静态编辑器文本触发。
- 涉及文件和符号：`FileOperationModule.execute` 的 file_name 解析、`executeCreateWithFileApi`、`executeCreateViaShell`；历史 `DocumentFile.createFile` 契约与当前 InputDefinition 的 directory_path/file_name 分离。
- 预期不变量：合法单段文件名继续在所选目录中创建同一内容、编码和输出；本地与 ADB 模式必须共用同一不访问文件系统的文件名边界，任何包含平台路径分隔符或等于 `.`/`..` 的值在首次创建/重定向前失败，不能读写 directory_path 外。读、写、追加、删除仍接受其现有完整 file_path，不在本项收紧。
- 修改前工作区核对：`FileOperationModule.kt` 当前只有已关闭 RH-096 的 4 行目标 diff，新测试也仅为 RH-096；无用户改动，暂存区为空，分支/HEAD 与账本一致。
- 修改内容：新增 4 行包内纯目标解析，只接受非空、非 `.`/`..` 且不含当前平台路径分隔符的单段文件名；合法值仍返回 `File(directory, fileName)`。本地创建和 ADB 创建在首次 exists/write/touch 之前共用该入口，失败沿用现有“名称无效/可能已存在”错误，不增加资源或分支体系。
- 为什么不构成功能变更：目录路径与文件名的独立输入、历史 DocumentFile 行为和提示文案已经把后者定义为名称而非相对子路径；补丁只恢复所选目录边界。合法文件名、内容、编码、输出和本地/ADB 能力不变，其他操作的完整 file_path 不受影响。
- 修复前验证：固定 JDK 17 `jshell` 实测 `../escape.txt` 的 canonical target 位于所选目录外；新增纯 JVM 测试后执行固定环境聚焦命令，`:app:compileDebugUnitTestKotlin` 仅因两处 `resolveFileCreationTarget` unresolved reference 失败，确认两条创建链没有共享边界。
- 修复后验证：固定环境同一聚焦测试成功（5s，2 tests/0 failures/errors），覆盖合法直接子项及 traversal、嵌套、绝对、`.`/`..` 拒绝；完整 `:app:testDebugUnitTest` 成功（3s，test task 实际执行）。静态确认本地与 shell 两个目标构造都调用共享入口，旧直接构造只剩 helper 内部的合法分支；`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 当前 diff 摘要：RH-097 在 `FileOperationModule.kt` 新增 4 行目标解析，本地/shell 两处各增加现有 Failure 分支并替换直接目标构造；新增 26 行 `FileOperationModuleCreateTargetTest.kt`。无依赖、资源、公开 API 或持久格式变更。
- 风险与重新打开条件：不使用 canonicalFile，以免应用进程无权遍历但 Shizuku 可访问的目录；只验证文件名自身为单段，不改变 directory_path 或其符号链接指向。若文档/测试以后正式定义 file_name 为相对子路径，以新契约重新打开并设计受控子路径，而不是恢复 `..`。

### RH-098 — Shell 模式把空文件的成功占位文案解码为内容

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/data/FileOperationModule.kt + executeReadViaShell + 正确性/后端输出 framing + 空文件 Base64 stdout 为空时被 Root/Shizuku 成功占位文案替代并作为文件内容解码`
- 状态：`fixed`
- 证据与根因：Shell 读取先以 `-f` 接受空普通文件，再执行 Base64；空输入的 encoder 成功但 stdout 经 trim 后为空。Root 的 `executeInteractiveShellCommand` 会把 exit 0 的空 stdout 替换为 `Success`，Shizuku 的 `execWithStructuredResult` 会替换为 `Command executed successfully`。`executeReadViaShell` 无 framing 地对 `result.output.trim()` 直接调用 `Base64.decode`，因此无法区分空文件与通用命令成功占位。固定系统 `base64 -i /dev/null` 只产生可被 trim 掉的换行；OpenJDK 17 实测两条占位文本都可按允许缺 padding/忽略空白的 Base64 规则解码为非空字节。相同模块的本地与 content URI 读取会把空文件正确返回为空字符串，且 Shell 命令已明确把空文件视为合法 `-f`，故该偏差可达且不属于格式选择。
- 涉及文件和符号：`FileOperationModule.executeReadViaShell/buildBase64EncodeFileCommand`；Root 后端 `ShellManager.executeInteractiveShellCommand`；Shizuku 后端 `ShizukuUserService.execWithStructuredResult`。
- 预期不变量：空普通文件在 Local、Root 与 Shizuku 模式都返回 `content=""`、`size=0`；非空文件的字节、编码、路径、VFile 元数据、进度和输出字段不变；不存在/读取失败继续进入现有 Failure。不得修改 ShellManager/Shizuku 的通用成功文案协议，只在文件读取命令与消费点建立无歧义 framing。
- 修改前工作区核对：分支仍为 `ai/repository-health`、HEAD 仍为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；`FileOperationModule.kt` 当前仅含已关闭 RH-096/RH-097 的目标 diff，ShellManager/ShizukuUserService 的 diff 均为已关闭 RH-022～RH-024，无用户原有改动，暂存区为空。
- 修改内容：新增固定私有 marker 与包内 payload 提取边界；Shell 读取命令只在成功 Base64 输出前用 `printf` 写 marker，消费端要求结果以该 marker 开头并剥离后再走原 Base64/encoding 转换。marker-only 得到空 payload，缺少 marker 的成功占位文案进入现有打开失败 Result；公共 ShellManager/Shizuku 代码不变。
- 为什么不构成功能变更：空文件是读操作和 `-f` 检查已接受的合法文件，本项只让 Shell 模式与本地/content URI 的既有空内容语义一致；非空字节、编码、路径、输出字段、错误类型、权限和后端公共协议均不变。
- 修复前验证：系统 Base64 空输入只产生可 trim 的空白；OpenJDK 17 实测两条通用成功文案均解码为非空字节。新增 3 项纯 JVM framing 测试后，固定环境聚焦命令仅因四处 `extractShellFileReadPayload` unresolved reference 编译失败，确认测试先红。
- 修复后验证：同一聚焦测试成功（10s，3 tests/0 failures/errors），覆盖空 payload、保留含换行的 Base64 payload 与两种占位文案拒绝；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）。`/bin/sh -n` 对实际命令形态语法检查成功；静态确认 marker 在 encoder 前输出且 decode 只消费剥离结果；`git diff --check` 通过，暂存区为空，tracked Core 资产无变化。
- 当前 diff 摘要：RH-098 在 `FileOperationModule.kt` 新增一个私有常量、4 行提取函数、命令 framing 与缺 marker 的现有 Failure 分支；新增 27 行 `FileOperationModuleShellReadTest.kt`。未修改 ShellManager、ShizukuUserService、资源、依赖、公开 API 或持久格式。
- 风险与重新打开条件：依赖 POSIX `printf` 与固定 ASCII marker，Root/Shizuku 当前均通过 `sh` 执行且命令语法已检查；若设备日志出现 marker 被 shell 前缀污染、合法非空文件被拒绝或 Base64 内容回归，以真实输出重新打开。不得以修改公共成功文案的方式扩大本项。

### RH-099 — 工作流文件选择器无法同时保证第三方入口与持久 URI 权限

- 指纹：`app + PickerHandler.kt/VariableModuleUIProvider.kt + 持久工作流文件选择 Intent + 生命周期/URI 权限 + ACTION_GET_CONTENT 返回值被长期保存但该 action 不提供可依赖的持久授权`
- 状态：`deferred`
- 证据与根因：通用 `PickerType.FILE` 与创建 VFile 变量的自定义选择器都发送 `ACTION_GET_CONTENT`，随后对返回 URI 调用 `takePersistableUriPermission`，无法解析真实路径时又把 `content://` 字符串写入步骤参数。`WorkflowManager` 将参数序列化进长期 `workflow_list`，`FileOperationModule` 与 `VFilePropertySupport` 会在后续触发、进程重建或设备重启后重新通过 ContentResolver 打开该 URI。Android 官方把 `ACTION_GET_CONTENT` 定义为取得并导入一份内容，把无需复制且需要长期读取的场景定义为 `ACTION_OPEN_DOCUMENT`；持久授权由后者的 DocumentsProvider 结果配合 `takePersistableUriPermission` 提供。仅在发起 GET_CONTENT 时附加 `FLAG_GRANT_PERSISTABLE_URI_PERMISSION` 不能让任意返回方产生该授权，当前 helper 又用 `runCatching` 忽略失败，因此保存成功不代表未来仍可读。
- 涉及文件和符号：`PickerHandler.handleFilePicker/handleFilePickerResult`、`VariableModuleUIProvider.createFileValueInputRow`、`StableFilePathResolver.persistReadPermissionIfPossible/resolveFilePathOrUri`；持久化与消费边界 `WorkflowEditorActivity.saveWorkflow`、`WorkflowManager.saveWorkflow/getAllWorkflows`、`FileOperationModule` 的 content URI 操作及 `VFilePropertySupport`。
- 保持行为所需不变量：选择器仍须覆盖当前已支持的第三方文件管理器 Activity；无法解析直接路径时仍须保留原始 document 身份，使现有 content URI 读、写、追加和删除继续作用于同一外部对象；保存后的工作流又必须能跨任务、进程和设备重启继续访问。MIME、参数字符串、编辑器流程与权限语义均不能静默改变。
- 未修改原因：历史提交 `5da854bd` 的主题是“不再使用 SAF”，并明确把 `OpenDocument` 改成 GET_CONTENT 以支持 MT 等第三方选择器；Android 官方同时明确第三方 Activity 不能直接响应 `ACTION_OPEN_DOCUMENT`，改回去会删除已有入口。把 GET_CONTENT 结果复制到应用目录虽可持久读取，却会把后续写入/删除从原外部文档改为应用副本，改变 content URI 功能、存储所有权和数据语义。双入口选择、回退复制或显式导入模式都会新增交互/业务规则，均超出无功能变更的小补丁。
- 验证与当前 diff：核对引入提交 `5da854bd`、content URI 支持提交 `51f9ec5e`、两个选择器、Activity Result 回调、workflow JSON 持久化和三条 ContentResolver 消费链；核对 Android 官方 Common Intents、Intent 与 Storage Access Framework 文档。项目 minSdk 29，API 可用性不是阻碍；真正阻碍是两个现有契约不可同时满足。本项无生产代码或测试 diff。
- 风险、遗留事项和重新打开条件：返回不可解析路径的 GET_CONTENT URI 可能在工作流稍后或重启后变成 `SecurityException`/打开失败，而 UI 不会告知持久授权未取得。只有产品明确选择“统一系统 DocumentsProvider 并放弃直接第三方 Activity”“导入应用持久副本并放弃原地写删”或设计双模式交互，且给出兼容/清理规则后重新打开；若具体第三方 provider 开始返回可持久授权，也只能作为该 provider 的新证据，不能推定所有 GET_CONTENT 结果安全。

### RH-100 — 自定义编辑器重建时跳过旧 ViewHolder 资源释放

- 指纹：`app + ActionEditorSheet.kt/JsModuleUIProvider.kt + renderUiModel/CustomEditorViewHolder.onDestroy + 生命周期/资源释放 + 重建自定义编辑器时丢弃旧 holder 而未调用 onDestroy 导致 CodeEditor.release 不可达`
- 状态：`fixed`
- 证据与根因：`CustomEditorViewHolder` 明确定义 `onDestroy` 生命周期入口，`ActionEditorSheet.onDestroyView` 也会调用当前 holder；`JsEditorViewHolder` 覆盖该入口以执行 Sora `CodeEditor.release()`。但每次 `renderUiModel` 都先移除自定义视图并把 `customEditorHolder` 直接置空，再创建新 holder，旧 holder 从此不可达且没有收到 `onDestroy`。可达调用链为 JavaScript 模块字典值的变量按钮 → `requestMagicVariableSelection` → `WorkflowEditorActivity.showMagicVariablePicker` → `updateInputWithVariable("inputs.<encoded-key>")`；Js holder 只原位处理 `script`，字典路径会进入 `mutateSession` → `buildUi` → `renderUiModel`。通用 picker 参数更新、清除嵌套变量及动态输入变化也会走相同重建边界。历史提交 `506f406c` 在同一次改动中引入 `CodeEditor.release()` 与 fragment 销毁调用，而重建时已有的 holder 置空逻辑没有同步补上释放。
- 涉及文件和符号：`ActionEditorSheet.renderUiModel/onDestroyView/updateInputWithVariable/mutateSession`；`CustomEditorViewHolder.onDestroy`；`JsEditorViewHolder.onDestroy/insertVariable`；`DictionaryKVAdapter` 与 `WorkflowEditorActivity.showMagicVariablePicker`。
- 预期不变量：每个被替换或最终销毁的自定义编辑器 holder 必须恰好收到一次 `onDestroy`；重建时先释放旧 holder，再移除视图并创建新 holder；fragment 最终销毁只释放当前 holder。参数读取、重建条件、选择器、编辑内容、公开 UI provider API 和用户交互保持不变。
- 修改前工作区核对：`ActionEditorSheet.kt` 与 `JsModuleUIProvider.kt` 均无用户或本目标 diff，当前分支/HEAD 与账本一致、暂存区为空；本项不会覆盖任何已有改动。
- 修改内容：在 `renderUiModel` 清除旧自定义视图前调用现有 holder 的 `onDestroy`，随后沿用原移除视图、置空引用和创建新 holder 流程。该修复只有一行、无新分支并复用既有生命周期入口，按 TDD skill 的一行例外未为 Android View 生命周期引入伪 holder 或新测试框架。
- 为什么不构成功能变更：只完成既有 holder 生命周期契约并释放已被替换、不可再显示或读取的内部编辑器资源；不改变编辑器内容、保存值、交互流程、数据格式、权限或业务规则。
- 修复后验证：固定环境 `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest` 成功（15s，32 个 task 中 `:app:compileDebugKotlin`、bundle 与 test 共 4 个 task 实际执行）；静态顺序确认 `onDestroy` 位于三个 `removeAllViews` 与 holder 置空之前，最终 `onDestroyView` 只会释放当前非空 holder；`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 当前 diff 摘要：`ActionEditorSheet.renderUiModel` 仅新增 1 行现有生命周期调用；`JsModuleUIProvider`、测试、依赖、资源、公开 API 和持久格式均未修改。
- 风险与重新打开条件：当前唯一自定义 cleanup 是 `JsEditorViewHolder.scriptInput.release()`，其他 holder 默认 no-op；旧 holder 置空后不会被 fragment 再次释放。若设备日志或新 holder 实现证明 cleanup 必须在脱离父视图之后执行，或重建后出现内容/焦点异常，以新证据重新打开；不增加并行清理方案。

### RH-101 — Copy 模式恢复后仍显示 Share 模式帮助

- 指纹：`app + LoadVariablesModuleUIProvider.kt/partial_load_variables_editor.xml + createEditor mode/help initialization + UI 状态一致性 + Copy 单选状态在帮助监听器注册前恢复而 TextView 保留 XML 的 Share 默认文案`
- 状态：`fixed`
- 证据与根因：布局把 `radio_share` 与 `text_help` 分别默认设为 Share 和 `help_load_variables_share`；`createEditor` 读取持久参数后会在 mode=`copy` 时先设置 `copyRadio.isChecked=true`，但负责切换帮助文案的 `copyRadio.setOnCheckedChangeListener` 直到方法末尾才注册，因此这次状态变化不会触发监听器。结果是重新打开已有 Copy 步骤时单选按钮显示 Copy，帮助却确定显示“共享模式”；用户后续手动切换才会纠正。中英文资源分别明确区分 Share/Copy 语义；引入提交 `1ce3b4d5` 同时加入 XML 默认值、模式恢复和注释为“复制模式帮助文本切换”的监听器，证明帮助应跟随当前选择而非固定显示 Share。
- 涉及文件和符号：`LoadVariablesModuleUIProvider.createEditor` 的模式恢复与帮助监听；`partial_load_variables_editor.xml` 的 `radio_share/text_help` 默认值；资源 `help_load_variables_share/help_load_variables_copy`。当前参数经 `ActionEditorUiModelBuilder.computeEnumCorrections` 后传给 provider，合法 Copy 值可稳定到达该路径。
- 预期不变量：编辑器首次显示时帮助文案必须与实际恢复后的单选状态一致；后续 Share/Copy 切换仍立即显示各自既有帮助，保存的 mode、工作流选择、自动收集的命名变量、执行语义和全部资源文本不变。
- 修改前工作区核对：分支仍为 `ai/repository-health`、HEAD 仍为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；目标 provider、布局和对应资源当前没有用户或本目标 diff，暂存区为空，现有未提交改动均已由 RH-001～RH-100 落账；tracked Core 资产无变化。
- 修复前验证：新增纯 JVM `LoadVariablesModuleUIProviderTest`，约束 Share/Copy 对应的现有资源 ID；固定环境聚焦执行时 `:app:compileDebugUnitTestKotlin` 仅因两处 `loadVariablesHelpTextRes` unresolved reference 失败，确认共享状态映射入口缺失的有效红灯。静态顺序同时确认 Copy 状态恢复发生在帮助监听器注册前。
- 修改内容：新增两行包内资源映射；模式恢复后立即按实际 `copyRadio.isChecked` 设置帮助文本，既有 Copy Radio 监听器也复用同一映射。没有调整 XML 默认值、模式状态或参数回调。
- 修复后验证：固定环境同一聚焦测试成功（7s，1 test/0 failures/errors，生产与测试 Kotlin 实际重新编译）；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）。静态顺序确认第 71～74 行先恢复单选状态、第 75 行立即同步帮助，后续监听器第 108～109 行使用同一映射；`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 为什么不构成功能变更：只让当前已经选中的既有模式显示与其匹配的既有说明，不新增模式、控件、交互、数据字段或业务规则。
- 当前 diff 摘要：`LoadVariablesModuleUIProvider.kt` 新增 3 行资源映射、1 行初始化同步，并用 1 行映射调用替换原 5 行监听器分支；新增 13 行 JVM 测试。资源、布局、公开 API 和持久格式均未修改。
- 风险与重新打开条件：TextView 的 `setText(resourceId)` 与原 `context.getString` 使用同一资源，Share 默认和后续切换行为不变。若出现编辑器首次显示文案、语言切换或 mode 恢复回归，以测试/设备证据重新打开。

### RH-102 — 调整图片编辑器销毁后预览协程仍持有并更新旧 View

- 指纹：`app + AdjustImageModuleUIProvider.kt + AdjustImageEditorViewHolder/createEditor preview coroutines + 生命周期/资源释放 + holder 自有 scope 未实现 onDestroy 且首次加载另起无 owner scope`
- 状态：`fixed`
- 证据与根因：`AdjustImageEditorViewHolder` 自引入提交 `ab7da6bf2` 起创建 `Dispatchers.Main + SupervisorJob()` 的 `uiScope`，滑杆防抖、Bitmap copy 和最终 `previewImage.setImageBitmap` 都在该 scope 的子任务中，但 holder 没有覆盖 `CustomEditorViewHolder.onDestroy`。`createEditor` 的首次预览加载又使用独立 `CoroutineScope(Dispatchers.IO).launch`，闭包强持有 context、holder 和其 View，完成后切回 Main 写入 `originalBitmap`、启动下一次调整或设置错误图标。RH-100 已保证编辑器重建前与 Fragment 销毁时调用当前 holder 的 `onDestroy`；现状却让这两类任务继续处理 Bitmap 并晚到修改已脱离界面的旧 View。对照仓库后，唯一已实现 cleanup 的 `JsEditorViewHolder` 正是通过同一生命周期入口释放资源；FindImage/CoreTouchReplay 的相似 scope 尚属后续各自目录扫描，不能替代当前可达根因。
- 涉及文件和符号：`AdjustImageEditorViewHolder.uiScope/updatePreviewImage/onDestroy`、`AdjustImageModuleUIProvider.createEditor` 的首次预览加载；生命周期调用方 `ActionEditorSheet.renderUiModel/onDestroyView`；契约 `CustomEditorViewHolder.onDestroy`。
- 预期不变量：holder 被替换或最终销毁时，首次加载与滑杆防抖/处理任务都必须取消，不能再写旧 `ImageView`；holder 活跃期间的 50ms 防抖、IO 图像处理、样片/URI 回退、滑杆值和预览结果保持不变。不得引入全局 scope、依赖或新的可见交互；取消属于正常 UI 生命周期，不新增高密度诊断日志。
- 修改前工作区核对：分支仍为 `ai/repository-health`、HEAD 仍为 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；目标 UI provider 当前无用户或本目标 diff，暂存区为空，现有工作区改动全部已由 RH-001～RH-101 记录；tracked Core 资产无变化。当前没有连接的 Android 设备，app 也没有 Robolectric/coroutines-test 依赖。
- 修复前验证：新增本地 JVM 测试，以不执行 Android 构造器的惰性 View 实例和可控 CoroutineScope 构造真实 holder，启动预期的 holder 预览加载入口并要求 `onDestroy` 取消任务；固定环境聚焦执行时 `:app:compileDebugUnitTestKotlin` 仅因 `launchPreviewLoad` unresolved reference 及其级联 lambda suspend 错误失败，确认 owner 入口缺失的有效红灯。
- 修改内容：holder 新增一个包内预览加载入口，直接以现有 `uiScope.launch(Dispatchers.IO)` 启动；`createEditor` 的首次预览加载改用该入口。holder 覆盖现有 `onDestroy` 并只调用 `uiScope.cancel()`，因此同一 scope 下原有滑杆防抖/图像处理任务也一并取消。没有新 scope 类型、依赖、日志或 Bitmap 回收。
- 为什么不构成功能变更：只取消已经被编辑器重建或 Fragment 销毁判定为无 owner 的内部任务；holder 活跃期间的预览加载、URI/样片回退、50ms 防抖、滤镜和 UI 结果不变，不修改公开模块 API、参数或交互。
- 修复后验证：固定环境同一聚焦测试成功（5s，生产与测试 Kotlin 实际重新编译），真实预览子任务在 holder cleanup 后进入 finally 且 scope 标记 cancelled；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行）。静态检查确认文件内 detached `CoroutineScope(Dispatchers.IO)` 引用归零，首次加载和 update job 均通过同一 uiScope；`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 当前 diff 摘要：`AdjustImageModuleUIProvider.kt` 新增 4 行预览启动入口与 4 行 cleanup，并替换 1 行首次加载；新增 60 行 `AdjustImageEditorViewHolderTest.kt`，无依赖、资源、公开 API 或持久格式变更。
- 风险与重新打开条件：不主动 recycle 可能仍被 ImageView/Coil 持有的 Bitmap，避免猜测资源所有权；协程取消后的阻塞式 Bitmap 操作只能在当前算子返回后观察取消，但不会再切回 Main 更新旧 View。若出现销毁后仍写 View、测试失败或 holder scope 所有权变化，以新证据重新打开。

### RH-103 — 中值降噪把图像边界写成透明黑

- 指纹：`app + AdjustImageModule.kt + applyMedianFilter newPixels/border loops + 图像正确性/像素边界 + 输出数组全零初始化但滤波循环排除四边且最终写回整张 Bitmap`
- 状态：`fixed`
- 证据与根因：`applyMedianFilter` 先读取完整 `pixels`，却以 `IntArray(pixels.size)` 创建全零输出；随后 y/x 循环分别为 `1 until height - 1`、`1 until width - 1`，所以第一/最后行列从未赋值，最终 `setPixels` 仍把整个数组写入新 Bitmap。ARGB 整数 0 是透明黑，因此任何启用 denoise 的普通图像都会得到一像素透明边框，宽或高小于 3 时整个输出都为透明；最多五次迭代不会恢复这些像素。该实现与明确命名/文档化的“噪点消除（0到100）”不变量冲突，且自引入提交 `ab7da6bf2` 起即存在。
- 涉及文件和符号：`AdjustImageModule.applyDenoise/applyMedianFilter`；输入 `P_DENOISE`；输出 VImage 保存链。
- 预期不变量：3×3 中值只修改存在完整邻域的内部像素，未参与计算的边界必须保持输入像素；小于 3 的维度没有内部邻域时输出应保持输入。滤波半径、内部 RGB 中值、迭代次数、Bitmap config、保存格式和参数语义不变；本项不猜测透明内部像素的 alpha 滤波规则。
- 修改前工作区核对：`AdjustImageModule.kt` 当前无用户或本目标 diff；同目录 UI provider/test 只有已关闭 RH-102 的目标改动，暂存区为空，分支/HEAD 与账本一致，tracked Core 资产无变化。
- 修改内容：仅把 `applyMedianFilter` 的输出数组从全零 `IntArray` 改为 `pixels.copyOf()`；现有内部循环仍在同一范围覆盖同一 RGB 中值，完整 setPixels 和 Bitmap config 不变。该改动是一行、无新分支/状态/错误路径，按 TDD skill 的真正单行例外未为 Android Bitmap 私有函数新增测试 seam 或 Robolectric 依赖。
- 验证驱动补救：首次通用文本补丁误命中本文件较早的 `applyConvolution` 同名初始化；Kotlin 编译和完整测试虽成功，但随后的目标静态检查明确显示中值函数仍为全零、diff 位于卷积函数。立即恢复卷积原行并用周边 `r/g/b` 数组上下文精确修改中值位置。这是本指纹允许的一次补救，已经用完；后续若再失败必须 deferred。
- 为什么不构成功能变更：噪点消除不应给未参与滤波的像素发明透明值；补丁保留原输入边界，不选择 clamp/reflect 等新的滤波策略。内部像素算法、迭代、参数、输出文件和公开模块行为均不变。
- 修复后验证：补救后固定环境联合 `:app:compileDebugKotlin :app:testDebugUnitTest` 成功（4s，生产 Kotlin、bundle 与 test task 实际执行）。静态输出确认 `applyConvolution` 恢复全零承接其全像素覆盖，`applyMedianFilter` 独占 `pixels.copyOf()`，两个边界循环、内部赋值及完整 setPixels 均未变化；最终 diff 仅目标 1 行。`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 当前 diff 摘要：`AdjustImageModule.applyMedianFilter` 仅替换 1 行数组初始化；无测试、依赖、资源、公开 API 或持久格式变化。
- 风险与重新打开条件：本项已使用一次验证失败补救，除非出现新测试、设备图像证据或相关代码变化，否则不重新打开；再次失败必须直接 deferred。透明内部像素的 alpha 处理与边界滤波策略没有明确契约，未在本项猜测。

### RH-104 — 连续图像效果替换时不释放旧的自有 Bitmap

- 指纹：`app + AdjustImageModule.kt + execute mutableBitmap effect replacements + 资源/峰值内存 + 三个返回新 Bitmap 的效果直接覆盖唯一引用且只回收最终对象`
- 状态：`fixed`
- 证据与根因：execute 从 Coil drawable 得到 `originalBitmap` 后立即 `copy(..., true)` 创建本模块拥有的 mutableBitmap；锐化 `applyConvolution`、清晰度 `applyClarity` 与降噪 `applyDenoise` 都确定返回新的全尺寸 Bitmap，调用方却分别用 `mutableBitmap = ...` 覆盖唯一引用。只有最终当前对象在保存后 recycle，之前的自有副本只能等待 GC；三个效果串联时会连续遗失大块像素缓冲。ARGB_8888 每像素 4 字节，4000×3000 图像单个副本约 48 MB，属于可直接证明的全尺寸分配/资源释放问题，而非无数据的微优化。`applyVignette` 明确原地绘制并返回同一对象，不应释放；Coil 的 originalBitmap 可能由 BitmapDrawable/cache 持有，也明确不在本项回收。同目录 ApplyMask/Scale 已使用 identity/所有权判断回收模块自建结果，证明仓库现有模式。
- 涉及文件和符号：`AdjustImageModule.execute` 的 mutableBitmap、`applyConvolution/applyClarity/applyDenoise/applyVignette`；最终 PNG 保存与 recycle。
- 预期不变量：每个返回新对象的效果成功后立即回收被替换的旧自有 Bitmap，当前结果继续传给下一效果并最终保存/回收；如果转换未来返回同一对象则不得回收正在继续使用的对象。原始 Coil Bitmap、像素算法、效果顺序、参数、进度、输出 URI/PNG 和异常类型不变。
- 修改前工作区核对：`AdjustImageModule.kt` 当前只有已关闭 RH-103 的一行目标 diff；同目录 UI provider/test 只有 RH-102，均属于本目标。无用户原有改动，暂存区为空，分支/HEAD 与账本一致，tracked Core 资产无变化。
- 修复前验证：新增两项纯 JVM 所有权转换测试，以不执行 Android 构造器的 inert Bitmap 和可观察 release lambda 约束“替换对象时释放旧值、identity 时不释放”。首轮红灯同时有 helper unresolved 与 method reference 的测试类型歧义；在写生产代码前把 release 改为显式类型 lambda，重跑后 `:app:compileDebugUnitTestKotlin` 只剩两处 `replaceOwnedBitmap` unresolved reference，得到干净有效红灯。
- 修改内容：新增 8 行包内 Bitmap 专用转换函数：先执行 transform，结果 identity 不同时调用默认 `Bitmap.recycle()` 释放旧对象，再返回新对象。锐化、清晰度和降噪三条赋值使用该入口；原地 `applyVignette` 保持直接调用，Coil 原图与最终当前 Bitmap 的既有边界不变。
- 为什么不构成功能变更：只提前释放已由本模块 copy/transform 创建、且成功替换后没有任何消费者的旧像素缓冲；效果算法、顺序、参数、进度、PNG 与输出 URI 均不变。identity guard 防止未来返回同一对象时回收仍在使用的结果。
- 修复后验证：固定环境聚焦 `AdjustImageModuleTest` 成功（3s，2 tests/0 failures/errors，生产与测试 Kotlin 实际重新编译）；完整 `:app:testDebugUnitTest` 成功（1s，test task 实际执行）。静态检查确认三条新对象效果均使用 helper，vignette 仍原地调用，只有最终 current recycle 且没有 original recycle；`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。
- 当前 diff 摘要：RH-104 在 `AdjustImageModule.kt` 新增 9 行 ownership helper，并把三条直接赋值展开为各 3 行转换调用；新增 42 行 `AdjustImageModuleTest.kt`。该生产文件累计 diff 还包含 RH-103 的 1 行，numstat 不能直接拆分。无依赖、资源、公开 API 或持久格式变化。
- 风险与重新打开条件：异常发生在 transform 内时 helper 不会提前释放 current，维持可诊断性且最终仍由 GC 兜底；本项不扩大到异常路径的最终对象清理。若出现 recycled bitmap 使用、聚焦测试失败、效果实现改为共享返回值或明确的异常路径内存证据，以新证据重新打开。

### RH-105 — 调整图片的有符号滑杆缺少负下界

- 指纹：`app + partial_adjust_image_editor.xml/AdjustImageModuleUIProvider.createEditor + Slider valueFrom + UI 正确性/崩溃 + 把 -100 写入 android:value 而未声明 valueFrom 使 Material 默认下界为 0`
- 状态：`fixed`
- 证据与根因：布局前 11 个 Slider 都写成 `android:value="-100.0"` 且省略 `android:valueFrom`，后 3 个非负 Slider 才正确显式声明 `valueFrom="0.0"`。项目锁定的 Material `1.14.0-beta01` 实际字节码证明 BaseSlider 构造器在缺失时把 valueFrom/valueTo 分别设为 0/1，再由 Slider 子类读取 Android `value` 并调用 `setValue(-100)`；`setValuesInternal` 只标记 dirty，首次 `onDraw` 的 `validateValues` 会在 value 小于 valueFrom 时抛 `IllegalStateException`。UI provider 在未附着布局返回前把每个值覆盖为当前参数或 0，因此默认新步骤可暂时避开异常；但 `docs/wiki/file.md` 明确允许 exposure、contrast、brightness、saturation、vibrance、highlights、shadows、warmth、tint、vignette 使用 -100～100，恢复这些合法负参数时 provider 再次调用 `slider.value = negative`，首次绘制仍会确定抛错，滑杆本身也只能在默认 0～100 范围移动。blackPoint 的文档范围为 0～100，算法也只对正值生效，当前 `value="-100"` 同属错误属性但不应扩展为负范围。
- 涉及文件和符号：`app/src/main/res/layout/partial_adjust_image_editor.xml` 的 14 个 Slider；`AdjustImageModuleUIProvider.createEditor/readFromEditor`；Material `Slider`/`BaseSlider` 构造、`setValuesInternal`、`validateValues`、`onDraw`；范围契约 `docs/wiki/file.md`。
- 预期不变量：文档声明为 -100～100 的 10 个参数必须能恢复、显示和选择完整负/正范围；blackPoint、sharpness、clarity、denoise 继续保持 0～100。provider 仍以当前参数或 0 初始化，stepSize、valueTo、保存 Double、预览和执行算法不变；不接受或定义文档范围外的新值。
- 修改前工作区核对：上下文恢复后确认分支仍为 `ai/repository-health`、HEAD 仍为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；目标布局无用户或本目标 diff，暂存区为空，现有未提交文件均可映射到 RH-001～RH-104，tracked Core assets 无变化。
- 修复前验证：`xmllint --noout` 成功；XPath 确认 11 个 Slider 存在 `value=-100` 且缺少 valueFrom，只有 3 个 Slider 声明 valueFrom。固定 JDK 17 对本地 Material AAR 的 `javap` 输出确认上述默认值、子类 value 赋值、dirty validation 与首次绘制异常链；当前无连接设备，项目也没有 Robolectric。该项只修改资源配置，按 TDD skill 的配置文件例外不新增伪 Android 单测；修复后计划运行资源处理、静态范围断言与完整 app JVM 测试。
- 修改内容：把 10 个有符号滑杆的错误 `android:value` 改为 `android:valueFrom="-100.0"`，blackPoint 改为显式 `android:valueFrom="0.0"`；sharpness、clarity、denoise 原有非负配置不动。未修改 Kotlin、文档、资源文字或其他 Slider 属性。
- 为什么不构成功能变更：只恢复文档、算法注释和现有参数类型已声明的滑杆范围，并让 blackPoint 保持已声明的非负范围；不新增参数、交互、格式、权限或业务规则。
- 修复后验证：`xmllint --noout` 成功；XPath 确认 Slider 的 `android:value` 计数为 0、`valueFrom=-100` 计数为 10、`valueFrom=0` 计数为 4，且 blackPoint 精确为 0。固定环境 `:app:processDebugResources` 成功（2s，资源生成/合并/处理相关任务实际执行）。首次完整测试命令成功但 test task 为 UP-TO-DATE，未把它记作新鲜执行；随后固定环境 `:app:testDebugUnitTest --rerun-tasks` 强制重跑生产/测试编译和 test，生成 140 个新鲜测试套件、621 tests/0 failures/0 errors，紧接着同任务明确 `BUILD SUCCESSFUL`。`git diff --check` 通过，暂存区为空，自动 `core:buildDex` 未改变 tracked Core assets；编译只重报扫描范围内既有 warning。
- 当前 diff 摘要：`partial_adjust_image_editor.xml` 仅把 11 个错误的 value 属性替换为对应 valueFrom，其中 10 个为 -100、blackPoint 为 0；无测试、依赖、公开 API、字符串或持久格式变化。
- 风险与重新打开条件：当前没有连接设备或 Robolectric，运行时异常链以实际锁定依赖字节码、布局调用顺序和资源编译证明；如设备仍无法恢复合法负参数、出现 Slider validation 异常或资源范围测试变化，以新日志/依赖变化重新打开。

### RH-106 — 图像编码失败仍返回成功输出

- 指纹：`app + core/workflow/module/file/{AdjustImageModule.kt,ApplyMaskModule.kt,RotateImageModule.kt,ScaleImageModule.kt} + execute PNG output compression + 错误传播/状态一致性 + 忽略 Bitmap.compress Boolean 使编码或底层写入失败后仍返回部分文件 VImage Success`
- 状态：`fixed`
- 证据与根因：四个模块都在工作目录创建 PNG 后调用 `Bitmap.compress(..., FileOutputStream)`，但完全忽略 Boolean 并继续回收 Bitmap、构造 `VImage(file://...)` 与返回 Success。Android `Bitmap.compress` 的公开契约只在返回 true 时保证成功写入且可由 BitmapFactory 重建；AOSP `Bitmap.java` 直接返回 native compressor 结果。锁定平台实现的 `SkJavaOutputStream.write` 在 Java `OutputStream.write` 抛异常时会描述并清除异常、返回 false，encoder/nativeCompress 再把失败作为 false 返回，因此磁盘写入失败不保证抛到现有 Kotlin catch。AOSP Bitmap encoder 也有不抛异常而直接 false 的配置拒绝路径。现状可把不完整或不可解码文件作为合法图像变量传给下一步骤。
- 涉及文件和符号：上述四个模块的 `execute` 保存分支；Android `Bitmap.compress/nativeCompress`、AOSP `SkJavaOutputStream.write`；消费方为后续 ImageVariable 模块和 `SaveImageModule`。
- 预期不变量：compress=true 时文件名、PNG 格式、quality、输出 URI、Bitmap 回收、进度和 Success 完全不变；compress=false 时必须进入模块现有异常 Failure 边界，不能发布 VImage Success。不得修改 SaveImage 的原格式字节复制能力或其他目录的压缩调用点，本批只处理已完整追踪的四个变换模块。
- 修改前工作区核对：分支仍为 `ai/repository-health`、HEAD 仍为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；AdjustImage 仅含已关闭 RH-103/RH-104 目标 diff，其他三个生产文件没有用户或本目标 diff；暂存区为空，现有全部改动属于本目标，tracked Core assets 无变化。
- 修改内容：新增 3 行包内 `requireSuccessfulImageCompression`，以标准 `check` 把 false 转为带“PNG 图像编码失败”阶段信息的异常；四个模块只把原 compress 表达式包进该入口，true 路径与流作用域不变。没有新增编码器、重试、格式或依赖。
- 修复前验证：固定环境聚焦 `ImageModuleSupportTest`，生产入口尚不存在时 `:app:compileDebugUnitTestKotlin` 仅以两处 `requireSuccessfulImageCompression` unresolved reference 失败，得到有效红灯。
- 修复后验证：同一聚焦测试实际执行并成功（3s），覆盖 true 正常返回及 false 抛出精确阶段消息；完整 `:app:testDebugUnitTest` 实际执行并成功（2s），生成 141 个套件、623 tests/0 failures/0 errors。静态搜索确认 file 目录四个 PNG compress 调用均由门控包裹；`git diff --check` 通过，暂存区为空，tracked Core assets 无变化。
- 为什么不构成功能变更：只让已有 Success/Failure 结果反映 Android 编码 API 的真实返回值；不改变合法图像内容、处理算法、文件格式、参数、公开 API、权限或交互。
- 当前 diff 摘要：新增 5 行 `ImageModuleSupport.kt` 与 21 行 JVM 测试；四个模块各只增加门控调用包装。无资源、依赖、公开 API 或持久格式变化。
- 风险与重新打开条件：当前项目无设备/Robolectric，实际 native false 由 Android 公开契约与 AOSP 写异常路径证明，JVM 测试覆盖本项目从 Boolean 到异常边界的决策。false 后的部分文件留在本次受控 workDir 并由执行器既有 finally 清理；若后续出现 compress=true 但文件不可解码，或门控造成合法输出失败，以设备文件样本和平台版本重新打开。

### RH-107 — Coil 图像加载取消被改报为模块失败

- 指纹：`app + core/workflow/module/file/{AdjustImageModule.kt,ApplyMaskModule.kt,RotateImageModule.kt,ScaleImageModule.kt} + execute Coil load exception boundary + 取消/终态状态 + broad Exception 捕获 CancellationException 并把工作流停止或超时改为 ExecutionResult.Failure`
- 状态：`fixed`
- 证据与根因：四个变换模块都在 `try` 内调用锁定依赖 Coil 2.7.0 的 suspend `ImageLoader.execute(request)`，随后以 `catch (Exception)` 统一返回模块 Failure。对本地 `coil-base-2.7.0.aar` 的实际字节码检查确认：`ImageLoader.execute` 带 Continuation 参数；无 View target 的当前请求经 `withContext(Dispatchers.Main.immediate)` 调用 `executeMain`，而 `executeMain` 捕获 `java.util.concurrent.CancellationException` 后调用 `onCancel` 并重新抛出同一异常。WorkflowExecutor 的模块边界也明确单独捕获并重抛 CancellationException，外层再把它映射为既有停止/超时 Cancelled；但模块内部先捕获后返回 Failure 时，执行器立即进入重试/停止失败分支，可能写失败通知、错误弹窗、failure marker 和 `ExecutionState.Failure`，偏离现有结构化取消契约。四个请求均未设置 View target，因此字节码中的非 View suspend 路径直接适用；SaveImage 没有 Coil 调用或当前可在其 catch 内挂起的生产边界，不并入本项。
- 涉及文件和符号：`AdjustImageModule.execute`、`ApplyMaskModule.execute`、`RotateImageModule.execute`、`ScaleImageModule.execute` 的 Coil 调用与 catch；`WorkflowExecutor.executeWorkflowInternal` 的模块调用/Failure 分支和 `execute` 外层 CancellationException 分支；依赖声明 `app/build.gradle.kts` 的 `io.coil-kt:coil:2.7.0`。
- 预期不变量：从 Coil 或同一 try 内其他 suspend 边界抛出的 CancellationException 必须原样传播给 WorkflowExecutor，不能生成模块 Failure 或其副作用；普通 Exception 继续生成各模块当前完全相同的错误标题、异常消息/回退文案，并保留既有重试策略。图像加载、处理、PNG 输出、进度、成功结果和 SaveImage 行为不变。
- 修改前工作区核对：分支仍为 `ai/repository-health`、HEAD 仍为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；四个生产文件仅 AdjustImage 含 RH-103/RH-104/RH-106，另三个只含 RH-106，均属本目标；共享 `ImageModuleSupport.kt` 与测试只含已关闭 RH-106。暂存区为空，`git diff --check` 通过，tracked Core assets 无变化，没有用户原有改动。
- 修改内容：在现有 `ImageModuleSupport.kt` 增加 3 行取消门控：仅当 Exception 是 CancellationException 时原样抛出，其他异常直接返回；四个目标模块的 catch 各在构造原 Failure 前调用一次。没有改错误标题、消息回退、重试、Coil request、进度或 SaveImage。
- 修复前验证：固定环境聚焦 `ImageModuleSupportTest` 时，生产/既有测试均可编译到新增测试，但 `:app:compileDebugUnitTestKotlin` 只因两处 `rethrowImageModuleCancellation` unresolved reference 失败，确认取消边界缺失的有效红灯。
- 修复后验证：同一聚焦测试实际执行并成功（3s），4 项测试覆盖压缩 true/false、取消对象 identity 保真和普通异常不误抛；完整 `:app:testDebugUnitTest` 实际执行并成功（1s），生成 141 个套件、625 tests/0 failures/0 errors。静态检查确认四个目标 catch 在原 Failure 前调用门控，SaveImage 无 diff；`git diff --check` 通过，暂存区为空，tracked Core assets 无变化。
- 当前 diff 摘要：`ImageModuleSupport.kt` 增加一个标准库 import 与 3 行取消门控；四个模块各增加 1 行调用；现有 `ImageModuleSupportTest.kt` 增加 2 项回归测试及 2 个 import。无资源、依赖、公开 API 或持久格式变化。
- 为什么不构成功能变更：停止与最大执行时间已经由 WorkflowExecutor 定义为取消终态；本项只阻止图像模块把该内部控制信号伪装成业务失败，不改变任何产品能力、参数、错误策略、公开 API、数据格式或交互。
- 风险与重新打开条件：本项只处理有真实 suspend Coil 调用的四个模块，不按 catch 语法批量改 SaveImage 或其他模块。仅在新测试失败、Coil 版本/调用链变化或终态日志样本出现时重新打开。

### RH-108 — identity 旋转会回收 Coil 持有的源 Bitmap

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/file/RotateImageModule.kt + execute rotatedBitmap recycle + Bitmap 所有权/稳定性 + 全尺寸 identity 旋转返回 Coil 源对象但结果被无条件回收`
- 状态：`fixed`
- 证据与根因：`degrees` 是没有最小值、最大值或排除 0 规则的 NUMBER，模块文档也只把它定义为角度；`Matrix()` 创建 identity matrix，`postRotate(0f)` 仍为 identity。Rotate 把 Coil 解码结果的完整宽高传给 `Bitmap.createBitmap(source, 0, 0, width, height, matrix, true)`。Android 官方 Bitmap 契约明确该方法可能返回 `source`，不可变 source 在请求完整自身且变换为 identity 时不创建新对象；AOSP `Bitmap.java` 的实际判断正是 `!source.isMutable()`、完整边界和 `(m == null || m.isIdentity())` 时直接 `return source`。本地锁定 Coil 2.7.0 `BitmapFactoryDecoder` 字节码在解码前显式写入 `BitmapFactory.Options.inMutable=false`；本地锁定 AndroidX core-ktx 1.18.0 `DrawableKt.toBitmap` 字节码在 BitmapDrawable、默认 config 和原尺寸下直接返回 `getBitmap()`，所以 `originalBitmap` 是同一不可变 Coil source。Rotate 随后无条件 `rotatedBitmap.recycle()`，与相邻注释“不回收 originalBitmap”冲突；官方 recycle 契约说明它会立即、不可逆释放像素，后续访问抛异常或不再绘制，且不应对可能被其他位置引用的 Bitmap 调用。相邻 `ScaleImageModule` 已按同一 alias 风险只在 scaled result 与 source 不同对象时回收，提供仓内正确模式。
- 涉及文件和符号：`RotateImageModule.execute` 的 `originalBitmap`、`Bitmap.createBitmap` 与 `rotatedBitmap.recycle`；同类正确边界 `ScaleImageModule.execute`；共享支持文件 `ImageModuleSupport.kt`。
- 预期不变量：变换结果与 source 为不同对象时，仍在成功编码后只回收该中间结果；结果与 source 为同一对象时不得回收 source。角度、矩阵、滤波、PNG、quality、进度、输出 URI、Success/Failure、Coil request 和原始图像不回收规则保持不变；Scale 现有 identity 行为不得改变。
- 修改前工作区核对：恢复后分支仍为 `ai/repository-health`、HEAD 仍为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；Rotate 与 Scale 只含已关闭 RH-106/RH-107 目标 diff，共享 support/test 只含 RH-106/RH-107；暂存区为空，`git diff --check` 通过，tracked Core assets 无变化，没有用户原有改动。
- 修改内容：在现有图像 support 边界增加 `recycleTransformedBitmap`，仅在 transformed 与 source 不是同一对象时调用默认 `Bitmap.recycle()`；Rotate 用它替换无条件回收，Scale 用它替换原有等价 identity guard。没有跳过 identity 旋转、修改角度范围、复制 source 或扩大到异常路径回收。
- 为什么不构成功能变更：只遵守平台已经允许的返回对象 identity 和文件内明确写下的 source 所有权；合法输出像素、文件、模块参数、交互、公开 API、数据格式和业务规则均不变。
- 修复前验证：首次聚焦编译在缺少生产函数时出现目标 unresolved reference 及隐式 lambda 参数的级联 unresolved；生产代码仍未修改，先给测试 lambda 增加显式 Bitmap 类型后重跑，`:app:compileDebugUnitTestKotlin` 只剩两处 `recycleTransformedBitmap` unresolved reference，得到干净红灯。
- 修复后验证：固定环境聚焦 `ImageModuleSupportTest` 成功（3s，6 tests/0 failures/errors，生产与测试 Kotlin 实际重新编译）；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行），生成 141 个套件、627 tests/0 failures/0 errors。静态检查确认 support 函数只有 Rotate/Scale 两个生产调用点，两个目标文件不再直接 recycle transformed/original；`git diff --check` 通过，暂存区为空，tracked Core assets 无变化。
- 当前 diff 摘要：`ImageModuleSupport.kt` 增加一个 Bitmap import 与 7 行 identity-aware 回收边界；Rotate 用 1 行调用替换 1 行无条件 recycle，Scale 用 1 行调用替换原 3 行 guard；现有 `ImageModuleSupportTest.kt` 增加 2 项、约 29 行所有权测试与 inert Bitmap 分配。无资源、依赖、公开 API 或持久格式变化。
- 风险、遗留事项和重新打开条件：测试只验证本项目的所有权决策，平台 alias 条件由官方契约、AOSP 源码和锁定依赖字节码证明；仅在新测试失败、Android/Coil/AndroidX 依赖行为变化或出现 recycled source 日志/样本时重新打开。非有限角度与异常路径 Bitmap 清理是不同根因，不并入本项。

### RH-109 — 正无穷缩放比例会进入必败的最大尺寸 Bitmap 分配

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/file/ScaleImageModule.kt + execute scalePercent/targetWidth/targetHeight + 输入校验/进程稳定性 + 只检查 <=0 使正无穷通过并经 roundToInt 饱和为 Int.MAX_VALUE 尺寸`
- 状态：`fixed`
- 证据与根因：`scale_percent` 接受 NUMBER 与魔法变量，`VNumber` 保存任意 `Number` 并以 `toDouble()` 暴露；Scale 随后再 `toFloat()`，所以 `Double.POSITIVE_INFINITY` 以及 `Double.MAX_VALUE` 等合法运行时 Number 都可到达正 Infinity。当前 `scalePercent <= 0f` 对 NaN 与正 Infinity 均为 false。锁定 Kotlin 2.3.20 stdlib 字节码显示 `Float.roundToInt()` 只对 NaN 抛 `IllegalArgumentException`，其他值委托 `Math.round`，正 Infinity 因而得到 `Int.MAX_VALUE`。Android 10（项目 minSdk 29）与当前 AOSP 的 `Bitmap.createScaledBitmap` 都把目标尺寸转成 scale matrix 并进入 `Bitmap.createBitmap`；native `Bitmap_creator` 在像素分配失败时显式抛 `OutOfMemoryError`。`Int.MAX_VALUE × Int.MAX_VALUE` 不可能成为可用 Bitmap，而模块只捕获 `Exception`，因此该输入可越过现有 Failure 边界并终止进程。NaN 会在 `roundToInt` 处作为普通 Exception 被捕获，但同样不属于可执行的百分比。
- 涉及文件和符号：`ScaleImageModule.execute` 的 `scalePercent` guard 与目标尺寸计算；`ExecutionContext.getVariableAsNumber`、`VNumber.asNumber`；Kotlin `MathKt__MathJVMKt.roundToInt(float)`；Android `Bitmap.createScaledBitmap/createBitmap` 与 native `Bitmap_creator`。
- 预期不变量：仅有限且大于 0 的比例进入图像加载和尺寸计算；0、负数、NaN 与正负 Infinity 在分配前返回现有“缩放比例必须大于 0”参数 Failure。所有有限正值（包括极小值和当前未定义上限的极大值）、默认值、目标尺寸公式、PNG、进度、输出和公开 API 不变；本项不得猜测最大缩放百分比。
- 修改前工作区核对：分支仍为 `ai/repository-health`、HEAD 仍为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；`ScaleImageModule.kt` 当前仅含已关闭 RH-106～RH-108 的目标 diff，测试目录没有 Scale 专用测试；暂存区为空、`git diff --check` 通过、tracked Core assets 无变化，且没有用户原有改动。
- 修复前验证：在现有 `ImageModuleSupportTest` 增加边界测试，明确接受 `Float.MIN_VALUE`、1、100 与 `Float.MAX_VALUE`，拒绝 0、负数、NaN 和正负 Infinity；固定环境聚焦命令的生产/既有测试编译正常，`:app:compileDebugUnitTestKotlin` 只因两处 `isValidImageScalePercent` unresolved reference 失败，得到干净红灯。
- 修改内容：在现有图像 support 中增加两行判定，只接受 finite 且大于 0 的 Float；Scale 原 `<= 0` guard 改为调用该判定，既有 Failure 标题/消息和检查位置保持不变。没有添加最大百分比、目标尺寸上限、OOM catch 或新资源。
- 为什么不构成功能变更：非有限值没有可执行的百分比语义，且正 Infinity 只能进入必败的最大尺寸分配；补丁让它们走模块已经存在的非法比例 Failure。所有有限正比例、算法、参数、输出、公开 API、数据格式和交互保持不变。
- 修复后验证：固定环境聚焦 `ImageModuleSupportTest` 成功（3s，生产与测试 Kotlin 实际重新编译）；完整 `:app:testDebugUnitTest` 成功（2s，test task 实际执行），生成 141 个套件、628 tests/0 failures/0 errors。静态检查确认唯一生产调用位于 Coil 请求与 Bitmap 计算前，旧 `scalePercent <= 0f` 判断归零；`git diff --check`、暂存区与 tracked Core assets 检查通过。
- 当前 diff 摘要：`ImageModuleSupport.kt` 增加 3 行比例判定，`ScaleImageModule.kt` 替换 1 行 guard；现有 `ImageModuleSupportTest.kt` 增加 1 项约 12 行边界测试及两个断言 import。无资源、依赖、公开 API 或持久格式变化。
- 风险与重新打开条件：有限但极大的正比例仍可能耗尽内存，已按 RH-110 deferred，不在本项发明阈值。仅在新测试失败、数值输入契约变化或非有限比例仍进入分配的日志/代码变化时重新打开。

### RH-110 — 有限但极大的缩放比例没有资源上限

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/file/ScaleImageModule.kt + execute targetWidth/targetHeight/createScaledBitmap + 资源/无界分配 + 任意有限正比例均可请求接近 Int.MAX_VALUE 的二维 Bitmap 且没有像素或内存预算`
- 状态：`deferred`
- 证据与根因：RH-109 刻意保留全部有限正比例；`Float.MAX_VALUE` 等值与任意正源尺寸运算后为 Infinity，锁定 Kotlin `roundToInt` 会将目标宽高饱和为 `Int.MAX_VALUE`。更小但仍极大的有限比例也可生成远超进程堆的二维 Bitmap。Android 10 与当前 native Bitmap 创建都在像素分配失败时抛 `OutOfMemoryError`，而当前模块的 `catch (Exception)` 不处理该 Error。模块 InputDefinition、AI hint 与双语资源只给出 50/200 示例和“大于 0”错误，没有最大比例、最大边长、像素数、内存预算或自动降级规则。
- 涉及文件和符号：`ScaleImageModule.execute` 的目标尺寸计算与 `Bitmap.createScaledBitmap`；输入 `scale_percent`；Android native Bitmap allocation。
- 未修改原因：按 source 尺寸限制目标边长、总像素或预计字节都需要选择设备相关或产品固定阈值，会删除一部分当前有限正比例能力；仅检查能否装入 Int 仍允许确定远超内存的尺寸，不能解决根因。捕获 `OutOfMemoryError` 也无法保证分配失败后的进程处于可继续完成错误对象、日志和原图释放的安全状态，且没有设备测试/内存策略证据。安全修复需要明确最大输出尺寸/内存预算或可验证的缩放降级规则，超出无功能变更的小补丁。
- 验证与当前 diff：以 Kotlin 2.3.20 字节码、Android 10/当前 AOSP Java/native 创建链和确定性尺寸推导确认风险；RH-109 测试明确保护 `Float.MAX_VALUE` 仍属 finite 判定，避免暗中加入上限。本项无额外生产或测试 diff。
- 风险、遗留事项和重新打开条件：极大有限比例仍可使应用进程 OOM。产品定义最大百分比、最大边长/像素/内存预算，或出现设备 OOM 日志、heap/profile 数据与可运行的资源边界测试后重新打开；优先在计算目标尺寸后、Bitmap 分配前拒绝，不猜测固定常量。

### RH-111 — 保存图片在目标打开前失败会泄漏源输入流

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/file/SaveImageModule.kt + execute inputStream ownership + 生命周期/资源泄漏 + openInputStream 成功后直到 copy 分支才 use 使目标创建或打开失败的早退与异常不关闭源流`
- 状态：`fixed`
- 证据与根因：`resolver.openInputStream(imageUri)` 成功后把流保存在局部变量，但 Android Q+ 的 MediaStore `insert` null 会直接 return，`openOutputStream` null 也直接 return；两者之前都没有进入 `inputStream.use`。`insert`/MIME 推断/输出流打开抛异常时同样直接落入外层 catch。Android 9 及以下在目录/`FileOutputStream` 创建失败时也尚未进入源流 `use`。只有目标流已经成功打开后，当前两个复制分支才包住源流，因此失败位置决定同一个 ContentResolver 资源是否关闭。仓库其他 ContentResolver 读取入口均在取得流后立即进入 `use`。
- 涉及文件和符号：`SaveImageModule.execute` 的 `resolver.openInputStream`、Q+ insert/openOutputStream/copy 以及 pre-Q 目录/FileOutputStream/copy 分支；源 URI 来自 `VImage`。
- 预期不变量：一旦取得源输入流，无论目标创建失败、目标流为空、复制/更新抛异常、早退或成功，都必须在 execute 返回前关闭；源只读一次，成功字节复制、目标 URI/路径、MediaStore 字段、错误 Result、进度和公开输出保持不变。本项不同时处理 pending row 删除或 MIME/扩展名语义。
- 修改前工作区核对：分支仍为 `ai/repository-health`、HEAD 仍为基线；`SaveImageModule.kt` 当前没有任何用户或本目标 diff，图像 support/test 只有已关闭 RH-106～RH-109；暂存区为空、`git diff --check` 与 tracked Core assets 检查通过，没有用户原有改动。
- 修复前验证：在现有 `ImageModuleSupportTest` 新增可观察输入流的两项所有权用例，分别让保存事务正常返回失败值和抛出同一异常；固定环境聚焦测试的生产与既有测试编译正常，`:app:compileDebugUnitTestKotlin` 只因两处 `useImageInputStream` unresolved reference 失败，得到干净红灯。
- 修改内容：共享 support 新增一个内联资源入口，仅委托 Kotlin 标准库 `InputStream.use`；`SaveImageModule.execute` 在 `openInputStream` 成功后立即用它包住 MIME/名称推断、两代目标创建、目标流打开/复制、MediaStore 发布或媒体扫描、进度与 Success 构造。两条复制分支只使用作用域参数，不再各自在目标流已打开后才嵌套管理源流。
- 为什么不构成功能变更：源流在目标创建失败、输出流为空、任意异常、普通早退和成功后都已不再被使用；及时关闭只完成资源所有权，不改变源字节、目标位置、MediaStore 字段、错误标题/文案、进度、输出、公开 API、权限或业务规则。
- 修复后验证：固定环境同一聚焦测试成功（3s，生产与测试 Kotlin 实际重新编译），两项新增用例证明正常早退和异常都关闭源流且异常 identity 保真；完整 `:app:testDebugUnitTest` 实际执行并成功（2s），生成 141 个套件、630 tests/0 failures/0 errors。静态检查确认源流唯一生产作用域覆盖两个 Failure 早退与两条 copy，文件内不再有延迟的 `inputStream.use`；`git diff --check`、暂存区与 tracked Core assets 检查通过。
- 当前 diff 摘要：`ImageModuleSupport.kt` 增加 1 个标准库 import 与 5 行所有权入口；`SaveImageModule.kt` 只调整原保存事务的资源作用域并删除两处嵌套源流 `use`；现有 `ImageModuleSupportTest.kt` 新增 2 项、约 32 行 close-tracking 测试。无资源、依赖、公开 API 或持久格式变化。
- 风险与重新打开条件：MediaStore 已插入但未发布的目标条目是下一独立根因，不借本项顺手处理。仅在新测试失败、源流仍未关闭的资源计数/日志或相关控制流变化时重新打开。

### RH-112 — 保存失败会遗留 MediaStore pending 行和部分文件

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/file/SaveImageModule.kt + execute Q+ pending item transaction + 生命周期/存储泄漏 + insert IS_PENDING=1 后输出为空或复制/发布异常没有 delete 使未完成行与部分文件保留到过期`
- 状态：`fixed`
- 证据与根因：Android Q+ 分支先以 `IS_PENDING=1` 插入新行，再打开目标流、复制源字节并更新为 0；`openOutputStream` 返回 null 时直接 Failure，复制或 update 抛异常时进入外层 catch，三类路径均不删除已成功插入的 URI。Android 官方 [`IS_PENDING` 契约](https://developer.android.com/reference/android/provider/MediaStore.MediaColumns#IS_PENDING)说明 pending 项只对 owner 可见，并保留到发布或按 `DATE_EXPIRES` 过期；默认 pending 过期通常约 7 天且之后才在设备空闲期删除。AOSP [`MediaStore.insertImage`](https://android.googlesource.com/platform/frameworks/base/+/3212ad016778249e310799b3d86ecf1a87b3ac97/core/java/android/provider/MediaStore.java) 的同类事务在任意异常时直接删除 pending URI，旧 `PendingSession.abandon()` 也以相同 `ContentResolver.delete` 定义失败清理。当前失败可因此反复留下至多约一周的隐藏数据库行和已写入部分字节。
- 涉及文件和符号：`SaveImageModule.execute` 的 Q+ `resolver.insert/openOutputStream/update` 事务；Android `MediaStore.MediaColumns.IS_PENDING/DATE_EXPIRES` 与 AOSP pending item 失败模式。pre-Q 文件路径不使用 MediaStore pending 状态，不属于本项。
- 预期不变量：insert 返回 URI 后，只有目标写入与现有 publish update 正常返回的事务保留该行；输出流为空、任意写入/发布异常或事务内早退都必须删除同一 URI。insert null 不调用 delete；成功 URI、字节、字段、路径查询、进度、Success/Failure、RH-111 源流所有权和 update 返回值的现有处理保持不变。本项不同时决定 update count=0 的发布语义。
- 修改前工作区核对：RH-111 已闭环并写入 SaveImage/support/test，除此之外没有目标文件的新改动；分支/HEAD、暂存区、`git diff --check` 与 tracked Core assets 均和账本一致，无用户原有改动。
- 修复前验证：在现有 `ImageModuleSupportTest` 新增三项事务测试；首轮缺失 helper 时除目标 unresolved reference 外还有一个 lambda 参数推断级联，在生产修改前补显式函数类型并重跑，`:app:compileDebugUnitTestKotlin` 只剩三处 `withPendingMediaStoreItem` unresolved reference，得到干净红灯。
- 修改内容：共享 support 新增一个小型内联事务边界，以局部 published 标记和 `finally` 调用传入的 abandon callback；Q+ 分支在 insert 成功后用它包住输出流打开/复制和现有 publish update，callback 只删除该次 insert 返回的 URI，并只在 update 正常返回后标记发布。insert null 与 pre-Q 分支保持原样。
- 为什么不构成功能变更：未完成的 pending item 对其他应用不可见、不会作为本模块成功输出且平台同类实现要求失败时销毁；补丁只及时删除这类内部部分状态。成功保存的字节、URI、字段、路径查询、进度、Success/Failure、公开 API、权限和业务规则不变。
- 修复后验证：固定环境聚焦 `ImageModuleSupportTest` 成功（3s，生产与测试 Kotlin 实际重新编译），三项新增用例分别证明正常未发布返回与异常都调用一次 abandon、已标记发布不调用；完整 `:app:testDebugUnitTest` 实际执行并成功（2s），生成 141 个套件、633 tests/0 failures/0 errors。静态顺序确认 delete 覆盖目标流打开、复制及 update 异常，mark 只位于 update 正常返回后；`git diff --check`、暂存区与 tracked Core assets 检查通过。
- 当前 diff 摘要：`ImageModuleSupport.kt` 增加约 11 行 pending 事务边界；`SaveImageModule.kt` 让 Q+ write/publish 进入该边界并增加单 URI delete callback；现有 `ImageModuleSupportTest.kt` 新增 3 项、约 35 行事务测试。无资源、依赖、公开 API 或持久格式变化。
- 风险与重新打开条件：删除自身刚插入的 pending URI 是平台自有失败模式；cleanup 自身异常仍由现有外层 Failure 边界处理。update 返回 0 但不抛异常是下一独立错误传播根因，不在本项暗中解释；仅在新测试失败、遗留 pending 项的设备证据或相关平台/代码变化时重新打开。

### RH-113 — publish update 返回数量没有被检查

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/file/SaveImageModule.kt + execute resolver.update publish + 错误传播/状态一致性 + 忽略受影响行数并在返回 0 时仍标记 pending item 已发布`
- 状态：`rejected`
- 证据与根因：Android 官方 [`ContentResolver.update`](https://developer.android.com/reference/android/content/ContentResolver#update(android.net.Uri,%20android.content.ContentValues,%20java.lang.String,%20java.lang.String[])) 的返回值确为更新行数；从类型上可推导 0 时没有行发生变化。可是此处 URI 是同一调用栈刚 insert、仍 pending 且尚未向外暴露的单项 URI，仓库没有另一个调用方能并发删除它。Android 官方 MediaStore 保存示例直接忽略同一 publish update 的计数，AOSP `PendingSession.publish()` 与 `MediaStore.insertImage()` 也只要求调用正常返回；平台实现把不存在单项的查询/更新问题多以异常暴露。当前没有设备日志、provider 样本或测试证明这条紧邻 insert 的 update 会以 0 而非异常表示失败。
- 涉及文件和符号：`SaveImageModule.execute` 的 `resolver.update` 与 RH-112 `markPublished`；平台 `ContentResolver.update`、MediaStore 官方示例和 AOSP pending publish 实现。
- 未修改原因：把 `0` 直接解释成发布失败虽看似更严格，但与平台示例和 AOSP 自有调用模式不一致，且当前没有可达的 row 消失来源；增加 guard 只修复人工 provider 返回值，属于无实际调用证据的理论防御。输出流为空已有 Failure，复制/close/update 异常已由外层 Failure 和 RH-112 rollback 覆盖。项目 minSdk=29，`Build.VERSION < Q` 的旧文件分支在当前支持范围不可达，不以其理论部分文件处理包装新候选。
- 验证与当前 diff：核对 minSdk 29、Q+ 的 insert→open/copy→update 单一调用栈、全仓无 URI 外泄点，以及官方/API/AOSP 三类契约；本项无额外生产或测试 diff，RH-112 仍在 update 正常返回后标记发布。
- 风险、遗留事项和重新打开条件：若设备日志、可替代的真实 MediaProvider 测试或平台版本证据显示 direct owned URI 的 publish 会返回 0 且行仍 pending，按新证据重新打开并把 0 映射为现有 Failure/rollback；不得仅用 mock 返回 0 证明平台会这样做。

### RH-114 — content URI 的原始图像字节会被登记为错误 MIME/扩展名

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/file/SaveImageModule.kt + getMimeTypeAndExtension/execute + MIME/字节一致性 + content URI 无 URL 后缀且未查询 provider MIME 使原样复制图像被标为 JPEG 或空扩展`
- 状态：`fixed`
- 证据与根因：`ImportImageModule` 经 `ExecutionUIService.requestImage` 启动 `ACTION_GET_CONTENT`、类型 `image/*`，`OverlayUIActivity` 把返回的 provider URI 字符串原样包装为 `VImage`；`SaveImageModule` 随后用 `openInputStream`/`copyTo` 原样复制其字节，没有重新编码。当前格式判断却只调用 `MimeTypeMap.getFileExtensionFromUrl(uri.toString())`。Android 官方 [`MimeTypeMap`](https://developer.android.com/reference/android/webkit/MimeTypeMap#getFileExtensionFromUrl(java.lang.String)) 契约说明无扩展名时返回空字符串而非 null，且对 URL 之外字符串的结果未定义，因此当前 Elvis `?: "jpeg"` 对合法无后缀 content URI 不生效；空扩展再被映射为 null MIME 后回退 `image/jpeg`，生成的显示名以 `.` 结尾并把 PNG/WEBP 等原始字节登记为 JPEG。Android 官方 [`ContentResolver.getType`](https://developer.android.com/reference/android/content/ContentResolver#getType(android.net.Uri)) 正是 content URL 的 MIME 查询入口。引入当前逻辑的提交 `b34146f2` 明确承诺“检测原始 JPEG、PNG、WEBP 并以相同格式保存，保持图片质量和类型”，证明错误标签偏离既有设计而非新的格式功能。
- 涉及文件和符号：`SaveImageModule.execute/getMimeTypeAndExtension`；共享测试边界 `ImageModuleSupport.kt`/`ImageModuleSupportTest.kt`；真实来源 `ImportImageModule.execute`、`ExecutionUIService.requestImage`、`OverlayUIActivity.pickImageLauncher/handleIntent`；历史提交 `b34146f2`。
- 预期不变量：content URI 提供可识别的 `image/*` MIME 时，原样复制的目标 MIME 与扩展名必须由该类型一致导出；URI 自带且映射到同一 MIME 的扩展名应保留，避免把 `.jpeg` 无故改成 `.jpg`。provider MIME 缺失/非图像时继续尝试现有 URI 扩展名，二者都未知时回退既有 JPEG 意图，但扩展名必须为 `jpeg` 而非空字符串。源字节、目标位置、文件名时间戳、MediaStore pending 事务、成功/失败结果、进度、公开 API 和格式支持范围不变。
- 修改前工作区核对：分支为 `ai/repository-health`、HEAD 为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；`SaveImageModule.kt`、`ImageModuleSupport.kt` 和现有测试只有已关闭 RH-106～RH-112 的本目标改动，没有用户原有改动；暂存区为空，`git diff --check` 与 tracked assets 检查通过。
- 修改内容：共享 `ImageModuleSupport` 新增一个纯决策边界，使用 ROOT locale 归一候选；可识别的 provider `image/*` MIME 优先，若 URI 扩展映射到同一 MIME 则保留原扩展，否则用平台 `getExtensionFromMimeType` 导出；provider 类型不可用/非图像时退回可识别 URI 扩展，最终回退成一致的 `image/jpeg`/`jpeg`。`SaveImageModule` 只在 content URI 上调用 `ContentResolver.getType`，并把该结果与现有 `MimeTypeMap` 两向查询传入共享边界；源流仍直接 `copyTo`，保存事务其余部分不变。
- 修复前验证：新增五项共享 support 测试后，首次聚焦编译除目标入口 unresolved 外还有两条由缺失签名引发的 lambda 参数推断级联；在生产代码修改前给测试 lambda 添加显式 `String` 类型并重跑，`:app:compileDebugUnitTestKotlin` 只剩 `resolveImageMimeTypeAndExtension` unresolved reference，得到干净有效红灯。
- 修复后验证：固定环境同一聚焦 `ImageModuleSupportTest` 实际执行成功（3s，17 tests/0 failures/errors），覆盖无扩展 PNG provider、MIME/扩展冲突、`.jpeg` 保留、无 provider 类型的扩展回退和双未知 JPEG 回退；完整 `:app:testDebugUnitTest` 随后实际执行成功（4s），生成 141 个测试套件、638 tests/0 failures/0 errors。静态检查确认 content URI 调用 `resolver.getType`、两个目标 copy 仍复制原始流，MIME/扩展成对进入同一 `ContentValues`/文件名；`git diff --check`、暂存区和 tracked assets 检查均通过。编译仅重报 SaveImage 基线已有的 `ACTION_MEDIA_SCANNER_SCAN_FILE` deprecated warning。
- 为什么不构成功能变更：只恢复已有提交明确声明的原格式保存语义，且继续复制完全相同的源字节；不新增格式选择、重新编码、交互、数据字段、权限或业务规则。
- 当前 diff 摘要：`ImageModuleSupport.kt` 新增约 31 行通用 MimeTypeMap 决策，`SaveImageModule.kt` 的私有格式入口增加 resolver/Uri 参数并查询 content MIME；现有 `ImageModuleSupportTest.kt` 新增五项测试及两张最小 lookup map。无依赖、资源、公开 API 或持久格式变化。
- 风险与重新打开条件：provider 返回未知自定义图像 MIME 且平台无对应扩展映射时，仍退到可识别 URI 扩展或 JPEG fallback，不为未知格式发明扩展名；平台 MimeTypeMap 因版本增加格式会自然生效，不缩窄现有格式集合。仅在新测试失败、provider MIME 与真实字节不一致的设备样本或相关平台/代码变化时重新打开。

### RH-115 — HTTP 文件上传把变量内容与图像 URI 写入 Logcat

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/network/HttpRequestModule.kt + createRequestBody/extractImagesFromRichText + 可诊断性/敏感信息 + 文件上传将完整富文本、变量表达式与 VImage URI 无条件写入 Logcat`
- 状态：`fixed`
- 证据与根因：文件上传输入由支持富文本和魔法变量的 `body` 提供；`createRequestBody` 无条件记录完整 `bodyData` 与 `resolvedText`，回退路径记录整个 `VImage` 对象；`extractImagesFromRichText` 又记录完整原文、每个 `rawExpression` 和解析后的 `image.uriString`。这些调用直接使用 `android.util.Log`，没有调试开关、长度限制或摘要，任何文件上传执行都会把工作流变量结构和 `content://`/`file://` 资源标识复制到系统日志。git blame 显示这些日志随多图上传功能提交 `cea357e4d` 及后续变量解析提交 `d7de652f` 引入；它们不参与解析、multipart 构造或错误结果。项目 always-read 规则明确要求长文本或敏感大字段截断/摘要化，RH-021/RH-024/RH-026 也已用同一规则关闭输入、命令与 selector 的内容日志。
- 涉及文件和符号：`HttpRequestModule.createRequestBody` 的 file 分支、`extractImagesFromRichText`；数据来源 `HttpRequestModuleUIProvider` 的 `RichTextView`/魔法变量按钮和 `ExecutionContext` 中的 `VImage`。
- 预期不变量：文件上传仍解析完全相同的富文本段、按相同顺序取得 VImage、构造同一单文件/多文件 multipart，并保留阶段、数量及“未找到图像”诊断；系统日志不得包含完整 body、变量表达式、VImage 对象或 URI。HTTP 方法、请求体、输出、错误处理、交互与公开 API 不变。
- 修改前工作区核对：分支为 `ai/repository-health`、HEAD 为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；`HttpRequestModule.kt` 与现有 network 测试当前没有用户或本目标 diff，暂存区为空，现有未提交改动均可映射到 RH-001～RH-114，tracked assets 无变化。
- 修改内容：新增一个文件内 TAG 常量；全部文件上传阶段日志改用现有 `DebugLogger.workflowDiagnostic`，只记录富文本长度、segment/图像数量、回退与存在性、失败位置/索引和异常类名。删除逐变量成功日志；未找到变量保留无内容警告。三个 `printStackTrace` 也改为受开关控制且不携带 URI/异常消息的类型摘要。解析、VImage、URI 和 multipart 代码均未改。
- 为什么不构成功能变更：只收敛并门控后台诊断副本；文件上传输入、解析顺序、单/多文件 multipart、网络请求、错误返回、公开 API、权限和用户交互完全不变。
- 修复后验证：固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.network.HttpRequestModuleTest` 实际执行成功（3s）；随后完整 `:app:testDebugUnitTest` 实际执行成功（1s），生成 141 个套件、638 tests/0 failures/0 errors。首次静态否定命令的模式 `bodyData:` 过宽，误命中函数参数类型注解并退出，未反映生产失败；收窄到原日志字面量后否定断言通过，正向断言确认 11 条摘要均只含长度/计数/布尔/索引/异常类型。`git diff --check` 通过，暂存区为空，tracked assets 无变化。
- 当前 diff 摘要：`HttpRequestModule.kt` 仅新增 1 个 TAG 常量并替换/删除诊断语句；没有测试、依赖、资源、公开 API 或持久格式变化。
- 风险与重新打开条件：长度、段数和图像数会保留以诊断富文本解析阶段，但不含内容；若后续引入用户明确授权的敏感诊断通道，可在该受控通道重新评估内容采样，普通 Logcat 不恢复原文。

### RH-116 — 同步 OkHttp 请求不响应工作流停止与超时

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/network/{HttpRequestModule,AIModule,DiscordPushModule,BarkPushModule,TelegramPushModule,WebhookPushModule,FeishuSendMessageModule,FeishuMediaUploadModule,FeishuGetMessageHistoryModule}.kt + execute direct OkHttp calls + 取消/资源占用 + 可取消工作流协程使用同步 Call.execute 且底层 Call 未绑定 Job`
- 状态：`fixed`
- 证据与根因：`WorkflowExecutor.stopExecution` 只对运行实例调用 `Job.cancel()`，`maxExecutionTime` 也只以 `withTimeout` 取消同一执行协程；上述九个网络模块却都在 `withContext(Dispatchers.IO)` 内同步调用 `client.newCall(...).execute()`。同步 socket I/O 没有协程挂起点，也没有任何 `invokeOnCancellation { call.cancel() }`，所以取消只能把 Job 标记为 cancelled，底层请求仍占用 socket/OkHttp/IO 线程直到响应或自身超时。AI 默认 read timeout 为 60 秒；其余 timeout 输入没有统一正数下界，OkHttp 的 0 表示禁用 timeout，因此并非短暂理论窗口。仓库中 `AgentModule.callLLM` 与 `AutoGLMModule.callLLM` 已通过 `suspendCancellableCoroutine`、`enqueue` 和 `call.cancel()` 建立同一项目的正确模式。锁定 OkHttp 4.12 的 `RealCall.cancel()` 会取消 exchange/connection，而 `ResponseBody.string()` 会关闭 body；当前缺失的是 Job 到 Call 的生命周期绑定，不是 Response 未关闭。
- 涉及文件和符号：上述九个模块的 `execute`；调用契约 `WorkflowExecutor.stopExecution/withTimeout/executeWorkflowInternal`；正确参考 `AgentModule.callLLM`、`AutoGLMModule.callLLM`。飞书未缓存令牌的 `FeishuModuleConfig.postJson` 也同步请求，但其同步 public API 与持有 `cacheLock` 的刷新事务需要独立设计；`GetIpAddressModule` 使用 HttpURLConnection，同样不冒充由本项 OkHttp helper 覆盖。
- 预期不变量：请求未取消时 URL、method、headers、body、proxy、timeout、响应 code/message/headers/body、解析、进度、Success/Failure 与重试规则完全不变；工作流停止或最大执行时间取消时，必须立即调用对应 OkHttp Call 的 `cancel()`，关闭任何已收到的 Response，并原样传播同一个 CancellationException，不生成模块 Failure。响应体仍完整物化一次，不新增大小限制或重试。
- 修改前工作区核对：network 目录只有 RH-115 已关闭的 HttpRequest 诊断 diff；其余八个目标生产文件与四个现有 network 测试无用户或本目标 diff。分支/HEAD 未漂移、暂存区为空、`git diff --check` 与 tracked assets 检查通过。
- 回归测试：真实本地 socket 两项 JVM 测试分别约束成功响应快照的 code/message/header/body 保真，以及 coroutine 取消会使真实 Call 进入 cancelled 并及时结束；没有使用 mock 或外部网络。
- 为什么不构成功能变更：停止与最大执行时间本来就是工作流公开执行契约；让外部请求随其结束只完成内部资源所有权，不新增网络能力、参数、API、数据格式、权限语义或业务规则。正常响应快照保留当前全部可观察字段。
- 修复前验证：新增真实本地 socket 的两项 JVM 测试后，固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.network.NetworkCallSupportTest` 在 `:app:compileDebugUnitTestKotlin` 失败；核心错误为两处 `awaitResponseSnapshot` unresolved reference，其余 snapshot 属性/泛型推断错误均由同一缺失返回类型级联，没有网络、测试运行或环境失败，确认共享取消/响应边界尚不存在。生产代码仍未修改。
- 修改内容：新增 package-internal `NetworkCallSupport.kt`；`Call.awaitResponseSnapshot` 用 `suspendCancellableCoroutine`/`enqueue` 在 callback 内完整读取并关闭响应，取消 handler 调用同一 `Call.cancel()`，响应快照保留 code/message/success/headers/body。九个直接调用点仅改用该入口并在原 broad catch 中调用 `rethrowNetworkCancellation`；URL、请求、解析和 Result 分支未改。
- 验证驱动补救：首次生产实现使用 `tryResumeWithException/completeResume`；锁定 coroutines 1.10.2 将这些方法标为 internal API，项目编译在 `:app:compileDebugKotlin` 明确失败。对照仓库 `AgentModule`/`AutoGLMModule` 的现有稳定模式后，只把 continuation 恢复改为公开的 `isActive` + `resume/resumeWithException`，响应关闭与取消边界不变。该补救已用完本指纹允许的补救次数；后续本项相关验证再失败时直接 deferred。
- 聚焦修复后验证：同一固定环境命令成功（4s，生产与测试 Kotlin 重新编译，test task 实际执行）；XML 为 2 tests/0 failures/0 errors，分别证明 201 status/message/header/body 保真，以及 timeout=0 的悬挂请求在 coroutine cancel 后及时结束并令 `Call.isCanceled=true`。编译只重报 `HttpRequestModule` 基线已有的类型流 warning。
- 扩展验证：固定环境 network 包测试实际执行成功（20 tests/0 failures/0 errors）；固定环境 `:app:testDebugUnitTest --rerun-tasks` 强制重跑 32 个 task 并成功（31s，142 suites/640 tests/0 failures/0 errors）。静态检查确认九个目标文件各有一个 `awaitResponseSnapshot` 和一个 `rethrowNetworkCancellation`，原直接 `.execute()` 与调用方 `body.string()` 均归零；`git diff --check`、暂存区为空及 tracked assets 无变化检查通过。
- 当前 diff：新增约 52 行共享 support 与 105 行真实 socket 测试；九个模块各做同步 execute/body 读取替换和一行取消传播。未修改飞书 token resolver、GetIp、进度文案、请求参数、公开 API、数据格式或依赖。
- 风险与重新打开条件：异步 callback 会在 OkHttp dispatcher 上读取与当前相同的完整响应体，之后才恢复原协程；取消期间若响应已到达，callback 仍负责关闭它。本指纹已使用一次编译验证驱动补救，仅在新测试失败、OkHttp/coroutines 版本或相关调用代码变化时重新打开；再次需要生产补救时直接 deferred。飞书 token/GetIp 以各自指纹继续分类。

### RH-117 — 网络进度把可直接复用的完整请求端点复制到日志和通知

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/network/{HttpRequestModule,DiscordPushModule,BarkPushModule,WebhookPushModule,PushModuleSupport}.kt + sending ProgressUpdate + 可诊断性/敏感信息 + 把含 userinfo、路径凭据和查询参数的完整实际请求 URL 交给会持久化并显示消息的统一进度消费者`
- 状态：`fixed`
- 证据与根因：四个模块都把实际请求 URL 原样插入 `ProgressUpdate`。`WorkflowExecutor` 对每条进度先调用本地 `DebugLogger.d`，该代理无条件转发全局 logger、追加实例 detailedLog，再把同一消息交给 `ExecutionNotificationManager`；全局 logger 又无条件写 system log 和最近 200 条 crashBuffer，ExecutionLogger 会把 detailedLog 持久化并在执行详情显示。Bark 的请求没有额外认证头，URL 直接构造为 `serverUrl/deviceKey`，因此日志中的 path 本身就是可复用推送凭据；Discord 请求同样只有 webhook URL 与 payload，完整 URL 承担授权。通用 HTTP 明确把可含 token/key 的动态 query map 追加到 finalUrl，任意 Webhook URL 也可在 userinfo、path 或 query 携带 capability token。当前进度因此把原本只需用于一次请求的凭据复制到系统、崩溃、历史和锁屏可见通知边界。
- 涉及文件和符号：上述四个模块的 `onProgress(ProgressUpdate(...))`；共享 helper 计划放在现有 `PushModuleSupport.kt`；消费链 `WorkflowExecutor.executeWorkflowInternal`、其本地 `DebugLogger`、全局 `core/logging/DebugLogger`、`ExecutionNotificationManager` 与 `ExecutionLogger`。
- 预期不变量：HTTP method、服务/目标 origin（scheme、host、非默认 port）、发送阶段和现有本地化文案仍可用于进度诊断；userinfo、path、query 和 fragment 不得进入进度消息。实际 Request URL、请求体、认证、响应、输出、错误、代理、timeout、公开 API、持久工作流参数和用户交互流程保持不变。
- 修改前工作区核对：目标四个模块只含已关闭 RH-115/RH-116 的本目标 diff，`PushModuleSupport.kt` 与 `PushModulesTest.kt` 无工作区 diff；目标开始时无用户改动，分支/HEAD 未漂移，暂存区与 tracked assets 为空，`git diff --check` 通过。
- 计划验证：先为真实 OkHttp `HttpUrl` 增加端点摘要红灯，约束完整 userinfo/path/query/fragment 被删除而 scheme/host/非默认 port 保留；再让四个进度调用点只消费实际 Request 的摘要，运行聚焦 PushModules、network 包与完整 app JVM 测试，并做原 URL 进度引用的静态否定检查。
- 修复前验证：在现有 `PushModulesTest` 先加入真实 `HttpUrl` 用例；固定环境聚焦命令到达 `:app:compileDebugUnitTestKotlin`，仅因 `summarizeNetworkEndpoint` unresolved reference 失败，生产/既有测试编译与 Android 环境均无其他错误，确认端点摘要边界尚不存在。生产代码仍未修改。
- 当前修改：在既有 `PushModuleSupport.kt` 增加一个 OkHttp `HttpUrl` 摘要函数，清空 userinfo、path、query 与 fragment，只保留 origin；HTTP、Discord、Bark 与 Webhook 四条 sending 进度改为消费实际请求 URL 的摘要。四个 Request 仍分别使用原 `finalUrl`、原 Discord/Bark webhook URL 与同一次解析得到的 Webhook URL，请求 method/body/header 未改。
- 聚焦与扩展验证：固定环境聚焦 `PushModulesTest` 成功，XML 为 12 tests/0 failures/0 errors；真实 URL 用例把 `https://alice:password@example.com:8443/api/webhooks/123/secret?token=value#fragment` 精确摘要为 `https://example.com:8443`。随后 network 包测试实际执行成功，5 suites/21 tests/0 failures/0 errors。静态检查确认四条发送进度只有 `summarizeNetworkEndpoint` 调用，而四个 Request builder 仍消费原实际目标。
- 完整验证：首次固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个任务全部实际执行，但 641 项中有 1 项既有 RH-048 并发测试以 `NoSuchElementException` 失败，RH-117 相关测试全部通过；该失败按新证据完成 RH-048 唯一补救后，再次强制运行同一完整命令成功，XML 汇总为 142 suites/641 tests/0 skipped/0 failures/0 errors。
- 为什么不构成功能变更：候选只收敛进度/诊断副本；实际网络目标和请求完全不变，通知仍显示同一发送阶段、method 与目标 origin，不新增设置、格式、权限或业务规则。
- 当前 diff 摘要：`PushModuleSupport.kt` 增加一个基于已安装 OkHttp `HttpUrl.Builder` 的小型 origin 摘要和 import；现有 `PushModulesTest` 增加 1 项真实 URL 测试；四个模块只替换发送进度参数及为复用实际 URL 做最小局部变量/Request 构造调整。没有依赖、资源、公开 API、请求数据或持久格式变化。
- 风险与重新打开条件：origin 仍会显示 host 与非默认端口，这是定位远端阶段所需的最小稳定标识；路径、查询、fragment 与 userinfo 均有测试保护。仅在新测试失败、OkHttp URL 行为或四个调用点相关代码变化时重新打开；错误消息、响应正文和其他目录的进度内容按各自证据另行分类。

### RH-118 — Telegram 进度显示完整 chat ID

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/network/TelegramPushModule.kt + sending ProgressUpdate chatId + 隐私/产品契约 + 收件会话标识进入统一进度日志和通知但不是请求认证凭据`
- 状态：`rejected`
- 证据与根因：进度资源明确写为“向 Telegram 会话 %s 发送消息”，模块摘要也显示 chat ID，公开输出还在成功与各失败分支返回同一 `chat_id`；真正授权请求的 bot token 只在 Request URL 中使用，当前进度没有记录它。chat ID 是稳定收件目标标识，但仅凭它不能复用 bot 请求或取得消息内容，且项目诊断规则同时要求关键链路保留稳定标识。
- 未修改原因：只遮盖进度而继续在步骤摘要和结果中公开同一 ID 不能建立一致的隐私边界，却会改变用户明确可见的收件目标确认；全隐藏、部分掩码与保留末尾各是合理但不同的 UX/隐私规则，仓库没有测试、文档或设置指定其中之一。不能把隐私偏好猜成“保持功能不变”的修复。
- 验证与当前 diff：完整读取 Telegram 模块、双语资源和 WorkflowExecutor/notification/log persistence 消费链；本项无额外生产或测试 diff，RH-116 的取消修改不重开。
- 风险、遗留事项和重新打开条件：chat ID 仍会进入 system/crash/detailed logs 和进度通知。只有产品定义统一的收件标识脱敏规则，或安全/隐私契约明确把 chat ID 视为不得记录的数据后重新打开；届时应同时审视摘要、结果展示和日志，而不是只改一条进度文案。

### RH-119 — GetIp 公网请求不响应工作流停止与超时

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/network/GetIpAddressModule.kt + execute/getExternalIpAddress + 取消/线程占用 + Default dispatcher 上同步 HttpURLConnection 读取未绑定执行 Job`
- 状态：`fixed`
- 证据与根因：`WorkflowExecutor` 在 `Dispatchers.Default` 的执行 Job 内直接调用模块 `execute`，停止和最大执行时间都只取消该 Job；GetIp 的公网分支没有切换 dispatcher，而是在同一调用栈同步执行 `HttpURLConnection.responseCode` 与 `inputStream.readText()`。连接没有任何 Job 取消回调，故取消只能标记协程，底层 connect/read 仍占用 Default worker，直到固定的 5 秒 connect/read timeout 或请求自然结束。该路径是文档公开的公网 IPv4/IPv6 查询能力，不是无调用的通用代码；RH-116 已在同一目录以真实 socket 证明 OkHttp `Call.cancel()` 能及时解除同类悬挂网络等待，但其九个调用点不包括本 HttpURLConnection。
- 涉及文件和符号：`GetIpAddressModule.execute/getExternalIpAddress`；执行与取消契约 `WorkflowExecutor.executorScope/stopExecution/withTimeout/executeWorkflowInternal`；可复用边界 `NetworkCallSupport.Call.awaitResponseSnapshot/rethrowNetworkCancellation`；代理来源 `readConfiguredProxy`。
- 预期不变量：本地 IP 枚举不变；公网 IPv4/IPv6 URL、GET、全局代理、5 秒连接/读取超时、仅 HTTP 200 返回正文、非 200/null/异常 Result、进度和公开输出不变。工作流停止或最大执行时间取消时，公网 Call 必须立即取消、关闭响应并原样传播同一个 CancellationException，不能生成模块 Failure；不新增重试、大小限制或依赖。
- 修改前工作区核对：`GetIpAddressModule.kt` 与计划新增的专用测试没有用户或本目标 diff；`NetworkCallSupport.kt`/测试只含已关闭 RH-116 的目标改动。分支、HEAD、暂存区、`git diff --check` 与 tracked assets 均和账本一致，目标开始时无用户改动。
- 修改内容：GetIp 增加一个被生产调用的包内公网响应边界，复用 RH-116 的 `Call.awaitResponseSnapshot`，只在 code 精确为 200 时返回 body；公网分支用单个复用 OkHttp client 保留 5 秒 connect/read timeout，按每次读取的现有全局代理派生 client，并以同一 IPv4/IPv6 URL 构造 GET。外层 catch 调用既有 `rethrowNetworkCancellation`；本地 IP 分支未改，也未增加自定义连接取消器。
- 为什么不构成功能变更：候选只让公网查询服从执行器已经公开的停止/超时和内部资源所有权；请求目标、响应选择、代理、参数、输出、错误规则、API、数据格式和交互不变。
- 修复前验证：新增两项真实本地 socket 测试，分别约束只在 HTTP 200 返回正文，以及取消悬挂公网请求会及时结束并取消底层 Call。固定环境聚焦命令到达 `:app:compileDebugUnitTestKotlin`，仅在计划中的生产边界两处以 `fetchExternalIpAddress` unresolved reference 失败；生产/既有测试与 Android 环境没有其他错误，得到有效红灯。
- 修复后验证：固定环境聚焦测试成功，XML 为 2 tests/0 failures/0 errors；其中 200/503 本地响应分别得到原正文/null，悬挂请求取消后 10ms 内结束且底层 `Call.isCanceled=true`。network 包测试随后实际执行成功，6 suites/23 tests/0 failures/0 errors。固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个任务全部执行并成功，XML 汇总为 143 suites/643 tests/0 skipped/0 failures/0 errors。静态检查确认目标文件没有 HttpURLConnection/URL/openConnection，两个 ipw.cn URL、精确 200、全局代理、两个 5 秒 timeout、可取消响应入口与取消重抛均存在；`git diff --check`、暂存区和 tracked assets 检查通过。
- 当前 diff 摘要：`GetIpAddressModule.kt` 以现有 OkHttp/NetworkCallSupport 的约 12 行请求路径替换约 18 行同步 HttpURLConnection，并增加取消重抛；新增约 102 行真实本地 socket JVM 测试。无依赖、资源、公开 API、请求参数或持久格式变化。
- 风险与重新打开条件：OkHttp client 是模块级复用对象，显式代理 client 从它派生并共享 dispatcher/pool；没有代理时继续采用平台默认 proxy selector。公网响应仍完整物化一次且没有大小上限，按后续独立输入/大小边界分类。本项仅在新测试失败、代理/endpoint/OkHttp 代码变化或取消仍阻塞的日志样本出现时重新打开。

### RH-120 — 飞书令牌刷新把同步网络等待放在全局缓存 monitor 内

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/integration/feishu/FeishuModuleConfig.kt + resolveAppScopedToken/resolveUserAccessToken/authorizeUserWithAuthCode/cacheLock + 取消/并发与 UI 阻塞 + 持有 JVM monitor 执行同步 OkHttp Call 且刷新、授权码消费、状态读取和清空共用同一锁`
- 状态：`deferred`
- 证据与根因：三条工作流模块在 `withContext(Dispatchers.IO)` 内调用同步 `resolveTenantAccessToken`/`resolveUserAccessToken`；token 未命中缓存时，resolver 在 `synchronized(cacheLock)` 内调用 `postJson`，后者使用 `client.newCall(request).execute()` 并把用户可配置 timeout 同时用于 connect/read/write/call。工作流停止与最大执行时间只取消执行 Job，既不能取消该 Call，也不能中断另一个协程等待进入 JVM monitor；因此刷新中的请求会继续占用 IO 线程，后续同锁 resolver 也会在取消后继续等待。相同 monitor 还覆盖 OAuth 授权码兑换、一次性 auth code 清理、token 保存与 `clearUserAuthorization`；`getUserAuthorizationStatus` 又由 Compose `remember` 在设置页组合线程同步调用，刷新持锁期间可让设置 UI 等待网络 timeout。`git blame` 与引入提交 `e348a15d` 证明该锁从自动 token 获取功能起就是用来合并缓存检查、网络刷新和保存的单一事务，而不是可随意删除的局部同步。
- 涉及文件和符号：`FeishuModuleConfig.resolveAppScopedToken/resolveUserAccessToken/authorizeUserWithAuthCode/getUserAuthorizationStatus/clearUserAuthorization/postJson`；工作流调用方 `FeishuSendMessageModule.execute`、`FeishuMediaUploadModule.execute`、`FeishuGetMessageHistoryModule.execute`；OAuth 调用方 `FeishuOAuthManager.handleCallbackResult`；设置调用方 `ModuleConfigActivity` 的授权状态读取与凭据清理。
- 保持行为所需不变量：同一类型的缓存 miss 必须继续表现为一次有效刷新，不能并发重复请求；授权码只能由一个事务兑换并在成功/明确失效后按现有规则清理；token refresh、凭据变更和用户清空之间必须有确定代际顺序，清空返回后旧的在途响应不得重新填回 token；有效缓存、错误文案、timeout、代理、token 格式和设置状态保持不变。同时工作流取消应终止自身等待及底层请求，主线程状态读取不得等待远程 I/O。
- 未修改原因：直接把 `postJson` 换成 RH-116 的 suspend 可取消入口需要把全部 resolver 和 OAuth API 改为 suspend，但 Kotlin 禁止在 JVM `synchronized` monitor 内挂起；只把网络移出锁会允许并发重复刷新、同一授权码多次兑换，或在用户清空/修改配置后由旧响应回填 token。把 monitor 换成 `Mutex` 仍需重新定义同步的状态读取/清空 API和锁内网络取消；`runInterruptible` 不能可靠取消 OkHttp socket，也不能取消 monitor 获取。可靠修复需要可取消的 single-flight 刷新事务、配置/清空 generation 所有权、授权码一次性消费规则及真实并发/取消测试，已经超出风险可控的小补丁；Ponytail 也不允许为此猜测一套新缓存框架。
- 验证与当前 diff：完整追踪全部 resolver/授权/清空/状态调用方、五处 cacheLock 使用、同步 `Call.execute()`、三个工作流 IO 上下文、OAuth 独立 scope 和设置页 Compose 调用；确认 integration/feishu 生产与测试文件没有用户或本目标 diff。本项未修改飞书代码或测试，不声称取消或 UI 阻塞已修复。
- 风险、遗留事项和重新打开条件：未命中 token 的请求取消后仍可能持续到用户 timeout，其他 token 操作及设置状态读取会在同一 monitor 后排队。只有在定义并验证“每个凭据/作用域的可取消 single-flight”“清空/配置变更代际使旧结果失效”“授权码仅兑换一次”以及同步 UI 读取迁移方案后重新打开；若先出现可重复 ANR、取消延迟、重复刷新或清空后 token 回填日志，也以该新证据驱动上述整体设计，不能叠加局部补丁。

### RH-121 — 飞书上传在检查 20MB 上限前无界物化文件

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/network/FeishuMediaUploadModule.kt + execute fileBytes/fileSize + 内存/输入上限 + ContentResolver 输入先 readBytes 完整物化后才执行既有 20MB 拒绝`
- 状态：`fixed`
- 证据与根因：模块已明确以 `fileSize > 20971520` 拒绝超过 20MB 的文件，但在该判断之前对任意 content/file URI 输入执行 `inputStream.use { it.readBytes() }`。`readBytes()` 会一直读到 EOF 并把全部内容保留为一个 ByteArray，因此 21MB、200MB 或持续增长输入都已经完成超出产品上限的堆分配后才进入拒绝分支；20MB 上限没有在资源消费边界生效。该字节数组随后用于 checksum 和 OkHttp multipart，合法文件确实需要物化一次，问题仅是超限输入没有提前停止。
- 涉及文件和符号：`FeishuMediaUploadModule.execute` 的 ContentResolver 流、`fileBytes`、20MB 检查、Adler32 与 multipart RequestBody；现有测试 `FeishuMediaUploadModuleTest`。
- 预期不变量：0～20MB 输入必须保留完全相同的字节、size、checksum、multipart、进度与上传结果；读取第 20MB+1 个字节即可判定超限并关闭流，不能继续读到 EOF或分配完整超限内容。超限仍返回现有“文件错误”和 20MB 限制说明；由于尾部不再读取，错误文案不再声称已知完整实际大小。URI、文件名、token、代理与网络请求不变；不为通用 HTTP 上传发明新的大小上限。
- 修改前工作区核对：目标生产文件只有已关闭 RH-116 的可取消响应 diff，现有测试文件没有工作区改动；目标开始时无用户改动，暂存区为空。
- 修改内容：新增一个文件内 20MB 常量和包内有界读取入口；入口最多保留 maxBytes，读满上限后只再读取一个字节来区分 EOF/超限，超限立即返回 null。生产 ContentResolver 流仍由同一个 `use` 关闭，合法字节继续交给原 Adler32/multipart；超限沿用“文件错误”和 20MB 限制说明，不再为得到完整实际大小而消费尾部。通用 HTTP 上传、response body 和网络请求均未修改。
- 为什么不构成功能变更：20MB 上限已存在，本项只把它从分配完成后的检查前移到输入读取边界；合法文件字节、size、checksum、请求、token、代理、输出和交互均不变。去掉错误中的完整实际 MB 是停止读取尾部的必要诊断收敛，不改变允许内容或业务规则。
- 修复前验证：新增两项真实 InputStream 测试后，固定环境聚焦命令到达 `:app:compileDebugUnitTestKotlin`，仅有两处 `readInputStreamWithinLimit` unresolved reference；生产/既有测试和 Android 环境无其他失败，得到有效红灯。
- 修复后验证：同一聚焦测试成功（5 tests/0 failures/0 errors），其中恰好上限的字节逐项保真，100 字节输入在上限 4 时只读取 5 字节即拒绝。network 包测试实际执行成功（6 suites/25 tests/0 failures/0 errors）。固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个任务全部执行并成功，XML 汇总为 143 suites/645 tests/0 skipped/0 failures/0 errors；静态检查确认目标文件 `readBytes` 归零并只在 20MB 常量处调用有界入口。`git diff --check`、暂存区和 tracked assets 检查通过。
- 当前 diff 摘要：`FeishuMediaUploadModule.kt` 新增约 26 行有界读取/常量并以该入口替换原 `readBytes`+事后检查；同文件累计还含 RH-116 的可取消响应修改。现有 `FeishuMediaUploadModuleTest.kt` 新增 2 项、约 42 行真实流测试，无依赖、资源、公开 API 或持久格式变化。
- 风险与重新打开条件：本项不尝试使 ContentResolver 的单次阻塞 read 可协作取消，也不改合法 20MB 文件仍需 ByteArray 的现有 multipart 设计；若出现合法字节变化、超限仍继续读取、内存 profile 异常或相关读取实现变化，以新证据重新打开。

### RH-122 — 飞书历史静态校验会截断小数分页大小

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/network/FeishuGetMessageHistoryModule.kt + validate page_size + 输入校验/执行一致性 + 静态 Number/String 先 toInt 截断而运行时只接受整数文本`
- 状态：`fixed`
- 证据与根因：`page_size` 是 NUMBER 输入，运行时先解析为字符串再调用 `toIntOrNull()`，失败文案明确要求“1 到 50 的整数”；后续 `validateResolvedRequest` 也只接收 Int。静态 `validate` 却对 Number 直接 `toInt()`，对可数字化 String 先 `toDoubleOrNull()?.toInt()`，所以 literal `20.5` 被截断为 20 并返回 valid，保存后的同一值在 execute 进入参数 Failure。Int/Long 外的超范围 Number 也会按 JVM 窄化饱和后再判断，静态与运行时不是同一输入域。
- 涉及文件和符号：`FeishuGetMessageHistoryModule.validate/execute/validateResolvedRequest`；输入定义 `page_size`；现有 `FeishuGetMessageHistoryModuleTest`。
- 预期不变量：静态已知的 Number 只有能无损表示为 Int 且位于 1～50 时才通过；20、20.0 继续通过，20.5、非有限值和范围外值在编辑器校验阶段失败。无法静态解析的富文本/魔法变量字符串继续留给运行时解析，避免删除动态输入能力；执行期 integer 解析、错误文案、API query 和其他参数不变。
- 修改前工作区核对：目标生产文件只有已关闭 RH-116 的响应取消 diff，现有测试文件无工作区改动；目标开始时无用户改动，暂存区为空。计划先经公开 `validate` 证明 20.5 当前被错误接受，再用标准精确数值转换收敛静态 Number 分支，不改 execute。
- 计划验证：聚焦测试先在 fractional Number 的 ValidationResult 断言处真实失败；修复后覆盖 20/20.0 保持 valid 与 20.5 非法，并运行 network 包、完整 app JVM、静态转换检查、`git diff --check`、暂存区和 tracked assets 检查。
- 修复前验证：新增公开 `validate` 边界测试后，首轮固定环境聚焦执行 4 项，20 与 20.0 的合法断言先通过，随后 Number 20.5 在 `assertFalse` 处真实失败。为覆盖根因中的另一条静态存储形态，在生产修改前把 Number 与数字字符串拆成独立用例并重跑；最终 RED 为 6 tests/2 failures/0 errors，`20.5` 与 `"20.5"` 均因旧实现返回 valid 而在各自 `assertFalse` 处失败，整数表征用例继续通过。确认问题是两条静态截断分支错误放行，而非编译、环境或测试装配问题；生产代码尚未为本项修改。
- 修改内容：增加一个文件私有的 Number→Int 无损转换，复用仓内既有 `BigDecimal.intValueExact()` 模式；静态 Number 必须无损转为 1～50，静态数字字符串则先 trim，并按执行期相同的 `toIntOrNull()` 与范围判定。不能静态数字化的字符串继续返回 valid，由执行期变量解析处理；`execute`、query 和错误文案均未改。
- 为什么不构成功能变更：分页大小本来就由运行时与错误文案定义为 1～50 的整数；本项只让编辑器静态校验提前拒绝同一执行必败输入。20、20.0 及其他合法整数保持通过，魔法变量/富文本仍可保存并在运行时解析，不新增参数、上限、请求或业务规则。
- 修复后验证：固定环境聚焦测试成功（6 tests/0 failures/0 errors）；network 包测试成功（6 suites/28 tests/0 failures/0 errors）；固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个任务全部实际执行并成功，XML 汇总为 143 suites/648 tests/0 skipped/0 failures/0 errors。静态检查确认旧 `Number.toInt()` 与 `String.toDoubleOrNull()?.toInt()` 截断路径在目标校验中归零；`git diff --check`、暂存区和 tracked assets 检查均通过。
- 当前 diff 摘要：`FeishuGetMessageHistoryModule.kt` 新增文件私有精确 Int 转换并替换静态 page_size 判定；同文件累计还含 RH-116 的可取消响应修改。现有 `FeishuGetMessageHistoryModuleTest.kt` 新增 3 项公开 validate 边界测试和一个测试内构造 helper；无依赖、资源、公开 API 或持久格式变化。
- 风险与重新打开条件：Number 转换依赖各标准 Number 的十进制 `toString`，当前 Int/Long/Float/Double/BigDecimal 均由测试或确定性标准行为覆盖；不可解析字符串仍刻意延后，避免删除动态输入能力。仅在合法整数被拒、变量表达式无法保存、新测试失败或相关参数代码变化时重新打开。

### RH-123 — 手动代理地址无效时静默回退全局代理

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/network/PushModuleSupport.kt + resolveModuleProxyAddress/resolveProxyOverride/applyProxyIfConfigured + 网络路由/错误处理 + manual 模式空值或解析失败与 follow_global 同样折叠为空字符串并使用全局代理`
- 状态：`fixed`
- 证据与根因：网络模块的代理 UI 只有 `follow_global`（“跟随全局”）与 `manual`（“手动设置”）两种互斥模式，代理地址仅在 manual 时显示；引入提交 `b73c06b8` 的提交意图明确为“网络模块支持配置独立代理”，且同一提交同时加入这两个模式、条件显示地址和所有九个模块调用。执行端 `resolveModuleProxyAddress` 却在 follow_global 时返回空字符串，在 manual+空地址时也返回空字符串；manual+畸形地址虽返回非空值，但 `resolveProxyOverride` 的 `parseProxy` 失败后同样继续读取全局代理。于是用户明确选择 manual 后，空值、端口错误或其他格式错误不会阻止请求，而会把 HTTP、AI、Discord/Bark/Telegram/Webhook 与飞书模块的请求静默送往全局代理；这些请求可携带 API key、bot token、webhook capability URL 或飞书凭据。当前没有测试或文档把“手动地址无效时跟随全局”定义为容错规则，反而与模式名和独立代理功能意图冲突。
- 涉及文件和符号：`PushModuleSupport.moduleProxyInputDefinitions/resolveModuleProxyAddress/resolveProxyOverride/applyProxyIfConfigured/parseProxy`；九个模块级调用方，以及不传 override、应继续只使用全局代理的 `FeishuModuleConfig.postJson`。
- 预期不变量：未选择 manual（包括旧工作流缺失 `proxy_mode`）时继续读取完全相同的全局代理/平台默认代理；manual 的合法 HTTP/SOCKS 地址继续使用该独立代理，`direct`/`none`/`off` 及既有中文别名继续显式直连；manual 的空值或无法解析地址必须在创建/发送请求前失败，绝不能回退全局或静默直连。请求 URL、body、headers、timeout、响应、公开参数、持久格式和成功路径不变。
- 修改前工作区核对：目标开始时无用户改动；`PushModuleSupport.kt` 与 `PushModulesTest.kt` 当前只含已关闭 RH-117 的 origin 摘要目标 diff，代理代码与 HEAD 完全一致，暂存区为空、`git diff --check` 和 tracked assets 检查通过。本项预计只让解析结果保留“未选择 manual”与“选择 manual 但地址为空”的区别，并在共享代理决策边界拒绝无效 manual 值，不逐模块增加分支。
- 计划验证：先在既有 `PushModulesTest` 增加纯代理选择测试，约束 follow_global 返回“无模块 override”、manual 空值仍保留为显式 override、manual 合法值保真，并让共享决策对畸形 manual 地址抛出而不是返回 global；修复前必须在模式折叠/无效回退断言处真实失败。修复后运行聚焦 PushModules、network 包、完整 app JVM 测试及九个调用点/全局 Feishu 路径静态不变量检查。
- 修复前验证：固定环境聚焦 `PushModulesTest` 实际执行 15 项，新增三项中显式 direct 仍通过；另外两项真实失败：follow_global 期望无模块 override、实际为空字符串，畸形 manual 地址没有抛出预期 `IllegalArgumentException` 而继续访问全局 Context（本地 Android stub 以 RuntimeException 暴露该回退）。最终为 15 tests/2 failures/0 errors，确认根因是模式折叠与无效地址继续全局查找，不是编译、测试装配或网络环境问题；生产代码尚未为本项修改。
- 修改内容：`resolveModuleProxyAddress` 以 nullable 返回值区分“未选择 manual”与显式 manual：follow-global/旧缺失 mode 返回 null，manual 返回解析并 trim 后的字符串（包括空字符串）。共享 `resolveProxyOverride` 只有 null 才读取全局配置；非 null manual 值先保留既有 direct 别名和合法代理解析，空值或畸形值统一抛出不含地址内容的 `IllegalArgumentException("手动代理地址无效")`。九个模块调用点与只用全局代理的飞书 token 请求无需增加分支或改变参数。
- 为什么不构成功能变更：模式、地址字段和独立代理能力均已存在；补丁只阻止 manual 配置错误被解释成另一个明确模式。合法手动代理、显式直连、默认/旧工作流的全局代理、实际请求与响应全部保持，不新增代理类型、设置、持久字段或网络规则。
- 修复后验证：固定环境同一聚焦 `PushModulesTest` 成功（15 tests/0 failures/0 errors），证明 follow-global 与 manual 空值可区分、畸形 manual 在全局 Context 访问前失败、direct 仍为 `Proxy.NO_PROXY`。network 包测试成功（31 tests/0 failures/0 errors）。固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个任务全部实际执行并成功，XML 汇总为 143 suites/651 tests/0 skipped/0 failures/0 errors。静态检查确认九个模块继续调用同一 resolver/apply 边界，`FeishuModuleConfig.postJson` 仍省略 override 并只走全局配置；`git diff --check`、暂存区和 tracked assets 检查通过。
- 当前 diff 摘要：`PushModuleSupport.kt` 只把 proxy resolver 返回类型改为 nullable、follow-global 空字符串改为 null，并在共享 override 分支增加一条无效 manual 异常；既有 `PushModulesTest.kt` 新增 3 项代理模式/错误/direct 回归测试及最小 ExecutionContext 构造。该生产/测试文件累计还含 RH-117 origin 摘要 diff；无依赖、资源、公开 API、请求数据或持久格式变化。
- 风险与重新打开条件：运行时动态代理表达式解析为空或畸形时现在会按模块既有异常边界返回 Failure，而不会发送请求；这是防止错误路由所需结果。只有新测试失败、代理模式/别名契约变化，或合法 manual 地址被拒/仍走全局的日志与请求样本出现时重新打开。

### RH-124 — 文件请求体读取失败仍发送空 HTTP 请求

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/network/HttpRequestModule.kt + execute requestBody fallback/createRequestBody/createSingleFileUpload + 错误传播/请求正确性 + file 模式构建失败返回 null 后与 none 共用空 ByteArray fallback 并继续发出请求`
- 状态：`fixed`
- 证据与根因：模块把 `body_type=file` 作为与 `none/json/form/raw` 互斥的正式请求体模式，动态输入只接受现有 `VImage`；`CoreCaptureScreenModule` 文档又明确把截图 `VImage` 交给 HTTP `file` 上传作为既有后续链。可是 `createSingleFileUpload` 在 URI 无法打开、读取或 multipart 构造异常时返回 null，file 分支在没有解析到图片时也返回 null；调用方对所有非 GET/DELETE 请求统一执行 `createRequestBody(...) ?: ByteArray(0).toRequestBody(...)`。因此选择 file 但输入缺失、已清理或 content URI 授权失效时，不会在本地失败，而会把空的非 multipart 请求照常发往远端；远端若接受空 body，模块还会按 HTTP 响应返回 Success，实际文件从未上传。该 fallback 对 `body_type=none` 是必要行为，但不能同时表示“要求的文件无法构造”。多文件中部分项目失败时是否允许 best-effort 没有产品契约，本项只处理整个 file body 无法产生的确定错误。
- 涉及文件和符号：`HttpRequestModule.execute/createRequestBody/createSingleFileUpload/createMultipleFilesUpload`；输入定义 `getInputs/getDynamicInputs`；既有调用契约 `docs/modules/CoreCaptureScreenModule.md` 的 `HTTP上传: file: {截屏.image}`。RH-099 已证明持久 content URI 可在后续执行时失去可读授权，提供了真实的不可读 VImage 来源，但本项不修改选择器或权限语义。
- 预期不变量：GET/DELETE 继续没有请求体；`body_type=none` 的 POST/PUT/PATCH 继续使用同一空字节请求体；合法 JSON/form/raw 和可读单/多 VImage 的 RequestBody、字段名、MIME、文件名、字节、请求与响应完全不变。只有 file 模式完全无法产生 RequestBody 时必须在任何网络请求前进入既有模块 Failure，不能降级成 none；不改变多文件部分失败时当前的 best-effort 规则。
- 修改前工作区核对：目标开始时没有用户改动；`HttpRequestModule.kt` 当前只含已关闭 RH-115～RH-117 的本目标诊断、取消与端点摘要 diff，`HttpRequestModuleTest.kt` 只有既有 JSON body 测试，暂存区与 tracked assets 为空，`git diff --check` 通过。本项不会覆盖用户修改。
- 验证方案：通过现有私有 `createRequestBody` 真实反射入口约束 `file` 且无 VImage 时必须抛出专用失败信号，而 `none` 仍返回 null；旧实现应在预期异常断言处真实失败。最小生产补丁只让 file 分支把 null 转为该内部信号，execute 在现有异常边界映射为本地化 Failure；随后运行聚焦 HttpRequest、network 包、强制完整 app JVM 测试，并静态确认空字节 fallback 只再接收非 file 的 null。
- 修复前验证：在既有 `HttpRequestModuleTest` 通过真实私有 `createRequestBody` 反射入口新增两项约束；固定环境聚焦命令实际执行 3 项，现有 JSON 构造和 `none` 返回 null 均通过，只有 `file` 且无 VImage 的 `assertThrows(IllegalStateException)` 在第 35 行真实失败，因为旧实现直接返回 null。最终为 3 tests/1 failure/0 errors，确认红灯只针对 file/null 折叠，不是编译、Android stub 或网络环境问题；生产代码尚未为本项修改。
- 修改内容：新增内部 `MissingHttpFileBodyException`；file 分支在没有 VImage、单文件 builder 返回 null 或多文件 builder 整体返回 null 时抛出该信号。execute 在既有网络与通用异常边界之前把它映射为现有“参数错误”标题和新增双语“无法读取要上传的图片”说明。GET/DELETE、none 的空字节 fallback、JSON/form/raw、有效 multipart 以及多文件单项失败后保留其余 part 的代码均未改。
- 为什么不构成功能变更：file 模式和 VImage 上传链已经是现有能力；补丁只阻止“没有任何文件请求体”被当作 none 并发往服务器。合法请求体、字段名、MIME、文件名、字节、HTTP 请求/响应、公开参数和交互保持不变，且没有为部分多文件失败定义新的全有或全无规则。
- 修复后验证：固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.network.HttpRequestModuleTest` 成功，XML 为 3 tests/0 failures/0 errors；network 包测试成功，XML 汇总为 6 suites/33 tests/0 failures/0 errors；固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个任务全部实际执行并成功，XML 汇总为 143 suites/653 tests/0 skipped/0 failures/0 errors。静态检查确认 file 分支三条整体失败路径都抛出内部信号，catch 位于发网边界外层并映射本地 Failure，通用空字节 fallback 仍存在但 file 分支已不能返回 null；有效单/多 multipart 构造行未变化。`git diff --check`、暂存区与 tracked `app/src/main/assets` 检查均通过。
- 当前 diff 摘要：`HttpRequestModule.kt` 新增一个无载荷内部异常、三处 null→throw 与一条现有 Failure 映射；中英文资源各新增一条错误说明；现有 `HttpRequestModuleTest.kt` 新增 file/none 两项边界测试及反射异常解包。该生产文件累计还含 RH-115～RH-117 的本目标修改，不能只按文件 numstat 拆分。
- 风险与重新打开条件：本项不决定多文件中的单项读失败应整体失败还是保留其余部分；没有明确契约前维持现状。只有合法 multipart 被拒、none 空体回归、新测试失败或相关上传代码变化时重新打开；不得借本项扩大为上传重写或大小策略。

### RH-125 — 十条外部请求无界完整物化响应正文

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/network/NetworkCallSupport.kt + Call.awaitResponseSnapshot response.body.string + 内存/无界响应 + 十条外部请求在共享 callback 内完整物化且通用 HTTP 公开返回完整 response_body`
- 状态：`deferred`
- 证据与根因：RH-116 新增的共享可取消边界在 OkHttp callback 内用 `response.body?.string()` 读取并关闭响应；当前 HTTP、AI、Discord、Bark、Telegram、Webhook、GetIp、飞书消息发送、素材上传和历史查询共 10 条真实公网/外部调用都经过该入口。远端可省略或伪造 Content-Length，也可持续发送 chunked body，因此当前没有内存上限。通用 HTTP 的 `response_body` 明确为 STRING，`docs/wiki/network.md` 的返回结构和示例直接消费完整正文；Discord 与 Webhook 也公开同名完整 STRING，其他模块则从完整 body 解析 JSON 或返回文本。故这不是无调用场景的理论分配，但同样不存在可从代码推导的安全截断点。
- 涉及文件和符号：`NetworkCallSupport.Call.awaitResponseSnapshot/HttpResponseSnapshot.body`；10 个上述调用点；公开输出 `HttpRequestModule.response_body`、`DiscordPushModule.response_body`、`WebhookPushModule.response_body` 与本地网络文档。
- 保持行为所需不变量：正常响应必须继续保留现有 code/message/headers 与精确完整正文，HTTP/Discord/Webhook 的 STRING 输出、其余 JSON 解析/错误文案、响应关闭和 RH-116 的取消 identity 均不变；不能把超限响应伪装成成功的截断字符串或部分 JSON。
- 未修改原因：任意字节上限都会拒绝此前可返回的响应并需要新的错误/阈值契约；静默截断会改变精确 `response_body` 和 JSON 解析。把 body 流式传到调用方需要改变当前快照与 VString API；仅用流式 JSON parser 也不能覆盖必须最终产生完整 String 的通用 HTTP/Discord/Webhook 路径，且解析后的超大对象仍可占用同量级内存。临时落盘则改变输出类型、磁盘所有权与清理生命周期。没有产品上限、OOM/heap 数据或已批准的 stream/file/truncation 语义时，不以局部重写猜测新行为。
- 验证与当前 diff：静态计数确认共享入口只有一处 `body.string()`，并有 10 个生产 `awaitResponseSnapshot` 调用；本地文档与 OutputDefinition 确认完整 String 契约。RH-124 后的 network 33 项与强制完整 653 项 app JVM 测试均通过；本项没有生产、测试、资源或依赖 diff，也不声称响应内存风险已修复。
- 风险、遗留事项和重新打开条件：异常大或无终止响应仍可能造成显著堆压力乃至 OOM。产品定义最大响应大小及超限 Result、允许截断/文件输出/流式 API，或出现 OOM、heap profile、真实响应体统计后重新打开；优先在共享读取边界按实际读取字节执行明确契约，而不是只信任 Content-Length。

### RH-126 — 通用 HTTP 单/多图上传无界完整物化全部输入

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/network/HttpRequestModule.kt + createSingleFileUpload/createMultipleFilesUpload + 内存/无界请求体 + 每个 VImage readBytes 且 multipart 同时持有全部字节数组`
- 状态：`deferred`
- 证据与根因：正式 `body_type=file` 支持一个或多个 VImage；单文件在 `createSingleFileUpload` 对 ContentResolver 输入调用 `readBytes()`，多文件则逐项调用同一 API并把每个 ByteArray 包进同一个 MultipartBody。请求发出并完成前 MultipartBody 必须保留全部 part 的 RequestBody，因此多图峰值至少包含所有文件字节之和，且代码没有单文件大小、总字节数或图像数量上限。`docs/modules/CoreCaptureScreenModule.md` 明确给出截图 VImage→HTTP file 上传链，富文本解析又允许多个图片变量，故路径真实可达。RH-124 只修整体文件体不可用时的错误传播，不限制合法输入规模。
- 涉及文件和符号：`HttpRequestModule.createSingleFileUpload/createMultipleFilesUpload/extractImagesFromRichText/createRequestBody`；动态输入的 VImage 类型与截图上传文档。
- 保持行为所需不变量：任意当前可读 VImage 的字节、MIME、文件名、part 顺序/字段名、单/多图 best-effort 规则、请求重放行为、代理/timeout、响应和 Failure 必须不变；没有产品证据时不能新增单文件、总量或数量上限。
- 未修改原因：任意大小/数量阈值都会删除当前可上传内容并需要新错误契约。把 ContentResolver 流直接实现为 RequestBody 会改变 content length/chunked 传输，并必须定义 OkHttp 在认证、重定向或重试时的重新打开/可重放语义以及权限在请求期间失效的处理；同一个 URI 在多次 writeTo 间还可能变化，不再是当前固定字节快照。先复制到临时文件可降低堆占用，但会新增磁盘配额、敏感文件权限、取消/失败清理和工作目录所有权。没有资源上限、OOM/profile 或批准的 spool/stream 语义时，安全局部补丁不存在。
- 验证与当前 diff：静态检查确认目标只有两处 `readBytes()`，单图直接形成一个 ByteArray RequestBody，多图 builder 在同一次构造中累积全部 part；InputDefinition/文档确认 file 与多变量图像链。RH-124 后的聚焦/network/完整测试均通过；本项没有额外代码、测试、资源或依赖 diff，也不声称上传峰值已受控。
- 风险、遗留事项和重新打开条件：大截图、超大 content URI 或多图集合仍可能在请求前造成显著堆压力乃至 OOM。产品定义单文件/总字节/数量上限，出现 heap/OOM 与真实文件规模数据，或明确批准可重放流式/临时落盘事务后重新打开；届时应在 ContentResolver 读取边界按实际字节验证并完整覆盖取消、失败和多 part 生命周期。

### RH-127 — Operit 工作流参数被发送为 VObject 调试字符串

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/integration/OperitModule.kt + executeWorkflowTrigger workflow_extras + 类型边界/Intent 正确性 + VObject 迁移后仍调用 data class toString 使广播 extras 发送调试字符串`
- 状态：`fixed`
- 证据与根因：`bc3bdb20` 明确把 `ExecutionContext.variables/magicVariables/namedVariables` 全部统一为 `VObject`；`68b12e31` 又把本调用点收敛为 `getVariableAsDictionary(...).raw`，其静态类型是 `Map<String, VObject>`。但 extras 循环仍保留模块最初提交 `6c12fb92` 的 `value.toString()`。`VString`、`VNumber`、`VBoolean` 均为 Kotlin data class，故该表达式分别产生 `VString(raw=Boss)`、`VNumber(raw=10)`、`VBoolean(raw=true)`；后两者也无法命中现有 Boolean/Int/Double 推断，最终全部作为调试字符串写入显式 Operit 广播。仓内提交 `5329270f fix(InvokeModule): 修复Extras对于VObject解包异常` 已针对同一迁移根因记录“避免把 data class 的调试字符串透传出去”并有六项 JVM 测试，证明 Intent extra 应消费 VObject 值契约而非 Kotlin 调试表示。
- 涉及文件和符号：`OperitModule.executeWorkflowTrigger`；类型契约 `VDictionary.raw`、`VString/VNumber/VBoolean.asString/toString`；同类参考 `InvokeModule.coerceIntentExtraValue` 与 `InvokeModuleTest`；历史提交 `6c12fb92`、`bc3bdb20`、`68b12e31`、`5329270f`。
- 预期不变量：VString 必须以 raw 文本进入 Operit 广播，VBoolean/VNumber 必须继续经过 Operit 原有的精确小写 Boolean、Int、Double 字符串推断；key、Intent component/action、发送顺序、普通字符串推断、嵌套对象的既有文本契约、进度、结果和异常边界不变。不得借用 Invoke 更宽的大小写 Boolean、Long 或 Float 类型规则，因为那会改变 Operit 自 2026-01 起的既有协议。
- 修改前工作区核对：上下文恢复后分支仍为 `ai/repository-health`、HEAD 仍为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；Operit、Invoke 与 Invoke 测试均无用户或本目标 diff，暂存区为空，`git diff --check` 与 tracked `app/src/main/assets` 检查通过。目标开始时无用户改动，当前全部工作区修改均已由 RH-001～RH-126 落账。
- 修复前验证：确定性静态断言要求 Operit extras 使用 `value.asString()` 且不得保留 `value.toString()`；当前命令以 exit 1 失败并输出 `FAIL: Operit extras still use data-class toString instead of VObject.asString`。VString/VNumber/VBoolean 的实现已逐行确认 `asString()` 返回业务文本而 data class `toString()` 返回调试表示；这是一个真正单行、无新增分支/状态/错误路径的生产修改，按 TDD skill 的单行例外不为 Android Intent 引入测试专用 wrapper、Robolectric 或源码实现测试。
- 修改内容：只把 extras 循环中的 `value.toString()` 改为 `value.asString()`，其后全部精确小写 Boolean、Int、Double 推断与 putExtra 分支原样保留；未引入 helper、共享类型规则、测试 seam、依赖或日志。
- 修复后验证：同一确定性静态断言转为 `PASS: Operit extras use VObject text contract`，并确认目标文件的旧 `value.toString()` 归零。固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.system.InvokeModuleTest` 成功，XML 为 6 tests/0 failures/0 errors，生产 Kotlin 与 test task 实际执行；固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个任务全部实际执行并成功，XML 汇总为 143 suites/653 tests/0 skipped/0 failures/0 errors。静态 diff 精确为 1 行增加/1 行删除，Intent component/action 与后续类型推断无变化；`git diff --check`、暂存区与 tracked `app/src/main/assets` 检查均通过。编译只重报扫描范围内既有 warning，没有 RH-127 新 warning。
- 当前 diff 摘要：`OperitModule.executeWorkflowTrigger` 唯一一行由 Kotlin data class `toString()` 改为 VObject `asString()`；没有测试、资源、依赖、公开 API 或持久格式变更。
- 为什么不构成功能变更：工作流参数本来就是要发给 Operit 的值；补丁只恢复 VObject 迁移前的值文本输入，不新增参数、Intent 类型、第三方协议、交互、公开 API、权限或业务规则。
- 风险与重新打开条件：不采用 Invoke 的共享强类型 helper，以免把 Operit 的大整数字符串从 Double 改成 Long、把 Float 从 Double 改成 Float或把大小写 Boolean 新解释为 Boolean。若合法原始文本仍被包装、既有数字/布尔类型变化、新测试失败或相关 VObject/Operit 代码改变，以新证据重新打开。

### RH-128 — Operit 等待结果会把工作流取消改报为发送失败

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/integration/OperitModule.kt + executeExternalChat waitForResult catch + 取消/终态状态 + suspendCancellableCoroutine 的 CancellationException 被 broad Exception 捕获并转换为 ExecutionResult.Failure`
- 状态：`fixed`
- 证据与根因：chat 模式默认 `wait_for_result=true`，发送广播后进入 `waitForResult`；该函数以 `suspendCancellableCoroutine` 等待外部 receiver，并在父 Job 取消时通过 `invokeOnCancellation` 注销 receiver。取消挂起点随后会向调用者抛出 `CancellationException`，但 `executeExternalChat` 把 `sendBroadcast`、第二条 progress 与整个等待都包在 `catch (Exception)` 内，统一记录“发送消息失败”并返回 `ExecutionResult.Failure("发送失败", ...)`。`WorkflowExecutor` 的模块边界明确先捕获并原样重抛 CancellationException，外层将手动停止/maxExecutionTime 映射为既有 Cancelled；模块提前吞掉后则会进入步骤重试/停止/跳过 Failure 策略并产生错误终态。仓内 RH-063、RH-086、RH-107、RH-116 已分别验证同一结构化取消契约。
- 涉及文件和符号：`OperitModule.executeExternalChat/waitForResult`；取消入口 `WorkflowExecutor.stopExecution`、`withTimeout(maxExecutionTime)`；消费边界 `WorkflowExecutor.executeWorkflowInternal` 的模块 CancellationException catch 与 Failure 分支。
- 预期不变量：从 `waitForResult` 或其调用范围抛出的 CancellationException 必须原样传播给 WorkflowExecutor，不记录为“发送消息失败”、不生成模块 Failure；普通广播、receiver 注册及其他 Exception 继续进入完全相同的 Failure 标题/消息和诊断。广播内容、是否等待、timeout 返回 Success+error 的现有规则、结果字段、receiver 取消清理和重试业务规则不变。
- 修改前工作区核对：`OperitModule.kt` 当前只有已关闭 RH-127 的单行目标 diff，没有用户修改；integration 测试目录尚无 Operit 测试。分支/HEAD 与账本一致，暂存区为空，`git diff --check` 与 tracked assets 检查通过；当前全部工作区修改均属本目标。
- 验证方案：先新增不依赖 Android receiver 的 JVM 测试，要求计划中的取消边界原样抛回同一个 CancellationException，并让普通 IllegalStateException 正常返回供原 Failure 映射使用；生产入口缺失时必须在编译阶段 RED。最小实现只在 Operit 文件增加与既有 image/network 模式一致的 package-internal 取消门控，并在 `executeExternalChat` 原 broad catch 的日志/Failure 之前调用；随后运行聚焦 Operit、integration/相关包与强制完整 app JVM 测试及静态 catch 顺序检查。
- 修复前验证：新增 `OperitModuleTest` 两项纯 JVM 契约后，固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.integration.OperitModuleTest` 到达 `:app:compileDebugUnitTestKotlin` 并仅以两处 `rethrowOperitCancellation` unresolved reference 失败；生产、既有测试和 Android 环境无其他错误，确认取消门控尚不存在的有效 RED。生产代码尚未为 RH-128 修改。
- 修改内容：在 `OperitModule.kt` 增加与已验证 image/network 模式相同的包内 `rethrowOperitCancellation`；它仅对 `CancellationException` 原样抛出，普通 Exception 不做处理。`executeExternalChat` 的原 broad catch 在记录“发送消息失败”和构造 Failure 前调用该门控；广播、等待、receiver 注销、timeout 和普通异常分支均未改动。
- 修复后验证：同一固定环境聚焦命令成功（2 tests/0 skipped/0 failures/0 errors），生产 Kotlin 与测试均重新编译；同一环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL`，XML 汇总为 144 suites/655 tests/0 skipped/0 failures/0 errors。确定性静态断言输出 `PASS: cancellation rethrow precedes Operit chat failure mapping`；`git diff --check`、暂存区与 tracked `app/src/main/assets` 检查均通过。
- 当前 diff 摘要：`OperitModule.kt` 增加 1 个标准库 import、4 行包内取消门控和 catch 内 1 行调用；新增 25 行 `OperitModuleTest.kt` 覆盖取消 identity 与普通异常不误抛。无依赖、资源、公开 API、Intent 协议或持久格式变化。
- 为什么不构成功能变更：停止和最大执行时间已由执行器定义为取消终态；本项只阻止第三方等待模块把内部控制信号伪装成业务发送失败，不改变 Operit 能力、参数、协议、timeout、结果、公开 API、权限或交互。
- 风险与重新打开条件：本项不改变 timeout 到期返回 Success 的既有产品规则，也不处理 request ID 空值、receiver 竞态或 delayed callback 清理。仅在取消仍被映射 Failure、普通异常不再返回原错误、新测试失败或相关等待代码变化时重新打开。

### RH-129 — Operit 请求在结果 receiver 注册前发送

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/integration/OperitModule.kt + executeExternalChat/waitForResult registration order + 并发/结果交付 + 请求广播先于动态结果 receiver 注册使即时回传落入订阅空窗并误等到 timeout`
- 状态：`fixed`（一次验证驱动补救已使用完）
- 证据与根因：`executeExternalChat` 当前先调用 `appContext.sendBroadcast(intent)`，再发布“消息已发送”进度，最后才进入 `waitForResult`；全仓只有后者会为 `ACTION_EXTERNAL_CHAT_RESULT` 动态注册 receiver。Android 官方广播指南把广播定义为 publish-subscribe，并明确 context receiver 只在 `registerReceiver` 到 `unregisterReceiver` 的有效期内接收匹配广播；Operit 官方协议也要求接收方注册 `EXTERNAL_CHAT_RESULT` receiver。当前 Operit `ExternalChatReceiver` 收到请求后以 `goAsync`/IO coroutine 执行，并在正常或异常路径直接 `context.sendBroadcast(out)` 回传，处理时间可以短于 vFlow 从请求发送到动态注册之间的调度窗口。请求广播是异步交付，不为另一进程回传与 vFlow 后续注册建立 happens-before；若回传先到，广播不会为尚未订阅的动态 receiver 排队，vFlow 随后只会等到 timeout，并返回现有“消息已发送但等待结果超时”，实际结果永久丢失。官方证据：`https://developer.android.com/develop/background-work/background-tasks/broadcasts`、`https://github.com/AAswordman/Operit/blob/main/docs/doc-src/feature-protocol/external_intent_chat.md`、`https://github.com/AAswordman/Operit/blob/main/app/src/main/java/com/ai/assistance/operit/integrations/intent/ExternalChatReceiver.kt`。
- 涉及文件和符号：`OperitModule.executeExternalChat`、`waitForResult`；外部请求/回传实现 `ExternalChatReceiver.onReceive/sendResultBroadcast`；协程初始化契约 `CoroutineStart.UNDISPATCHED`。
- 预期不变量：`wait_for_result=true` 时必须先成功注册结果 receiver，再且仅再发送一次原请求广播；注册失败不得发送请求。发送后仍立即发布同一“消息已发送”进度，再等待同一 result/timeout；发送或进度异常必须取消等待并走原 Failure/取消边界。`wait_for_result=false` 继续直接发送且不注册 receiver；Intent action/extras、request ID 匹配、timeout 成功结果、普通异常、取消 identity、receiver flags 与清理逻辑均不变。本项不处理空 request ID、timeout callback 移除、重复回传或日志字段。
- 修改前工作区核对：分支仍为 `ai/repository-health`、HEAD 仍为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；目标生产文件只有已关闭 RH-127/RH-128 的本目标 diff，现有 `OperitModuleTest.kt` 只有 RH-128 两项测试。目标开始时没有用户改动，当前全部工作区修改均属本目标；暂存区为空，`git diff --check` 通过。
- 计划验证：先为一个由生产实际调用的 Operit 时序边界补纯 JVM coroutine 测试，至少约束等待方的注册初始化严格先于发送、同步注册异常阻止发送且保留异常 identity；生产入口缺失时必须在编译阶段 RED。最小实现使用锁定 kotlinx-coroutines 已有的 `CoroutineStart.UNDISPATCHED`，使 `waitForResult` 在当前线程执行到首个挂起点（其前已完成 receiver 注册/timeout/cancel 设置）后才执行发送；官方 API 将“先注册订阅者再发布”列为该启动模式的直接用途。修复后运行聚焦 Operit、强制完整 app JVM 测试，并静态确认等待与不等待两条发送路径、异常顺序及协议字段未变。
- 修复前验证：新增三项纯 JVM coroutine 契约后，固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.integration.OperitModuleTest` 到达 `:app:compileDebugUnitTestKotlin` 并失败；核心错误为三处 `awaitOperitResultAfterReceiverRegistration` unresolved reference，另两条 suspend lambda 报错是缺失函数签名造成的级联。生产与既有测试编译、Android 环境均无其他错误，确认 receiver 初始化/发送协调入口尚不存在的有效 RED；生产代码尚未为 RH-129 修改。
- 首次修复验证与补救依据：接入 UNDISPATCHED 时序边界后，聚焦测试实际执行 5 项；核心顺序测试通过，注册失败也确实没有发送，发送失败也确实取消等待，但后两项额外的普通 `IllegalStateException` 对象 identity 断言失败。测试 XML 显示类型和 message 完全一致、仅对象不同；锁定 `kotlinx-coroutines-core-jvm-1.10.2.jar` 的 `StackTraceRecoveryKt` 字节码确认 `recoverFromStackFrame` 会通过 `tryCopyException` 创建同类异常副本来恢复协程栈。普通异常 identity 从未是本项或原实现契约（RH-128 只要求 `CancellationException` identity）；因此测试把实现细节误写成不变量。唯一一次验证驱动补救将只收窄这两条断言为相同异常类型/消息，同时保留“不得发送”和“等待已取消”的真实行为断言；生产时序实现不改。本指纹补救额度随后用完。
- 修改内容：新增包内 `awaitOperitResultAfterReceiverRegistration`，在同一 `coroutineScope` 中用 `async(start = CoroutineStart.UNDISPATCHED)` 让真实 `waitForResult` 在当前线程执行到首个挂起点；因此 receiver 注册、timeout callback 与取消清理均已安装后才进入发送。同步注册失败通过失败 Deferred 在发送前原样抛回；父 scope 已取消时由 `ensureActive` 阻止发送；发送或进度失败则由结构化并发取消等待者并触发现有 receiver 清理。`executeExternalChat` 把原发送、日志与“消息已发送”进度收为同一局部 suspend lambda，等待分支交给该边界，不等待分支直接调用一次；Intent 构造、结果映射与 catch 保持原样。
- 修复后验证：唯一补救把两条普通异常 identity 断言改为同类型下的 message 断言后，固定环境聚焦测试成功（5 tests/0 skipped/0 failures/0 errors）；顺序、注册失败不发送、发送失败取消等待、RH-128 取消 identity 和普通异常映射均通过。固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并成功，XML 汇总为 144 suites/658 tests/0 skipped/0 failures/0 errors。首次静态验证脚本因 Ruby 单引号没有解释换行 marker 而以 `missing marker` 退出；纠正 marker 后三项断言全部 PASS：UNDISPATCHED 在发送前、等待/不等待各保持一次发送、EXTERNAL_CHAT Intent action/extras 与 HEAD 字节一致。`git diff --check` 通过，暂存区与 tracked `app/src/main/assets` 均无差异。
- 为什么不构成功能变更：结果回传本来就是 `wait_for_result=true` 已公开的既有能力；候选只消除请求与订阅之间的内部竞态，使已经产生的回传能被原 receiver 接收，不新增协议、参数、结果、交互、权限或业务规则。
- 当前 diff 摘要：`OperitModule.kt` 新增约 10 行 UNDISPATCHED 协调边界和 4 个 coroutine import，把原发送块移入局部 lambda并让等待/不等待分支分别调用；现有 `OperitModuleTest.kt` 在 RH-128 两项基础上新增三项时序/失败所有权测试。无依赖、资源、公开 API、Intent action/extras 或持久格式变化。
- 风险与重新打开条件：timeout Handler 现在会在发送前的几条同步语句之前排队；三类实际模块进度消费者已核对为同步日志/通知或空 lambda，因此没有新增挂起窗口，极小或非正 timeout 的既有即时超时行为也未被重新定义。本指纹补救额度已用完；若注册失败后仍发送、发送失败未注销 receiver、结果/timeout/取消语义变化或新测试失败，应直接 deferred，不再叠加局部补丁。request ID、timeout callback 移除与重复回传继续按独立指纹检查。

### RH-130 — 默认空 request ID 让并行等待者接收同一条 Operit 回传

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/integration/OperitModule.kt + executeExternalChat/waitForResult request ID correlation + 并发/结果串线 + 默认空 request_id 让多个动态 receiver 都接受首个无 ID 回传`
- 状态：`fixed`
- 证据与根因：`request_id` 自 vFlow 模块引入提交 `6c12fb92` 起默认空字符串，`wait_for_result` 同时默认 true；发送端只在 ID 非空白时写入 extra，等待端却以 `requestId.isBlank() || resultRequestId == requestId` 把空 ID 解释为任意结果。每次调用都会为同一 `EXTERNAL_CHAT_RESULT` action 注册独立 exported 动态 receiver。Android 广播是 publish-subscribe，所有已注册且 filter 匹配的 receiver 都会收到同一广播；`WorkflowExecutor` 又会把不同工作流放到独立 `executorScope` Job，同一工作流也公开支持持久化的 `ALLOW_PARALLEL`。因此两个默认 Operit 步骤可同时等待；Operit 返回第一条无 ID 结果时，两边 receiver 都满足空 ID 通配条件、都注销并恢复为同一结果，第二个真实请求的结果随后无人接收，形成确定的响应串线而非概率性微优化。
- 外部协议证据：Operit 在首次加入 external chat receiver 的提交 `a071ea05d6f86115f579ae9c033a518d2735c225`（2026-01-16）就已读取 `request_id`，在正常与异常路径都传给 `sendResultBroadcast`，并仅在非空时原样写回；同一提交的 `docs/external_intent_chat.md` 明确把该字段定义为可选的业务请求 ID，用于关联请求/响应。vFlow 模块于 2026-01-22 才接入，故所有支持这套 API 的 Operit 版本都已具备该相关能力；当前官方源与迁移后的协议文档保持同一契约。证据 URL：`https://github.com/AAswordman/Operit/commit/a071ea05d6f86115f579ae9c033a518d2735c225`、`https://github.com/AAswordman/Operit/blob/a071ea05d6f86115f579ae9c033a518d2735c225/docs/external_intent_chat.md`、`https://github.com/AAswordman/Operit/blob/main/app/src/main/java/com/ai/assistance/operit/integrations/intent/ExternalChatReceiver.kt`。
- 涉及文件和符号：`OperitModule.executeExternalChat/waitForResult`；并发入口 `WorkflowExecutor.execute/executorScope` 与 `WorkflowReentryBehavior.ALLOW_PARALLEL`；现有 `OperitModuleTest`。
- 预期不变量：显式非空 request ID 必须逐字发送并仅匹配同一回传；等待结果且解析后 ID 为空白时，vFlow 只生成一个内部非空 UUID，把它写入原 `request_id` extra 并按精确相等匹配；不等待结果且 ID 为空白时继续不发送该 extra。消息、其他 Intent extras、reply action/package、公开输入/输出、timeout、成功/失败、取消、进度及用户显式 ID 均不变；内部 ID 不作为新输出，也不承担发送方认证。
- 修改前工作区核对：分支仍为 `ai/repository-health`、HEAD 仍为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；目标生产文件只有已关闭 RH-127～RH-129 的本目标 diff，现有测试只有 RH-128/RH-129；目标开始时无用户改动，暂存区为空，`git diff --check` 通过。本项不会覆盖用户改动或重新打开已关闭指纹。
- 计划修改与验证：先在现有 JVM 测试中约束显式 ID 保真、等待空 ID 生成指定相关 ID、不等待空 ID 继续为空，以及结果只按精确 ID 匹配；生产入口缺失时必须先 RED。最小实现只使用 JDK `UUID.randomUUID()` 为等待型空 ID 求有效值，并把 receiver 的通配判断收敛为精确比较；不新增依赖、状态表、锁或协议字段。随后运行聚焦 Operit、强制完整 app JVM 测试，并静态确认等待/不等待 Intent 字段、显式 ID 与 matcher 不变量。
- 修复前验证：在现有 `OperitModuleTest` 先加入四项契约后，固定环境聚焦命令到达 `:app:compileDebugUnitTestKotlin` 并仅以三处 `resolveOperitRequestId` 和三处 `matchesOperitResultRequestId` unresolved reference 失败；生产代码、既有测试与 Android 环境没有其他错误，确认有效 ID 求值和精确匹配边界尚不存在的干净 RED。生产代码尚未为 RH-130 修改。
- 修改内容：新增包内 `resolveOperitRequestId`，显式非空白 ID 原样返回，只有 `wait_for_result=true` 且解析后 ID 为空白时才调用 JDK `UUID.randomUUID()`；不等待空 ID 保持原字符串。Intent 构造和 `waitForResult` 都消费同一个有效 ID；receiver 的原空 ID 通配判断替换为包内精确相等边界。没有新增状态表、锁、依赖、Intent 字段或公开输出。
- 为什么不构成功能变更：`request_id` 从 Operit 首次实现起就是可选的请求/响应相关字段，接收端会逐字回传；内部补全只在用户要求等待却没有提供相关 ID 时使用该既有协议，避免两个并行请求串线。显式 ID、不等待空 ID、消息、reply action/package、timeout、结果、交互、公开 API、权限和数据格式均不变。
- 修复后验证：固定环境聚焦 `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.integration.OperitModuleTest` 成功，XML 为 9 tests/0 failures/0 errors/0 skipped，新增四项分别覆盖显式 ID、等待空白 ID、不等待空 ID和精确 matcher。固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL`，XML 汇总为 144 suites/662 tests/0 failures/0 errors/0 skipped。确定性静态检查六项均 PASS：UUID 默认生成、ID 在 wait flag 后求值、精确 matcher、旧空 ID 通配归零、Intent 的 `request_id` 仍受 `isNotBlank` 守卫、waiter 消费同一有效 ID；`git diff --check`、暂存区和 tracked `app/src/main/assets` 检查均通过。
- 当前 diff 摘要：`OperitModule.kt` 新增一个 JDK import、约 12 行有效 ID/matcher 边界，并替换参数局部值与一处 receiver 条件；现有 `OperitModuleTest.kt` 在 RH-128/RH-129 五项基础上新增四项。无依赖、资源、公开 API、持久格式或新协议字段变化。
- 风险与重新打开条件：内部 UUID 只用于相关性，不提供发送方认证；exported receiver 的信任边界没有在本项扩大或伪称修复。RH-130 未使用补救额度；仅在显式 ID 被改写、不等待请求意外携带 ID、合法 Operit 版本不回传其收到的非空 ID、新测试失败或相关协议/代码变化时重新打开。

### RH-131 — Operit 正常回传与取消后仍保留 timeout callback

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/integration/OperitModule.kt + waitForResult timeout Runnable lifecycle + 生命周期/可诊断性/资源保留 + 正常结果和取消只注销 receiver 而不移除主队列延时 callback，导致对象保留并在到期时重复注销记录伪超时警告`
- 状态：`fixed`
- 证据与根因：`waitForResult` 为每次等待创建主线程 `Handler` 并 `postDelayed` 一个闭包；该闭包捕获 `appContext`、动态 receiver 和 continuation，但调用点没有保存 Handler 或 Runnable，也没有任何 `removeCallbacks`。Android 官方 [`Handler.postDelayed`](https://developer.android.com/reference/android/os/Handler#postDelayed(java.lang.Runnable,%20long)) 契约说明 Runnable 会加入消息队列并在延时后执行，[`removeCallbacks`](https://developer.android.com/reference/android/os/Handler#removeCallbacks(java.lang.Runnable)) 才会移除仍在队列中的同一 Runnable。正常回传路径会在 `onReceive` 立即注销 receiver 并恢复 continuation，取消路径也会在 `invokeOnCancellation` 注销 receiver；两条路径都让 timeout callback 继续排队。到期后 callback 再次调用 `unregisterReceiver`，而 Android 官方 [`Context.unregisterReceiver`](https://developer.android.com/reference/android/content/Context#unregisterReceiver(android.content.BroadcastReceiver)) 明确在 receiver 未注册或已经注销时抛 `IllegalArgumentException`，所以每次提前成功或取消都会确定进入“取消注册receiver失败(超时)”warning。该实现自 Operit 首次提交 `6c12fb92` 起未改变。
- 实际影响：默认 timeout 为 30 秒且输入没有最大值，主消息队列会在请求已经结束后继续持有整组闭包对象；用户配置更长 timeout 时保留时间同比增长。延时 callback 到期产生的 warning 不是实际超时故障；`DebugLogger.w` 无条件写 system log，并由 `recordLog` 无论日志开关都把消息与堆栈加入最多 200 条的 crashBuffer，因此成功/取消请求会用可预测的伪错误挤占真正的崩溃诊断。仓内 `ScreenOperationPointerOverlay`、`ScreenFlashOverlay` 与 `UiInspectorService` 已保存精确 Runnable 并在生命周期结束调用 `removeCallbacks`，提供现有模式。
- 涉及文件和符号：`OperitModule.waitForResult` 的 receiver、主线程 Handler timeout callback 与 cancellation handler；日志落点 `DebugLogger.w/recordLog/getRecentLogsForCrash`；现有 JVM 测试 `OperitModuleTest`。
- 预期不变量：timeout 到期时仍注销同一 receiver，并在 continuation 活跃时返回 null；正常结果和取消必须先从主队列移除本次精确 timeout Runnable，再执行原 receiver 清理/结果或取消传播。Intent、request ID、结果字段、timeout 数值与起算点、成功/失败/取消终态、receiver flags 和日志文案保持不变。本项不处理重复广播、timeout 与 receiver 同时到达、注销异常分类或 timeout 输入范围。
- 修改前工作区核对：分支仍为 `ai/repository-health`，HEAD 仍为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；目标生产文件只有已关闭 RH-127～RH-130 的本目标 diff，现有测试只有这些已关闭项。目标开始时没有用户改动，暂存区为空，`git diff --check` 与 tracked `app/src/main/assets` 检查通过；本候选不会覆盖用户改动或重新打开已关闭指纹。
- 计划修改与验证：先为一个包内 timeout handle 增加两项纯 JVM 测试，分别约束 timeout Runnable 执行既有 action，以及取消时把同一个 Runnable identity 交给 remover；生产类型缺失时必须先 RED。最小生产实现只让该 handle 持有一个标准 `Runnable` 与 `Handler.removeCallbacks`，`waitForResult` 在 receiver 注册前建立 handle，正常回传和 cancellation 各取消一次，timeout callback 本身保持原 unregister/resume-null 行为。随后运行聚焦 Operit、强制完整 app JVM 测试，并静态确认两条提前结束路径都移除精确 callback、timeout 路径和 RH-129/RH-130 协议不变量未变。
- 修复前验证：在现有 `OperitModuleTest` 加入两项 timeout handle 契约后，固定环境聚焦命令到达 `:app:compileDebugUnitTestKotlin` 并失败；两处核心错误均为 `OperitTimeoutHandle` unresolved reference，另两条 callback 属性泛型推断错误由缺失类型级联。第一次运行还包含未显式声明 lambda 参数的级联，生产修改前已把 remover 参数写明并重跑；最终 RED 没有生产、既有测试、Gradle 或 Android 环境失败，确认可取消的 timeout identity 边界尚不存在。生产代码尚未为 RH-131 修改。
- 修改内容：新增包内 `OperitTimeoutHandle`，只持有一个标准 `Runnable` 和对应 remover；`waitForResult` 在 receiver 注册前以主线程 Handler 建立 handle，并把真正 timeout 的原注销/active-null-resume 代码原样放入该 callback。正常匹配回传与 `invokeOnCancellation` 都在原 receiver 注销前调用 `timeout.cancel()`，Handler 只发布该同一 `timeout.callback`；删除旧的匿名 inline `postDelayed`。没有增加状态表、锁、依赖、重复结果处理或新日志。
- 修复后验证：固定环境聚焦 `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.integration.OperitModuleTest` 成功，XML 为 11 tests/0 skipped/0 failures/0 errors；新增两项分别证明 callback 仍执行 timeout action，以及取消把完全相同的 Runnable identity 交给 remover，RH-128～RH-130 的九项同时通过。随后固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL`，XML 汇总为 144 suites/664 tests/0 skipped/0 failures/0 errors。静态检查 11 项全部 PASS：唯一精确 delayed post、handle 在注册前初始化、结果/取消均先移除 callback、timeout 原注销与 active-null-resume 保留、旧 inline callback 归零，以及 UNDISPATCHED、UUID、精确 matcher 与 request ID extra guard 均保持。`git diff --check`、暂存区与 tracked `app/src/main/assets` 检查均通过。
- 当前 diff 摘要：`OperitModule.kt` 新增 9 行 timeout handle，在等待边界保存 Handler/handle，并分别在结果和取消路径增加一行精确清理；旧匿名 timeout 块改为同内容的 handle callback。现有 `OperitModuleTest.kt` 在 RH-128～RH-130 九项基础上新增两项；无依赖、资源、公开 API、Intent 协议或持久格式变化。
- 为什么不构成功能变更：只回收已经不可能再决定结果的内部排队任务，并阻止成功/取消路径产生虚假的延时清理警告；不改变 Operit 能力、请求、等待时长、结果、交互、公开 API、权限或业务规则。
- 风险、遗留事项和重新打开条件：`Handler.removeCallbacks` 是平台公开的精确 callback 清理 API，且每次等待最多移除一个任务；RH-131 没有使用验证驱动补救。若正常回传/取消后 callback 仍执行、timeout 不再返回、聚焦测试失败或相关 Handler/receiver 实现变化，可用本项尚未消耗的唯一补救额度重新调查。重复回传和取消/timeout/receiver 竞争按下一独立根因处理，不在本项扩大。

### RH-132 — Operit 取消可与结果或 timeout 并发重复注销 receiver

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/integration/OperitModule.kt + waitForResult receiver cleanup + 并发/可诊断性 + invokeOnCancellation 可与结果或 timeout callback 并发且三条路径无 one-shot 所有权地重复注销同一 receiver`
- 状态：`fixed`
- 证据与根因：Kotlin 官方 `suspendCancellableCoroutine` 契约明确要求外部 callback 的 register/unregister 必须线程安全，因为 `invokeOnCancellation` 可在任意时刻、甚至与 callback 并发调用；`invokeOnCancellation` 的独立契约又明确它可在 continuation 已正常 resume、但仍等待 dispatcher 派发时触发，执行线程没有保证。当前结果 callback、主线程 timeout 与 cancellation handler 各自无条件调用 `unregisterReceiver`；Android 官方 `Context.unregisterReceiver` 明确对“未注册或已经注销”抛 `IllegalArgumentException`。因此取消与正在执行的结果 callback 竞争，或在 timeout/result 已 resume 但尚未派发时发生，至少两条路径会尝试注销同一对象；Android 的同步 receiver map 使一条成功，另一条稳定进入 already-unregistered 异常。异常虽被 catch，却由 `DebugLogger.w` 连同堆栈无条件写入 system log 和最多 200 条 crashBuffer，合法取消/回传竞争会制造伪故障并挤占真实诊断。
- 根因隔离：动态 receiver 未指定 scheduler，Android 官方契约说明 `onReceive` 默认运行在主线程；timeout 也显式使用 main Looper，因此结果与 timeout 彼此串行，不需要 continuation 多恢复补丁。Android 10（项目 minSdk 29）和当前 AOSP `LoadedApk` 都在首次 `forgetReceiverDispatcher` 时于同步 map 中移除 receiver、设置 `mForgotten=true`，已排队的后续 broadcast `Args.run` 会在调用 `onReceive` 前跳过；重复回传不会在首次注销后再次 resume，低于独立修复门槛。唯一可并发清理方是无执行线程保证的 cancellation handler。
- 涉及文件和符号：`OperitModule.waitForResult` 的匹配回传、timeout callback 与 `invokeOnCancellation` 三条清理路径；`DebugLogger.w/recordLog/getRecentLogsForCrash`；现有 `OperitModuleTest`。
- 预期不变量：receiver 成功注册后，结果、timeout 和取消无论如何竞争都只能有一条路径执行一次真实 `unregisterReceiver`；其余路径必须无操作，不能产生 already-unregistered 警告。先取得清理所有权的路径若真实注销抛异常，仍保留该路径现有 warning。匹配结果仍返回同一值，真正 timeout 仍返回 null，取消仍原样传播；timeout callback identity/移除、request ID、Intent、receiver flags、日志文案和重复回传行为不变。
- 修改前工作区核对：分支仍为 `ai/repository-health`、HEAD 仍为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；目标生产/测试文件只有已关闭 RH-127～RH-131 的本目标 diff，目标开始时无用户改动。暂存区为空，`git diff --check` 与 tracked `app/src/main/assets` 检查通过；本项不重新打开这些已关闭指纹。
- 修复前验证：先在现有 `OperitModuleTest` 增加 8 个固定线程同时调用 cleanup 的并发测试；首轮缺失类型还引发 lambda/Runnable 推断噪声，在生产修改前用显式函数类型与 `Runnable` 收敛。固定环境聚焦命令最终只以 `OperitReceiverCleanup` unresolved reference 失败，确认一次性所有权边界尚不存在的干净 RED。
- 修改内容：新增包内 `OperitReceiverCleanup`，只用 JDK `AtomicBoolean.compareAndSet(false, true)` 让首个调用者执行传入 action；`waitForResult` 每次注册前创建一个 handle，匹配回传、真正 timeout 与 cancellation 三条原有 unregister/log 块全部经该 handle 执行。没有改变 continuation、Handler、receiver、Intent、日志文案或异常处理；并发测试的等待上限在完整验证前由 1 秒放宽为 5 秒，只降低繁忙 CI 的测试时序波动，不改变断言。
- 修复后验证：固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.integration.OperitModuleTest` 成功，XML 为 12 tests/0 skipped/0 failures/0 errors。随后固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL`，JUnit XML 汇总为 144 suites/665 tests/0 skipped/0 failures/0 errors。静态检查确认 `receiverCleanup.clean` 与 `unregisterReceiver` 各精确三处且逐一嵌套，唯一所有权使用一个 `AtomicBoolean`/`compareAndSet`；RH-129 的 UNDISPATCHED、RH-130 的有效 ID/精确 matcher/extra guard、RH-131 的结果/取消 callback 移除与唯一 `postDelayed(timeout.callback)` 均保留。`git diff --check`、暂存区与 tracked `app/src/main/assets` 检查通过。
- 当前 diff 摘要：RH-132 在 `OperitModule.kt` 增加 1 个 JDK import、7 行一次性 cleanup handle、每次等待的 1 个实例和三层原注销块包装；现有 `OperitModuleTest.kt` 增加 1 项多线程并发测试及标准并发 imports。无依赖、资源、公开 API、Intent 协议或持久格式变化。
- 为什么不构成功能变更：只让同一个内部 receiver 的既有清理幂等且并发安全，避免合法结束竞态制造伪警告；不改变 Operit 请求、回传、等待时长、成功/失败/取消结果、公开 API、权限、交互或业务规则。
- 风险与重新打开条件：首个取得所有权的路径若真实注销抛异常仍保留现有 warning，且 AOSP receiver map 已在该首次注销尝试中移除 dispatcher，后续重试只会制造 already-unregistered 异常；因此一次性所有权也适用于异常路径。RH-132 未使用验证驱动补救；仅在新测试失败、Android receiver 注销契约变化、合法竞争仍产生重复注销日志或相关代码变化时重新打开。

### RH-133 — Operit 发送日志记录完整用户消息

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/integration/OperitModule.kt + executeExternalChat sendRequest log + 可诊断性/敏感信息 + 已展开任意用户消息无条件写入 system log 与 crash buffer`
- 状态：`fixed`
- 证据与根因：`message` 的 InputDefinition 明确同时启用 `supportsRichText=true` 与 `acceptsMagicVariable=true`；执行时先读取原始字符串，再经 `VariableResolver.resolve` 展开文本、变量与 inline script 结果，因而可包含任意用户内容、令牌或第三方消息正文。发送成功后当前 `DebugLogger.i` 把完整 `message` 与 request ID 一起插入日志。`DebugLogger.i` 无条件调用 Android system log，`recordLog` 又无视普通日志开关把同一消息加入最多 200 条的 `crashBuffer`；只有普通导出 buffer 受开关控制。因此每次正常发送都会把原本只需交给 Operit 的完整载荷复制到系统和崩溃诊断边界。git blame 证明该日志自 Operit 首次功能提交起存在，不参与 Intent、结果匹配或产品输出；项目 always-read 日志规则明确要求长文本或敏感大字段截断/摘要化。
- 涉及文件和符号：`OperitModule.executeExternalChat` 的 `message` 解析、Intent `putExtra("message", message)` 与 `sendRequest` 成功日志；日志落点 `DebugLogger.i/recordLog/getRecentLogsForCrash`；解析契约 `VariableResolver.resolve`。
- 预期不变量：Intent 必须继续携带完全相同的 `message`；发送时机、request ID、等待/不等待、进度、结果、异常、取消及 RH-129～RH-132 的时序/清理契约不变。成功日志仍保留发送阶段、消息字符数和稳定 `request_id`，但不得包含消息正文；不修改 request ID 的诊断语义或协议。
- 修改前工作区核对：目标开始时没有用户改动；`OperitModule.kt` 与测试当前只含已关闭 RH-127～RH-132 的本目标 diff，暂存区为空，分支/HEAD 未漂移，`git diff --check` 与 tracked assets 检查通过。本项尚未修改生产或测试代码。
- 计划修改与验证：这是客观上一条日志字符串替换、没有分支、状态或新增错误路径，适用 TDD skill 的真正单行例外；不为日志字面量增加 helper 或源码测试。先用确定性静态 RED 约束旧 `message=$message` 必须消失且 `message_length=${message.length}`/`request_id` 必须保留；最小生产补丁只替换该字段。随后运行 Operit 聚焦套件、固定环境强制完整 app JVM 测试，并复核 Intent 的 message extra、RH-129～RH-132 静态不变量、`git diff --check`、暂存区与 tracked assets。
- 修复前验证：确定性静态断言要求发送日志同时满足“存在 `message_length=${message.length}`、不存在 `message=$message`、保留 `request_id=$requestId`”；当前命令以 exit 1 失败并输出 `FAIL: Operit send log still exposes message or lacks the required summary/correlation fields`。生产代码仍未为 RH-133 修改，确认红灯直接针对目标日志字段而非编译、环境或测试装配。
- 修改内容：只把成功日志中的 `message=$message` 替换为 `message_length=${message.length}`；同一行继续保留 `request_id=$requestId`，相邻 `putExtra("message", message)`、发送、进度和等待代码未改。没有新增 helper、分支、开关、测试依赖或日志通道。
- 修复后验证：同一确定性静态断言转为 `PASS: Operit send log summarizes message and retains request_id`。固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.integration.OperitModuleTest` 成功，XML 为 12 tests/0 skipped/0 failures/0 errors，生产 Kotlin 与 test task 实际执行；随后固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL`，XML 汇总为 144 suites/665 tests/0 skipped/0 failures/0 errors。静态不变量检查确认 raw message 日志为 0、摘要与 Intent message 各 1、UNDISPATCHED/精确 matcher/唯一 timeout post 各 1、cleanup 与 unregister 各 3；`git diff --check`、暂存区与 tracked assets 检查均通过。
- 当前 diff 摘要：`OperitModule.executeExternalChat` 仅替换 1 条日志消息中的一个字段；现有 Operit 测试、Intent、资源、依赖、公开 API 和持久格式均未修改。
- 为什么不构成功能变更：只收敛后台诊断副本；发送给 Operit 的消息、Intent 协议、用户输入、结果和交互全部保持原样。长度摘要延续 RH-021/RH-024/RH-026 的既有项目模式，同时保留项目规则要求的稳定相关 ID。
- 风险与重新打开条件：消息长度仍会泄露粗粒度规模，但可诊断空/异常大载荷且不包含内容；若后续明确的隐私规则连长度也禁止，或静态/运行测试证明日志或 Intent 不变量变化，以新证据重新评估。RH-133 未使用验证驱动补救。

### RH-134 — Operit 工作流触发日志记录完整参数字典

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/integration/OperitModule.kt + executeWorkflowTrigger success log + 可诊断性/敏感信息 + 任意 workflow_extras map 的全部 key 与 VObject 值通过字符串插值无条件写入 system log 与 crash buffer`
- 状态：`fixed`
- 证据与根因：`workflow_extras` 的 InputDefinition 是支持魔法变量的 `ANY`，执行时由 `ExecutionContext.getVariableAsDictionary(...).raw` 取得静态类型为 `Map<String, VObject>` 的任意业务参数。发送成功后当前 `DebugLogger.i` 直接插值 `extras=$extrasMap`；Kotlin Map 字符串化会逐项调用 key/value 的 `toString()`，而 VString/VNumber/VBoolean 是 data class，RH-094 的真实测试曾观测到 `VString(raw=alpha)`/`VNumber(raw=2)`，RH-127 也已据同一类型契约修复第三方 Intent 边界。因此日志会同时展开任意参数名与值，而不是只记录结构摘要。`DebugLogger.i` 无条件写 Android system log，`recordLog` 又无视普通日志开关把同一消息加入最多 200 条 crash buffer；项目 always-read 规则明确要求长文本或敏感大字段截断或摘要化。git blame 证明该日志自 Operit 首次功能提交 `6c12fb92` 起存在，不参与 Intent、结果或模块输出。
- 涉及文件和符号：`OperitModule.getInputs/executeWorkflowTrigger` 的 `workflow_extras`、`extrasMap.forEach`、成功日志；`ExecutionContext.getVariableAsDictionary`；`VString/VNumber/VBoolean/VDictionary` 的 data class 与 `asString` 契约；日志落点 `DebugLogger.i/recordLog/getRecentLogsForCrash`。
- 预期不变量：显式 Intent 必须继续携带相同 action、component、extra key、Boolean/Int/Double/String 类型和值；发送、进度、Success/Failure 与异常处理保持不变。成功日志继续保留稳定 `workflowAction` 和参数数量，但不得包含参数 key、值或 VObject 调试表示。result 回传中的 request/chat ID 属于后续独立分类，本项不修改。
- 修改前工作区核对：目标开始时没有用户改动；`OperitModule.kt` 当前只有已关闭 RH-127～RH-133 的本目标 diff，暂存区为空，分支/HEAD 未漂移，`git diff --check` 与 tracked assets 检查通过。本项不会重新打开这些指纹或覆盖用户改动。
- 计划修改与验证：这是客观上一条日志字符串替换、没有分支、状态或新增错误路径，适用 TDD skill 的真正单行例外；不增加 helper 或源码实现测试。先以确定性静态 RED 要求 `extras=$extrasMap` 消失、`extras_count=${extrasMap.size}` 与 `action=$workflowAction` 保留；再只替换该字段。随后运行 Operit 聚焦套件、固定环境强制完整 app JVM 测试，并复核 Intent extras 的 `value.asString()`/四种 putExtra 分支及 RH-129～RH-133 静态不变量、`git diff --check`、暂存区与 tracked assets。
- 修复前验证：确定性静态断言要求同时满足“存在 `extras_count=${extrasMap.size}`、不存在 `extras=$extrasMap`、保留 `action=$workflowAction`”；当前命令以 exit 1 失败并输出 `FAIL: Operit workflow log still exposes extras or lacks the required count/action fields`。生产代码仍未为 RH-134 修改，确认红灯直接针对目标日志内容而非编译、环境或测试装配。
- 修改内容：只把 workflow-trigger 成功日志中的 `extras=$extrasMap` 替换为 `extras_count=${extrasMap.size}`；同一行继续保留 `action=$workflowAction`，相邻 Intent component/action、extras 循环和四种 putExtra 类型分支未改。没有新增 helper、分支、开关、测试依赖或日志通道。
- 修复后验证：同一确定性静态断言转为 `PASS: Operit workflow log summarizes extras and retains action`。固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.integration.OperitModuleTest` 成功，XML 为 12 tests/0 skipped/0 failures/0 errors，生产 Kotlin 与 test task 实际执行；随后固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL`，XML 汇总为 144 suites/665 tests/0 skipped/0 failures/0 errors。静态不变量检查确认完整 extras 日志为 0、count/action 各 1，`extrasMap.forEach`、`value.asString()`、Boolean/Int/Double/String putExtra 与 Intent action 均保持；RH-133 message 摘要、RH-129 UNDISPATCHED、RH-130 精确 matcher、RH-131 唯一 timeout post 和 RH-132 三条 cleanup/unregister 也保持。`git diff --check`、暂存区与 tracked assets 检查均通过。
- 当前 diff 摘要：`OperitModule.executeWorkflowTrigger` 仅替换 1 条日志消息中的一个字段；现有 Operit 测试、Intent、资源、依赖、公开 API 和持久格式均未修改。
- 为什么不构成功能变更：候选只收敛后台诊断副本；发送给 Operit 的 action、参数字典、Intent 类型和值、模块结果和交互都保持原样。参数数量能定位空/异常大请求，同时不复制任意业务内容。
- 风险与重新打开条件：数量仍暴露粗粒度结构规模，但符合项目现有长度/计数摘要模式；若参数数量也被明确列为禁止记录的数据，或静态/运行验证显示 Intent/日志不变量变化，以新证据处理。RH-134 未使用验证驱动补救。

### RH-135 — 无障碍手势同步拒绝后仍永久等待不存在的回调

- 指纹：`app + AgentTools.kt/ClickModule.kt/ScreenOperationModule.kt/IThomeCheckInModule.kt + 8 个 dispatchGesture callback await + 生命周期/永久挂起 + dispatchGesture=false 时平台未登记 callback 但调用方忽略返回值并无条件 await`
- 状态：`fixed`
- 证据与根因：全仓生产代码只有 8 个 `AccessibilityService.dispatchGesture` 调用，分别位于 AgentTools 的长按、双击、点击、滚动、滑动，ClickModule、ScreenOperationModule 与 IThomeCheckInModule；8 处均先建 `CompletableDeferred<Boolean>`，忽略 `dispatchGesture(...)` 的 Boolean 返回值，再无条件 `await()`。本地 compileSdk 36 `android.jar` 经固定 JDK `javap` 确认签名为 `boolean dispatchGesture(...)`。Android 官方 [AccessibilityService API](https://developer.android.com/reference/android/accessibilityservice/AccessibilityService#dispatchGesture(android.accessibilityservice.GestureDescription,%20android.accessibilityservice.AccessibilityService.GestureResultCallback,%20android.os.Handler)) 规定返回 true 表示已派发、false 表示未派发；当前 AOSP [`AccessibilityService.dispatchGesture`](https://android.googlesource.com/platform/frameworks/base/+/5e1b258dd5beca122cef6dc2cb857bd559db9bc3/core/java/android/accessibilityservice/AccessibilityService.java#1164) 在 framework connection 为空时于 callback sequence 分配和 `mGestureStatusCallbackInfos.put(...)` 之前直接返回 false，因此该路径不可能再调用传入 callback。现有 deferred 没有其他完成者，工作流若未配置最大执行时间便可无限挂起。
- 可达性与影响：`WorkflowExecutor` 在每次执行开始时把 `ServiceStateBus.getAccessibilityService()` 快照加入 `ExecutionServices`，后者以强引用 map 持有到执行结束；服务 `onUnbind/onDestroy` 只清除总线中的弱引用，已运行的 Click/IThome 仍能取得断连旧实例。AgentTools/ScreenOperation 也可在取得当前服务后与断连竞争。因此 framework connection 缺失不是人工假对象专属路径。挂起会阻止步骤终态、执行器 finally 和各调用方既有 Shell 回退/失败返回。
- 涉及文件和符号：新增 `core/utils/AccessibilityGestureSupport.kt::dispatchGestureAndAwait/awaitGestureDispatch`；调用方为 `AgentTools.longPress/doubleTap/clickCoordinates/scroll/swipe`、`ClickModule.performGestureClick`、`ScreenOperationModule.performGesture`、`IThomeCheckInModule.clickNode`。调用与持有链为 `WorkflowExecutor.execute`、`ExecutionServices`、`ServiceStateBus` 和 vFlow `AccessibilityService.cleanupServiceState`。
- 预期不变量：平台接受派发时继续等待并原样返回 callback 的 completed=true/cancelled=false；平台同步拒绝时必须立即返回 false，不等待不存在的 callback。手势路径、stroke 时序、Handler、正常回调、工作流取消、Agent/ScreenOperation 的 Shell 回退、Click/IThome 的既有 false 结果与所有公开 API/数据格式保持不变。
- 修改前工作区核对：分支仍为 `ai/repository-health`、HEAD 仍为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；四个目标生产文件当前均无用户或本目标 diff，目标开始时没有用户改动。暂存区为空，`git diff --check` 与 tracked `app/src/main/assets` 检查通过；本项不会覆盖 RH-001～RH-134 的已关闭实现。
- 修改内容：新增无依赖共享扩展 `dispatchGestureAndAwait` 及包内纯协调入口 `awaitGestureDispatch`；继续使用现有 `CompletableDeferred` 和 framework callback，但先观察 dispatcher Boolean，false 立即返回，true 才 await。8 个调用点只替换重复 callback/deferred 块并删除不再需要的 imports，各自手势构造与前后控制流不变。Ponytail 检查未发现现成 helper，标准平台返回值已足够，因此没有增加 timeout、重试、服务状态机、依赖或新日志层。
- 为什么不构成功能变更：平台接受派发时仍等待同一个 completed/cancelled callback 并返回相同 Boolean；同步拒绝本来就表示手势未被派发，本项只让该结果到达调用方已经存在的 false、Failure 或 Shell fallback 分支。手势坐标、stroke、时序、Handler、公开 API、数据格式、权限与业务规则均未改变。
- 修复前验证：新增三项测试后首轮编译除目标 unresolved 外还有缺失函数签名引发的泛型/lambda 推断级联；生产代码未改，先给测试补显式 Boolean/回调类型并重跑。最终固定环境聚焦命令仅以三处 `awaitGestureDispatch` unresolved reference 失败，其他生产、既有测试、Gradle 与 Android 环境均无错误，得到共享协调入口尚不存在的干净 RED。
- 修复后验证：固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.utils.AccessibilityGestureSupportTest` 成功，XML 为 3 tests/0 skipped/0 failures/0 errors，覆盖同步拒绝不等待、接受后等待 completed=true 与接受后返回 cancelled=false。随后固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL`，XML 汇总为 145 suites/668 tests/0 skipped/0 failures/0 errors。静态检查确认全仓生产代码只有共享 helper 内 1 个原始 `dispatchGesture`，8 个调用点全部调用 `dispatchGestureAndAwait`，四个调用文件的 `CompletableDeferred`/`GestureResultCallback` 引用归零；`git diff --check`、暂存区与 tracked `app/src/main/assets` 检查均通过。完整编译只重报扫描范围内既有 warning，没有新增 helper warning。
- 当前 diff 摘要：新增 27 行 `AccessibilityGestureSupport.kt` 与 54 行纯 JVM 测试；`AgentTools` 五处、Click/ScreenOperation/IThome 各一处用共享扩展替换原重复等待块，四个 tracked 调用文件合计 12 行增加、68 行删除。无依赖、资源、公开 API、手势参数或持久格式变化。
- 风险与重新打开条件：accepted 后若平台永远不回调，仍沿用原等待语义；在没有新的平台证据前不发明 timeout。工作流取消仍由 `CompletableDeferred.await()` 原样传播。RH-135 未使用验证驱动补救；只有新测试失败、Android `dispatchGesture` 返回/callback 契约变化、仍出现同步拒绝挂起日志或相关代码变化时重新打开。

### RH-136 — Shizuku 快捷命令非零退出仍被报告为成功

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/integration/BaseAppShortcutModule.kt + executeCommand + 错误传播/状态一致性 + 只匹配 Error: 文案而忽略 ShellCommandResult.success 使 Shizuku 非零退出伪报 Success`
- 状态：`fixed`
- 证据与根因：`BaseAppShortcutModule.executeCommand` 调用只返回字符串的 `ShellManager.execShellCommand`，并仅以 `result.startsWith("Error:")` 判失败；AUTO 模式在默认设置下走 Shizuku。`ShizukuUserService.execWithStructuredResult` 对非零退出明确返回 `success=false`、真实 exit code，以及 `Error (code <n>): ...`，该文案不以精确的 `Error:` 开头，所以基类进入 `ExecutionResult.Success`。目标应用未安装、显式组件不存在、系统拒绝 `am start` 或其他命令失败都可产生非零退出，四个共享基类的 Gemini/Alipay/ColorOS 快捷方式因此会把未执行动作报告为成功。`ShellManager.ShellCommandResult.success` 已是 Root/Shizuku 统一结构化契约；同仓 `LaunchShortcutModule` 也直接按该字段区分 Success/Failure。
- 涉及文件和符号：`BaseAppShortcutModule.executeCommand`；后端 `ShellManager.execShellCommandWithResult/executeRootCommand/executeShizukuCommand`、`ShizukuUserService.execWithStructuredResult`；共享调用方 `GeminiAssistantModule`、`AlipayShortcutsModule`、`ColorOSShortcutsModule`。WeChat 已改为应用进程 `startActivity`，不经过该基类命令入口。
- 预期不变量：结构化 `success=true` 时继续返回相同 `result` VString；`success=false` 时无论文案前缀、exit code 或后端为何，都必须返回现有“执行失败” Failure，并保留后端原始 output 作为错误详情。shell mode、命令文本、Intent/action、权限、进度、公开输出 ID 与合法成功行为不变；本项不改变 ShellManager 的公共字符串兼容 API或其他调用方。
- 修改前工作区核对：`BaseAppShortcutModule.kt` 与 integration 快捷方式测试目录均没有用户或本目标 diff；目标开始时无用户改动，当前全部未提交修改均属本目标，暂存区为空，HEAD 仍为基线。RH-022/RH-023 只修两类进程排流死锁，没有关闭本结构化结果消费指纹。
- 修复前验证：新增三项纯 JVM 映射测试后，固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.integration.BaseAppShortcutModuleTest` 到达 `:app:compileDebugUnitTestKotlin`，只因三处 `mapAppShortcutCommandResult` unresolved reference 失败；生产、既有测试与 Android 环境没有其他错误，确认结构化结果映射边界尚不存在的有效 RED。
- 修改内容：新增包内 `mapAppShortcutCommandResult`，只按现有 `ShellCommandResult.success` 选择原 Success 或现有 Failure；`BaseAppShortcutModule.executeCommand` 改调用 `execShellCommandWithResult` 并把结果交给该入口。没有逐子类增加前缀判断，也没有改 ShellManager 的字符串兼容 API、命令或进度。
- 为什么不构成功能变更：只让既有 Success/Failure 反映 Root/Shizuku 后端已经计算出的真实结果；合法命令、权限模式、Intent/action、输出 ID、错误标题、公开 API、数据格式和交互均不变。
- 修复后验证：同一聚焦测试成功，XML 为 3 tests/0 skipped/0 failures/0 errors；integration 包测试实际执行成功。固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL`，JUnit XML 汇总为 146 suites/671 tests/0 skipped/0 failures/0 errors。静态检查确认共享基类存在 `execShellCommandWithResult` 与 `result.success`、旧 `startsWith("Error:")` 归零，Gemini/Alipay/ColorOS 各精确调用一次 `executeCommand`，WeChat 只走独立 `startActivity`。`git diff --check`、暂存区和 tracked `app/src/main/assets` 检查均通过。
- 当前 diff 摘要：`BaseAppShortcutModule.kt` 新增约 9 行结果映射，并以结构化 API 替换字符串前缀判断；新增 43 行 `BaseAppShortcutModuleTest.kt`，覆盖 Shizuku 风格失败、Root 风格失败和成功输出。无依赖、资源、公开 API、命令或持久格式变化。
- 风险与重新打开条件：失败详情继续使用后端原始 output，成功判断只依赖跨 Root/Shizuku 的统一 Boolean 契约。RH-136 未使用验证驱动补救；仅在新测试失败、ShellCommandResult 契约变化、合法成功被判失败或非零退出仍显示成功时重新打开。

### RH-137 — Agent 诊断日志记录完整模型正文、工具参数和错误正文

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/AgentModule.kt + execute/callLLM diagnostic logs + 可诊断性/敏感信息 + 完整 LLM content、工具 arguments 与错误 response body 无条件写入 system/crash logs`
- 状态：`fixed`
- 证据与根因：`execute` 在每次模型返回非空 `message.content` 时直接记录 `AI Output: $content`；同一正文可包含基于用户目标、截图与 UI 层级生成的推理文本。工具 schema 明确允许 `input_text.text` 与 `finish_task.result` 为任意字符串，解析后的完整 `args` 又被 `Calling tool: ... args: $args` 展开。HTTP 非成功分支则把 `response.body.string()` 得到的完整远端正文拼入 `LLM Error`。`DebugLogger.d/e` 都无条件调用 Android system log，`recordLog` 又无论普通日志开关是否开启都把同一消息加入最近 200 条 crash buffer；因此这些内容会复制到系统与崩溃诊断边界。项目 always-read 规则明确要求长文本或敏感大字段必须截断或摘要化。三条日志均由既有 Agent 功能历史引入且不参与请求、解析、工具执行、悬浮窗或结果控制流；`git blame` 将当前三处定位到 `8228e675` 的 Agent 视觉反馈改动。
- 涉及文件和符号：`AgentModule.execute` 的模型输出/工具调用日志、`AgentModule.callLLM` 的非成功响应日志；数据来源 `getNativeToolsSchema`、`parseAgentToolArguments` 和 LLM response；日志落点 `DebugLogger.d/e/recordLog/getRecentLogsForCrash`。
- 预期不变量：LLM 请求和响应解析、模型正文在悬浮窗/进度中的既有用户可见使用、工具名/参数传给 AgentTools、finish_task 输出、HTTP status 判定、错误映射、取消与全部协议保持不变。诊断仍保留 AI 输出阶段及正文字符数、工具名及原始 arguments 字符数、HTTP status 及错误正文字符数，但不得记录三类正文内容；不新增 helper、开关、分支或状态。
- 修改前工作区核对：2026-08-07 03:48 CST 确认分支仍为 `ai/repository-health`、HEAD 仍为基线 `632f060f6aeae0b0bda9953618ef860e5f6122bf`；`AgentModule.kt` 及其测试没有用户或本目标 diff，目标开始时无用户改动，暂存区为空，`git diff --check` 与 tracked `app/src/main/assets` 检查通过。`AgentTools.kt` 的现有 diff 仅属已关闭 RH-135，不在本项修改。
- 计划修改与验证：三处均只是单条日志字符串替换，没有分支、状态或新增错误路径，适用 TDD skill 的真正单行例外；不为源码字面量增加生产 helper 或 Android logger seam。先以确定性静态 RED 同时要求旧 content/args/body 插值消失且对应 length/status/tool 名摘要存在；随后用最小三行补丁替换字段。修复后运行同一静态 GREEN、AgentModule 聚焦 JVM 测试、强制完整 app JVM 测试，并复核请求/工具/结果代码字节不变、`git diff --check`、暂存区和 tracked assets。
- 修复前验证：确定性静态断言同时要求三条旧正文插值归零，并要求 `content_length`、工具名/`args_length`、HTTP `status`/`body_length` 三条摘要存在；当前命令以 exit 1 失败并输出 `FAIL: Agent diagnostics still expose content or lack required summaries`。生产代码尚未为 RH-137 修改，确认红灯直接针对目标诊断字段而非 Gradle、Android 环境或测试装配。
- 修改内容：模型输出日志改为 `content_length=${content.length}`；工具日志继续保留 `name`，但以原始 `argsStr.length` 替代解析后 map 内容；非成功响应日志继续保留 `response.code`，但以可空 body 字符数替代正文。三处都只替换同一日志字符串，周边解析、分支、恢复 continuation、UI 与工具调用未改。
- 修复后验证：同一确定性静态断言转为 `PASS: Agent diagnostics contain only length/status summaries`，三条旧正文插值归零且三条摘要均存在。固定环境聚焦 `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.interaction.AgentModuleTest` 成功，XML 为 3 tests/0 skipped/0 failures/0 errors，生产 Kotlin 与 test task 实际执行。随后固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 Gradle task 全部实际执行并 `BUILD SUCCESSFUL`，XML 汇总为 146 suites/671 tests/0 skipped/0 failures/0 errors。`git diff --check`、暂存区与 tracked `app/src/main/assets` 检查均通过；编译只重报扫描范围内既有 deprecated/static warnings。
- 为什么不构成功能变更：候选只收敛后台诊断副本；模型正文、工具参数、远端响应处理、用户可见进度与模块输出全部保持原样。长度、工具名和 status 是定位阶段与异常规模所需的稳定摘要。
- 当前 diff 摘要：`AgentModule.kt` 精确 3 行增加/3 行删除，只替换三条日志消息；没有测试、资源、依赖、公开 API、请求、工具参数或持久格式变化。
- 风险与重新打开条件：长度仍暴露粗粒度规模，但不包含内容且符合项目已采用的 RH-021/RH-024/RH-026/RH-133/RH-134 摘要模式。若最小补丁改变 Agent 行为、聚焦/完整验证失败两次或需扩大到统一敏感日志架构，则停止并 deferred；通过后仅在新测试、日志规则或相关代码变化时重新打开。

### RH-138 — Agent 把父 Job 取消当成悬浮窗用户停止或工具错误

- 指纹：`app + AgentOverlayManager.kt/AgentModule.kt/AutoGLMModule.kt/AgentTools.kt + awaitState/tool execution/inputText + 取消/终态状态 + overlay 用户停止复用 coroutine CancellationException 且 Agent 两层 broad catch 吞父 Job 取消`
- 状态：`fixed`
- 证据与根因：`AgentOverlayManager.awaitState()` 先挂起于 `CompletableDeferred.await()`，再在用户确认“结束”时抛出 `java.util.concurrent.CancellationException`；AgentModule 三处、AutoGLMModule 一处都捕获同一 JVM 类型并返回固定 `ExecutionResult.Failure("任务取消", "用户手动停止了任务。")`。锁定 `kotlinx-coroutines-core-jvm-1.10.2.jar` 的固定 JDK 17 `javap` 输出证明 `JobCancellationException` 与 `TimeoutCancellationException` 都继承该 JVM 类型，所以父执行 Job 的手动停止、`withTimeout` 超时或暂停等待本身被取消时，也会被四处误认成悬浮窗按钮并降级为模块 Failure。`rg awaitState` 证明全仓只有这四个调用，不能只改 Agent 而遗漏 AutoGLM；`git blame`/`git show a25274f7` 证明 overlay 的异常与 Agent 三处 catch 同批引入，注释明确只想处理用户点击“结束”，AutoGLM 又在 `59a098332` 沿用同一映射。
- 工具链证据：AgentModule 的 tool parse/execute 外层以 `catch (Exception)` 统一记录并向模型追加 `SYSTEM ERROR`，其 try 内真实调用 `AgentTools.wait` 的 `delay`、无障碍手势的 deferred await 和 `AgentTools.inputText`；其中 clipboard fallback 又在包含 `delay(200)` 的局部 `catch (Exception)` 中先吞一次取消。`git blame` 证明 inputText 的 delay 与 broad catch 同由 `7ce35a1c` 引入。Agent `callLLM` 和 AutoGLM `callLLM` 已在各自 broad catch 首先原样重抛 `kotlinx.coroutines.CancellationException`，同仓 image/network/Operit 也使用相同包内门控，给出明确正确模式；没有挂起点的 AgentTools `launchApp` catch 不属于本项。
- 实际影响：`WorkflowExecutor.executeWorkflowInternal` 在模块边界明确 `catch (CancellationException) { throw e }`，外层再把它映射到既有 Cancelled/finally；模块若返回 Failure，则会进入步骤 retry/skip/stop、详细失败日志、失败通知/可能的错误 UI 与 `ExecutionState.Failure`。因此当前 Agent 在暂停检查、wait/gesture/input_text 工具挂起期间被停止或超时时，会产生错误终态与诊断副作用，并可能执行失败策略，而不是完成既有结构化取消。
- 涉及文件和符号：`AgentOverlayManager.awaitState/handleCancel`；`AgentModule.execute` 的三处 awaitState catch 与 tool-call broad catch；`AutoGLMModule.execute` 的 awaitState catch；`AgentTools.inputText` clipboard fallback；执行边界 `WorkflowExecutor.execute/executeWorkflowInternal`。AgentUtils 的其他 broad catch 属于后续独立文件扫描，不并入本批。
- 预期不变量：悬浮窗确认“结束”仍必须在 Agent 与 AutoGLM 返回完全相同的“任务取消/用户手动停止了任务” Failure，按钮、暂停、overlay 与文案不变；父 Job 停止和 maxExecutionTime 超时产生的 `kotlinx.coroutines.CancellationException` 必须原样传播给 WorkflowExecutor，不得写 tool SYSTEM ERROR、clipboard failure 或模块 Failure。普通 tool JSON/参数/剪贴板异常继续走当前完全相同的日志与 AI 错误反馈；LLM、工具、Intent、公开 API、数据格式和业务规则不变。
- 修改前工作区核对：目标开始时无用户改动；AgentModule 当前只有 RH-137 的三条日志替换，AgentTools 只有 RH-135 的五处手势 helper 替换，AutoGLMModule、AgentOverlayManager 与 AgentModuleTest 无工作区 diff，暂存区为空，`git diff --check` 与 tracked assets 检查通过。本项不会覆盖已关闭修改。
- 修改内容：新增 package-internal 普通 `AgentOverlayStoppedException` 专门表示 overlay 按钮停止，`awaitState` 只抛该类型，Agent/AutoGLM 四处只捕获它并保留原 Failure；在 interaction 包增加与现有项目模式一致的 `rethrowAgentCancellation`，Agent tool broad catch 和 AgentTools clipboard broad catch 都在任何日志/映射前调用。目标文件中的 JVM `CancellationException` import/catch 已归零，Agent/AutoGLM 两条 callLLM 既有 coroutine cancellation 重抛保持不变；没有引入状态表、结果 API 重写或新依赖。
- 修复前验证：在现有 `AgentModuleTest` 添加三项纯 JVM 契约，分别约束取消对象 identity 原样抛出、普通异常不误抛、overlay 专用异常不属于 coroutine cancellation 且消息保持。固定环境聚焦 `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.interaction.AgentModuleTest` 到达 `:app:compileDebugUnitTestKotlin` 并失败；只有 4 个目标 unresolved reference（两处专用异常、两处取消门控），生产、既有测试、Gradle 与 Android 环境没有其他错误，确认有效 RED。生产代码尚未为 RH-138 修改。
- 修复后验证：固定环境同一聚焦命令成功，`AgentModuleTest` XML 为 6 tests/0 skipped/0 failures/0 errors；三项既有 JSON 解析测试与三项新增取消契约同时通过。确定性 Ruby 结构断言输出 `PASS: RH-138 overlay-stop and coroutine-cancellation boundaries are structurally complete`：四个 `awaitState` 调用与四个专用 catch/原 Failure 一一对应，两处 `rethrowAgentCancellation(e)` 均先于原错误日志，目标 JVM cancellation catch 为 0，两个 callLLM 原样重抛保持。固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL`，JUnit XML 汇总为 146 suites/674 tests/0 skipped/0 failures/0 errors；`git diff --check`、暂存区与 tracked assets 检查通过。
- 为什么不构成功能变更：悬浮窗按钮仍返回完全相同的“任务取消/用户手动停止了任务”模块 Failure；父 Job 停止与 maxExecutionTime 超时本来就由 WorkflowExecutor 定义为 Cancelled。补丁只用不同内部异常类型区分两个既有来源，并让工具挂起点遵守结构化取消，不改变按钮、工具、LLM、Intent、公开 API、数据格式、权限或业务规则。
- 当前 diff 摘要：`AgentOverlayManager.kt` 删除 JVM cancellation import、新增 1 个普通停止类型并替换 1 个 throw；`AgentModule.kt` 增加专用类型 import/取消门控、替换三处 catch 并在 tool catch 调用门控；`AutoGLMModule.kt` 替换一处 import/catch；`AgentTools.kt` 在 clipboard catch 增加一行门控；现有 `AgentModuleTest.kt` 新增三项、约 28 行契约测试。AgentModule/AgentTools 的文件级 numstat还分别包含已关闭 RH-137/RH-135，不能仅按文件统计拆分。
- 风险与重新打开条件：RH-138 未使用验证驱动补救。AgentUtils 的其他 broad catch 必须在其自身文件扫描和独立证据下处理；仅在按钮停止不再得到原 Failure、父 Job 取消仍被记录/映射、聚焦或全量测试出现新失败，或相关取消代码变化时重新打开。

### RH-139 — Agent 默认服务商与请求端点不一致

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/AgentModule.kt + getInputs base_url default + 配置一致性/请求正确性 + provider/model 默认迁移为 BigModel/GLM-4.6V-Flash 时遗留 DashScope base URL并被新步骤原样保存执行`
- 状态：`fixed`
- 证据与根因：`AgentModule.getInputs()` 当前同时声明 `provider=bigmodel`、`model=glm-4.6v-flash`，却把 `base_url` 默认成 `https://dashscope.aliyuncs.com/compatible-mode/v1`。`ActionEditorSheet.onCreate` 会先调用 `ActionEditorSessionState.initializeDefaults(module.getInputs())`，而该方法会把每个非 null defaultValue 全部写入 session；`ActionEditorUiModelBuilder` 再把这张快照作为 `effectiveParameters` 传给 `AgentModuleUIProvider.createEditor`。provider chip 在监听器注册前按 `bigmodel` 被选中，随后 base URL/model 分别从已存在的参数恢复为 DashScope/GLM，故初始化不会触发 BigModel 映射纠正；`readFromEditor` 会把这一组值原样保存。执行时 `AgentModule.execute` 不使用 provider 推导请求端点，而是由 `ExecutionContext.getVariableAsString` 取得保存的 base URL；该 getter 对 VString 原样返回 raw，`callLLM` 再直接拼接 `/chat/completions`。因此普通新步骤会把 BigModel 模型名发送到 DashScope endpoint。
- 历史与同类证据：提交 `7ce35a1c` 同一次把 provider 默认从 OpenAI 改为“智谱”、model 从 `qwen-vl-max` 改为 `glm-4.6v-flash`，并把 BigModel chip 映射为 `https://open.bigmodel.cn/api/paas/v4`/`glm-4.6v-flash`，却没有改相邻 InputDefinition 的 DashScope base URL；后续 i18n 提交只迁移 provider 值，遗留组合延续至今。当前 Agent provider 切换、AutoGLM 默认/切换和 AI generation 页面都把 BigModel 映射到同一 `https://open.bigmodel.cn/api/paas/v4`，而 DashScope 切换仍明确使用原 DashScope URL/`glm-4.6`，证明两组 tuple 的设计边界。
- 涉及文件和符号：`AgentModule.getInputs/execute/callLLM`；`AgentModuleUIProvider.createEditor/readFromEditor`；`ActionEditorSheet.onCreate/renderUiModel`；`ActionEditorSessionState.initializeDefaults`；`ActionEditorUiModelBuilder.build`；`ExecutionContext.getVariableAsString`。实际修改只涉及 `AgentModule.getInputs` 的 `base_url` default 及现有 `AgentModuleTest`。
- 预期不变量：新建 Agent 步骤的默认三元组必须一致为 `bigmodel`、`https://open.bigmodel.cn/api/paas/v4`、`glm-4.6v-flash`；现有已保存步骤、用户自定义 URL/model、provider 切换、DashScope tuple、执行请求拼接、API key、max steps、工具、公开参数 ID 和持久格式保持不变。不得根据 provider 在执行期重写用户参数，也不在本项处理缺键旧步骤的 UI fallback。
- 修改前工作区核对：目标开始时无用户改动；`AgentModule.kt` 当前只有已关闭 RH-137/RH-138 的本目标 diff，`AgentModuleTest.kt` 只有 RH-138 三项测试，`AgentModuleUIProvider.kt` 无工作区 diff。恢复检查确认分支/HEAD 未漂移、暂存区为空、`git diff --check` 与 tracked assets 检查通过；本项不会覆盖用户修改或重开已关闭指纹。
- 修改内容：在现有 `AgentModuleTest` 通过真实 `AgentModule().getInputs()` 固定 provider/base URL/model 默认三元组；生产代码只把 `base_url` 的一行默认值由 DashScope endpoint 改为当前 BigModel UI 映射已经使用的 `https://open.bigmodel.cn/api/paas/v4`。没有增加常量、配置层、数据迁移或执行期校正。
- 修复前验证：固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.interaction.AgentModuleTest` 实际执行 7 项，只有新增默认 tuple 用例失败；JUnit XML 精确报告期望 `https://open.bigmodel.cn/api/paas/v4`、实际 `https://dashscope.aliyuncs.com/compatible-mode/v1`，失败位置为 URL 断言，说明前置 provider=`bigmodel` 已通过，后置 model 尚未因提前失败执行。生产与既有六项测试正常编译/执行，无 Android 环境或测试装配错误，得到有效 RED；生产代码尚未为 RH-139 修改。
- 修复后验证：固定环境聚焦命令新鲜执行成功，XML 为 7 tests/0 failures/0 errors/0 skipped；确定性静态断言输出 `PASS: RH-139 default, UI tuples, and request endpoint invariants`，确认默认 BigModel tuple、DashScope/BigModel UI tuple、执行端直接读取 URL/model 及 `/chat/completions` 拼接均保持。固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 Gradle task 全部实际执行并 `BUILD SUCCESSFUL`，XML 汇总为 146 suites/675 tests/0 failures/0 errors/0 skipped。`git diff --check`、暂存区和 tracked `app/src/main/assets` 检查均通过；强制编译只重报扫描范围内既有 warning。
- 为什么不构成功能变更：BigModel 已是当前默认 provider，GLM 已是当前默认 model，provider UI 也已把二者与 BigModel endpoint 绑定；候选只补齐同一历史迁移漏掉的默认 URL，使既有默认选择可工作。用户保存值、服务商选择、请求协议、数据格式、公开 API、权限和业务规则不变。
- 当前 diff 摘要：RH-139 在 `AgentModule.kt` 只有 1 行默认 URL 替换；`AgentModuleTest.kt` 增加 1 项 9 行真实默认值测试。文件级累计 diff 还分别包含已关闭 RH-137/RH-138，不能仅按 numstat 拆分；无资源、依赖、公开 API 或持久格式变化。
- 风险与重新打开条件：最小修复只影响以后初始化且未被已有步骤值覆盖的默认参数；现有已保存值与 custom/DashScope 配置不迁移、不重写。RH-139 未使用验证驱动补救；仅在默认 tuple 测试失败、provider 契约变化，或新步骤仍向错误 endpoint 发请求的日志/代码证据出现时重新打开。

### RH-140 — 虚拟屏幕启动并保留从未使用的 HandlerThread

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/utils/VirtualDisplayManager.kt + startHeadlessSession/releaseLocked + 资源/无用线程 + 为没有注册回调的 ImageReader 启动 HandlerThread/Handler 且创建失败返回前不停止线程`
- 状态：`fixed`
- 证据与根因：`startHeadlessSession` 每次会启动名为 `VirtualDisplayReader` 的 `HandlerThread` 并创建 `Handler`，但全仓调用与字段搜索证明 `backgroundHandler` 除赋值/清空外从未被读取，`handlerThread` 除启动/退出外从未被消费；文件没有调用 `ImageReader.setOnImageAvailableListener`，抓帧始终由调用线程同步执行 `acquireLatestImage()`，因此该 Looper 不参与显示创建、首帧等待或截图。更严重的是，`ShellManager.createVirtualDisplay` 在 Shizuku service 不可用或调用异常时会返回 -1；manager 此时只关闭局部 ImageReader 后直接返回，没有执行 `releaseLocked`，Agent 与 AutoGLM 又都在 `<0` 时立即返回 Failure，所以这条真实失败路径会让空闲线程一直存活到下一次显式启动/进程退出。成功路径也会在整个 Agent 会话期间额外保留一个不做任何工作的线程。
- 涉及文件和符号：`VirtualDisplayManager.backgroundHandler/handlerThread/startHeadlessSession/releaseLocked/captureCurrentFrame`；失败调用方 `AgentModule.execute`、`AutoGLMModule.execute`；服务结果边界 `ShellManager.createVirtualDisplay`。
- 预期不变量：虚拟屏幕仍使用同一尺寸、密度、ImageReader Surface、Shizuku create/destroy、首帧等待、同步截图与 release 生命周期；成功/失败 display ID、Agent/AutoGLM Result、Bitmap 内容和公开 API 不变。没有 callback 或其他消费者时不得创建专用 Handler/Looper 线程，失败返回后也不得留下该线程。
- 修改前工作区核对：目标开始时无用户改动；`VirtualDisplayManager.kt` 当前没有用户或本目标 diff。分支仍为 `ai/repository-health`、HEAD 仍为基线，暂存区为空，`git diff --check` 与 tracked assets 检查通过；RH-137～RH-139 不在本项修改。
- 修改内容：删除两个 Android Handler imports、`backgroundHandler`/`handlerThread` 字段、启动专用 Looper 的 5 行块及对应退出/清空块；只把紧邻 ImageReader/Shell 步骤编号从 2/3 校正为 1/2。ImageReader 创建、失败关闭、session 发布、首帧等待、同步抓帧、Shell destroy 和 release 均未改。
- 为什么不构成功能变更：目标线程没有注册 callback、没有被传给 ImageReader，也没有任何业务消费者；删除它不会改变虚拟屏幕或截图行为，只消除成功会话期间的常驻空闲线程和失败返回后的线程残留。未新增诊断日志，因为执行链和失败语义均未改变，现有 create/failure/release 日志仍完整保留。
- 修复前验证：第一版 Ruby 结构脚本使用本机不支持的 `filter_map`，以 `NoMethodError` 退出，未计为红灯且生产代码保持未改；改用兼容遍历后，同一“目标文件不得存在 Handler/HandlerThread 状态”断言以 exit 1 真实失败，精确列出 9 处 import、字段、启动、赋值与清理命中。全仓搜索同时只在另一条真实 callback 截图链发现 `setOnImageAvailableListener`，目标文件只有同步 `acquireLatestImage()`。
- 修复后验证：同一结构断言 exit 0，输出 `PASS: no unused virtual-display Handler/HandlerThread state`；另一个确定性断言确认 `ImageReader.newInstance`、`ShellManager.createVirtualDisplay`、失败 `imageReader.close()`、`currentSession`、`waitForFirstFrameLocked`、`acquireLatestImage`、`destroyVirtualDisplay`、session reader close 与 session 清空全部保留。固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.interaction.AgentModuleTest` 新鲜执行成功，XML 为 7 tests/0 skipped/0 failures/0 errors。固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL`，XML 汇总为 146 suites/675 tests/0 skipped/0 failures/0 errors。
- 当前 diff 摘要：`VirtualDisplayManager.kt` 为 2 行注释编号替换、17 行删除；没有新增生产逻辑、测试文件、资源、依赖、公开 API 或持久格式。`git diff --check` 通过，暂存区为空，强制 `core:buildDex` 后 tracked `app/src/main/assets` 无差异。
- 风险与重新打开条件：如果后续为 ImageReader 增加异步 listener 并明确需要专用 Handler，必须以新的 callback 调用关系和生命周期测试重新引入对应线程所有权；当前同步抓帧模型下不重新打开。RH-140 未使用验证驱动补救。

### RH-141 — Agent 虚拟屏幕 acquisition 位于清理边界之外

- 指纹：`app + AgentModule.kt/AutoGLMModule.kt + execute virtual display acquisition/finally + 生命周期/资源泄漏 + startHeadlessSession 与 overlay Main 切换发生在外层 try 之前使父 Job 取消绕过 release`
- 状态：`fixed`
- 证据与根因：两条 execute 都先调用 `VirtualDisplayManager.startHeadlessSession()`、保存 display 状态，再以 `withContext(Dispatchers.Main)` 显示 overlay，之后才进入现有 `try/finally`。`startHeadlessSession` 在把 `currentSession` 设为新 ImageReader/display 后还会执行首帧等待 `delay(100)`；父 Job 可在该真实挂起点取消。即使 start 正常返回，随后的 `withContext(Main)` 也是可取消 dispatcher 边界。任一异常发生时，源码控制流都尚未进入 finally，故 `killTopAppOnDisplay`、`VirtualDisplayManager.release()` 与 overlay dismiss 不会执行，currentSession、ImageReader 和 shell virtual display 可持续保留；Agent 与 AutoGLM 代码结构相同。
- 涉及文件和符号：`AgentModule.execute`、`AutoGLMModule.execute`、`VirtualDisplayManager.startHeadlessSession/waitForFirstFrameLocked/release`；取消来源为 `WorkflowExecutor.stopExecution` 与 `withTimeout(maxExecutionTime)`。
- 预期不变量：只有开始尝试创建虚拟屏幕的执行才拥有并最终释放该 manager 会话；从 acquisition 开始到模块返回之间的成功、Failure、普通异常和协程取消都必须进入同一 NonCancellable release。成功时仍先尝试清理虚拟屏幕顶层应用再 destroy/close；主屏模式、Shizuku 不可用早退、display ID/尺寸变量、overlay、Agent/AutoGLM Result 与所有业务协议不变。取消发生在 display ID 返回前时可以跳过顶层应用清理，但必须释放 manager 当前会话。
- 修改前工作区核对：目标开始时无用户改动；AgentModule 只有已关闭 RH-137～RH-139 的目标 diff，AutoGLM 只有 RH-138，VirtualDisplayManager 只有 RH-140，暂存区为空，`git diff --check` 与 tracked assets 检查通过。本项不会覆盖用户改动或重开已关闭指纹。
- 修复前验证：兼容 Ruby 结构断言同时检查两个 execute：外层 try 必须早于 `startHeadlessSession`，ownership flag 必须在 acquire 前置位，finally 必须按该 flag 释放。当前命令 exit 1，并分别报告 `AgentModule.kt: try=2182, owner=nil, acquire=1309, guarded_release=nil` 与 `AutoGLMModule.kt: try=2062, owner=nil, acquire=1292, guarded_release=nil`，确认两条生产链都缺少 acquisition 级清理所有权；生产代码尚未为 RH-141 修改。
- 修改内容：Agent 与 AutoGLM 都把原有 `try/finally` 向前覆盖虚拟屏幕创建及 overlay 的 Main dispatcher 显示；在 `startHeadlessSession` 前设置局部 `ownsVirtualDisplaySession=true`。finally 只对该所有权进入原有 `NonCancellable` 清理：context 已取得正 display ID 时仍先调用 `killTopAppOnDisplay` 并记录释放阶段，无论 ID 是否返回都调用 `VirtualDisplayManager.release()`。Shizuku 权限检查仍在所有权与 try 之前早退，主屏模式永不置位；没有新增 helper、manager API、状态机、依赖或测试文件。
- 为什么不构成功能变更：虚拟屏幕、尺寸、密度、显示变量、顶层应用清理、overlay、Agent/AutoGLM 成功与 Failure、Shizuku 权限和主屏行为均保持；补丁只使父 Job 取消或普通异常也完成已经存在的内部资源释放契约。
- 修复后验证：同一兼容 Ruby 结构断言 exit 0，输出 `PASS: RH-141 ownership covers acquisition, overlay show, id-conditional app cleanup, unconditional owned release, and dismiss in both modules`；第一次恢复后重跑该脚本时仅因 shell 换行转义形成 Ruby 语法错误，纠正为等价单行脚本后通过，未执行或改变生产逻辑。固定环境 `./gradlew :app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.interaction.AgentModuleTest` `BUILD SUCCESSFUL`，JUnit XML 为 7 tests/0 failures/0 errors/0 skipped。固定环境 `./gradlew :app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL in 27s`，JUnit XML 为 146 suites/675 tests/0 failures/0 errors/0 skipped；全部 146 份 XML 的修改时间一致。`git diff --check`、暂存区与 tracked `app/src/main/assets` 检查均通过。
- 当前 diff 摘要：RH-141 只调整 `AgentModule.execute` 与 `AutoGLMModule.execute` 的现有 acquisition/show/finally 边界，并各增加一个局部 Boolean；两个文件的工作树累计 diff 还包含已关闭 RH-137～RH-139，不能用文件级 numstat单独拆分。本项没有测试、资源、依赖、公开 API 或持久格式变化。
- 风险与重新打开条件：`AgentOverlayManager.dismiss()` 对未显示的 null View 安全且自身捕获移除异常；取消发生在 start 返回 ID 前时无法执行顶层应用清理，但 manager release 会销毁已发布 session。两个并发虚拟 Agent 共用 singleton session 的产品并发语义不在本项定义，也不改变 start 失败的 -1 契约。RH-141 未使用验证驱动补救；仅在新测试失败、取消后仍残留 display/ImageReader、主屏被误释放或相关生命周期代码变化时重新打开。

### RH-142 — Agent 字符串工具参数可注入 Shell 命令

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/AgentTools.kt + launchApp/inputText shell command construction + 安全/命令注入与正确性 + 模型可控 package/text 未做 POSIX 参数引用即交给 sh -c 或交互 shell`
- 状态：`fixed`
- 证据与根因：AgentModule 与 AutoGLM 都把模型工具参数直接交给 `AgentTools.launchApp`/`inputText`。`launchApp` 只要输入含点号就跳过应用名称查找，把整段字符串当 `targetPackage`；虚拟屏幕分支在 PackageManager 校验前即执行 `am force-stop $targetPackage`，故 `com.example; <command>` 等值会被 shell 拆成额外命令。后续 `am start ... -n $component` 也未引用 PackageManager 产生的 component；合法 Java/Android 内部类名可含 `$`，会被 shell 当变量展开而破坏启动目标。虚拟屏幕 `inputText` 只把空格替换为 `%s`、把双引号加反斜杠，再放进双引号参数；`$()`、反引号及由原始反斜杠改变双引号转义奇偶性的输入仍会被 shell 展开或脱离参数边界。后端不是参数化执行：Shizuku 明确调用 `ProcessBuilder("sh", "-c", command)`，Root 则把同一 command 写入交互 `sh`。因此这些字符串不是理论日志或校验问题，而会改变实际执行命令；仓库 CoreLauncher、ShellManager、FileOperationModule、KeyEventTriggerHandler 与 ShortcutPickerSupport 已一致使用单引号加嵌入单引号转义的 POSIX 参数模式。
- 涉及文件和符号：`AgentTools.launchApp/inputText`；调用方 `AgentModule.execute`、`AutoGLMModule.execute`；执行后端 `ShellManager.execShellCommandWithResult/executeInteractiveShellCommand`、`ShizukuUserService.execWithStructuredResult`。本项只处理三处字符串参数：force-stop package、start component、virtual-display input text；固定 display ID 仍为内部 Int，不需要引用。
- 预期不变量：package、component 与经现有空格→`%s` 转换后的 text 必须各自作为一个完整字面参数到达 shell；单引号、双引号、美元展开、反引号、分号、反斜杠和换行不得被解释为 shell 语法。合法应用查找、虚拟屏幕先 stop 后 start、display flag、Activity/Java API fallback、文本空格转换、命令后端、返回字符串与 Success/Failure 判定保持不变；不新增 package 字符集规则、不改变 ShellManager 公共 API，也不把本项扩大为 shell 命令框架。
- 修改前工作区核对：2026-08-07 05:46 CST，分支/HEAD 与基线一致，目标开始时无用户改动；`AgentTools.kt` 的现有 diff 仅为已关闭 RH-135 手势 helper 与 RH-138 clipboard 取消重抛，目标三处命令仍与 HEAD 一致。暂存区为空，`git diff --check` 通过，tracked assets 无差异。
- 计划修改与验证：先新增纯 JVM shell 回归测试，要求包内 quoting 边界经真实 `sh -c`/`printf` 后逐字恢复包含引号、`$()`、反引号、分号、反斜杠和换行的 payload；生产入口缺失时必须 RED。最小实现只在 AgentTools 文件增加与仓内既有实现相同的一行 POSIX 单引号 helper，并在 force-stop package、start component 和 virtual input text 三处使用；不增加依赖或全局抽象。随后运行聚焦测试、AgentModule 聚焦测试、强制完整 app JVM 测试及三调用点静态否定/正向检查，再以真实结果更新本项。
- 修复前验证：新增 `AgentToolsTest` 后执行固定环境 `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.interaction.AgentToolsTest`；命令到达 `:app:compileDebugUnitTestKotlin`，只在测试第 14 行以 `Unresolved reference 'quoteAgentShellArgument'` 失败，其他生产、既有测试装配、Gradle 与 Android 环境没有错误。测试要求真实 `sh -c`/`printf` 逐字恢复包含单/双引号、`$()`、反引号、分号、反斜杠、换行和 `$HOME` 的同一 payload，确认共享字面参数入口尚不存在的有效 RED。
- 修改内容：在 `AgentTools.kt` 增加一行 package-internal `quoteAgentShellArgument`，复用仓内既有 POSIX 单引号加嵌入单引号转义模式；虚拟屏幕 `am force-stop` 的 package、Shell `am start -n` 的 component，以及先执行既有空格→`%s` 转换后的 `input text` 都只把对应字符串参数交给该入口。固定 display ID、命令结构、Java API fallback、Root/Shizuku 后端及其他 shell 调用未改；未增加 package 字符集规则、依赖或全局框架。
- 为什么不构成功能变更：合法 package/component/text 仍作为完全相同的一个参数送入原命令，空格仍按既有 `%s` 规则输入；补丁只阻止参数内容被 shell 重新解释成命令、展开或参数边界，不新增工具、输入、公开 API、数据格式、权限语义、交互或业务规则。
- 修复后验证：同一固定环境 AgentTools 聚焦命令成功（`BUILD SUCCESSFUL in 3s`，JUnit XML 为 1 test/0 skipped/0 failures/0 errors），真实 `sh -c` 精确恢复包含全部目标 metacharacter 与换行的 payload。固定环境 AgentModule 聚焦命令成功（`BUILD SUCCESSFUL in 1s`，XML 为 7 tests/0 skipped/0 failures/0 errors）。固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL in 27s`；147 份同秒生成的 XML 汇总为 676 tests/0 skipped/0 failures/0 errors。静态正向检查确认 helper 与三处调用精确存在，旧未引用 `am force-stop $targetPackage`、`-n $component`、双引号 text 命令及旧双引号替换均归零；`git diff --check`、暂存区与 tracked `app/src/main/assets` 检查通过。
- 当前 diff 摘要：RH-142 在 `AgentTools.kt` 新增 1 行引用 helper，把 force-stop 展开为同等的结构化调用，并只替换 start component 与 virtual text 两个参数构造；新增 24 行 `AgentToolsTest.kt`。该生产文件累计 diff 还包含已关闭 RH-135/RH-138，不能只按文件级 numstat 拆分；无资源、依赖、公开 API 或持久格式变化。
- 风险与重新打开条件：helper 只用于三个实际交给 shell 的字符串参数，不尝试解析或拒绝模型输入；若合法 package/component/text 产生回归、shell 字面量测试失败、后端改为非 POSIX shell 或相关命令构造变化，以新证据重新打开。RH-142 未使用验证驱动补救。

### RH-143 — AgentTools 再次把精确 UI 目标文本写入无条件日志

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/AgentTools.kt + clickElement/clickByOCR diagnostic logs + 可诊断性/敏感信息 + RH-137 已摘要的模型工具参数在工具层被六条日志重新展开为精确 UI 文本`
- 状态：`fixed`
- 证据与根因：Agent 的 `click_element.target` schema 明确要求模型从 XML 读取并传入“Exact text or ID”，真实 dispatch 直接调用 `agentTools.clickElement(...)`；该值可为账号、消息、验证码、联系人或其他任意界面正文。`clickElement` 在入口及无障碍失败回退各记录一次完整 target，`clickByOCR` 又在开始、命中和最终未命中各记录一次完整 target。OCR 的 find 模式无匹配时，`OCRModule.buildFindResult` 还会把同一 `targetText` 写入 `ExecutionResult.Failure.errorMessage`，AgentTools 随即完整记录该错误正文，形成第六条可达内容副本。`DebugLogger.d/i/w/e` 均无条件写 Android system log，并无视普通日志开关把相同消息加入最近 200 条 crash buffer；因此 RH-137 对模型 arguments 的摘要会被下游工具日志绕过。全仓搜索确认 `waitForElementToDisappear` 只有定义、没有生产或测试调用方，其三条 target 日志不具备实际影响证据，明确排除在本候选之外；launch package/component 属于稳定诊断标识，也不与 UI 正文混为一项。
- 涉及文件和符号：`AgentTools.clickElement/clickByOCR` 的六条 `DebugLogger` 调用；输入来源 `AgentModule.getNativeToolsSchema` 与 tool dispatch；错误正文来源 `OCRModule.buildFindResult`；日志落点 `DebugLogger.d/i/w/e/recordLog/getRecentLogsForCrash`。
- 预期不变量：无障碍查找、模糊匹配、OCR 参数/匹配/点击、坐标、返回给模型的 Success/Failure 文本与完整 target、公开工具 schema、Agent/AutoGLM 协议和所有控制流保持不变。六条后台日志继续保留入口/回退/OCR 开始/命中/失败/未命中阶段，以及 display、坐标、失败标题和文本/错误长度，但不得包含 target 或 OCR errorMessage 正文；无调用的等待函数和稳定 package/component 日志保持不变。
- 修改前工作区核对：目标开始时没有用户改动；`AgentTools.kt` 当前只有已关闭 RH-135、RH-138 与 RH-142 的本目标 diff，目标六条日志仍与基线一致。分支/HEAD 未漂移，暂存区为空，`git diff --check` 与 tracked assets 检查通过；本项不会覆盖用户改动或重新打开已关闭指纹。
- 修复前验证：六处都是同一根因下的单条日志字符串替换，没有新增分支、状态或错误路径，沿用 RH-137 的 TDD 单行例外，不为 Android logger 字面量增加生产 helper 或测试 seam。确定性静态断言同时要求六条旧 target/errorMessage 插值消失且六组安全摘要齐全；生产代码尚未修改时命令以 exit 1 失败并输出 `FAIL: AgentTools still exposes reachable UI target/error content or lacks six required summaries`，得到直接针对日志字段的有效 RED。
- 修改内容：`clickElement` 的入口与 OCR 回退日志只记录 `target.length`；`clickByOCR` 的开始、命中和未命中日志只记录 `targetText.length`，命中仍保留坐标；OCR Failure 日志只记录 `errorTitle` 与 `errorMessage.length`。六处均只替换日志字段，没有新增 helper、分支、状态、开关或错误路径。
- 为什么不构成功能变更：候选只收敛后台诊断副本；完整 target 仍原样进入无障碍文本/ID 查询、模糊匹配、OCR `target_text`、点击及返回给模型的 Success/Failure，工具 schema、Agent/AutoGLM 协议与控制流均未改变。没有调用方的 `waitForElementToDisappear` 日志和稳定 package/component 日志也保持原样。
- 修复后验证：同一确定性静态断言转为 `PASS: AgentTools logs only target/error summaries; accessibility/OCR/model-result behavior and uncalled wait logs remain intact`。固定环境聚焦 `:app:testDebugUnitTest --tests ...AgentToolsTest --tests ...AgentModuleTest` `BUILD SUCCESSFUL in 3s`；强制完整 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL in 28s`。新鲜 XML 的 147 个套件修改时间同为 `2026-08-07T06:07:58+08:00`，汇总为 676 tests/0 skipped/0 failures/0 errors，其中 AgentTools 1 项、AgentModule 7 项。`git diff --check` 通过，暂存区为空，强制 `core:buildDex` 后 tracked `app/src/main/assets` 无差异。
- 当前 diff 摘要：RH-143 在 `AgentTools.kt` 精确替换 6 条日志消息；该文件累计 diff 还包含已关闭 RH-135、RH-138 与 RH-142，不能只按文件级 numstat 拆分。没有测试、资源、依赖、公开 API、工具参数或持久格式变化。
- 风险与重新打开条件：长度摘要保留粗粒度规模以定位空/异常大 target，OCR failure title 保留失败类别；模型可见结果仍包含完整 target，这是工具反馈契约而非后台日志。RH-143 未使用验证驱动补救；仅在新测试、日志规则、相关代码变化，或精确 UI 文本再次进入无条件日志时重新打开。

### RH-144 — Agent 按键被平台拒绝后仍固定回报成功

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/AgentTools.kt + pressKey accessibility branch + 错误传播/状态一致性 + 忽略 performGlobalAction Boolean并在平台拒绝时固定返回成功`
- 状态：`fixed`
- 证据与根因：`AgentTools.pressKey` 的主屏分支取得当前无障碍 service 并映射 back/home/recents 后，调用 `service.performGlobalAction(key)` 却丢弃返回值，下一行无条件返回 `Success: 执行了按键。`。固定 JDK 对 compileSdk 36 `android.jar` 的 `javap` 输出确认签名为 `public final boolean performGlobalAction(int)`；Android 官方 [AccessibilityService API](https://developer.android.com/reference/android/accessibilityservice/AccessibilityService#performGlobalAction(int)) 将返回值定义为动作是否成功执行，并说明系统动作的当前可用性不能仅由动作 ID 推断。非 null service 也不能把该 Boolean 变为无意义：`ServiceStateBus` 只保证当前弱引用仍存在，平台仍可拒绝当前不可用动作。
- 仓内设计证据：`SendKeyEventModule.execute` 自首次提交 `7deb58ccc` 起就检查同一 `performGlobalAction` 返回值并在 false 时返回“系统未能成功执行该全局操作”；`ChatAgentNativeTooling.performKeyAction` 在提交 `13c38fae9` 中同样将 true/false 分别映射为 Success/Failed。`git blame` 证明 AgentTools 的无条件成功从 `25ab2608` 首次引入至今，没有后续把“已派发调用”定义为成功的迁移或测试。
- 实际影响与调用链：AgentModule 的 `press_key` tool 直接把该 String 写成下一轮 LLM 的 `role=tool` content。RH-149 的后续完整调用链扫描纠正了本项原账本对 AutoGLM 的描述：Back/Home 虽调用同一 String API，但当前调用方丢弃返回值，并在消息历史中另写固定成功文案；RH-144 已正确修复 callee 的结果契约，AutoGLM 未接线的独立 caller 根因另按 RH-149 处理。全仓精确字符串搜索确认既有成功文案只有该生产返回点，没有要求 false 也必须保持成功的消费者或测试。
- 涉及文件和符号：`AgentTools.pressKey`；调用方 `AgentModule.execute` 的 `press_key` dispatch 与 `AutoGLMModule.execute` 的 Back/Home；同类正确实现 `SendKeyEventModule.execute`、`ChatAgentNativeTooling.performKeyAction`；服务引用边界 `ServiceStateBus.getAccessibilityService`。
- 预期不变量：主屏无障碍动作返回 true 时必须继续返回精确既有文案 `Success: 执行了按键。`；返回 false 时必须返回明确 Failed 文案，不能伪报成功。back/home/recents 映射、未知 key/服务未运行错误、虚拟屏幕 Shell 分支、Agent/AutoGLM tool schema/dispatch、公开 API 与工作流数据格式均不变；不新增重试、Shell fallback、可用动作探测或产品规则。
- 修改前工作区核对：目标开始时无用户改动；当前 `AgentTools.kt` 的 diff 仅含已关闭 RH-135/RH-138/RH-142/RH-143，`pressKey` 主屏分支仍与 HEAD 一致；`AgentToolsTest.kt` 仅有 RH-142 的 shell quoting 测试。分支/HEAD 未漂移，暂存区为空，`git diff --check` 与 tracked assets 检查通过，本项不会覆盖用户或已关闭修改。
- 计划修改与验证：先在现有 `AgentToolsTest` 为包内结果映射增加两项纯 JVM 测试，分别固定 true 的精确成功文案和 false 的明确失败文案；生产入口缺失时聚焦命令必须以 unresolved reference RED。最小实现只新增一个 Boolean→String 边界并让主屏分支直接返回其对 `performGlobalAction` 结果的映射，不引入 Android mock、Robolectric、依赖或额外控制流。GREEN 后运行 AgentTools 聚焦、AgentTools+AgentModule 联合、固定环境强制完整 app JVM 测试，并静态确认 Boolean 已被消费且其余分支/调用不变。
- 修复前验证：在现有 `AgentToolsTest` 加入 true/false 两项结果契约后，固定环境执行 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.interaction.AgentToolsTest`；命令到达 `:app:compileDebugUnitTestKotlin`，仅在测试第 10、15 行以 `Unresolved reference 'agentGlobalActionResult'` 失败，生产代码、既有测试装配、Gradle 与 Android 环境没有其他错误。确认结果映射入口尚不存在的有效 RED，生产代码仍未为 RH-144 修改。
- 修改内容：新增包内 `agentGlobalActionResult`，只把 true 映射为既有 `Success: 执行了按键。`、false 映射为 `Failed: 无法执行按键。`；`pressKey` 主屏分支把 `service.performGlobalAction(key)` 的真实返回值直接交给该入口。虚拟屏幕 Shell 分支、三种 key 映射、两条既有错误分支及调用方均未改。
- 修复后验证：同一固定环境 AgentTools 聚焦命令成功（`BUILD SUCCESSFUL in 3s`）；AgentTools 与 AgentModule 联合聚焦命令成功。固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL in 28s`；147 份 XML 修改时间同为 `2026-08-07 06:42:42 +0800`，汇总为 678 tests/0 skipped/0 failures/0 errors，其中 AgentTools 三项包含 true/false 映射与既有 shell quoting。十项确定性结构断言全部 PASS：Boolean 精确消费一次、旧丢弃调用归零，主屏/虚拟屏幕映射与错误/成功文案、AgentModule/AutoGLM 调用保持。`git diff --check` 通过，暂存区为空，强制 `core:buildDex` 后 tracked `app/src/main/assets` 无差异。
- 为什么不构成功能变更：只让已有成功/失败反馈反映平台 API 的真实执行结果；成功动作、按键集合、工具协议、界面流程、权限与业务规则不变，不新增按键能力、重试或回退行为。
- 当前 diff 摘要：RH-144 在 `AgentTools.kt` 新增 2 行结果映射并以 1 行真实返回替换丢弃 Boolean 加固定成功的 2 行；现有未跟踪 `AgentToolsTest.kt` 在 RH-142 测试基础上新增两项结果测试。该生产文件累计 diff 还包含已关闭 RH-135/RH-138/RH-142/RH-143，不能按文件级 numstat拆分；无资源、依赖、公开 API 或持久格式变化。
- 风险与重新打开条件：Failed 文案会作为 Agent 反馈参与下一步规划，这是纠正错误状态所需结果；不为 false 新增 Shell fallback 或动作可用性产品策略。RH-144 未使用验证驱动补救；仅在新测试失败、平台返回契约或相关调用代码变化，或 false 仍被观察为成功反馈时重新打开。

### RH-145 — 旧 Shell 字符串 API 不再保证失败前缀

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/services/ShellManager.kt + execShellCommand legacy output + 错误传播/状态一致性 + 结构化 success=false 的 Shizuku 输出未规范为文档承诺的 Error: 前缀`
- 状态：`fixed`
- 证据与根因：`ShellManager.execShellCommand` 的公开 KDoc 明确承诺返回命令输出或“以 `Error:` 开头的错误信息”，但提交 `f92b01bbf` 引入 `ShellCommandResult` 后把实现改成直接返回 `.output`，没有同步维持旧字符串兼容层。Root 后端失败仍输出 `Error: ...`；Shizuku 用户服务的非零退出输出 `Error (code n): ...`，`SecurityException` 输出 `Permission denied: ...`，其他异常输出 `Exception: ...`，三者都带 `success=false` 却不满足旧契约。`executeShizukuCommand` 将 Bundle 的 output/success 原样装入结构化结果，因此这些值可直接到达旧 API。
- 实际影响与调用关系：全仓生产代码有 29 个文件、92 个 `execShellCommand` 调用；`AgentTools.kt` 的 16 条动作结果路径依赖 `!result.startsWith("Error")`，因此会捕获 Shizuku 非零退出却漏掉 service permission/exception 失败。另有 ShellManager 自身、PermissionManager、Wake/Launch/MobileData、AppUserSupport 等调用方精确依赖 `Error:` 前缀，连 Shizuku 非零退出也会被误判。RH-136 只把 `BaseAppShortcutModule` 一条调用链改用结构化 API；本项是不同符号与新发现的共享兼容根因，不重新打开该指纹。
- 涉及文件和符号：`ShellManager.execShellCommand/execShellCommandWithResult/ShellCommandResult`；后端 `executeInteractiveShellCommand`、`executeShizukuCommand`、`ShizukuUserService.execWithStructuredResult`；当前扫描调用方 `AgentTools`，以及全仓依赖旧前缀的生产调用点。计划测试文件为现有 `ShellManagerProcessTest.kt`。
- 预期不变量：`success=true` 的 output 必须逐字保留，即使内容本身以 `Error` 开头；`success=false` 的旧字符串结果必须稳定以精确 `Error:` 开头。已经规范的 `Error: ...` 保持原样，Shizuku 的 `Error (code n): ...` 只规范为 `Error: (code n): ...`，其他失败保留完整原详情并加兼容前缀。`execShellCommandWithResult` 的 output、exitCode、success，Root/Shizuku Bundle/AIDL、命令、权限模式、调用方控制流和所有成功结果均不变。
- 修改前工作区核对：目标开始时没有用户改动；`ShellManager.kt` 当前只有已关闭 RH-022/RH-023 的本目标并发排流修改，`ShellManagerProcessTest.kt` 只有对应两项测试。2026-08-07 07:05 CST 确认分支/HEAD 未漂移，暂存区为空，`git diff --check` 与 tracked assets 检查通过；本项不会覆盖用户修改或重开已关闭实现。
- 计划修改与验证：先在现有 JVM 测试中为一个包内旧输出边界固定四类行为：成功原样、已规范失败原样、Shizuku 非零退出规范化、permission/exception 失败加前缀；生产入口缺失时聚焦测试必须以 unresolved reference RED。最小生产补丁只让 `execShellCommand` 将现有结构化结果交给该边界，不改 92 个调用点或结构化 API。GREEN 后运行 ShellManager 聚焦测试、固定环境强制完整 app JVM 测试，并静态确认 KDoc/旧调用方前缀、结构化后端输出和 AIDL 字段均保持。
- 修复前验证：在现有 `ShellManagerProcessTest` 增加三项兼容契约（其中 Shizuku 用例覆盖非零退出、permission 与 exception 三类失败）后，固定环境聚焦命令到达 `:app:compileDebugUnitTestKotlin` 并失败；只有五处 `legacyShellCommandOutput` unresolved reference，生产代码、既有两项真实进程测试、Gradle 与 Android 环境没有其他错误，确认旧输出规范化边界尚不存在的有效 RED。生产代码尚未为 RH-145 修改。
- 修改内容：新增包内 `legacyShellCommandOutput`，优先按结构化 `success` 保留全部成功 output；失败时已是 `Error:` 的值原样返回，`Error (code n)` 只插入兼容冒号，其他失败只增加 `Error: ` 前缀。旧 `execShellCommand` 将现有结构化结果交给该边界；`execShellCommandWithResult`、Root/Shizuku 后端、Bundle/AIDL 和全部调用点未改。
- 为什么不构成功能变更：旧 API 已经公开承诺统一失败前缀，现有调用方也把它作为成功/失败协议；补丁只恢复该兼容契约，不改变命令能力、权限、错误详情、结构化 API、公开数据格式、交互或业务规则。
- 修复后验证：同一固定环境聚焦 `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest --tests com.chaomixian.vflow.services.ShellManagerProcessTest` 成功（5 tests/0 failures/0 errors/0 skipped），覆盖成功 stdout、Root 规范失败、Shizuku 非零退出/权限拒绝/service 异常及 RH-022/RH-023 的两类 1 MiB stderr 真实进程。固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL in 26s`；147 份 XML 修改时间同为 `2026-08-07T07:08:43+08:00`，汇总为 681 tests/0 failures/0 errors/0 skipped。
- 静态与工作区验证：KDoc 的精确 `Error:` 契约和旧入口对新边界的唯一调用保持；Shizuku 的 output/exitCode/success 三个 Bundle 字段仍原样传递，29 个生产文件/92 个 `execShellCommand` 调用数未变。`git diff --check` 通过，暂存区为空，tracked `app/src/main/assets` 无差异；工作区仍为 97 个 tracked 修改与 59 个未跟踪文件，全部属于本目标。
- 当前 diff 摘要：RH-145 在已有 RH-022/RH-023 修改的 `ShellManager.kt` 增加 5 行兼容映射并只替换旧入口 1 行；现有未跟踪 `ShellManagerProcessTest.kt` 新增三项兼容测试。没有依赖、资源、公开结构化 API、命令、Bundle/AIDL 或持久格式变化。
- 风险与重新打开条件：任意成功 stdout 仍会逐字返回，故旧前缀 API 对“成功命令主动输出 Error...”的固有歧义不会在本项重写；需要彻底消除该歧义的调用方可在出现真实误判证据时单独迁移结构化 API。空 output 的结构化失败当前没有生产后端，兼容层会返回 `Error: `；只有新后端样本、测试失败或相关契约代码变化时重新打开。RH-145 未使用验证驱动补救。

### RH-146 — 当前界面 Shell 探测吞掉父协程取消

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/AgentUtils.kt + getCurrentUIInfo Shell fallback + 取消/可诊断性 + broad Exception 捕获 suspend Shell 的 CancellationException 并继续无障碍回退`
- 状态：`fixed`
- 证据与根因：`getCurrentUIInfo` 为 suspend API，优先调用同为 suspend 的 `ShellManager.execShellCommand`，却在该完整调用外使用 `catch (Exception)` 并统一记录“Shell fetch activity failed”后继续无障碍回退。`ShellManager.execShellCommandWithResult` 明确以 `withContext(Dispatchers.IO)` 执行，Shizuku 分支又单独捕获并原样重抛 coroutine `CancellationException`；锁定 coroutines 1.10.2 的 `javap` 输出确认 `JobCancellationException` 与 `TimeoutCancellationException` 都继承 `java.util.concurrent.CancellationException`，后者属于 `Exception`，因此当前 catch 会真实捕获 WorkflowExecutor 的手动停止和 `withTimeout` 信号。提交 `cdc70f2e` 引入该 catch 的目的只是“Shell 失败时回退 Accessibility”，没有把生命周期取消定义为探测失败；同包 RH-138 已有 `rethrowAgentCancellation` 及 identity/普通异常 JVM 测试，确立了 Agent suspend 边界的现有模式。
- 实际影响与调用链：`AutoGLMModule.execute` 在 WorkflowExecutor 注册的执行 Job 内每轮依次调用 `captureScreen`、`getCurrentUIInfo`，再同步读取无障碍窗口、构造界面文本/JSON 并准备下一次 LLM 请求。父 Job 若在 Shell probe 挂起时取消，当前实现会先写一条伪 Shell failure warning、在已取消执行上继续访问 UI 和构造请求，直到下一个 suspend 边界才再次观察取消；这延迟停止、制造误导诊断并让已结束任务继续触碰界面状态。Chat 调用方另有 `catch(Throwable)`，须在其文件批次独立分类，不能否定 AutoGLM 的真实受影响路径，也不能在本项顺手修改。
- 涉及文件和符号：`AgentUtils.getCurrentUIInfo`；被调 suspend 边界 `ShellManager.execShellCommand/execShellCommandWithResult/executeShizukuCommand`；生产调用方 `AutoGLMModule.execute` 与 `ChatAgentNativeTooling.resolveCurrentUi`；执行终态边界 `WorkflowExecutor.execute/executeWorkflowInternal`；复用模式 `AgentModule.kt::rethrowAgentCancellation` 及 `AgentModuleTest`。
- 预期不变量：父 Job 停止或最大执行时间产生的 coroutine CancellationException 必须在任何 fallback 日志、无障碍读取和后续请求构造之前原样传播；普通 Shell/解析 Exception 继续记录同一 warning 并回退到当前 display 的 AccessibilityService 包名，成功 Shell 解析与最终 `Unknown UI` 完全不变。不得修改 Shell 命令、正则、display 规则、Chat 调用方、公开 API、错误文案或产品流程。
- 修改前工作区核对：目标开始时无用户改动；2026-08-07 07:27 CST，`AgentUtils.kt` 与对应测试路径均无用户或本目标 diff，分支/HEAD 未漂移，暂存区为空，`git diff --check` 与 tracked assets 检查通过。当前工作区其余修改全部已由 RH-001～RH-145 落账。
- 计划修改与验证：不为 Android Context/Shell singleton 增加注入接口、Robolectric 或重复 helper；先用一次性确定性结构回归断言锁定 `getCurrentUIInfo` 的 catch 必须在 warning 前调用既有 `rethrowAgentCancellation(e)`，旧源码应先 RED，同时运行既有 JVM 行为测试证明 helper 对取消 identity/普通异常的真实语义。最小生产补丁只在该 catch 增加一行现有门控。GREEN 后运行同一结构断言、`AgentModuleTest` 聚焦测试和固定环境强制完整 app JVM 测试，并复核 Shell/Accessibility/AutoGLM 调用不变量、`git diff --check`、暂存区及 tracked assets。
- 修改内容：只在 `getCurrentUIInfo` 的现有 `catch (e: Exception)` 中、原 warning 之前调用同包既有 `rethrowAgentCancellation(e)`；没有新增 helper、测试文件、依赖、分支体系或日志。
- 为什么不构成功能变更：普通 Shell/解析 Exception、warning、AccessibilityService fallback、Shell 命令/正则、display 选择、成功 UI 字符串与最终 `Unknown UI` 完全不变；唯一变化是执行器已经定义为结构化终止信号的协程取消不再被伪装成 probe failure。
- 修复前验证：一次性 Ruby 结构断言在旧源码以 exit 1 失败并输出 `FAIL: cancellation gate is missing or follows fallback logging`；随后固定环境 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.interaction.AgentModuleTest` 成功且 test task 实际执行，证明复用 helper 已有的取消 identity、普通异常和 overlay 停止行为契约均为绿灯，而目标 catch 尚未接入门控。
- 修复后验证：同一结构断言 exit 0，输出 `PASS: cancellation gate precedes fallback logging`；固定环境同一 `AgentModuleTest` 聚焦命令成功，`:app:compileDebugKotlin` 与 test task 均实际执行。随后固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL in 26s`，新鲜 XML 汇总为 147 suites/681 tests/0 failures/0 errors/0 skipped。静态不变量确认 Shell probe、取消门控、warning、Accessibility fallback 与 `Unknown UI` 均保留；`git diff --check`、暂存区和 tracked `app/src/main/assets` 检查通过。
- 当前 diff 摘要：`AgentUtils.kt` 精确 1 行增加/0 行删除，只接入既有取消门控；没有测试、资源、依赖、公开 API 或持久格式变化。
- 风险与重新打开条件：RH-146 未使用验证驱动补救。仅在取消仍进入 warning/fallback、普通异常不再回退、新测试失败或相关 catch/Shell 调用发生变化时重新打开；`ChatAgentNativeTooling` 的 `catch(Throwable)` 必须在其自身文件批次独立分类，不能借本项扩大。

### RH-147 — JPEG 编码失败仍发布截图且 URI Bitmap 异常路径不回收

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/AgentUtils.kt + bitmapToScreenshotResult/imageUriToBase64 JPEG encoding transaction + 错误传播/状态一致性/资源所有权 + 两条 Bitmap.compress Boolean 被忽略并发布空或部分截图，URI 解码 Bitmap 在编码及后续处理异常前缺少 finally 回收`
- 状态：`fixed`
- 证据与根因：两条路径都调用 Android `Bitmap.compress(JPEG, 90, ByteArrayOutputStream)`，随后不检查返回的 Boolean 就把当前字节编码为 Base64；`bitmapToScreenshotResult` 还把同一字节写入新的 `.jpg` 并返回非空 path/base64/width/height。RH-106 已按 Android 公开契约、AOSP `Bitmap.compress/nativeCompress` 与 Java output adapter 的写失败路径证明：只有 true 才表示编码成功，底层输出异常可被 adapter 转成 false 而不是抛回 Kotlin，false 时输出可为空或部分内容。当前因此会把无效 JPEG 当作有效截图发布。
- 可达调用与实际影响：虚拟屏幕 `VirtualDisplayManager.captureCurrentFrame()` 返回本模块拥有的全尺寸 ARGB Bitmap，`AgentUtils.captureScreen` 在非空时立即调用 `bitmapToScreenshotResult`；Agent/AutoGLM 将非空 base64 作为 `data:image/jpeg;base64,...` 发给模型，AgentTools OCR 和 Chat 又消费非空 path。主屏及 Shell 虚拟截图都经 `imageUriToBase64`，Agent 只在 base64 为 null 时追加截图失败提示，AutoGLM 只在 null 时省略图像。故 false 不是无调用场景的理论分支，而会发布不可解码模型输入；虚拟路径还会把无效 `.jpg` 交给 OCR/Chat。
- 历史与失败语义：提交 `2246bcea` 把虚拟内存帧从纯 Base64 转为 `bitmapToScreenshotResult` 文件事务时，只保留 `bitmap == null` 进入既有 Shell fallback；非空 Bitmap 的文件写入、Base64 或其他处理异常从该提交起就直接传播。`WorkflowExecutor` 在模块边界把普通 Exception 映射为现有 Failure/错误策略；因此 compress=false 应像同一事务的文件写失败一样终止发布，而不是新造 Shell fallback 或空结果。主屏 `imageUriToBase64` 自引入起已有外层 catch→`Triple(null,0,0)`，在其中把 false 提升为异常会自然进入现有截图降级语义。
- Bitmap 所有权：`bitmapToScreenshotResult` 已以 `finally` 回收 `captureCurrentFrame` 的自有 Bitmap；`imageUriToBase64` 则拥有 `BitmapFactory.decodeStream` 结果，却只在 compress、Base64、尺寸读取全部正常后调用 `recycle()`。一旦 compress=false 被正确提升为异常，或后续编码/尺寸访问抛异常，外层 catch 会返回 null 但跳过该全尺寸 Bitmap 的显式回收；Agent/AutoGLM 循环可反复分配同类截图直到 GC。本候选需要在同一 URI 事务用 `finally` 完成既有所有权，不能只增加 Boolean 检查而制造新泄漏路径。
- 预期不变量：JPEG compress=true 时字节、quality、Base64、文件名/path、尺寸和结果完全不变；false 时不得发布 Base64、文件结果或尺寸。虚拟内存帧的 false 与既有文件写异常一致向模块边界传播，并由现有 `finally` 回收输入 Bitmap；URI 路径的 false 进入现有 catch，返回 `Triple(null,0,0)`，且 decode 得到的 Bitmap 在成功与任意异常后都回收。`bitmap == null` 的 Shell fallback、主屏/virtual 选择、Agent/AutoGLM/OCR/Chat 协议、公开 API、图片格式与业务流程不变。
- 修改前工作区核对：2026-08-07 07:57 CST，分支/HEAD 与基线一致，目标开始时无用户改动；`AgentUtils.kt` 当前只有已关闭 RH-146 的一行取消门控 diff，interaction 测试目录没有 AgentUtils 专用测试。98 个 tracked 修改与 59 个未跟踪文件均属本目标，暂存区为空，`git diff --check` 与 tracked assets 检查通过；RH-147 尚未修改生产或测试代码。
- 修改内容：新增包内 `requireSuccessfulAgentScreenshotCompression`，以标准 `check` 把 false 提升为精确的“JPEG 图像编码失败”异常；`bitmapToScreenshotResult` 与 `imageUriToBase64` 的两个原 compress 调用都消费该 Boolean。URI 解码 Bitmap 的编码、Base64 与尺寸读取进入 `try`，现有 `recycle()` 移到 `finally`；虚拟帧原有 outer `finally` 保持。没有新增 encoder 接口、Robolectric、跨 package 抽象、重试、fallback 或成功日志。
- 为什么不构成功能变更：compress=true 时 quality、字节、Base64、文件名/path、尺寸、Agent/AutoGLM/OCR/Chat 输入完全不变；false 只进入同一事务已有的失败语义，不能再把无效 JPEG 伪装为成功。URI Bitmap 是本方法解码并拥有的内部对象，事务结束时回收不改变任何可见结果。
- 修复前验证：新增 `AgentUtilsTest` 两项契约后，固定环境聚焦命令到达 `:app:compileDebugUnitTestKotlin`，只在测试第 11、17 行以 `requireSuccessfulAgentScreenshotCompression` unresolved reference 失败；生产、既有测试、Gradle 与 Android 环境没有其他错误，得到有效 RED。独立 Ruby 结构断言随后以 exit 1 输出 `FAIL: wrapped_jpeg_compressions=0, uri_bitmap_finally=false`，精确证明两条生产 compress 都未消费结果，URI 所有权也未进入 finally。生产代码仍未为 RH-147 修改。
- 诊断考虑：URI 路径已有“图片处理失败”异常日志；虚拟内存路径的普通异常会由 WorkflowExecutor 现有模块异常日志记录，精确的 JPEG 阶段消息可进入该边界。新增每帧成功日志会产生高密度噪声且无额外定位收益，故不增加日志或开关。
- 修复后验证：固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.interaction.AgentUtilsTest` 成功，XML 为 2 tests/0 failures/0 errors/0 skipped。`AgentUtilsTest`、`AgentModuleTest`、`AgentToolsTest`、`ChatAgentToolingTest` 联合聚焦新鲜执行成功，合计 41 tests/0 failures/0 errors/0 skipped。确定性结构断言输出 `PASS: both JPEG results are gated and the URI bitmap is recycled in finally`；恢复期间两版过窄 regex 因在方法内层 `return` 处截断而误报 `uri_bitmap_finally=false`，改用方法边界解析后通过，生产实现未因此补救或改变。固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL in 28s`，XML 汇总为 148 suites/683 tests/0 failures/0 errors/0 skipped；`git diff --check`、暂存区和 tracked `app/src/main/assets` 检查均通过。
- 当前 diff 摘要：`AgentUtils.kt` 增加 4 行门控、包装两条 compress，并把 URI 处理改为同一 `try/finally` 所有权；新增 23 行 `AgentUtilsTest.kt`。该生产文件累计还包含已关闭 RH-146 的一行取消门控。无资源、依赖、公开 API、图片格式或持久数据变化。
- 风险与重新打开条件：helper 只服务本文件两条 JPEG 路径，不复用 file package 的 PNG 专用边界。RH-147 未使用验证驱动生产补救；仅在新测试失败、Android compress 契约变化、false 仍发布结果、合法 JPEG 被拒或 Bitmap 所有权代码变化时重新打开。

### RH-148 — AutoGLM 把模型正文、动作参数和远端错误正文复制到诊断与通知

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/AutoGLMModule.kt + execute/callLLM diagnostic and progress fields + 可诊断性/敏感信息 + 完整 LLM content、answer/动作参数与错误 response body 无条件进入 system/crash logs，raw answer 还经进度进入执行历史和通知`
- 状态：`fixed`
- 证据与根因：AutoGLM 的协议明确允许 `Type(text=...)`、`Note(message=...)`、`Call_API(instruction=...)`、`Take_over(message=...)` 与 `finish(message=...)` 携带任意字符串。`execute` 当前完整记录模型 `content`、正则回退后的 `answer`、常规 `answer`、Note message、Call_API instruction 以及连续格式错误前的完整 `content`；`callLLM` 的非成功分支还记录完整 response body。`DebugLogger.d/i/w/e` 无条件写 Android system log，且 `recordLog` 无论普通日志开关都把同一消息加入最近 200 条 crash buffer。常规 `answer` 还以 `ProgressUpdate("指令: $answer")` 交给 `WorkflowExecutor`；该消费者再次写全局/实例详细日志并把原消息直接交给 `ExecutionNotificationManager`，后者在新旧通知路径均作为 `setContentText` 显示。因此模型生成的输入文本、子任务、接管/完成文案或其他动作参数会被复制到系统日志、崩溃缓冲、持久执行详情和通知。RH-137 已对 AgentModule 的同类模型正文/工具参数/错误正文确立摘要模式，RH-143 又证明下游工具不能重新展开同类内容；本项是 AutoGLM 独立文件和进度消费者的新证据，不重新打开已关闭指纹。
- 涉及文件和符号：`AutoGLMModule.execute` 的模型响应、fallback、progress、answer、Note、Call_API 与无指令日志，`AutoGLMModule.callLLM` 的 HTTP 非成功日志；消费链 `WorkflowExecutor.executeWorkflowInternal`、全局 `DebugLogger.recordLog/getRecentLogsForCrash` 与 `ExecutionNotificationManager.updateState/buildLegacyNotification`。`AgentUtils.getCurrentUIInfo` 只返回 package/activity 或 package 标识，当前 `Context` 日志保留为稳定目标诊断；overlay 中的 think/Take_over 和最终 `ExecutionResult.Failure` 正文属于既有用户可见行为，明确排除。
- 预期不变量：LLM 请求、完整模型消息历史、tag/command 解析、动作参数、AgentTools 调用、overlay think/接管内容、最终失败正文、Success/Failure、重试、取消和公开协议完全不变。后台日志只保留模型/answer/body 字符数、动作名、Note/Call_API 参数长度与 HTTP status/message；动作进度继续显示当前执行阶段和 `actionName`，但不得携带完整 answer/参数。界面 package/activity Context 日志保持不变。
- 修改前工作区核对：目标开始时没有用户改动；2026-08-07 08:57 CST，`AutoGLMModule.kt` 只有已关闭 RH-138/RH-141 的本目标 diff，本候选涉及的八条日志/进度与 HEAD 一致。当前 98 个 tracked 修改和 60 个未跟踪文件均属本目标，暂存区为空，`git diff --check` 与 tracked `app/src/main/assets` 检查通过；本项不会覆盖已关闭修改。
- 修改内容：模型 content、正则回退 answer、无有效指令 content、Note message、Call_API instruction 与 HTTP 错误 body 分别改为字符数摘要，HTTP 仍保留 code/message；常规 answer 先通过原有 `parseCommand(answer)` 得到 actionName，再把进度改为 `执行: <actionName>`、诊断改为动作名加 answer 长度。没有新增 helper、分支、状态、开关或错误路径，解析结果继续由同一个 `command` 供后续工具 dispatch 使用。
- 为什么不构成功能变更：完整模型响应与动作参数仍原样进入消息历史、解析器、AgentTools、overlay think/接管和最终用户可见 Failure；只收敛后台日志、执行详情与通知中的诊断副本。请求、解析、工具、结果、取消、公开 API、数据格式、权限和业务规则均不变。
- 修复前验证：确定性结构 RED 同时检查八条旧内容字段与八条安全替代；旧源码输出 `unsafe_remaining=8/8`、`safe_missing=8/8` 并按预期失败，证明检查直接覆盖目标字段而非 Gradle/环境问题。生产代码在该 RED 前尚未修改。
- 修复后结构验证：同一检查输出 `unsafe_remaining=0/8`、`safe_missing=0/8`、`invariant_missing=0/6`，并确认 `parseCommand(answer)` 严格先于 `ProgressUpdate("执行: $actionName")`；最终输出 `PASS: AutoGLM diagnostics and progress expose only summaries/action names; user-visible and target-ID behavior remains`。保留项包括 package/activity Context、overlay think、Take_over 接管、最终 `AI 最后回复: $content`、command/actionName 解析。
- 聚焦验证：固定环境执行 `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.interaction.AgentModuleTest --tests com.chaomixian.vflow.core.workflow.module.interaction.AgentToolsTest --tests com.chaomixian.vflow.core.workflow.module.interaction.AgentUtilsTest`，`BUILD SUCCESSFUL in 3s`；32 个任务中 4 个实际执行、28 个 up-to-date，生产 Kotlin 编译与 test task 均执行，仅重报 AutoGLM 基线已有的 display API deprecated warning。
- 完整验证：固定环境执行 `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest --rerun-tasks`，32 个 Gradle task 全部实际执行并 `BUILD SUCCESSFUL in 27s`。新鲜 JUnit XML 汇总为 148 suites/683 tests/0 failures/0 errors/0 skipped，148 份结果修改时间同为 `2026-08-07 09:00:27 +0800`。上下文恢复后再次读取全部 XML并得到相同计数。
- 工作区验证：上下文恢复后再次确认分支 `ai/repository-health`、HEAD `632f060f6aeae0b0bda9953618ef860e5f6122bf`、98 个 tracked 修改/60 个未跟踪文件均属本目标；`git diff --check` 通过，暂存区为空，强制 `core:buildDex` 后 tracked `app/src/main/assets` 无差异。AutoGLM 文件累计 numstat 为 38/34，同时包含已关闭 RH-138/RH-141；人工复核累计 diff 只包含这三项既定区域。
- 当前 diff 摘要：RH-148 只替换七条日志、一条进度，并把已经存在的 command/actionName 两行前移到进度前；没有新增测试文件、资源、依赖、公开 API 或持久格式变化。
- 风险与重新打开条件：动作名与 HTTP status/message 仍是定位阶段的稳定标识，长度只暴露粗粒度规模；RH-148 未使用验证驱动补救。仅在完整内容重新进入无条件日志/通知、解析/工具行为变化、新测试失败或相关代码变化时重新打开。

### RH-149 — AutoGLM 把真实动作失败固定写回为成功

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/AutoGLMModule.kt + execute action dispatch/actionFeedback history + 错误传播/状态一致性 + AgentTools 真实结果与无效参数反馈被丢弃且写回模型固定为成功`
- 状态：`fixed`
- 证据与根因：`execute` 每轮先把 `actionFeedback` 初始化为 `Action '<action>' executed.`；Tap、Type/Type_Name、Launch、Double Tap、Long Press、Back、Home 与 Wait 都调用返回 `String` 的 AgentTools API，却丢弃该返回值。Swipe 虽会把 `agentTools.swipe(...)` 或非法数字坐标的 `Failed: Invalid swipe coordinates.` 写入 `actionFeedback`，Note/Call_API/Interact/Take_over 也写入各自反馈，但循环末尾完全不读取该变量，而是无条件向模型 history 追加另一条固定 `Action '<action>' executed.`。Tap/Swipe/Double Tap/Long Press 的列表形状缺失、元素非 Number、未知 action 等未实际派发分支同样继承固定成功。结果是 AgentTools 已计算的 `Success:`/`Failed:`/`Error:`、RH-144 新接通的 `performGlobalAction=false` 以及显式 Swipe 失败全部在调用边界丢失。
- 设计与历史证据：同文件引入提交 `7c5b7459` 已创建 `actionFeedback` 并为 Note/Call_API/Interact/Take_over 赋值，后续 `2e395e12 fix(AutoGLM): 修复Swipe指令` 又明确把 swipe 返回值和非法坐标失败赋给该变量，但两个提交都遗留固定 history 写入，证明这是未完成接线而不是“只凭截图判断成功”的设计。AutoGLM prompt 要求模型在下一动作前检查前一动作是否生效；下一帧截图无法表达平台同步拒绝、输入法/启动失败等所有动作结果。相邻 `AgentModule.execute` 已把每个 `toolResult` 原样追加为 `role=tool` 消息，提供同仓正确反馈模式。
- 涉及文件和符号：`AutoGLMModule.execute` 的 `actionFeedback`、Tap/Type/Launch/Swipe/Double Tap/Long Press/Back/Home/Wait dispatch 与 `messages.put`；结果生产方 `AgentTools.clickPoint/inputText/launchApp/swipe/doubleTap/longPress/pressKey/wait`；正确参考 `AgentModule.execute` 的 `toolResult` history。
- 实际影响：模型收到与真实平台结果相反的成功历史后会基于未发生的点击、按键、启动、输入或等待继续规划；失败动作既不会触发重试/适配，也会污染后续对话上下文。该偏差在 Back/Home 的平台拒绝、Shell/IME/手势错误和 Swipe 显式失败路径均可由确定性调用关系到达，不依赖猜测远端模型行为。
- 预期不变量：每个已派发 AgentTools 动作的返回字符串必须原样作为下一轮 history 反馈；现有 Note/Call_API/Interact/Take_over 自定义反馈保持不变；参数形状或 action 无效、因而没有实际执行时必须写入明确的 `Failed: Action '<action>' was not executed.`，不得伪报成功。动作解析、坐标换算、调用顺序、`role=user` 历史格式、prompt、截图、overlay、finish 结果、公开参数与产品流程不变；本项不新增重试、参数范围、工具或日志。
- 修改前工作区核对：2026-08-07 09:48 CST，目标开始时没有用户改动；当前 98 个 tracked 修改和 60 个未跟踪文件均属本目标，暂存区为空，`git diff --check` 与 tracked `app/src/main/assets` 检查通过。`AutoGLMModule.kt` 当前 diff 只有已关闭 RH-138/RH-141/RH-148，动作 dispatch、`actionFeedback` 与固定 history 行仍与基线一致；本项尚未修改生产或测试代码。
- 计划修改与验证：先新增同包 `AutoGLMModuleTest`，通过计划中的最终反馈选择入口约束真实 `Failed:` 结果逐字保留、未执行 null 结果生成明确 failure；生产入口缺失时必须先以 unresolved reference RED。最小实现将 `actionFeedback` 改为 nullable，把上述九类 AgentTools 调用返回值赋入它，保留四条现有自定义反馈，并让唯一 history 写入调用该选择入口；不抽取 dispatcher、不增加 Android mock或新测试依赖。修复后先跑聚焦测试，再跑 Agent/AgentTools/AgentUtils/AutoGLM 联合测试和强制完整 app JVM 测试，并做 dispatch/固定成功文案的确定性静态检查。
- 修复前验证：新增 `AutoGLMModuleTest` 两项纯 JVM 契约后，固定环境执行 `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.interaction.AutoGLMModuleTest`；命令到达 `:app:compileDebugUnitTestKotlin`，只在测试第 12、20 行以 `Unresolved reference 'resolveAutoGlmActionFeedback'` 失败，生产代码、既有测试装配、Gradle 与 Android 环境没有其他错误。确认最终反馈选择入口尚不存在的有效 RED，生产代码仍未为 RH-149 修改。
- 修改内容：新增两行包内 `resolveAutoGlmActionFeedback`，非空工具/自定义结果逐字返回，只有 null 才生成 `Failed: Action '<action>' was not executed.`；`actionFeedback` 改为 nullable，Tap、Type/Type_Name、Launch、Swipe、Double Tap、Long Press、Back、Home、Wait 九类 AgentTools 调用均保存真实返回值，原有 Swipe 无效坐标与四条自定义反馈保持，唯一 history 写入改为调用该选择入口。没有抽取 dispatcher、增加重试、修改工具参数或新增依赖。
- 为什么不构成功能变更：动作、参数、调用时机和模型交互轮次全部已存在；候选只让内部反馈反映既有工具 API 的真实结果，并把“未调用”从错误成功改为失败，不增加或删除任何产品能力、公开 API、数据格式、权限语义或业务规则。
- 修复后验证：固定环境强制聚焦 `AutoGLMModuleTest` 成功，XML 为 2 tests/0 failures/0 errors/0 skipped，结果时间为 `2026-08-07 10:05:35 +0800`。随后固定环境强制联合运行 `AgentModuleTest`、`AgentToolsTest`、`AgentUtilsTest` 与 `AutoGLMModuleTest`，32 个任务全部执行并 `BUILD SUCCESSFUL in 38s`；四份 XML 合计 14 tests/0 failures/0 errors/0 skipped，修改时间同为 `2026-08-07 10:07:55 +0800`。确定性结构检查输出 `PASS: RH-149 tool results, invalid-action fallback, custom feedback, role=user, parser/coordinates, and prompt invariants are intact`。最后固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个任务全部实际执行并 `BUILD SUCCESSFUL in 1m 2s`；解析全部新鲜 XML 得到 149 suites/685 tests/0 failures/0 errors/0 skipped，修改时间跨度仅 14ms 且同属 `2026-08-07 10:15:11 +0800`。`git diff --check`、暂存区与 tracked `app/src/main/assets` 检查均通过。
- 当前 diff 摘要：RH-149 在 `AutoGLMModule.kt` 新增两行反馈选择入口，将一个默认成功局部值改为 nullable、接通八处此前丢弃的 AgentTools 返回值（Swipe 原已赋值）并替换唯一固定 history 写入；新增 23 行 `AutoGLMModuleTest.kt`。该生产文件累计 numstat 为 54/45，同时包含已关闭 RH-138/RH-141/RH-148，不能按文件级统计拆分；无资源、依赖、公开 API 或持久格式变化。
- 风险与重新打开条件：finish 后紧接着退出循环，所追加反馈不再被下一轮消费，本项保留原成功历史而不发明特殊终态协议；坐标范围与数字窄化没有独立契约，未新增校验。RH-149 未使用验证驱动补救；仅在真实工具结果再次丢失、无效动作仍被写为成功、新测试失败或 parser/prompt/动作协议相关代码变化时重新打开。

### RH-150 — 空节点边界会把 view-ID 回退点击派发到屏幕原点

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/ClickModule.kt + performViewIdClick + 错误点击/坐标边界 + 空节点边界中心退化为(0,0)且 ACTION_CLICK 失败后仍派发无关手势`
- 状态：`fixed`
- 证据与根因：`performViewIdClick` 取得节点后先用新建的空 `Rect` 接收 `getBoundsInScreen`；只有非空边界才显示 pointer，但 `ACTION_CLICK` 返回 false 后无条件把 `bounds.centerX()/centerY()` 交给 `performGestureClick`，且把 `showPointer` 设为 `bounds.isEmpty`。Android `Rect` 的空边界满足 `left >= right || top >= bottom`，默认空矩形中心为 `(0,0)`；当前手势入口只拒绝负坐标，因此空/零尺寸节点会形成合法原点手势，可能点击与目标无关的屏幕左上元素。提交 `8fb69459` 为 pointer 把边界读取移到 ACTION_CLICK 前并加入 `showPointer = bounds.isEmpty`，却没有在 fallback 前建立有效边界守卫；此前 view-ID 功能提交 `9fa2e1d8` 的说明明确把 fallback 定义为“gesture-based click on its bounds”，空边界没有可执行的目标中心。
- 同仓对照：`IThomeCheckInModule.clickNode` 使用相同的 ACTION_CLICK→节点中心手势策略，但在构造手势前明确执行 `if (bounds.isEmpty || bounds.centerX() < 0 || bounds.centerY() < 0) return false`；该守卫与功能在提交 `b3b4c7ee` 同时引入。两条路径又已由 RH-135 共用同一个 `dispatchGestureAndAwait`，说明差异恰位于节点边界决策而非平台派发。
- 涉及文件和符号：`ClickModule.performViewIdClick/performGestureClick`；对照 `IThomeCheckInModule.clickNode`；既有结果由 `ClickModule.execute` 包装为 `ExecutionResult.Success(success=VBoolean(...))`。
- 预期不变量：找到节点后仍必须先尝试同一个 `ACTION_CLICK`；它成功时即使边界为空也继续返回 true。只有 ACTION_CLICK 失败且节点边界非空时才允许按同一中心坐标、手势时长和 pointer 规则回退；边界为空或零尺寸时必须返回 false，不能派发任何坐标手势。view ID 查找、进度链、Success+Boolean 输出契约、RH-135 平台派发等待和其他 ScreenElement/Coordinate 路径保持不变。
- 修改前工作区核对：目标开始时没有用户改动；2026-08-07 11:19 CST，`ClickModule.kt` 的唯一现有 diff 是已关闭 RH-135 对手势等待 helper 的替换，本候选所在 `performViewIdClick` 与 HEAD 一致。修改前 98 个 tracked 修改和 61 个未跟踪文件均属本目标，暂存区为空，`git diff --check` 与 tracked assets 检查通过；本项没有覆盖用户或重开 RH-135。
- 修复前验证：新增同包纯 JVM `ClickModuleTest`，约束正面积边界可回退、默认空边界和零宽/零高边界不可回退；固定环境聚焦命令到达 `:app:compileDebugUnitTestKotlin`，只以四处 `canGestureClickNodeBounds` unresolved reference 失败，exit 1。生产代码、既有测试、Gradle 与 Android 环境没有其他错误，得到有效 RED。
- 修改内容：新增与 `Rect.isEmpty` 等价的包内四整数判定，只接受 `left < right && top < bottom`；`performViewIdClick` 仍先执行同一个 ACTION_CLICK，只有它返回 false 时才在任何“尝试手势”进度和派发前检查边界。无效边界记录不含 view ID 的阻断阶段、回收当前节点并返回 false；有效边界继续使用原中心、时长、pointer 与 RH-135 `dispatchGestureAndAwait`。没有引入 Robolectric、边界模型、重试或额外手势规则。
- 为什么不构成功能变更：空边界没有“节点中心”，不能满足既有“在其边界上回退”的契约；返回 false 只阻止错误点击其他目标，不新增目标选择、手势、交互、公开 API、数据格式、权限或业务规则。合法 ACTION_CLICK 和合法边界 fallback 完全保持。
- 修复后验证：固定环境聚焦 `:app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.interaction.ClickModuleTest` 成功（1 test/0 failures/errors/skipped）；与 `AccessibilityGestureSupportTest` 联合聚焦成功，两套件共 4 tests/0 failures/errors/skipped。确定性结构检查输出 `PASS: ACTION_CLICK precedes the invalid-bounds guard; invalid bounds return before fallback; valid fallback and RH-135 dispatch remain`，并确认成功分支绕过守卫、原始 `dispatchGesture` 未回归。固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个任务全部实际执行并 `BUILD SUCCESSFUL in 34s`；新鲜 XML 为 150 suites/686 tests/0 failures/0 errors/0 skipped，修改时间跨度小于 5ms。`git diff --check`、暂存区与 tracked `app/src/main/assets` 检查均通过。
- 当前 diff 摘要：RH-150 在 `ClickModule.kt` 增加 2 行边界谓词和 5 行失败守卫；新增 16 行 `ClickModuleTest.kt`。该生产文件累计 diff 还包含已关闭 RH-135 的共享手势等待替换，不能按文件级 numstat 单独拆分；无依赖、资源、公开 API、手势参数或持久格式变化。
- 风险与重新打开条件：只拒绝 `left >= right` 或 `top >= bottom` 的无面积矩形，不新增屏幕尺寸/可见性规则；负中心的现有 `performGestureClick` guard 仍保留。RH-150 未使用验证驱动生产补救；仅在新测试失败、合法节点 fallback 被拒、无效边界仍派发坐标手势或相关边界代码变化时重新打开。

### RH-151 — 叶节点过滤把重叠兄弟分支误判为祖先关系

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/FindElementModule.kt + only_leaf_nodes traversal/filter + 控件树正确性/复杂度 + 用深度与屏幕矩形包含关系冒充真实祖先关系会删除兄弟分支匹配`
- 状态：`fixed`
- 证据与根因：功能提交 `53e1642a` 同时把 `only_leaf_nodes` 定义为“只返回没有子节点匹配的控件”，并在遍历完成后用 `child.depth > parent.depth && parent.bounds.contains(child.bounds)` 猜测子孙关系。当前 DFS 已持有真实父子边，但快照只保留深度和矩形；深度更深且矩形被包含并不能证明祖先关系。确定性反例是：分支 A 的匹配节点位于深度 1、边界覆盖屏幕，兄弟分支 B 的匹配后代位于深度 2 且边界落在 A 内；现有 `filterNot/any` 会删除 A，尽管 A 的真实子树没有匹配节点。Accessibility UI 容器和兄弟分支允许重叠边界，因此该错误不依赖畸形数据；同一实现还对 `m` 个匹配快照执行 `m × m` 几何扫描。
- 涉及文件和符号：`FindElementModule.execute/traverseNode`、遍历后的 `finalElements` 叶节点过滤；调用方覆盖普通工作流 `WorkflowExecutor` 和 Chat direct tool `ChatAgentModuleExecutor`，输出经 `VScreenElement`/`all_elements` 提供给后续步骤或 Agent。
- 预期不变量：`only_leaf_nodes=false` 时匹配条件、DFS 顺序、数量、选择策略和所有输出必须完全不变；为 true 时，一个匹配节点只能在其真实遍历子树内存在另一个匹配节点时被删除，兄弟或其他分支即使深度更大且屏幕边界被其包含也必须保留。深度上限、搜索区域、文本/ID/class/状态匹配、`all_text`、失败输出、资源回收与公开参数保持不变。
- 修改前工作区核对：2026-08-07 11:55 CST，目标开始时没有用户改动；当前分支 `ai/repository-health`、HEAD `632f060f6aeae0b0bda9953618ef860e5f6122bf`，98 个 tracked 修改和 62 个未跟踪文件均属本目标，暂存区为空，`git diff --check` 与 tracked `app/src/main/assets` 检查通过。`FindElementModule.kt` 当前无 diff，本项不会覆盖用户改动或重新打开 RH-001～RH-150。
- 计划修改与验证：先新增同包纯 JVM `FindElementModuleTest`，约束叶过滤只根据“当前节点是否匹配”和“真实子树是否已有匹配”决策；计划中的包内判定入口缺失时必须先得到 unresolved-reference RED。最小生产补丁让现有 DFS 返回“本子树是否含匹配”，在实际 child 调用返回值上聚合后代状态；普通模式仍在递归前追加快照，叶模式只在递归后且没有匹配后代时追加，删除几何二次过滤。不会引入树模型、Android mock、依赖或修改其他匹配语义。修复后先跑聚焦测试，再跑 interaction 相关测试和强制完整 app JVM 测试，并以结构检查确认旧 `bounds.contains` 祖先推断归零、普通模式保持前序、叶模式使用真实 child 返回值。
- 修复前验证：新增 `FindElementModuleTest` 两项纯 JVM 决策契约后，固定环境执行 `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.interaction.FindElementModuleTest`；命令到达 `:app:compileDebugUnitTestKotlin`，只在测试第 10、15、16 行以三处 `Unresolved reference 'shouldEmitFindElementMatch'` 失败，exit 1。生产代码、既有测试装配、Gradle 与 Android 环境没有其他错误，得到有效 RED；`FindElementModule.kt` 尚未为 RH-151 修改。
- 修改内容：现有局部 DFS 改为返回“当前受深度上限约束的真实子树是否含匹配”；普通模式仍在进入 child 前创建并追加同一个 `VScreenElement` 快照，叶模式则在逐个真实 child 返回后、仅当没有匹配后代时追加。删除遍历后的 `filterNot/any`、深度比较和 `Rect.contains` 几何祖先推断，新增两行包内决策入口供纯 JVM 测试。没有新增树模型、依赖、Android mock、日志或额外遍历；被删除的二次匹配扫描也不再为最终会丢弃的祖先创建快照。
- 为什么不构成功能变更：`only_leaf_nodes`、查找条件、遍历树和输出字段均已存在；本项只让“子孙”按既有无障碍树的真实 parent→child 边解释，修复偏离功能引入说明的兄弟误删。关闭该选项时的前序输出、选择结果、进度、失败语义和公开协议逐项保留，不新增或删除产品能力、交互、API、数据格式、权限与业务规则。
- 修复后验证：固定环境聚焦 `FindElementModuleTest` 成功，XML 为 2 tests/0 failures/0 errors/0 skipped。随后强制运行 interaction 包联合测试，32 个 Gradle task 全部实际执行并 `BUILD SUCCESSFUL in 50s`，6 suites/17 tests/0 failures/0 errors/0 skipped。确定性结构检查输出 `PASS: normal matches stay preorder; leaf matches use real child-subtree results; geometry ancestry is absent`，确认旧 `bounds.contains`/`filterNot` 归零、普通分支位于 child loop 前、叶分支位于真实递归结果后。最后固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个任务全部实际执行并 `BUILD SUCCESSFUL in 31s`；新鲜 XML 为 151 suites/688 tests/0 failures/0 errors/0 skipped，修改时间跨度 4.77ms。`git diff --check`、暂存区与强制 `buildDex` 后 tracked `app/src/main/assets` 检查均通过。
- 当前 diff 摘要：`FindElementModule.kt` 为 30 行新增/28 行删除，把一次遍历加二次几何过滤改为一次真实子树传播；新增 18 行 `FindElementModuleTest.kt`。无资源、依赖、日志、公开 API、参数、输出或持久格式变化。
- 风险与重新打开条件：本地 JVM 无 Android 无障碍树实现，故用真实生产决策入口加确定性源码结构检查覆盖 parent→child 接线，没有伪造设备对象；正常和叶模式均仍受原 `depth_limit` 限制。RH-151 未使用验证驱动生产补救；仅在新测试失败、普通模式顺序变化、真实祖先未被过滤、兄弟分支仍互删或 traversal/叶过滤相关代码变化时重新打开。

### RH-152 — 正则条件为每个无障碍节点重复编译 Pattern

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/FindElementModule.kt + regex validation/matchesString + 性能/重复计算与分配 + 已验证正则在每个遍历节点重新 Pattern.compile`
- 状态：`fixed`
- 证据与根因：`execute` 在取得 root 前分别对 text/view ID/class 的正则执行一次 `Pattern.compile(..., CASE_INSENSITIVE)` 以验证语法，但丢弃结果；随后 DFS 对每个节点调用 `matchesAllConditions`，每个启用的正则字段又进入 `matchesString` 并重新执行同一 `Pattern.compile`。因此遍历 `n` 个节点、启用 `r` 个正则时会从必要的 `r` 次编译退化为最多 `r + n×r` 次编译和 matcher 之外的 Pattern 分配，`r` 最多为 3；Chat direct-tool 元数据明确支持通过 `all_elements` 做较宽的屏幕快照，默认深度 50、声明上限 200，使该热路径有真实生产调用而非理论优化。Pattern 文本和 mode 在整次 execute 中不可变，编译结果可安全复用。
- 涉及文件和符号：`FindElementModule.execute` 的三段正则验证、`traverseNode`、`matchesAllConditions` 与 `matchesString`；普通工作流和 Chat direct tool 共用同一 execute。
- 预期不变量：exact/contains/starts-with/未知 mode 的现有文本比较、大小写规则和 fallback 必须不变；regex 仍使用 JDK `Pattern.CASE_INSENSITIVE` 与 `matcher.find()`，非法 text/ID/class 正则仍在取得 root/开始遍历前返回各自现有错误标题和消息。每个非空 regex 输入在一次 execute 中最多编译一次，非正则不编译；查找顺序、叶过滤、输出、进度、权限与公开参数不变。
- 修改前工作区核对：2026-08-07 12:04 CST，目标开始时没有用户改动；当前 99 个 tracked 修改和 63 个未跟踪文件均属本目标，暂存区为空，`git diff --check` 与 tracked assets 检查通过。`FindElementModule.kt` 当前 diff 仅 RH-151 的已验证树传播，三段正则验证与 `matchesString` 仍与 HEAD 一致；现有 `FindElementModuleTest.kt` 仅含 RH-151 两项，本候选不会覆盖用户改动或重开 RH-151。
- 计划修改与验证：先在同包 `FindElementModuleTest` 增加纯 JVM 测试，约束非正则不编译、regex 以同一个已编译 Pattern 对多个文本保持 case-insensitive `find()` 语义、非法 regex 在构造边界抛出；计划中的 `compileFindElementRegex` 缺失时必须先得到 unresolved-reference RED。最小生产补丁让三段既有验证保留各自错误映射但保存 Pattern，把三个 nullable Pattern 随固定参数传入 `matchesAllConditions/matchesString`，regex 分支只创建 matcher；不引入缓存、类、依赖或改变非正则实现。修复后先跑聚焦测试，再跑强制 interaction 联合和完整 app JVM 测试，并做静态检查确认全文件只有一个 `Pattern.compile` 且位于遍历外的 helper。
- 修复前验证：新增三项纯 JVM 契约后，固定环境执行 `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:testDebugUnitTest --tests com.chaomixian.vflow.core.workflow.module.interaction.FindElementModuleTest`；命令到达 `:app:compileDebugUnitTestKotlin`，只因计划中的 `compileFindElementRegex` 在测试第 24、29、39 行缺失而报三处 unresolved reference，并产生三处返回类型未知导致的 `matcher` 级联 unresolved reference，exit 1。生产代码、Gradle 与 Android 环境没有其他错误，得到有效 RED；`FindElementModule.kt` 尚未为 RH-152 修改。
- 修改内容：新增包内 `compileFindElementRegex`，仅对非空 regex 以原 `Pattern.CASE_INSENSITIVE` 编译；execute 的 text/ID/class 三段原验证边界分别保存 nullable Pattern，仍保留各自 catch 与错误文案，然后把结果经 `matchesAllConditions` 传给 `matchesString`。regex 热路径只调用既有 `matcher(text).find()`，非正则分支保持原表达式。没有增加缓存、类、依赖、日志或跨次执行状态。
- 为什么不构成功能变更：Pattern 文本和 mode 在一次 execute 内本来就是不可变参数；本项只复用原本已为语法验证构造后丢弃的等价 Pattern，匹配 flag 与 `find()` 语义逐字保持。非法正则仍在进度、root 获取和遍历前映射为原三类 Failure，非正则、树遍历、RH-151 叶过滤、选择、输出、权限、公开 API 与数据格式均不变。该高频内部匹配没有新增失败阶段或可诊断分支，沿用现有进度和错误输出，故不增加节点级日志。
- 修复后验证：固定环境聚焦 `FindElementModuleTest` 成功，XML 为 5 tests/0 failures/0 errors/0 skipped。强制 interaction 联合测试的 32 个 Gradle task 全部实际执行并 `BUILD SUCCESSFUL in 37s`；最终新鲜全量 XML 中 interaction 为 6 suites/20 tests/0 failures/0 errors/0 skipped。确定性源码检查确认全文件恰有一个 `Pattern.compile` 且位于遍历外 helper，三份 Pattern 在 root 前构造并传入，regex 只执行 matcher/find，三种非正则比较、未知 mode fallback、三类错误映射及 RH-151 真实子树不变量均保留。固定环境 `:app:testDebugUnitTest --rerun-tasks` 的 32 个任务全部实际执行并 `BUILD SUCCESSFUL in 40s`；新鲜 XML 为 151 suites/691 tests/0 failures/0 errors/0 skipped，mtime 跨度 6.433ms。拆分重跑的 `git diff --check`、空暂存区、tracked assets 无差异和单一 compile 检查均 exit 0。
- 当前 diff 摘要：`FindElementModule.kt` 当前累计为 77 行新增/70 行删除，包含已关闭 RH-151 的树传播与本项的三份预编译 Pattern 接线；`FindElementModuleTest.kt` 当前 42 行，其中本项增加三项正则编译边界测试。无资源、依赖、日志、公开 API、参数、输出或持久格式变化。
- 风险与重新打开条件：三个 nullable Pattern 与对应原始 pattern/mode 按固定位置传递，源码结构检查防止错接；Pattern 本身不可变且只在单次同步遍历中使用。RH-152 未使用验证驱动生产补救；仅在新测试失败、非法正则不再于遍历前失败、非正则比较或 regex `find()` 语义变化、每节点重新出现 compile，或相关匹配代码变化时重新打开。

### RH-153 — FindImage 只在匹配正常返回后回收已解码 Bitmap

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/FindImageModule.kt + execute template/screen Bitmap transaction + 生命周期/峰值内存 + 模板先于截图取得但外部截图失败与匹配异常取消路径绕过仅有的成功后 recycle`
- 状态：`fixed`
- 证据与根因：`execute` 先由 `loadBitmap` 独立解码并取得模板；外部截图分支随后用 Elvis 直接返回“无法加载外部截图”，与自动截图两个失败分支显式回收模板的既有意图不一致，确定性地跳过模板回收。屏幕图取得后，两个 Bitmap 的唯一 `recycle()` 又位于进度回调与 `withContext(Dispatchers.Default) { OpenCVImageMatcher.findAll(...) }` 正常返回之后；进度回调异常、父 Job 在 dispatcher 边界取消、OpenCV/legacy matcher 异常或错误都会越过两次清理。`git blame` 证明模板所有权与成功后回收来自初始 `70017684`，外部截图路径由 `428ec4fa` 后加且只在自动分支手工补了部分早退。BitmapFactory 每次解码产生本模块独立拥有的对象，OpenCV matcher 只在调用期间借用且输出不保留 Bitmap；所以所有退出路径都可且应立即释放，重复重试否则会把完整模板/屏幕像素留给 GC 并抬高峰值内存。
- 涉及文件和符号：`FindImageModule.execute` 的 template acquisition、external/automatic screen acquisition、匹配与成功后两次 recycle；调用方为普通 WorkflowExecutor 及 temporary-workflow AI 执行边界。
- 预期不变量：模板加载失败仍不产生需释放对象；模板成功后，无论截图获取/加载失败、进度异常、取消、matcher 异常、未找到或找到结果，都恰好回收模板一次；屏幕图只有在成功取得后才恰好回收一次。截图来源、Shell 权限、OpenCV/legacy 选择、阈值、匹配结果排序、Success/Failure/partialOutputs、进度、日志、公开参数与数据格式保持不变。
- 修改前工作区核对：2026-08-07 12:16 CST，分支 `ai/repository-health`、HEAD `632f060f6aeae0b0bda9953618ef860e5f6122bf`；目标开始时没有用户改动，当前 99 个 tracked 修改和 63 个 untracked 文件均属本目标，暂存区为空，`git diff --check` 与 tracked assets 检查通过。`FindImageModule.kt`、UI provider 与 `OpenCVImageMatcher.kt` 均无当前 diff，本项不会覆盖用户改动或重开 RH-001～RH-152。
- 计划修改与验证：先新增同包纯 JVM `FindImageModuleTest`，用仓库既有 Unsafe Bitmap 测试模式约束“屏幕未取得时仍释放模板”和“屏幕已取得时逆序释放两张图”；计划中的包内 `releaseFindImageBitmaps` 缺失时必须得到 unresolved-reference RED。最小生产补丁以 nullable screen owner 和单个 `try/finally` 覆盖截图 acquisition、进度与匹配，只在 finally 调用该清理入口，并删除三个分散的手工/成功后 recycle；匹配后的纯值结果处理保持在清理之后。不引入 owner 类、缓存、依赖或修改 matcher。修复后运行聚焦测试、强制 interaction 联合与完整 app JVM 测试，并以源码结构检查确认 outer finally 从模板成功后覆盖全部 screen/match 退出、分散 recycle 归零。
- 修复前验证：新增两项 Unsafe Bitmap 所有权测试后，第一次固定环境聚焦编译同时报告计划 helper 缺失和因未知参数签名产生的 `MutableList.add` 方法引用重载噪声；只将测试回调改成显式 `Bitmap` lambda 后重跑同一命令，`:app:compileDebugUnitTestKotlin` 仅在测试第 15、26 行以两处 `Unresolved reference 'releaseFindImageBitmaps'` 失败，exit 1。生产代码、Gradle 与 Android 环境没有其他错误，得到有效 RED；`FindImageModule.kt` 尚未为 RH-153 修改。
- 修复中验证：最小补丁已用 nullable screen owner 与单一 `try/finally` 接管模板/屏幕 Bitmap，聚焦 `FindImageModuleTest` 两项转绿；固定环境强制 interaction 包的 32 个 Gradle task 全部实际执行并 `BUILD SUCCESSFUL in 36s`，随后从 7 份新鲜 XML 核对 22 tests/0 failures/0 errors/0 skipped。第一次强制完整 app 测试的编译阶段完成，但 `:app:testDebugUnitTest` 在读取缺失的旧 HTML 报告 `ActionEditorUiModelBuilderTest.html` 时以 Gradle output state tracking `NoSuchFileException` 失败，32 个 task 已执行、exit 1；当时报告目录只剩上一轮 interaction 的 7 份 XML/HTML，测试断言没有运行到全量。该失败先按构建报告状态污染调查，RH-153 保持 `candidate`，不修改生产逻辑或测试来规避。
- 修改内容：在模板成功解码后建立 nullable `screenBitmap` 所有权，并用一个 `try/finally` 包住外部/自动截图取得、匹配进度与 OpenCV 调用；只有屏幕成功取得后才写入 owner，finally 通过包内 `releaseFindImageBitmaps` 先回收屏幕、再回收模板。删除自动截图两个早退和正常匹配后的分散 recycle；匹配产生的纯值结果仍在清理后按原逻辑生成输出。测试用仓库既有 Unsafe Bitmap 模式分别约束“未取得屏幕仍释放模板”和“两张图逆序释放”。
- 为什么不构成功能变更：补丁只延长既有成功后回收意图到全部退出路径；Bitmap 不进入输出或后续异步使用，matcher 只在 try 内借用。模板/截图来源、Shell/OpenCV 选择、阈值、匹配排序、Failure/Success/partialOutputs、进度、日志、公开 API、参数和数据格式均未改变。
- 修复后验证：聚焦 2 项通过；强制 interaction 包 7 suites/22 tests/0 failures/0 errors/0 skipped，32 个 task 全部执行。第一次强制全量因 Gradle 读取已被子集测试覆盖的旧 HTML 报告而在测试执行前失败；关闭 configuration cache 重跑同一 `:app:testDebugUnitTest --rerun-tasks` 后 32 个 task 全部实际执行并 `BUILD SUCCESSFUL in 37s`，152 份同批 XML 为 693 tests/0 failures/0 errors/0 skipped，生成跨度 7.882ms。源码检查确认模板/owner 早于 try、owner 在 matcher 前赋值、execute 仅一个 finally 清理且无散落 recycle、输出位于清理后、三个失败文案保留、helper 逆序释放；`git diff --check`、空暂存区和 tracked assets 检查通过。最初 XML 统计脚本因未 require `time` 调用 `iso8601` 失败，改用 `strftime` 后读取同批文件成功；均未触发生产补救。
- 当前 diff 与风险：本项闭环时生产文件相对基线为 35 行增加/29 行删除，另有 39 行新测试和本账本；无 commit。剩余风险仅是 Android Bitmap 真正 native 回收时机无法在本地 JVM 模拟，但回调顺序和所有退出路径由测试与确定性源码结构共同覆盖。若出现 matcher 在返回后继续异步持有 Bitmap 的新实现、Bitmap 重复回收崩溃、或新的相关测试失败，才允许重新打开；本项正式修复一次，未使用验证驱动生产补救。

### RH-154 — FindImage 加载失败日志复制完整图片或 URI 输入

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/FindImageModule.kt + loadBitmap failure log + 可诊断性/敏感信息与无界日志 + 完整 Base64 或 URI 及可能含输入的异常消息无条件写入 system/crash logs`
- 状态：`fixed`
- 证据与根因：专用编辑器的相册和截图两条成功路径都把压缩图保存为完整 Base64 字符串；执行端 `loadBitmap` 又明确把 `data:image` 或长度大于 1000 的输入作为 Base64 解码，损坏/变量污染时 `Base64.decode` 可抛异常。该 catch 当前把整个 `dataString` 插值进 `DebugLogger.e`，并把原 throwable 一起记录；content/file URI 的 provider/文件异常消息也可能重复原 URI。`DebugLogger.e` 无论设置开关都写 Android system log 和最多 200 条 crash buffer，开启普通日志时还进入最多 5000 条导出缓冲，因此一次失败可复制整张图的可逆内容并显著放大日志内存。`git blame` 显示 Base64 分支和原始输入日志同由 `2166820a` 引入，不是诊断规则有意允许的例外；RH-021/RH-137/RH-143 已确立同仓任意正文只留长度/稳定摘要的模式。
- 涉及文件和符号：`FindImageModule.loadBitmap` 的 catch 日志；输入来自工作流 `template_uri`、可选 `screenshot_uri` 以及编辑器 Base64 编码路径，日志落入 `DebugLogger` system/crash/export buffers。
- 预期不变量：失败日志仍标识 FindImage 图片加载阶段、输入长度和异常类型，但不包含原始 Base64、URI、异常消息或其他输入派生正文；异常仍返回 null，并由三个现有调用点映射为原 Failure。Base64/URI 分类、解码、流关闭、Bitmap 结果、模板/截图清理、进度、公开参数和数据格式保持不变。
- 修改前工作区核对：2026-08-07 12:29 CST，分支/HEAD 不变；100 个 tracked 与 64 个 untracked 文件均属本目标，暂存区为空，`git diff --check` 和 tracked assets 检查通过。目标文件现有 diff 只属于已关闭 RH-153，`loadBitmap` 日志行没有已有修改，故本项不会覆盖用户改动或重开 RH-153。
- 计划修改与验证：先用确定性源码断言要求旧 `$dataString`/throwable 日志消失且长度与异常类摘要出现，确认当前源码以该安全契约 RED；随后只替换 catch 内一条日志，不增加 helper、依赖或控制流。转绿后运行 FindImage 聚焦测试、强制 interaction 包和完整 app JVM 测试，并复核 RH-153 所有权结构、失败文案、`git diff --check`、暂存区与 tracked assets。
- 修复前验证：确定性 Ruby 源码断言新鲜输出 `unsafe_payload_log=true safe_summary=false`，并以 `RED: raw image input still logged and safe summary missing`、exit 1 精确失败；只检查 `loadBitmap` 目标块，生产代码尚未为 RH-154 修改，得到有效 RED。
- 修改内容：只把 catch 内 `DebugLogger.e` 的完整 `$dataString` 与原 throwable 替换为 `data_length` 和 `error_type` 两个有界元数据；不增加 helper、分支、依赖或新的日志入口。
- 为什么不构成功能变更：`loadBitmap` 的 try 内容和 catch 的 null 返回均未改变；三个调用点仍产生相同 Failure，输入解析、解码、Bitmap 所有权、截图、匹配、进度、输出和公开数据保持不变。变化仅是异常诊断内容不再包含用户图片或 URI 正文。
- 修复后验证：同一源码断言转为 `unsafe_payload_log=false safe_summary=true` 并通过；固定环境强制 FindImage 聚焦 2 项与 interaction 包 7 suites/22 tests 全部通过，两个命令均有 32 个 task 实际执行。随后强制完整 app JVM 测试的 32 个 task 全部执行并 `BUILD SUCCESSFUL in 30s`，152 份同批 XML 为 693 tests/0 failures/0 errors/0 skipped，生成跨度 5.692ms。联合结构检查同时确认 RH-153 所有权/failure/reverse-release 不变量和 RH-154 安全摘要；`git diff --check`、空暂存区、tracked assets 均通过。
- 当前 diff 与风险：RH-154 相对 RH-153 只改一行日志，累计目标生产文件为 36+/30-；无新测试文件、无 commit。异常堆栈不再保留，但 `error_type` 与加载阶段足以定位类别，且保留 throwable 会重新暴露 provider/file 异常中的输入 URI。若安全摘要本身被改回输入正文、诊断证明异常类型不足且存在安全的结构化错误码，或相关测试失败，才允许重新打开；本项正式修复一次，未使用补救。

### RH-155 — OpenCV 匹配异常只在正常路径释放 native Mat

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/opencv/OpenCVImageMatcher.kt + findAll/findAllMatches Mat ownership + 生命周期/峰值 native 内存 + 五个主矩阵与结果副本仅在正常返回后 release 而既有异常 fallback 绕过清理`
- 状态：`fixed`
- 证据与根因：`findAll` 在 try 内依次创建 `sourceMat`、`templateMat`、`sourceGray`、`templateGray`、`result`，但五次 `release()` 只位于 `findAllMatches` 正常返回后；`Utils.bitmapToMat`、颜色转换、Mat 分配、模板匹配、结果提取或 native OpenCV 任一步抛出受现有 catch 支持的异常时，代码直接运行 legacy fallback，所有已取得矩阵均绕过清理。`findAllMatches` 的 `resultCopy` 同样只在循环正常结束后释放，异常会向外触发同一 fallback。当前 `getColorDiff` 的 candidate ROI 与 `suppressMatch` 的 mask 已用 finally，证明同文件既有所有权模式；引入历史 `6fb3c12d` 从首版就存在不对称。锁定 OpenCV 4.13.0 的本地 API bytecode 显示 `Mat` 持有 `nativeObj`，`CleanableMat.finalize` 才调用 native `n_delete`，所以失败路径会让整屏、模板、灰度与结果数据依赖 GC/finalizer，且在 CPU 密集 legacy fallback 期间继续抬高 native 峰值。
- 涉及文件和符号：`OpenCVImageMatcher.findAll` 的五个 Mat acquisition/fallback，`findAllMatches` 的 `resultCopy`；唯一生产调用为 `FindImageModule.execute`，输入 Bitmap 已由 RH-153 在 matcher 返回/异常后清理。
- 预期不变量：每个成功构造的主 Mat 在 OpenCV 成功、任意异常和 fallback 前恰好释放一次，按结果→灰度→输入的逆序释放；`resultCopy` 在正常、循环异常或结果处理异常后释放。OpenCV 未初始化和模板大于源图的早退仍不分配 Mat；成功匹配、threshold、颜色复核、排序、日志和 legacy fallback 结果保持不变。
- 修改前工作区核对：2026-08-07 12:36 CST，分支/HEAD 不变；100 个 tracked 与 64 个 untracked 文件均属本目标，暂存区为空，`git diff --check` 和 tracked assets 检查通过。`OpenCVImageMatcher.kt` 当前无 diff，调用方现有 diff 只属于已关闭 RH-153/RH-154，本项不会覆盖用户改动或重开旧项。
- 计划修改与验证：先新增同包 JVM 测试，用 Unsafe 构造不触碰 native 的 Mat 身份，并通过注入回收回调约束“部分取得只释放已拥有对象”和“五个对象逆序释放”；计划中的包内 `releaseOpenCvMatchMats` 缺失时必须得到 unresolved-reference RED。最小生产补丁用五个 nullable owner、一个 outer finally 在 fallback 前调用该 helper；`findAllMatches` 只把现有 `resultCopy.release()` 移入 finally。不新增 owner class、依赖、缓存或改变算法。修复后运行聚焦、interaction 联合与完整 app JVM 测试，并以源码结构检查 acquisition/cleanup/fallback 顺序以及 RH-153/RH-154 不变量。
- 修复前验证：新增两项 Mat 身份/回收顺序测试后，固定环境聚焦编译只在测试第 17、38 行以两处 `Unresolved reference 'releaseOpenCvMatchMats'` 失败，30 个可用 task 中仅该编译 task 实际执行、exit 1；没有其他编译或环境错误，生产代码尚未为 RH-155 修改，得到有效 RED。
- 修改内容：`findAll` 用五个 nullable owner 在每次 Mat 构造成功后立即登记；OpenCV 计算返回 nullable 结果，一个 outer finally 调用包内 `releaseOpenCvMatchMats` 按 result→两张灰度→两张输入逆序释放，异常时清理完成后才进入原 legacy fallback。`findAllMatches` 仅把既有 `resultCopy.release()` 移入 finally。两项 JVM 测试用 Unsafe Mat 身份与注入回调覆盖部分取得和完整取得，不调用 native。
- 为什么不构成功能变更：OpenCV 未初始化/模板过大早退、Bitmap→Mat、灰度、模板匹配、threshold、颜色复核、抑制、排序、成功日志与 legacy 算法均未改变；异常仍记录同一错误并返回同一 fallback 结果，区别仅是 fallback 前释放本次已拥有的 native 数据。没有 Mat 或 Bitmap 进入公开输出。
- 修复后验证：聚焦 OpenCV 2 项通过；固定环境强制 OpenCV＋interaction 联合测试的 32 个 task 全部执行并 `BUILD SUCCESSFUL in 29s`，8 suites/24 tests/0 failures/0 errors/0 skipped。随后强制完整 app JVM 测试的 32 个 task 全部执行并 `BUILD SUCCESSFUL in 29s`，153 份同批 XML 为 695 tests/0 failures/0 errors/0 skipped，生成跨度 5.101ms。源码结构检查确认五个 owner 先登记、outer finally、fallback 后置、结果副本 finally 与 helper 逆序；第一次脚本把 OpenCV 未初始化的早期 fallback 误当成异常 fallback而报告 `fallback_after_cleanup` 失败，改为检查最后一个 fallback 后同一生产代码通过。`git diff --check`、空暂存区、tracked assets 和 RH-153/RH-154 既有不变量均通过。
- 当前 diff 与风险：生产文件相对基线为 89 行增加/64 行删除，净增主要来自 owner 登记、finally 与原结果循环缩进，另有 58 行新测试和本账本；无 commit。JVM 测试只验证所有权选择/顺序，不能加载 Android OpenCV native，但编译、确定性结构和全量回归共同覆盖接线；真正 Mat.release 行为由锁定 4.13.0 API 契约及同文件两个既有 finally 支持。若 native 实机出现释放后访问、fallback 差异或相关测试失败，才允许重新打开；本项正式修复一次，未使用生产补救。

### RH-156 — Legacy 图片匹配每个滑窗创建采样点对象

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/FindImageModule.kt + ImageMatcher.quickCheck + 性能/高频短命分配 + 每个滑窗调用都用五个 Pair 和 listOf 重建固定角点与中心点`
- 状态：`fixed`
- 证据与根因：legacy `ImageMatcher` 仍由 `OpenCVImageMatcher` 在未初始化和异常时实际调用，不是死代码。其滑窗双循环在每个候选位置调用 `quickCheck`，而该函数每次执行 `listOf(0 to 0, ...五点...)`，确定性创建 5 个 `Pair` 加至少一个临时列表对象；坐标仅由本次模板宽高决定，却在每个窗口重复物化。按现有 step 公式直接计算，1080×2400 源图配 100×100 模板为 15,744 次调用/至少 94,464 个短命对象，32×32 为 155,959 次/至少 935,754 个，8×8 为 2,567,689 次/至少 15,406,134 个；这些对象与匹配结果无关，会在本就 CPU 密集的 fallback 热路径制造显著 GC 压力。该复杂度/分配是确定性代码推导，不依赖推测性微基准。
- 涉及文件和符号：`ImageMatcher.findAll` 滑窗双循环与 `quickCheck` 五点列表；真实调用为 OpenCV 未初始化早退和 RH-155 清理后的异常 fallback。
- 预期不变量：仍按左上、右上、左下、右下、中心五个坐标（包括 1×1 等尺寸时的重复采样）累加相同 RGB 绝对差；相同 `maxAllowedDiff * 5` 阈值、步长、完整 diff、refine、NMS、排序和所有公开结果保持不变。热路径不再创建 Pair/list 采样容器。
- 修改前工作区核对：2026-08-07 12:43 CST，分支/HEAD 不变；101 个 tracked 与 65 个 untracked 文件均属本目标，暂存区为空，`git diff --check` 和 tracked assets 检查通过。目标文件现有 diff 只属于 RH-153/RH-154，quickCheck 区块相对基线未改；本项不会覆盖用户改动或重开旧项。
- 计划修改与验证：先在现有 `FindImageModuleTest` 增加两个纯 IntArray 测试，分别约束 3×3 五个独立采样点总差和 1×1 同一点重复五次；计划中的包内 `findImageQuickCheckDiff` 缺失时取得 unresolved-reference RED。最小生产补丁让 quickCheck 调用该 helper，helper 用固定 0..4 Int 循环和 `when` 计算相同 tx/ty，不创建 collection/Pair；阈值仍乘 5。不增加缓存、依赖或改变 fallback 算法。修复后运行聚焦、OpenCV＋interaction 联合、完整 app JVM 测试和源码无分配结构检查。
- 修复前验证：两项纯数组测试加入后，固定环境聚焦编译只在测试第 18、33 行以两处 `Unresolved reference 'findImageQuickCheckDiff'` 失败，30 个可用 task 中仅测试编译实际执行、exit 1；没有其他错误，生产 quickCheck 尚未修改，得到有效 RED。
- 修改内容：新增包内 `findImageQuickCheckDiff` 纯数组 helper，用固定 0～4 索引和 `when` 直接计算左上、右上、左下、右下、中心坐标及 RGB 绝对差；`quickCheck` 只调用该 helper，仍以固定采样数 5 计算原阈值。现有 `FindImageModuleTest` 新增 3×3 独立五点和 1×1 重复五点两项数值回归测试。
- 为什么不构成功能变更：采样坐标、重复采样语义、通道差值、`maxAllowedDiff * 5`、滑窗步长、完整差值、refine、NMS、排序和 fallback 公开结果都未改变；只删除了每个滑窗与结果无关的容器分配。
- 修复后验证：聚焦 `FindImageModuleTest` 4 项通过；固定环境强制 OpenCV＋interaction 联合测试的 32 个 task 全部执行并成功，8 suites/26 tests/0 failures/0 errors/0 skipped。随后使用 `--rerun-tasks --no-configuration-cache` 强制完整 app JVM 测试，32 个 task 全部执行、`BUILD SUCCESSFUL in 42s`，153 份同批 XML 为 697 tests/0 failures/0 errors/0 skipped，生成跨度 0 秒。源码结构检查确认 helper 无 Pair/list、五次固定循环、原坐标/阈值和唯一调用，RH-153～RH-155 资源/日志不变量同时通过。首次 XML 聚合脚本因 zsh 未将多行标量拆为文件列表而报读取错误，改用 glob/perl 后在不改生产或测试代码的情况下取得上述真实结果。`git diff --check`、空暂存区、tracked assets 与工作区数量核对均通过。
- 当前 diff 与风险：`FindImageModule.kt` 包含 RH-153/RH-154/RH-156 累计 77 行增加/54 行删除，现有未跟踪 `FindImageModuleTest.kt` 为 75 行；无 commit。helper 与两项回归测试保持原五点数值，源码检查保证不恢复热路径容器分配。若后续匹配结果差异、相关测试失败或新 profile 证明该路径仍有对等分配，才允许重新打开；本项正式修复一次，未使用生产补救。

### RH-157 — 图片匹配中的 CPU/native 工作不响应停止与超时

- 指纹：`app + FindImageModule/OpenCVImageMatcher/ImageMatcher + findAll/findAllMatches + 取消/资源占用 + withContext(Default) 内的原生模板匹配与 Kotlin 密集循环均没有挂起或协作取消边界`
- 状态：`deferred`
- 证据与根因：`FindImageModule.execute` 把整个 `OpenCVImageMatcher.findAll` 放入 `withContext(Dispatchers.Default)`，但该同步函数的 Bitmap→Mat、`Imgproc.matchTemplate`、OpenCV 结果 `while (true)` 与 legacy 滑窗/refine/NMS 都不挂起、不读 Job 状态且不响应线程 interrupt。WorkflowExecutor 的 `withTimeout`/停止只能先把 Job 标记为 cancelled，必须等该调用整体返回后才能进入已有 Cancelled/finally 边界。RH-156 的 1080×2400/8×8 计算已证明 legacy 单次可执行 256 万以上滑窗，因此延迟可实际可见，不是纯理论窗口。
- 涉及文件和符号：`FindImageModule.execute` 的 Default dispatcher 边界；`OpenCVImageMatcher.findAll/findAllMatches`；`ImageMatcher.findAll/refinePosition/nonMaxSuppression`；`WorkflowExecutor` 的 timeout/取消终态。
- 延期原因：给 legacy 外循环传入 Job probe 只会缩短一条 fallback，无法中断同一根因中的 `Imgproc.matchTemplate` 原生调用，也不能保证 OpenCV 单次函数内的及时停止；反过来把全部匹配移到独立可终止进程、更换可取消 native API 或引入硬时间预算都会扩大到架构/产品语义。当前没有范围小且完整修复根因的方案，按门槛不做部分补丁。
- 执行过的验证：逐行确认 `FindImageModule.kt:220-222`、legacy `findAll:423-456`、NMS `589-613`、`OpenCVImageMatcher.kt:26-99/106-153` 与 WorkflowExecutor 的 `withTimeout`/`CancellationException` 分流；全仓搜索确认匹配器只有这一条生产调用，且上述计算区间无 `ensureActive`、`isActive`、挂起点或中断契约。本项只分类，没有生产/测试 diff。
- 风险与重新打开条件：在长时匹配返回前，已取消的工作仍占用 Default worker/CPU，Bitmap 也要到 RH-153 finally 才回收。若 OpenCV 提供可取消调用、仓库引入可安全终止的匹配隔离边界、产品给出硬时间预算，或新分析表明单次 native 工作可在不改 API/结果的情况下中断，以新证据重开。

### RH-158 — Legacy NMS 对密集候选执行二次方删除与搬移

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/FindImageModule.kt + ImageMatcher.nonMaxSuppression + 性能/高复杂度 + sorted ArrayList 每轮 removeAt(0) 并 removeAll 扫描剩余全表`
- 状态：`fixed`
- 证据与根因：旧 NMS 先把全部候选排序为 `ArrayList`，然后每选一个 best 就用 `removeAt(0)` 搬移整个剩余数组，再用 `removeAll` 扫描/压缩剩余全表，最后对已按 diff 选入的结果再排序。对可达的 1080×2400 纯色源图与 8×8 同色模板，现有 step/`x += templateWidth - step` 规则会产生 135×2393=323,055 个候选。抑制阈值为 6.4 像素，每个 best 最多只删当前列后续 6 行；因此前 `floor(N/14)` 轮中列表始终至少保留 N/2 元素，仅 `removeAll` 的确定性下界就是 3,727,235,525 次谓词调用，`removeAt(0)` 还有同阶引用搬移。这是真实输入上的直接复杂度证明，不是无数据微优化。
- 涉及文件和符号：`ImageMatcher.findAll` 候选收集和 `nonMaxSuppression`；真实入口为 `OpenCVImageMatcher` 未初始化/异常 fallback。
- 预期不变量：仍先以稳定 `diffRatio` 升序处理；候选当且仅当与一个更早接受结果同时满足 `abs(dx) < templateWidth * 0.8` 与 `abs(dy) < templateHeight * 0.8` 时被抑制；严格边界、相同 diff 的稳定顺序、结果对象/数量及所有公开输出保持不变。
- 修改前工作区核对：2026-08-07 12:55 CST，分支/HEAD 不变；101 个 tracked 与 65 个 untracked 文件均属本目标，暂存区为空，`git diff --check` 与 tracked assets 检查通过。目标 NMS 区块相对基线未改，相同文件已有 diff 只属已关闭 RH-153/RH-154/RH-156，本项不覆盖用户改动或重开旧项。
- 计划修改与验证：先在现有 `FindImageModuleTest` 中用测试内保留的原 NMS 作参考，对多组固定随机坐标、重复 diff、1 像素与一般模板尺寸比较精确列表等价性，并增加严格 0.8 边界/稳定 tie 用例；计划中包内 `suppressOverlappingFindImageMatches` 缺失时必须取得 unresolved-reference RED。最小生产补丁复用原 stable sort，用以 `ceil(0.8 * template size)` 为单元大小的紧凑网格只检查当前及相邻 8 格中已接受结果；同格两点必然被原规则抑制，因此每格只需存一个结果索引。不增依赖、缓存或公开 API；绿灯后运行聚焦、interaction 联合、完整 app JVM 和源码复杂度不变量检查。
- 修复前验证：在现有 `FindImageModuleTest` 先加入严格 0.8 边界/稳定 tie 用例，以及四组模板尺寸、每组 500 个固定随机候选与测试内原算法的精确列表对比。固定环境聚焦编译的 30 个 task 全部执行，仅在测试第 18、44 行以两处 `Unresolved reference 'suppressOverlappingFindImageMatches'` 失败、exit 1；没有其他编译/环境错误，生产 NMS 尚未修改，得到有效 RED。
- 修改内容：新增包内 `suppressOverlappingFindImageMatches`，仍使用原 `sortedBy(diffRatio)` 稳定顺序；以 `ceil(templateDimension * 0.8)` 建立紧凑 `IntArray` 单元网格，每个候选最多查看当前及相邻 8 个单元中的已接受结果，并仍用原双轴严格 `< 0.8 * template size` 谓词决定抑制。`ImageMatcher.findAll` 的唯一 NMS 连接改用该 helper，删除原 `removeAt/removeAll/再排序` 实现。测试内保留原算法作行为参考。
- 为什么不构成功能变更：排序 key 与稳定 tie 顺序、双轴重叠谓词、严格边界及“存在更早 accepted 重叠则抑制”的决策均原样保留。空间单元边长是重叠阈值的向上取整，保证可能重叠的两点必在同格或相邻格，同格内则至多只能接受一点；只改变查找方式，不改变匹配结果、公开 API、数据或业务规则。
- 修复后验证：固定环境聚焦 `FindImageModuleTest` 6 项通过，32 个 task 全部执行并 `BUILD SUCCESSFUL in 29s`；强制 OpenCV＋interaction 联合测试也实际执行 32 个 task 并成功，8 suites/28 tests/0 failures/0 errors/0 skipped。随后用 `--rerun-tasks --no-configuration-cache` 强制完整 app JVM 测试，32 个 task 全部执行、`BUILD SUCCESSFUL in 27s`，153 份同批 XML 为 699 tests/0 failures/0 errors/0 skipped，生成跨度 0 秒。结构检查确认 stable sort、原阈值、紧凑网格/相邻检查、无 `removeAt(0)/removeAll`、唯一调用及旧 private NMS 删除；RH-153～RH-156/OpenCV 资源与结果不变量同时通过。`git diff --check`、空暂存区、tracked assets 与工作区数量核对均通过。
- 当前 diff 与风险：`FindImageModule.kt` 包含 RH-153/RH-154/RH-156/RH-158 累计 125 行增加/85 行删除，现有未跟踪 `FindImageModuleTest.kt` 为 132 行；无 commit。生产坐标由受屏幕边界限制的 matcher 产生，紧凑网格尺寸因而受屏幕与模板尺寸约束；若后续等价性测试失败、输出顺序/数量差异或新调用引入非屏幕负坐标/稀疏极大坐标，以新证据重开；本项正式修复一次，未使用生产补救。

### RH-159 — FindImage 编辑器销毁后仍运行 holder 协程

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/FindImageModuleUIProvider.kt + ViewHolder.scope/onDestroy + 生命周期/资源释放 + holder 自有 SupervisorJob 从未在编辑器销毁或重建时取消`
- 状态：`fixed`
- 证据与根因：`createEditor` 为每个 holder 创建无父 Job 的 `CoroutineScope(Dispatchers.Main + SupervisorJob())`，相册结果会在该 scope 编码并回写 holder，截图路径会在同一 scope 挂起等待 overlay、编码并回写 UI；`ViewHolder` 没有覆盖基类的空 `onDestroy()`。`ActionEditorSheet` 已在 `onDestroyView` 与每次自定义编辑器重建前调用 holder cleanup（RH-100），但该调用对 FindImage 当前无效。因此活动任务会在旧编辑器销毁后继续持有 holder、View、回调和 context，完成时还可尝试更新已失效 UI；这是确定性的生命周期所有权缺口，不依赖 GC 时机。相邻 `AdjustImageEditorViewHolder` 使用同一自建 scope 模式，并在同一 cleanup 契约中调用 `uiScope.cancel()`，已有回归测试证明这一项目模式。
- 涉及文件和符号：`FindImageModuleUIProvider.ViewHolder.scope/onDestroy`、`createEditor`、`pickImageFromGallery` 两条结果路径、`captureAndCropScreen`；cleanup 调用方为 `ActionEditorSheet.onDestroyView/renderUiModel`。
- 预期不变量：holder 存活期间的相册选择、截图、压缩、预览和参数回调保持不变；holder 销毁时取消其当前及后续工作，销毁后不再更新旧 View 或回调旧编辑会话。公开参数、Base64 数据格式、权限、截图交互、成功/失败提示和业务规则不变。
- 修改前工作区核对：2026-08-07 13:11 CST，分支/HEAD 不变；目标开始时没有用户改动，当前 101 个 tracked 与 65 个 untracked 文件均属本目标，暂存区为空，`git diff --check` 和 tracked assets 检查通过。目标 provider 当前无 diff，计划扩充的现有 `FindImageModuleTest.kt` 只含 RH-153/RH-156/RH-158 已关闭测试；本项不会覆盖用户改动或重开旧项。
- 计划修改与验证：先在现有同包 JVM 测试中 Unsafe 构造 holder，向公开 scope 注入真实 `SupervisorJob`，启动 `awaitCancellation()` 工作后调用 `onDestroy()`；当前空实现应在 1 秒内以 timeout 失败，测试 finally 主动取消 scope，避免 RED 泄漏。最小生产补丁仅覆盖 `ViewHolder.onDestroy()`，取消并清空 scope；不新增 lifecycle owner、抽象或依赖。转绿后运行 FindImage 聚焦测试、强制 interaction 联合和完整 app JVM 测试，并以源码结构检查确认 holder cleanup、两个 launch 仍归属同一 scope、ActionEditor 两个 cleanup 调用和 RH-153～RH-158 不变量保持。
- 修复前验证：在现有 `FindImageModuleTest` 增加真实 scope 生命周期测试后，固定环境 `:app:testDebugUnitTest --tests '...FindImageModuleTest' --rerun-tasks --no-configuration-cache` 的 32 个 task 全部实际执行；原有 6 项通过，新增 `destroy cancels active editor work` 在 `onDestroy()` 后等待取消时精确以 `TimeoutCancellationException` 失败，XML 为 7 tests/1 failure/0 errors/0 skipped，exit 1。测试 finally 随后取消 scope，没有遗留协程；生产 provider 尚未为 RH-159 修改，得到有效行为 RED。`git diff --check` 与强制 buildDex 后 tracked assets 检查仍通过。
- 修改内容：只在 `FindImageModuleUIProvider.ViewHolder` 覆盖 `onDestroy()`，对 nullable scope 调用 `cancel()` 后清空字段；没有改变 scope 创建、三个既有 launch、相册回调、截图、编码、预览或参数读取。现有 `FindImageModuleTest` 增加一项真实挂起协程的销毁取消测试，RED 超时时的 finally 也负责自清理。
- 为什么不构成功能变更：只让既有 holder cleanup 契约实际终止旧编辑器拥有的异步工作；当前编辑器存活时的全部行为不变，销毁后的 UI 写入本就不属于有效交互。没有改变产品能力、参数、输出、权限、日志或持久格式。
- 修复后验证：同一固定环境聚焦类的 7 项全部通过，32 个 task 实际执行并 `BUILD SUCCESSFUL in 27s`；强制 interaction＋OpenCV 联合测试也执行 32 个 task，8 suites/29 tests/0 failures/0 errors/0 skipped。随后强制完整 app JVM 测试执行 32 个 task 并 `BUILD SUCCESSFUL in 28s`，153 份同批 XML 为 700 tests/0 failures/0 errors/0 skipped，mtime 跨度 4.706ms。确定性结构检查确认 holder cancel+null、唯一 scope 创建、三个 launch 归属、ActionEditor 两个 cleanup 入口以及 RH-153～RH-158 Bitmap/Mat/日志/quick-check/NMS 不变量全部通过；初次联合结构脚本仅因预期写成 `e::class` 而源码实际沿用 `e.javaClass` 误报安全日志，纠正脚本后未改生产代码即通过。`git diff --check`、空暂存区与 tracked assets 检查通过。
- 当前 diff 与风险：provider 相对基线只增加 5 行；现有未跟踪 `FindImageModuleTest.kt` 从 RH-158 的 132 行增至 172 行。取消发生在挂起/dispatcher 边界，不能中断恰在执行的不可中断 Bitmap 原生调用，但会阻止其后恢复到 Main 更新旧 UI；scope 生命周期根因已闭合。RH-159 正式修复一次，未使用验证驱动生产补救；仅在明确产品契约要求任务跨编辑器继续、销毁后仍发生旧 UI 更新，或相关测试失败时以新证据重开。

### RH-160 — FindImage 编辑器编码失败仍发布结果且异常路径不释放图像资源

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/FindImageModuleUIProvider.kt + uriToBase64/encodeImageToBase64 JPEG transaction + 错误传播/流与Bitmap所有权 + 两条路径忽略 compress Boolean 且只在成功尾部关闭或回收资源`
- 状态：`fixed`
- 证据与根因：截图与相册两条真实入口分别调用 `uriToBase64` 和 `encodeImageToBase64`，二者把 `compressedBitmap.compress(JPEG, 80, outputStream)` 的 Boolean 完全丢弃，随后无条件把当前字节（包括空或部分输出）编码为非 null Base64；调用方把非 null 当成功并覆盖 `template_uri`。仓内 `requireSuccessfulAgentScreenshotCompression`（RH-147）和 `requireSuccessfulImageCompression`（RH-106）已用回归测试固定 `Bitmap.compress=false` 表示编码失败、不得发布输出。两条路径又只在正常 Base64 生成后回收原图/缩放图，`compressBitmap`、compress、Base64 或后续日志异常均会让完整 Bitmap 等待 GC；相册路径还在 `decodeStream` 正常返回后才手工关闭输入流，解码异常会跳过 close。两条重复实现共享同一 JPEG 80/最大边 800 事务根因。
- 涉及文件和符号：`FindImageModuleUIProvider.uriToBase64`、`encodeImageToBase64`、`compressBitmap` 及两个 UI 调用点；现有对照为 `AgentUtils` 的 JPEG 门控/finally 和 `ImageModuleSupport` 的压缩门控、流 `use`、Bitmap identity cleanup。
- 预期不变量：成功时仍将同一原图按最大边 800、JPEG quality 80 编码为 NO_WRAP Base64，并保留相同成功日志、预览和参数回调；解码 null 仍返回 null。compress=false 必须走现有 null 失败路径而不发布空/部分数据；每个成功取得的输入流、原 Bitmap 与独立缩放 Bitmap 在成功、普通异常和取消退出前恰好关闭/回收一次，identity 结果只回收一次。公开参数、Base64 格式、截图/相册交互、权限和业务规则不变。
- 修改前工作区核对：2026-08-07 13:20 CST，分支/HEAD 不变；目标开始时没有用户改动，当前 102 个 tracked 与 65 个 untracked 文件均属本目标，暂存区为空，`git diff --check` 和 tracked assets 检查通过。provider 的唯一已有 diff 是已关闭 RH-159 的 holder cleanup，两个编码区块相对基线未改；现有 `FindImageModuleTest.kt` 为本目标未跟踪文件，本项不会覆盖用户改动或重开 RH-159。
- 计划修改与验证：先在现有同包测试增加三项 JVM 门控：compress=false 必须抛出预期 JPEG 编码失败、identity Bitmap 只回收一次、独立缩放 Bitmap 按缩放图→原图逆序回收；计划中的 `requireSuccessfulFindImageEditorCompression`/`releaseFindImageEditorBitmaps` 缺失时必须取得 unresolved-reference RED。最小生产补丁让两条解码入口共用一个私有同步 Base64 编码事务：检查 compress Boolean，并在 finally 调用测试过的 identity cleanup；相册输入流改用标准 `use`。不新增类、依赖、缓存或改变压缩参数。绿灯后运行聚焦、interaction＋OpenCV 联合、完整 app JVM 与源码事务结构检查。
- 修复前验证：实际加入成功/失败压缩门控与 identity/独立 Bitmap 两类所有权共四项测试。第一次固定环境聚焦编译按预期报告两个 helper 缺失，但两处未显式类型的回收 lambda 又产生 `it` 推断级联噪声；只把测试 lambda 参数标为 `Bitmap` 后重跑，30 个 Gradle task 全部实际执行，`:app:compileDebugUnitTestKotlin` 仅在测试第 25/31/42/53 行报告计划中的 `requireSuccessfulFindImageEditorCompression` 与 `releaseFindImageEditorBitmaps` 四处 unresolved reference，exit 1。生产 provider 编码区块尚未修改，得到有效 RED；强制 buildDex 未改 tracked assets。
- 修改内容：新增包内 JPEG Boolean 门控与 identity-aware Bitmap cleanup；`uriToBase64` 和 `encodeImageToBase64` 在各自既有错误边界内共用一个私有 `encodeBitmapToBase64`，该事务保持原最大边 800、JPEG quality 80 和 NO_WRAP Base64，且在 `finally` 中先回收独立缩放图、再回收源图。相册输入流改用标准 `use`，解码 null 仍按原路径返回 null。没有新增类、依赖、缓存或公开入口。
- 为什么不构成功能变更：修复既有失败结果与资源所有权偏离；成功输入产生的 JPEG/Base64、UI、参数和调用协议保持不变，只有平台明确报告编码失败时不再伪装成功。标准 `use`/finally 只改变退出后的资源状态。
- 修复后验证：固定环境聚焦 `FindImageModuleTest` 强制执行 32 个 task 并成功，XML 为 11 tests/0 failures/0 errors/0 skipped；interaction＋OpenCV 联合强制执行 32 个 task 并成功，8 suites/33 tests/0 failures/0 errors/0 skipped。随后强制完整 app JVM 测试执行 32 个 task 并 `BUILD SUCCESSFUL in 29s`，153 份同批 XML 为 704 tests/0 failures/0 errors/0 skipped，mtime 跨度 5.483ms。16 项确定性结构检查确认唯一 JPEG compress 受门控、两条入口共享编码器、输入流 `use`、无手工 close、finally/identity/逆序回收、RH-159 holder cleanup 和 RH-153～RH-158 关键不变量全部通过；`git diff --check`、空暂存区、102 tracked/65 untracked 归属和强制 buildDex 后 tracked assets 检查也通过。
- 当前 diff 与风险：provider 相对基线为 43+/27-，其中 RH-159 仅占 5+，RH-160 将两段重复编码替换为一个事务并新增两个最小门控；`FindImageModuleTest.kt` 从 RH-159 的 172 行增至 208 行，生产与测试均已纳入 `b43d0e81`。本地 JVM 不能执行 Android native Bitmap 编码，因此以 Android Boolean 契约、真实对象 identity 回收测试、接线结构和完整编译共同覆盖；成功像素编码仍由原 Android 实现。RH-160 正式修复一次，未使用验证驱动生产补救；仅在成功 Base64 差异、重复回收、流未关闭或相关测试失败时以新证据重开。

### RH-161 — FindImage 截图等待被调用方取消时跳过悬浮层清理

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/ui/overlay/ScreenCaptureOverlay.kt + captureAndCrop/dismiss + 生命周期/悬浮窗泄漏 + await 被调用方取消时跳过仅有 dismiss 而 overlay 自有 scope、WindowManager views、Bitmap 与 activeOverlay 继续存活`
- 状态：`fixed`
- 证据与根因：`FindImageModuleUIProvider.captureAndCropScreen` 是 `ScreenCaptureOverlay.captureAndCrop()` 的唯一生产调用方，并在 holder 自有 scope 中等待结果；已关闭 RH-159 使 `ActionEditorSheet.onDestroyView/renderUiModel` 调用 holder cleanup 时会确定性取消该 scope。`captureAndCrop()` 在设置静态 `activeOverlay`、创建 `CompletableDeferred` 并显示按钮后顺序执行 `resultDeferred.await()`、`dismiss()`；调用方取消会从 `await()` 抛出并跳过后一句。overlay 的 `scope = CoroutineScope(Main + SupervisorJob())` 没有父子关系，且拥有 `fabRoot`/`cropRoot` WindowManager 视图、`screenshotBitmap` 与静态 `activeOverlay` 引用，因此 holder 取消不会通过其他路径停止截图工作、移除窗口或释放 Bitmap。下一次 overlay 或进程退出可能间接清理，但旧窗口和引用在此之前持续存在。原始提交 `70017684` 已包含同一顺序等待，`77d94546` 又加入静态 active 所有权；没有证据表明取消后悬浮层应跨编辑器继续。
- 涉及文件和符号：`ScreenCaptureOverlay.captureAndCrop/cancelActive/dismiss`；唯一调用方 `FindImageModuleUIProvider.captureAndCropScreen`；取消入口 `FindImageModuleUIProvider.ViewHolder.onDestroy` 与 `ActionEditorSheet.onDestroyView/renderUiModel`。
- 预期不变量：`captureAndCrop()` 无论正常得到 URI/null、调用方取消，还是显示按钮/等待过程抛出普通异常，都必须经过其自有 cleanup 边界；返回值和原始异常/取消类型与内容原样传播。成功时的按钮、截图、裁剪、输出 URI 和并发 overlay 替换语义保持不变；不得在本项顺手修改 `dismiss()` 的逐视图异常隔离、PNG 编码、临时文件或 sibling overlay。
- 修改前工作区核对：恢复检查时分支为 `ai/repository-health`、HEAD `7cef39dde88a7dd8fa9546d1cc28a277a9d5ffe7`，工作区和暂存区均为空；目标开始时没有用户改动。当前仅本候选账本登记未提交，`ScreenCaptureOverlay.kt` 和计划新增的 overlay 测试均无现有 diff。
- 计划修改与验证：先新增同包纯 JVM 测试，以真实取消挂起、正常返回和进入等待前异常约束 cleanup 必须执行且结果/异常保持；计划中的最小包内执行边界缺失时先取得 unresolved-reference RED。生产补丁只让 `showFloatingButton()` 与 `resultDeferred.await()` 位于同一个 `try`，并在 `finally` 调用既有 `dismiss()`；为避免 Android WindowManager 测试依赖，使用最小包内 suspend 边界接线，不增加依赖、状态或产品分支。转绿后运行 overlay 聚焦测试、FindImage/interaction 相关测试、完整 app JVM 测试及源码结构检查。
- 修复前验证：新增三项 JVM 行为测试后，第一次强制聚焦编译除计划 helper 缺失外还因 unresolved 调用让 suspend lambda 失去期望类型而产生推断级联；只给测试补充显式 suspend/generic 类型并重跑。最终 RED 的 30 个 Gradle task 全部实际执行，`:app:compileDebugUnitTestKotlin` 仅在测试第 20、38、65 行以三处 `awaitScreenCaptureOverlayResult` unresolved reference 失败，exit 1；生产 `ScreenCaptureOverlay.kt` 尚未修改，得到有效 RED。
- 修改内容：新增一个 7 行包内 suspend 边界，以 Kotlin `try/finally` 执行传入 cleanup；`captureAndCrop()` 将既有 `showFloatingButton()` 与 `resultDeferred.await()` 放入同一个 block，并把既有 `dismiss()` 作为 cleanup。没有修改 `dismiss()` 本体、active overlay 规则、scope、视图、Bitmap、截图/裁剪流程、错误映射或依赖。
- 为什么不构成功能变更：只补齐既有悬浮层所有权在异常与调用方取消退出时的资源释放；正常 URI/null 返回和现有并发替换路径继续调用同一个 `dismiss()`，没有新增、删除或重定义产品能力、交互、公开 API、数据格式、权限或业务规则。
- 修复后验证：固定环境强制聚焦 `ScreenCaptureOverlayTest` 的 32 个 task 全部执行并 `BUILD SUCCESSFUL in 36s`，XML 为 3 tests/0 failures/0 errors/0 skipped；与 `FindImageModuleTest` 联合强制测试成功；interaction＋overlay 联合强制测试成功，8 suites/34 tests/0 failures/0 errors/0 skipped。随后固定环境 `:app:testDebugUnitTest --rerun-tasks --no-configuration-cache` 的 32 个 task 全部执行并 `BUILD SUCCESSFUL in 34s`，154 份同批 XML 为 707 tests/0 failures/0 errors/0 skipped，mtime 全部同一秒。源码结构断言确认 show 与 await 共用 finally-backed dismiss 边界，唯一生产调用方不变；`git diff --check` 与强制 buildDex 后 tracked `app/src/main/assets` 检查通过。
- 相关 commit 与风险：`6ef84c09` 中生产文件新增 9 行 helper、以 7 行接线替换原 4 行顺序语句，并新增 78 行 JVM 测试；同批包含当时账本更新。测试不能实例化真实 WindowManager，故用真实 coroutine cancellation 和生产执行边界覆盖退出语义，再以源码接线与完整 Android 编译确认 overlay 使用该边界。`cancelActive()` 原本就可能和返回后的 cleanup 重复调用幂等 `dismiss()`，本项保持该既有路径；逐视图 remove 异常仍按独立根因分类。RH-161 正式修复一次，未使用验证驱动生产补救；仅在取消后仍有 overlay 残留、正常结果改变或相关测试/接线变化时以新证据重开。

### RH-162 — 相册编码异常会把用户选择 URI 写入诊断日志

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/core/workflow/module/interaction/FindImageModuleUIProvider.kt + encodeImageToBase64 catch logging + 可诊断性/敏感信息 + ContentResolver 异常嵌入外部 sourceUri 且完整 throwable 被复制到 system log 与 crash buffer`
- 状态：`fixed`
- 证据与根因：相册入口以 `Intent.ACTION_PICK` 接受外部 provider 返回的任意 `data` URI，并传给 `ContentResolver.openInputStream(sourceUri)`。Android AOSP `ContentResolver.openAssetFileDescriptor` 在 provider 缺失、恢复失败等分支明确构造 `FileNotFoundException("No content provider: " + uri)`、`("Failed opening content provider: " + uri)`，因此异常消息会包含完整用户选择 URI（[平台源码](https://android.googlesource.com/platform/frameworks/base/+/master/core/java/android/content/ContentResolver.java#1864)）。当前 catch 把 throwable 交给 `DebugLogger.e`；该 logger 既调用 `android.util.Log.e(..., throwable)`，又把 `throwable.stackTraceToString()` 无条件加入最近 200 条 crash buffer，调试开关关闭也会保留。调用方只根据 null 恢复旧模板并显示既有通用编码失败 Toast，不需要 URI 或异常消息。
- 涉及文件和符号：`FindImageModuleUIProvider.pickImageFromGallery/encodeImageToBase64`；日志落点 `DebugLogger.e/recordLog/getRecentLogsForCrash`；Android 平台边界 `ContentResolver.openInputStream/openAssetFileDescriptor`。
- 预期不变量：相册 URI、输入流、解码、JPEG/Base64、旧值恢复、回调和 Toast 完全不变；失败日志仍必须保留稳定阶段与异常类型，但不得包含 throwable message、sourceUri 或可逆内容。截图自有 temp URI catch 和其他日志不变。
- 修改前工作区核对：RH-161 提交后 HEAD 为 `6ef84c09cd1006fdd62cdfff21dd71d0f135fce4` 且工作区/暂存区为空；当前仅账本检查点与候选登记未提交。目标 provider 自 RH-160 的已提交编码事务后无新 diff，本项不会重开 RH-154/RH-160 或覆盖用户改动。
- 修改内容：只把 gallery 编码 catch 的一条 `DebugLogger.e(..., e)` 改为不携带 throwable 的 `error_type=${e.javaClass.simpleName}` 摘要；输入 URI、流、Bitmap、编码事务、返回值和调用方均未修改，也没有新增 helper、开关、分支或依赖。
- 为什么不构成功能变更：相册选择、解码、JPEG/Base64、失败时恢复旧值、回调和 Toast 完全不变；只阻止平台异常消息中的外部 URI 进入 system/crash logs，并保留稳定阶段和异常类型用于诊断。
- 修复前验证：对提交点 `HEAD:FindImageModuleUIProvider.kt` 运行精确源码门控，输出 `pre_fix_unsafe=true pre_fix_safe=false` 并按预期 exit 1；AOSP `ContentResolver` 当前源码再次确认 provider 缺失/恢复失败会把 `uri` 拼入 `FileNotFoundException`，`DebugLogger.e(..., throwable)` 又会把完整 stack trace 写入 system log 与最近 200 条 crash buffer。该改动客观上仅替换一条无分支日志字段，按 TDD skill 单行例外不新增独立单元测试。
- 修复后验证：同一当前源码门控输出 `current_unsafe=false current_safe=true`、exit 0。固定环境强制聚焦 `FindImageModuleTest` 成功（31s，32 个 task 全部执行）；interaction 全包加 `ScreenCaptureOverlayTest` 成功（31s，32 个 task 全部执行，相关 8 suites/34 tests/0 failures/0 errors/0 skipped）；随后强制完整 app JVM 测试成功（43s，32 个 task 全部执行），154 份同批 XML 为 707 tests/0 failures/0 errors/0 skipped，mtime 跨度 0.006 秒。上下文恢复后的提交前复验再次以固定环境强制运行聚焦测试与完整 `:app:testDebugUnitTest --rerun-tasks --no-configuration-cache`，两轮均为 32 个 task 全部执行并 `BUILD SUCCESSFUL`，分别耗时 53s 与 35s；最终 154 份 XML 为 707 tests/0 failures/0 errors/0 skipped，mtime 跨度 0.005 秒。`git diff --check`、空暂存区与强制 buildDex 后 tracked Core assets 检查均通过。
- 相关 commit 与风险：`1ace9970` 中生产 diff 精确 1+/1-，同批包含当时账本更新。异常类型的 `simpleName` 在匿名异常类上可能为空，但稳定阶段仍保留且不会泄露 URI；若后续日志重新携带 throwable/sourceUri、相关验证失败或诊断明确证明异常类型不足，以新证据重开。本项正式修复一次，未使用生产补救。

### RH-163 — 截图悬浮层首个视图移除异常会跳过全屏裁剪层清理

- 指纹：`app + app/src/main/java/com/chaomixian/vflow/ui/overlay/ScreenCaptureOverlay.kt + dismiss + 生命周期/悬浮窗泄漏 + fabRoot 与 cropRoot 共用单一 try 导致前者移除异常跳过后者`
- 状态：`fixed`
- 证据与根因：`dismiss()` 先清空静态 `activeOverlay`、取消自有 scope，再在一个 `try` 中依次移除 `fabRoot` 与 `cropRoot`；第一处抛异常会直接进入唯一 catch，第二处完全不执行。Android 当前 AOSP `WindowManagerGlobal.removeView` 会在目标 View 不再登记时通过 `findViewLocked(..., required=true)` 抛出 `IllegalArgumentException("View=... not attached to window manager")`（[平台源码](https://android.googlesource.com/platform/frameworks/base/+/master/core/java/android/view/WindowManagerGlobal.java#588)）。同文件 `showCropView()` 已显式 catch 悬浮按钮移除异常并继续创建、组装和 `addView(cropRoot)`，因此可形成 `fabRoot` 仍为非空陈旧引用而不透明全屏 `cropRoot` 已附着的状态；后续 dismiss 再遇同一未附着异常时会跳过全屏层清理。WindowManagerGlobal 会继续持有已附着 View，View 的 toolbar/crop callbacks 又捕获 overlay，且 `activeOverlay` 已清空，结果不是一次 GC 延迟，而是可持续遮挡/拦截屏幕直到进程或外部窗口状态变化。RH-025 已在同仓 `UiInspectorService.cleanupViews` 用逐视图独立 catch 固定相同的多 overlay 清理不变量。
- 涉及文件和符号：`ScreenCaptureOverlay.showCropView/dismiss`、`fabRoot`、`cropRoot` 与 `activeOverlay`；唯一生产入口仍是 `FindImageModuleUIProvider.captureAndCropScreen`。平台边界为 `WindowManagerGlobal.removeView/findViewLocked`，同仓参考为 `UiInspectorService.cleanupViews`。
- 预期不变量：dismiss 对两个可能存在的 WindowManager View 各尝试一次；任一移除失败不得阻止另一个，成功移除时仍清空对应字段，失败字段保持现有可重试状态。静态 active ownership、scope 取消、Bitmap 延迟回收、正常按钮→裁剪转换、URI/null 结果、日志、公开 API、权限和交互均不变；不得在本项修改 `showCropView()`、裁剪编码、临时文件或 `RegionSelectionOverlay`。
- 修改前工作区核对：分支为 `ai/repository-health`、HEAD `1ace9970ecfdc9cff53795bd8c44a326716de4b0`；目标开始时没有用户改动。RH-162 已提交，生产代码与测试工作区为空，暂存区为空；当前未提交内容只有本账本的提交检查点、复验记录与候选登记。`ScreenCaptureOverlay.kt` 及现有三项 `ScreenCaptureOverlayTest.kt` 均无 diff，本项不会覆盖用户改动或重开 RH-161。
- 修改内容与验证：现有同包 JVM 测试增加一项最小行为测试，让第一个移除操作抛 `IllegalArgumentException` 并断言第二个操作仍执行；包内 `removeScreenCaptureOverlayViews` 仅把两个现有 remove+字段清空块隔离为独立 best-effort 操作，保留“仅成功后清空字段”的既有语义，不增加依赖、状态或产品分支。
- 修复前验证：新增一项行为测试后，以固定环境强制运行 `:app:testDebugUnitTest --tests 'com.chaomixian.vflow.ui.overlay.ScreenCaptureOverlayTest' --rerun-tasks --no-configuration-cache`；30 个 Gradle task 全部实际执行，`:app:compileDebugUnitTestKotlin` 只在测试第 20 行以 `Unresolved reference 'removeScreenCaptureOverlayViews'` 失败，exit 1。生产 `ScreenCaptureOverlay.kt` 尚未为 RH-163 修改，得到有效 RED。
- 修复后验证：2026-08-25 以固定 OpenJDK 17 与 Android SDK 环境强制重跑同一聚焦命令，32 个 Gradle task 全部实际执行并 `BUILD SUCCESSFUL`，确认首个移除异常不再阻断第二个视图清理。当前风险仅为移除失败的字段仍保留以供既有重试路径使用；未改变 overlay 结果、编码、权限或交互。

## 验证记录

- `git status --porcelain=v1 -uall`：目标开始时无输出。
- `git diff --stat`：目标开始时无输出。
- `git diff --cached --stat`：目标开始时无输出。
- `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew tasks --all`：成功，确认 app 的 unit test/lint 与 core 的 test/check 入口。
- `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :core:test :app:testDebugUnitTest`：成功；`:core:test` 为 `NO-SOURCE`，app 单元测试通过。编译器警告留待对应代码批次分类。
- `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew :app:lintDebug`：成功，`0 errors, 1618 warnings, 9 hints`；RH-001 的 `AppBundleLocaleChanges` 为本批修复前失败信号，其余按目录批次逐项筛选，不能把警告数量本身当修复目标。
- RH-001 修复后重新执行同一 `:app:lintDebug`：成功；报告中已无 `AppBundleLocaleChanges`。警告总数仍显示 1618，故以具体 issue ID 消失而非总数作为聚焦判据。
- RH-002 修复后执行 `:app:processDebugMainManifest :app:lintDebug`：成功；`0 errors, 1617 warnings, 9 hints`，报告中无 `ExportedService`，RH-001 信号也未回归。
- RH-003 修复后执行 `:app:processDebugResources`：成功；两份 XML 通过 `xmllint --noout`，三处凭据排除规则计数断言通过，`git diff --check` 通过。
- RH-004 测试先红：聚焦 `:core:test --tests com.chaomixian.vflow.server.worker.ShellCommandExecutorTest` 在 helper 不存在时因 unresolved reference 失败。
- RH-004 修复后：同一聚焦测试成功（2s）；`:core:check` 成功（1s）；大 stderr 回归测试实际执行。
- RH-005 测试先红：聚焦 `IActivityManagerWrapperTest` 在 helper 不存在时因 unresolved reference 失败。
- RH-005 修复后：同一聚焦测试成功（1s），`:core:check` 成功（775ms），`git diff --check` 通过。
- RH-006 修复后：`:core:check` 成功（1s），`git diff --check` 通过；该单行 Android 生命周期修复没有可运行的纯 JVM 设备替身测试。
- RH-007 修复后：`:core:check` 成功（1s），`git diff --check` 通过；Android binder/隐藏 API 路径以确定性控制流和编译验证，未伪造设备测试。
- RH-008 修复后：NDK 28.2 四 ABI 同时成功构建两个 native binary；`:core:check` 成功（413ms）；`git diff --check` 通过。
- RH-009 测试先红：聚焦 `ProcessProbeTest` 在 probe/helper 不存在时因 unresolved reference 失败；修复后同命令成功（1s），`:core:check` 成功（672ms），`git diff --check` 通过。
- RH-010 修复后：`:core:check` 成功（1s），`git diff --check` 通过；Android InputEvent/binder 路径以确定性控制流与编译验证，未引入伪设备测试框架。
- RH-011 证据/红绿：compileSdk 36 `javap` 证实字段契约；聚焦 parser 测试先 unresolved reference，修复后成功（1s）；`:core:check` 成功（691ms），`git diff --check` 通过。
- RH-012 测试先红：聚焦 `ReplaySpeedTest` 在速度 helper 不存在时因 unresolved reference 失败；修复后同命令成功。恢复上下文后强制重跑聚焦测试与完整 `:core:check`，两者均成功（各 1s，相关 task 全部实际执行）；`git diff --check` 通过。
- core 批次收尾：`javap` 确认 RH-015 的 DisplayManager 重载契约；静态调用链完成 RH-013 至 RH-018 分类；`core/src/cpp/build/` 由 `core/src/cpp/.gitignore` 排除，`app/src/main/assets` 无 diff；未运行会覆写 tracked `vFlowCore.dex` 的 `buildDex`，因为 `:core:check --rerun-tasks` 已覆盖本批 JVM 编译和测试且本轮不授权重建二进制资产。
- RH-019 测试先红：修正测试自身的 Java API 兼容错误后，聚焦测试仅因脚本 helper 不存在而 unresolved reference；修复后聚焦测试成功（4s），完整 app JVM 测试成功（1s），`git diff --check` 通过，tracked Core DEX/版本文件无变化。
- RH-020 测试先红：聚焦 `ExecutionUIServiceTest` 因 pending request API 不存在而 unresolved reference；修复后聚焦测试成功（4s），完整 app JVM 测试成功（1s）；全局 deferred 引用归零、完成路径 ID 路由静态检查和 `git diff --check` 均通过。
- RH-021 修复后：静态断言确认 IME 不再记录 Base64/明文载荷；固定环境完整 app JVM 测试成功（4s，编译与 test task 实际执行），`git diff --check` 通过。
- RH-022 测试先红：聚焦真实交互 shell 测试因并发排流 helper 不存在而 unresolved reference；修复后聚焦测试成功（4s），1 MiB stderr 正常完成，完整 app JVM 测试成功（1s）。
- RH-023 测试先红：新增直接 `sh -c` 进程用例因共享等待 helper 不存在而 unresolved reference；修复后聚焦测试类成功（3s），Root/Shizuku 两种进程形态均完整排空 1 MiB stderr，完整 app JVM 测试成功（1s）。
- RH-024 至 RH-026 修复后：每项分别执行完整 app JVM 测试并成功（各 3s）；静态断言确认 Shizuku 命令与 GKD selector 不再完整写入日志，UiInspector 销毁走逐视图清理；仅保留既有 deprecated warning。
- RH-027 lint 红绿：修复前 fresh `:app:lintDebug` 成功（1m25s）并稳定报告 pointer `DrawAllocation`；复用 RectF 后 fresh lint 成功（1m21s）且该 issue 消失，完整 app JVM 测试成功（2s）。
- RH-028 测试先红：动画完成门控 helper 不存在时聚焦测试 unresolved reference；修复后聚焦测试成功（3s），覆盖取消跳过与自然完成；完整 app JVM 测试成功（1s）。官方 Animator 契约确认 cancel 后仍发送 end 回调。
- RH-029 测试先红：SDK 类型选择 helper 不存在时聚焦测试 unresolved reference；修复后聚焦测试成功（3s）；fresh `:app:lintDebug` 成功（1m19s）且 `InlinedApi` 消失；完整 app JVM 测试成功（1s）。
- services 批次收尾：RH-030 至 RH-038 已分别标记 `deferred` 或 `rejected`，没有 `candidate`；最后一次 fresh app lint 与完整 app JVM 测试均成功，`git diff --check` 通过，tracked Core DEX/版本文件无变化。
- RH-039 资源红绿：本地 500 响应测试在旧实现返回后观测到连接池仍有 active 连接而失败；四处加入 `use` 后聚焦测试成功（5s），完整 app JVM 测试成功（4s），四处静态资源作用域断言、`git diff --check` 与 tracked Core assets 检查均通过。
- RH-040 时间红绿：固定 Asia/Shanghai 的两项测试在旧实现分别以错误本地日期和相对日失败；两处输入 formatter 指定 UTC 后聚焦测试成功（17s），完整 app JVM 测试成功（5s），`git diff --check` 与 tracked Core assets 检查通过。
- RH-041 分页红绿：线上公开 API 核对到 53 条、默认 page 2 Link；本地两页测试先因分页入口不存在 unresolved reference，修复后聚焦成功（18s）并验证 100 条首请求、next 跟随和顺序合并；完整 app JVM 测试成功（2s），`git diff --check` 与 tracked Core assets 检查通过。
- RH-042 空值红绿：官方 OpenAPI 核对三个 nullable 字段；本地 null JSON 在旧 DTO 产生 IOException/NPE 而分页用例仍通过，改为 nullable+`orEmpty()` 后聚焦测试类成功（16s），完整 app JVM 测试成功（3s），`git diff --check` 与 tracked Core assets 检查通过。
- data 第 4 批收尾：固定环境 fresh `:app:lintDebug` 成功（1m21s，lint analyze/report task 实际执行），报告对 5 个 data 文件无条目；最后一次完整 app JVM 测试成功（3s）；RH-043/RH-044 已分类、账本无 `candidate`，`git diff --check` 通过，tracked Core assets 无变化。
- RH-045 终态红绿：聚焦测试先因终态判定入口缺失而编译失败；最小 Boolean 判定接入完成通知和 finally 后，聚焦测试成功（12s），完整 app JVM 测试成功（1s），`git diff --check` 通过，tracked Core assets 无变化。
- RH-046 日志隔离红绿：聚焦测试先因实例日志存储入口缺失而编译失败；标准库并发 map/StringBuffer 存储接入后，实例隔离/独立清理/4000 次并发追加测试成功（8s），完整 app JVM 测试成功（1s），旧 workflowId 键与非线程安全 formatter 静态引用归零，`git diff --check` 及 Core assets 检查通过。
- RH-047 注册时序红绿：聚焦测试先因 registered launcher 缺失而编译失败；lazy-create/register/start 接入后，零挂起 block 的 registered→started 顺序测试成功（8s），完整 app JVM 测试成功（2s），静态注册点、`git diff --check` 与 Core assets 检查通过。
- RH-048 运行 registry 红绿：聚焦测试先因 registry 类型缺失而编译失败；双层 ConcurrentHashMap 接入后，基本语义与 8000 次并发注册/注销+读取测试成功（7s），完整 app JVM 测试成功（4s），旧普通 MutableList 引用归零，`git diff --check` 与 Core assets 检查通过。
- RH-049 重入原子性红绿：聚焦 reflection 测试在旧 execute 的 synchronized flag 断言处真实失败；增加单行 `@Synchronized` 后聚焦成功（8s），完整 app JVM 测试成功（1s），`git diff --check` 与 Core assets 检查通过。
- RH-050 Break 状态红绿：聚焦测试先因循环状态清理入口缺失而 unresolved reference；按 pairing ID 与栈顶类型精确弹出一帧后，四项嵌套/条件/不匹配测试成功（14s），完整 app JVM 测试成功（2s），静态接入、`git diff --check` 与 Core assets 检查通过。
- RH-051 子失败传播红绿：聚焦测试先因内部失败载体/传播入口缺失而 unresolved reference；子作用域专用传播接入后，原始 Failure 保真与根作用域不抛测试成功（4s），完整 app JVM 测试成功（1s），静态副作用顺序、`git diff --check` 与 Core assets 检查通过。
- RH-052 父子栈隔离红绿：聚焦测试先因子上下文工厂缺失而 unresolved reference；新子栈接入后，栈对象/初始状态/父帧不变测试成功（10s），完整 app JVM 测试成功（2s），静态字段继承、`git diff --check` 与 Core assets 检查通过。
- RH-053 工作目录边界红绿：聚焦测试先因 UUID 路径工厂缺失而 unresolved reference；只用可信 token 命名后，规范化直接父目录/叶名测试成功（10s），完整 app JVM 测试成功（1s），实例 ID 格式、`git diff --check` 与 Core assets 检查通过。
- RH-054/RH-055 执行引擎分类：静态追踪确认 inline 脚本源码进入 system/crash/detailed logs，且同步 Rhino/Luaj 循环不会响应协作式 timeout/stop；两项都因可靠修复需扩大诊断或解释器取消边界而标记 deferred，无代码 diff。
- RH-056 Iterable 转换红绿：真实 Rhino 聚焦测试在旧实现以 iterator 实际 2 次失败；缓存单次物化后聚焦测试成功（7s），完整 app JVM 测试成功（1s），静态唯一 `toList`、`git diff --check` 与 Core assets 检查通过。
- RH-057 Lua proxy 迭代红绿：计数 keys iterator 在旧实现观测到查找首项后继仍访问全部 4 个 key 而失败；按需扫描后聚焦两项测试成功（5s），完整 app JVM 测试成功（1s），两个 `keys.toList` 引用归零、`git diff --check` 与 Core assets 检查通过。
- `core/execution` 子批收尾：RH-054/RH-055 deferred、RH-058 rejected；ExecutionStateBus、其余上下文/转换/范围解析小文件和现有测试复核未发现新的合格项。fresh app lint 成功（1m45s，0 errors/1615 warnings/9 hints），但发现 RH-046 新 formatter 的 `ConstantLocale`，已按新证据登记 RH-059 candidate。
- RH-059 lint 补救：formatter 改为 Locale.ROOT 后 fresh lint 成功（2m14s），目标 warning 消失且报告为 0 errors/1614 warnings/9 hints；完整 app JVM 测试成功（4s），`git diff --check` 与 Core assets 检查通过。`core/execution` 无 candidate，子批正式关闭。
- RH-060 全局变量并发红绿：三个快照 mutator 的 reflection 契约在旧实现失败；单例方法同步后聚焦测试成功（6s），完整 app JVM 测试成功（2s），静态注解、`git diff --check` 与 Core assets 检查通过。
- RH-061 工作流并发红绿：静态调用链与本地 NanoHTTPD 2.3.1 字节码确认同一 manager 存在并发请求线程，且全仓还有多个 manager 实例；聚焦测试先因共享入口缺失而 unresolved reference，companion monitor 接入四条整表写入口后聚焦成功（21s），完整 app JVM 测试成功（2s），静态写点、`git diff --check` 与 Core assets 检查通过。
- RH-062 产品契约分类：较早诊断文档要求只检查不执行，但后续提交 `63abdf34` 在一个原子功能改动中明确加入真实执行、执行 UI 跟踪和“开始执行工作流”双语文案；按后续契约 rejected，无代码 diff。
- RH-063 约束取消红绿：fake constraint 抛 CancellationException 时旧 evaluator 返回 blocked，聚焦测试以缺少预期异常真实失败；显式重新抛出取消后聚焦 7 项成功（7s），完整 app JVM 测试成功（3s），静态边界、`git diff --check` 与 Core assets 检查通过。
- RH-064 文件夹并发红绿：FolderHandler 的三个 mutating endpoint 共用并发请求线程下的 FolderManager，底层 save/delete 都是整表 read-modify-write；聚焦测试先因共享入口缺失而 unresolved reference，companion monitor 接入后聚焦成功（10s），完整 app JVM 测试成功（6s），静态写点、`git diff --check` 与 Core assets 检查通过。
- `core/workflow` 顶层子批收尾：完整复核 normalizer、enum migration、jump reference updater、reverse generator、visuals、permission recovery 及对应测试，未发现新合格修复项；Tile 快照写入因当前只有单一 UI writer 低于候选门槛。账本无 `candidate`，`git diff --check` 通过，暂存区为空，tracked Core DEX/版本资产无变化。自动权限恢复的取消线索按调用边界转入后续 permissions 批次，不在未完成根因调查时局部修补。
- RH-065 模块路径红绿：任意导入 manifest ID 可让安装/删除递归操作逃出 modules 根；聚焦测试先因共享路径入口缺失而 unresolved reference，canonical 直接子目录边界接入预检/提交/删除后聚焦成功（11s），完整 app JVM 测试成功（3s），静态三入口、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-066 注册表原子性红绿：运行期删除在 IO 线程清空并逐项重建普通 MutableMap，后台执行可观察中间态；聚焦测试先因共享事务入口缺失而 unresolved reference，同一 object monitor 覆盖全部 registry 入口及整段删除重建后聚焦成功（14s），完整 app JVM 测试成功（2s），静态同步边界、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-067 staging 生命周期红绿：缺 manifest/script/ID 或解压异常后会永久保留完整 staging，嵌套 ZIP 成功也只删子目录；聚焦测试先因统一失败清理入口缺失而 unresolved reference，失败递归清理和会话 stagingRoot 接入后聚焦成功（最终干净重跑 1s），完整 app JVM 测试成功（2s），静态失败出口/成功清理根、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-068 会话取消红绿：两个冲突对话框取消/跳过只清空状态且 commit 异常也不释放；聚焦测试先因显式 discard API 缺失而 unresolved reference，四条可见取消出口与 commit finally 共用 disposal 后聚焦成功（5s），完整 app JVM 测试成功（2s），静态清理顺序、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-069 提交错误红绿：缺失 source 和不完整模块 loader 的聚焦测试先因文件 helper 缺失/private Unit loader 而编译失败；检查已有文件操作 Boolean、source 前置条件与 loader Boolean 后聚焦成功（4s），完整 app JVM 测试成功（2s），success 前置条件、批量加载容错、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-070 取消线索分类：完整追踪三个 ScriptedModule 调用方的 progress callback 与 Lua/JS bridge，当前没有可在 broad catch 内产生父 Job CancellationException 的生产路径；RH-055 已覆盖同步解释器边界，本项 rejected，无代码 diff。
- RH-071 输入来源红绿：VObject 迁移前实现和用户模块文档都要求 flag=false 保留原参数；聚焦测试先因来源入口缺失而 unresolved reference，按 flag 选择 variables/magicVariables 后两项成功（4s），完整 app JVM 测试成功（4s），静态来源、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-072 复杂类型红绿：官方用户模块图像链与 image/file VType 提交证明复杂类型应跨 Lua 边界保真；真实 Luaj 往返旧实现两项均失败，受限 userdata 后成功（3s）；输出包装测试先因入口缺失而 unresolved reference，image/file 分支后联合 6 项成功（3s），完整 app JVM 测试成功（2s），静态链、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-073 manifest 惰性校验红绿：验证工厂缺失时聚焦测试 unresolved reference；接入后 inputs/outputs/permissions 三类 null 元素均在注册前被拒绝，合法用例另暴露 RH-074；RH-074 修复后聚焦 4 项全部成功（4s），静态确认 register 位于三个访问器预计算之后。
- RH-074 可选元数据红绿：文档把 category/author/version 标为可选，生产 Gson 省略字段时合法用例在 ActionMetadata category 非空检查处真实失败；数据模型如实 nullable 并在 ScriptedModule 边界回退既有默认值后聚焦成功（4s），完整 app JVM 测试成功（2s），`git diff --check`、暂存区与 Core assets 检查通过。
- RH-075 magic_variable 默认值红绿：生产 Gson 解析省略字段时旧实现实际为 false，聚焦测试 3 项中该用例真实失败而显式 false 通过；nullable 外部字段加唯一消费点 true 回退后聚焦成功（4s）、scripted 包测试成功（1s）、完整 app JVM 测试成功（1s），静态映射、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-076 安装预检时序红绿：RH-073 的畸形 JSON 能通过原 prepare 并在 commit 删除/复制后才失败；新 preflight 测试先因会话验证入口缺失而 unresolved reference，复用现有校验后 2 项成功（3s）、scripted 包成功（757ms）、完整 app JVM 测试成功（1s），静态顺序、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-077 enum options 红绿：生产 Gson 的缺失 options 与 `[null]` 两项在旧转换都未抛异常，聚焦 6 项中两个 `assertThrows` 真实失败；外部元素可空建模与文档规则校验后聚焦成功（4s）、scripted 包成功（832ms）、完整 app JVM 测试成功（2s），静态预检链、`git diff --check`、暂存区与 Core assets 检查通过。
- scripted 子批收尾：RH-078 因缺少资源上限契约 deferred；RH-079～RH-082 分别按明确覆盖确认、不可达手工目录状态、无可见故障的重复加载及无碰撞证据分类 rejected。固定环境 fresh `:app:lintDebug` 成功（1m16s，analyze/report task 实际执行），报告为 `0 errors, 1614 warnings, 9 hints` 且 ModuleManager/ModuleManifest/ScriptedModule 与新增测试无条目；最后一次完整 app JVM 测试成功（2s），账本无 candidate，`git diff --check`、暂存区和 Core assets 检查通过。
- RH-083 弱等于红绿：新增边界测试后旧实现的 70 项聚焦测试仅在空字符串与非空文本断言处失败；删除错误 empty-OR 提前返回后同一 70 项成功（4s），完整 app JVM 测试成功（1s），集合/空容器/数值不变量、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-084 Else 配对红绿：7 步合法嵌套结构在旧实现把已闭合 Loop 内的 inner If 当成 outer Else 所属条件，聚焦测试以期望 Signal、实际 Success 失败；复用同 pairing BlockNavigator 并删除混合计数 helper 后聚焦成功（4s），完整 app JVM 测试成功（2s），`git diff --check`、暂存区与 Core assets 检查通过。
- RH-085 数字次数红绿：聚焦 4 项中既有两个整数样式字符串用例始终通过，旧实现的静态 Number 与运行时 VNumber 两项都报告接受 `[2.5, Infinity, 1.0E20]`；统一精确 Long 解析后聚焦成功（3s），完整 app JVM 测试成功（2s），`git diff --check`、暂存区与 Core assets 检查通过。
- RH-086 UI 等待取消红绿：首版直接 coroutine 测试因 local Android Log stub 失败而作废；可测试传播边界随后先以 unresolved reference 有效变红，接入现有 catch 后聚焦成功（4s），完整 app JVM 测试成功（2s），同一取消对象保真、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-087 UI closure 红绿：旧实现的 register→unregister→notifyClosed 真实重建 key，聚焦测试行为失败；同步 closure 测试再因 API 缺失编译失败。replace+tryEmit 接入两个宿主后聚焦 2 项成功（3s），完整 app JVM 测试成功（2s），closed event/state/tombstone、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-088 返回事件顺序红绿：真实 flow 顺序测试先因同步投递入口缺失而 unresolved reference；Activity 在 finish 前调用 tryEmit 后聚焦 3 项成功（4s），依次收到 back_pressed/closed 且 RH-087 两项无回归；完整 app JVM 测试成功（1s），`git diff --check`、暂存区与 Core assets 检查通过。
- logic/constraint/UI block 子批收尾：RH-089 因缺少停止后宿主所有权语义与可靠跨宿主关闭协议 deferred；逻辑、约束、块导航/范围、编辑器结构和 UI session 调用链无 candidate，下一位置进入 module/data。
- RH-090 时区解析红绿：错误 ID 的 validate/execute 两项在旧实现分别返回 valid/Success，聚焦 4 项中仅这两项失败；共享严格解析后 4 项成功（4s），完整 app JVM 测试成功（2s），六类合法 ID、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-091 时区格式红绿：固定 instant 的 ISO offset/weekday helper 测试先因入口缺失而 unresolved reference；`XXX` offset 与显式 weekday timezone 接入后聚焦 6 项成功（3s），完整 app JVM 测试成功（2s），RH-090 兼容用例、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-092 随机范围红绿：0～4294967294、步长 1 的 Long 步数测试先因计算入口缺失而 unresolved reference；有限范围/Long 边界接入并改用 LongRange 后聚焦 3 项成功（5s），完整 app JVM 测试成功（2s），小数步长与非法范围、`git diff --check`、暂存区和 Core assets 检查通过。
- RH-093 JSON 类型红绿：模块 execute 首版测试因 Android JSONObject stub 作废；撤回实现后，最小假容器边界测试先因转换入口缺失而 unresolved reference。递归 VObject 映射首次因 sentinel 相等比较触发 stub equals 失败，按一次补救改为 identity 后聚焦 2 项成功（2s），完整 app JVM 测试成功（2s），静态接入、`git diff --check`、暂存区和 Core assets 检查通过。
- RH-094 文本拼接红绿：当前 VObject 契约下旧 String/List 判断恒不成立，公开 execute 用例先以合法 VList 进入错误分支而失败；规范 VList getter 接入后首次验证暴露 data class 调试 toString，按一次补救显式使用 asString。最终聚焦 5 项成功（2s）、完整 app JVM 测试成功（2s），旧恒假分支、`git diff --check`、暂存区与 Core assets 检查均通过。
- RH-095 字符端点红绿：index=1、count=Int.MAX_VALUE 的公开 execute 用例在旧实现 expected `bc` / actual 空串；按剩余长度先限制 count 后，聚焦 1 项成功（3s）、完整 app JVM 测试成功（2s），单行生产 diff、`git diff --check`、暂存区与 Core assets 检查均通过。
- RH-096 缓冲区边界红绿：OpenJDK 实测零长数组读取连续返回 0；边界测试先因解析入口缺失而 unresolved reference，按既有 1024～65536 声明归一后聚焦 1 项成功（4s）、完整 app JVM 测试成功（2s），两条读取分配共用边界，`git diff --check`、暂存区与 Core assets 检查均通过。
- RH-097 创建目标红绿：历史 DocumentFile/双输入契约与 JDK 路径实测证明 `../` 会逃出所选目录；共享目标入口缺失时聚焦测试 unresolved reference，单段文件名边界接入本地/ADB 两处后聚焦 2 项成功（5s）、完整 app JVM 测试成功（3s），静态双调用点、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-098 Shell 空文件红绿：空 Base64 stdout 在 Root/Shizuku 分别被通用成功文案替换且 JDK 实测可解码为非空字节；framing 测试先因提取入口缺失而 unresolved reference，私有 marker 接入命令与 decode 边界后聚焦 3 项成功（10s）、完整 app JVM 测试成功（2s），Shell 语法、静态 producer/consumer、`git diff --check`、暂存区与 Core assets 检查通过。
- FileOperation 余项扫描：本地/content URI 资源关闭、Shell 路径/引用、五种操作的结构化结果与 WorkflowExecutor 异常边界均已核对；未发现 RH-096～RH-098 之外的新合格项。外部创建竞态、命令大小和未使用 UI 字段没有当前故障/契约/数据，未登记候选；扫描位置推进至 `VariableModuleUIProvider`。
- RH-099 持久 URI 分类：历史确认 GET_CONTENT 是为第三方文件管理器入口主动替换 OpenDocument，后续 content URI 支持又把结果长期保存并尝试持久授权；Android 官方契约确认 GET_CONTENT/OPEN_DOCUMENT 分别对应导入副本和长期原地访问，且第三方 Activity 不能直接响应后者。两种无功能变更要求无法用局部补丁同时满足，故 deferred；无代码/测试修改，`git diff --check`、暂存区与 Core assets 检查通过。
- RH-100 holder 生命周期修复：自定义 UI 重建路径会直接丢弃旧 holder，而 JavaScript holder 的既有 `onDestroy` 负责 `CodeEditor.release()`；在视图移除前增加一行现有 cleanup 调用后，固定环境完整 app JVM 测试成功（15s，生产 Kotlin 与 test task 实际执行），静态释放顺序、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-101 模式帮助红绿：布局默认 Share 文案且 Copy 状态恢复发生在帮助监听器注册之前；资源映射测试先因入口缺失 unresolved reference，初始恢复与既有监听器共用映射后聚焦 1 项成功（7s）、完整 app JVM 测试成功（2s），静态初始化顺序、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-102 生命周期红绿：真实 holder + 可控 scope 测试先因 owner 启动入口缺失 unresolved reference；首次加载复用 holder scope、cleanup 调用标准 cancel 后聚焦成功（5s），完整 app JVM 测试成功（2s），detached IO scope 引用归零，`git diff --check`、暂存区与 Core assets 检查通过。
- RH-103 单行修复：全零输出与排除四边的确定性证据触发真正单行例外；首次补丁误命中卷积同名行，静态检查发现后按一次补救恢复并精确修改中值函数。最终联合编译/完整 app JVM 测试成功（4s），diff 仅中值输出改为输入快照，`git diff --check`、暂存区与 Core assets 检查通过。
- RH-104 候选基线：三条转换均由私有实现新建完整 Bitmap，execute 直接覆盖本模块拥有的 current copy 且只回收最终对象；12MP ARGB 副本约 48MB 的分配可由尺寸×4 直接证明。Gaussian blur pass 会消费前一 pass 的原地结果，未误记为重复计算。
- RH-104 所有权红绿：测试类型歧义在生产修改前收敛，干净红灯只剩两处 ownership helper 缺失；接入三个新 Bitmap 效果后聚焦 2 项成功（3s），完整 app JVM 测试成功（1s），identity/release、静态调用边界、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-105 资源边界：锁定 Material AAR 字节码证明缺失 valueFrom 默认为 0，合法负参数在首次绘制触发范围异常；修复前 XPath 为 11 个错误 value/3 个 valueFrom。改为 10 个 -100 下界和 4 个 0 下界后，资源处理成功（2s），强制重跑 621 项 app JVM 测试全部成功，静态范围、`git diff --check`、暂存区与 tracked Core assets 检查通过。
- RH-106 编码结果红绿：Android/AOSP 契约确认输出流写异常可被 native adapter 清除并只以 false 返回；共享门控测试先因入口缺失 unresolved reference，接入四个变换模块后聚焦 2 项成功（3s），完整 app JVM 测试实际执行且 623 项全部成功，静态四调用点、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-107 取消边界红绿：本地 Coil 2.7.0 字节码确认非 View execute 经 suspend `withContext` 且 CancellationException 原样抛出；共享门控测试先因入口缺失 unresolved reference，四个 catch 接入后聚焦 4 项成功（3s），完整 app JVM 测试实际执行且 625 项全部成功，异常 identity/普通异常、静态四调用点、SaveImage 无 diff、`git diff --check`、暂存区与 Core assets 检查通过。
- ApplyMask 余项分类：逐项核对唯一 mask option、文档 Lua 示例、Coil `allowHardware(false)`、`toSoftwareBitmap` identity、独立蒙版 Bitmap 和成功回收；未发现会改变结果或持续持有资源的新故障。异常时增加额外 recycle/finally 只有无 profile 的 GC 时机收益，未登记候选、无额外代码或测试修改。
- RH-108 所有权红绿：Android 官方/AOSP、Coil 2.7.0 与 AndroidX core-ktx 1.18.0 的契约/字节码共同证明 0 度全尺寸旋转可 alias Coil source；测试 lambda 的类型噪声在生产修改前收敛，干净红灯只剩两个共享入口 unresolved。identity-aware 回收接入 Rotate/Scale 后聚焦 6 项成功（3s），完整 app JVM 测试实际执行且 627 项全部成功，静态两调用点、无目标直接 recycle、`git diff --check`、暂存区与 Core assets 检查通过。
- Rotate 剩余边界分类：当前与 Android 10（API 29）AOSP 均为 `postRotate` 经 Skia sin/cos 产生非有限矩阵、`mapRect` 将非有限点界设为 NaN、`RectF.width/height` 保留 NaN、`Math.round(Float.NaN)` 得到 0，随后 Bitmap 工厂因非正尺寸抛出 `IllegalArgumentException`；模块现有 `catch (Exception)` 将其稳定转换为 Failure。固定 JDK 17 另实测 Double NaN/Infinity/最大值窄化及 Float NaN 舍入结果；有限旋转矩阵尺寸不会随角度幅值无界增长。本项低于候选门槛，无代码/测试 diff；工作区、暂存区、`git diff --check` 与 Core assets 状态仍与账本一致。
- RH-109 非有限比例红绿：锁定 Kotlin stdlib 与 Android 10/当前 AOSP native 链证明正 Infinity 会变成 `Int.MAX_VALUE × Int.MAX_VALUE` 并在分配失败时抛未被 Exception 捕获的 OOME；边界测试先只因共享入口缺失 unresolved reference。finite-positive 判定接入 Scale 的分配前 guard 后，聚焦测试成功（3s），完整 app JVM 测试实际执行且 628 项全部成功；静态检查、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-110 资源上限分类：有限正比例仍可构造接近 Int 上限或远超堆预算的目标尺寸，但项目没有最大比例/边长/像素/内存契约；任意阈值或自动降级都会改变当前能力，单纯捕获 OOME 也缺少安全恢复证据，故 deferred，无额外代码/测试 diff。
- RH-111 源流所有权红绿：close-tracking 测试先只因标准资源入口缺失 unresolved reference；取得源流后用单一 `use` 覆盖整个保存事务，聚焦测试成功（3s），完整 app JVM 测试实际执行且 630 项全部成功，正常早退/异常关闭、静态两个 copy/早退覆盖、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-112 pending 事务红绿：清理测试首轮有缺失签名引发的 lambda 推断级联，在生产修改前收敛后只剩三处事务入口 unresolved；未发布退出/异常统一 abandon、成功 update 后标记发布，聚焦测试成功（3s），完整 app JVM 测试实际执行且 633 项全部成功，静态 delete/mark 顺序、`git diff --check`、暂存区与 Core assets 检查通过。
- RH-113 publish 计数分类：API 返回受影响行数，但官方 MediaStore 示例与 AOSP 自有 pending publish 均忽略计数；刚 insert 的单项 URI 没有仓内并发删除/外泄路径，也无 0 返回样本，故 rejected。minSdk 29 使 pre-Q 输出路径不可达，其余 Q+ 输出错误均已显式失败或抛入现有边界；无代码/测试修改。
- RH-114 MIME/扩展红绿：`ACTION_GET_CONTENT image/*` 的真实导入链可返回无 URL 扩展的 content URI，而官方 API 要求用 `ContentResolver.getType` 查询其 MIME；五项决策测试先经一次测试签名噪声收敛为唯一入口 unresolved。provider MIME 与现有 MimeTypeMap 两向查询接入后，聚焦 17 项成功（3s），完整 app JVM 测试实际执行且 638 项全部成功；原始流复制、MIME/扩展配对、`git diff --check`、暂存区与 tracked assets 检查通过。`core/workflow/module/file` 无开放 candidate，分组关闭。
- RH-115 敏感日志修复：文件上传链原先无条件把完整富文本、变量表达式、VImage/URI 和异常堆栈写入 Logcat；全部改为现有工作流诊断开关下的长度、数量、存在性、索引和异常类型摘要。聚焦 HttpRequest 测试实际执行成功（3s），完整 app JVM 测试实际执行且 638 项全部成功；第一次静态否定模式过宽误命中类型注解，收窄原日志字面量后否定/正向摘要检查、`git diff --check`、暂存区与 tracked assets 检查均通过。
- RH-116 网络取消红绿：两项真实 socket 测试先因共享入口缺失而 unresolved reference；首次生产实现因 coroutines 1.10.2 internal continuation API 编译失败，按唯一补救改用仓内稳定 `isActive`/标准 resume 模式。聚焦 2 项、network 包 20 项及强制重跑完整 app 640 项均成功；九个同步 execute/body 读取归零，九个取消传播点齐全，`git diff --check`、暂存区与 tracked assets 检查通过。
- RH-117 当前验证：端点摘要聚焦测试 12 项与 network 包 21 项均实际执行并通过；四条进度只消费 origin、四个 Request 仍消费原实际 URL。首次强制完整 app 验证执行 641 项，其中 RH-048 并发测试捕获 1 次 `NoSuchElementException`，其余 640 项通过；RH-117 因全量验证尚未全绿保持 candidate。
- RH-048 重新打开：锁定 Kotlin 2.3.20 字节码确认 `ConcurrentHashMap.values.toList()` 的 size=1 优化可与注销竞态；聚焦测试紧接着重跑成功进一步确认调度窗口。已记录唯一一次一行 snapshot 补救计划，修改前不变量与失败证据齐全。
- RH-048 验证补救闭环：`jobs()` 改用 `values.toMutableList()` 后，强制聚焦 2 项测试和再次强制完整 641 项 app 测试均成功；`git diff --check`、暂存区和 tracked assets 检查通过。本指纹补救额度已用完。
- RH-117 闭环：聚焦 12 项、network 包 21 项及补救后的完整 641 项 app JVM 测试全部通过；四条实际 Request 目标静态不变量与进度 origin 摘要检查通过，状态改为 fixed。
- RH-119 公网请求红绿：两项真实 socket 测试先只因生产边界 `fetchExternalIpAddress` 缺失而 unresolved reference；复用既有可取消 OkHttp 快照、保留 5 秒 timeout/代理/精确 200 后，聚焦 2 项、network 包 23 项及强制完整 643 项 app JVM 测试全部成功。原 HttpURLConnection 调用归零，静态请求不变量、`git diff --check`、暂存区和 tracked assets 检查通过。
- RH-120 飞书刷新分类：三条 workflow resolver、OAuth 授权兑换、五处 cacheLock 使用、同步 postJson、设置页状态读取/清空与引入提交均已完整追踪；确认取消不能中止锁内 Call 或 monitor 等待，且状态读取可在主线程排队。任何局部可取消化都会破坏刷新合并、一次性授权码或清空代际语义，故 deferred；integration/feishu 无代码/测试 diff，未伪称修复。
- RH-121 上传大小红绿：既有 20MB 判断位于 `readBytes()` 完整物化之后；两项真实流测试先只因有界入口缺失 unresolved reference。最多读取上限+1 字节的边界接入后，聚焦 5 项、network 包 25 项及强制完整 app 645 项测试全部成功；恰好上限保真、超限立即停止、目标 `readBytes` 归零，`git diff --check`、暂存区与 tracked assets 检查通过。
- RH-122 分页校验红绿：公开 validate 测试在旧实现对 Number `20.5` 与字符串 `"20.5"` 均返回 valid，RED 为 6 项中 2 项真实断言失败；无损 Number 转换和运行时一致的字符串整数判定接入后，聚焦 6 项、network 包 28 项及强制完整 app 648 项测试全部成功。旧截断路径归零，`git diff --check`、暂存区与 tracked assets 检查通过。
- RH-123 代理路由红绿：引入提交与双语 UI 明确区分 follow-global/manual，旧实现却把 follow-global 与 manual 空值都折叠为空字符串，并让畸形 manual 继续读取全局代理；聚焦 15 项先以 2 项真实失败固定模式区别与禁止回退。nullable override 与共享无效值拒绝接入后，聚焦 15 项、network 包 31 项及强制完整 app 651 项测试全部成功；九个模块与全局 Feishu 路径静态不变量、`git diff --check`、暂存区和 tracked assets 检查通过。
- RH-124 红灯：file body 的单图/整体构建失败返回 null，而 execute 把该值与 none 共用空字节 fallback；VImage→HTTP file 是已文档化生产链。聚焦 3 项中现有 JSON 与 none 不变量通过，只有“file 无图片应失败”以实际未抛异常失败；生产代码尚未修改。
- RH-124 绿灯闭环：file 分支的无图片、单文件 builder null 与多文件 builder 整体 null 均改为内部失败信号，execute 在建网前映射既有参数 Failure；none 空体与合法 multipart 不变。固定环境聚焦 3 项、network 33 项及强制完整 653 项 app JVM 测试均成功；三条 throw/catch/fallback 静态不变量、`git diff --check`、暂存区与 tracked assets 检查通过。
- network 余项分类：共享 `body.string()` 有 10 条生产调用，通用 HTTP/Discord/Webhook 又公开完整 STRING 正文，故无界响应记 RH-125 deferred；HTTP file 的两处 `readBytes()` 会让单图完整物化、多图同时保留全部 part，记 RH-126 deferred。大小上限、截断、流式或临时落盘均缺少行为不变契约，本轮无代码 diff。锁定 OkHttp 4.12 `checkDuration` 字节码确认负数和大于 Int 毫秒上限会抛入现有 Failure，0 合法；AI 0～1 文档与 0～2 UI/custom provider 冲突，可选 Bark/Telegram 数字段又自引入起按不可解析时省略，相关线索低于初步候选门槛。`core/workflow/module/network` 无开放 candidate，子批关闭。
- RH-127 红绿闭环：VObject 统一迁移和后续 dictionary getter 使 Operit extras 的 value 确定为 VObject，但 2026-01 的 `value.toString()` 留存；VString/VNumber/VBoolean 类型实现与 Invoke 同根因修复提交共同证明该表达式会发送 data class 调试字符串。预修改静态断言以 exit 1 精确失败，单行改为 `asString()` 后转绿；同根因聚焦 6 项及强制完整 653 项 app JVM 测试全部成功，单行 diff、暂存区、diffcheck 与 tracked assets 检查通过。
- RH-128 红灯：默认 chat 等待使用 `suspendCancellableCoroutine` 并在父取消时注销 receiver，但外层 broad Exception 把随后抛出的 CancellationException 统一改成“发送失败” Failure；WorkflowExecutor 明确要求同一信号原样传播。两项纯 JVM 契约的聚焦编译仅因计划中的取消门控两处 unresolved reference 失败，得到有效 RED；生产代码尚未修改。
- RH-128 绿灯闭环：包内取消门控在 Operit chat broad catch 中位于错误日志/Failure 之前，取消原样传播且普通异常继续原映射。聚焦 2 项、强制完整 655 项 app JVM 测试全部成功；静态 catch 顺序、`git diff --check`、暂存区与 tracked assets 检查通过。
- RH-129 候选登记：Android 官方 receiver 有效期/publish-subscribe 契约、Operit 官方回传实现与当前 send→progress→register 调用顺序共同证明存在结果丢失空窗；生产/测试尚未修改，下一步先做时序边界 RED。
- RH-129 红灯：三项时序/失败所有权测试先行加入，固定环境聚焦编译只因计划中的协调入口缺失及其级联 suspend lambda 类型错误失败；生产代码仍未修改。
- RH-129 首次绿灯诊断：5 项中初始化顺序与两条核心副作用断言均满足，但普通异常 identity 的两个附加断言因 coroutines 1.10.2 栈恢复复制失败；本地依赖字节码证明这是测试过约束，计划用唯一补救收窄为类型/消息并保留核心断言，生产代码不叠加修改。
- RH-129 绿灯闭环：唯一补救只收窄两个普通异常 identity 断言，聚焦 5 项全部成功；强制完整 app JVM 测试的 32 个 task 全部执行，144 suites/658 tests/0 failures/errors/skipped。纠正一次静态脚本换行 marker 后，UNDISPATCHED 顺序、两条发送分支与 EXTERNAL_CHAT Intent 字段不变量均通过；`git diff --check`、暂存区与 tracked assets 检查通过，状态改为 fixed。
- RH-130 红绿闭环：Operit 初始实现和协议文档证明非空 `request_id` 会在成功/失败回传中原样返回；四项相关性测试先只因有效 ID/matcher 入口缺失而编译失败。等待型空 ID 用 JDK UUID 补全并改为精确匹配后，聚焦 Operit 9 项与强制完整 app 662 项测试全部成功；六项静态不变量、`git diff --check`、暂存区与 tracked assets 检查通过，状态改为 fixed且未使用补救。
- RH-131 红绿闭环：Android Handler/Context 契约和既有日志落点证明正常回传/取消后匿名 timeout callback 会继续保留闭包，并在到期重复注销、写入伪警告；两项 timeout identity 测试先只因 handle 缺失而编译失败。精确 Runnable handle 接入结果/取消路径后，聚焦 Operit 11 项与强制完整 app 664 项测试全部成功；11 项 timeout/RH-129/RH-130 静态不变量、`git diff --check`、暂存区与 tracked assets 检查通过，状态改为 fixed且未使用补救。
- RH-132 红灯：Kotlin continuation 契约与 Android receiver 注销异常契约证明 cancellation handler 可和结果/timeout 清理竞争；8 线程 cleanup 测试在收敛测试自身的 lambda/Runnable 类型噪声后，聚焦编译只因 `OperitReceiverCleanup` 缺失而 unresolved reference，得到有效 RED，生产代码尚未为本项修改。
- RH-132 绿灯闭环：标准库 `AtomicBoolean.compareAndSet` 一次性所有权接入匹配结果、真正 timeout 与 cancellation 三条原注销块后，聚焦 Operit 12 项成功；固定环境强制完整 app JVM 测试的 32 个 task 全部实际执行，JUnit XML 为 144 suites/665 tests/0 failures/0 errors/0 skipped。三条 cleanup/注销逐一嵌套及 RH-129～RH-131 静态不变量、`git diff --check`、暂存区与 tracked assets 检查通过，状态改为 fixed且未使用补救。
- RH-133 日志字段闭环：支持富文本/魔法变量的消息经 `VariableResolver.resolve` 后原先被无条件复制到 system/crash logs；一行日志字段的确定性静态断言先以 exit 1 变红，改为字符数摘要且保留 request ID 后转绿。Operit 聚焦 12 项与强制完整 app 665 项测试全部成功，Intent message 与 RH-129～RH-132 静态不变量、`git diff --check`、暂存区和 tracked assets 检查通过，状态改为 fixed且未使用补救。
- RH-134 红绿闭环：workflow extras 为任意 `Map<String, VObject>`，旧成功日志会展开全部 key/value 并无条件进入 system/crash logs；确定性静态断言先以 exit 1 精确失败，一行改为参数数量摘要且保留 action 后转绿。Operit 聚焦 12 项与强制完整 app 665 项测试全部成功，Intent extra 类型、RH-129～RH-133 静态不变量、`git diff --check`、暂存区和 tracked assets 检查通过，状态改为 fixed且未使用补救。
- Operit result 日志分类：精确 matcher 之后只记录 request/chat 两个稳定关联/目标 ID 和 Boolean success；`chat_id` 同时是公开输入/输出，`request_id` 是协议相关键，均不携带 AI/error 正文或单独认证能力。项目日志规则要求稳定 ID，仓库没有统一掩码规则，故不把隐私偏好包装为 RH-135；该线索低于初步候选门槛，Operit 文件扫描关闭且账本无 candidate。
- RH-135 红绿闭环：八个无障碍手势调用点均忽略平台同步派发 Boolean 并等待没有其他完成者的 callback；compileSdk 36 签名、官方 API、AOSP null connection 早退与执行期旧 service 强引用共同证明 false 后不会回调且路径可达。三项协调测试先只因 `awaitGestureDispatch` 缺失而编译失败；共享平台边界接入八处后聚焦 3 项成功，强制完整 app JVM 的 32 个 task 全部实际执行，XML 为 145 suites/668 tests/0 failures/0 errors/0 skipped。原始 `dispatchGesture` 精确 1 处、共享调用精确 8 处，重复 deferred/callback 归零；`git diff --check`、暂存区和 tracked assets 检查通过，状态改为 fixed且未使用补救。
- RH-136 红绿闭环：共享快捷基类原先只检查字符串前缀，而 Shizuku 非零退出使用 `Error (code n)` 并同时提供 `success=false`；三项映射测试先只因 `mapAppShortcutCommandResult` 缺失而编译失败。共享基类改用结构化结果后，聚焦 3 项、integration 包及强制完整 app 671 项测试全部成功；三条 shell 子类与 WeChat 独立 Intent 路径、`git diff --check`、暂存区和 tracked assets 检查通过，状态改为 fixed且未使用补救。
- integration 快捷方式余项收尾：逐文件复核 Gemini、Alipay、ColorOS 与 WeChat 的 options/default/legacy map、命令或 Intent 字段、唯一注册点、实际进度 callback、取消边界和日志字段。Android 官方确认 `ACTION_VOICE_COMMAND` 是标准 Activity action且匹配 Activity 可能不存在，Google 官方确认 Gemini 由 Google app 承载并通过 Google 默认数字助理入口；支付宝、OPPO/ColorOS 与微信官方开发域未找到三组私有目标的精确公开稳定协议，缺少公开文档本身不构成失效证据。`git log -S` 证明 Gemini/Alipay/ColorOS 值由 `ab7da6bf` 有意引入、`e21c5775` 只移动文件，WeChat pay/scan 协议由 `b4dd3610` 有意替换旧目标后再移动；没有设备失败样本或相关代码变化，故不猜改第三方私有目标。确定性静态断言输出 `PASS: shortcut execution, mapping, and WeChat intent invariants`，`rg --files .../integration | sort` 精确列出并关闭 9 个生产文件，账本无 `candidate`，`git diff --check`、暂存区与 tracked assets 检查通过。该批没有生产代码或测试修改，未重复运行 Gradle；最近一次相关强制完整验证仍为 RH-136 的 146 suites/671 tests/0 skipped/0 failures/0 errors，32 个 Gradle task 全部实际执行。
- RH-137 日志字段红绿闭环：模型 content、工具 args（含 input_text/finish_task 任意字符串）和非成功响应正文原先都经 DebugLogger 无条件进入 system/crash logs；三条字段的确定性静态断言先以 exit 1 精确失败，最小替换为 content/args/body length、tool name 与 HTTP status 后转绿。AgentModule 聚焦 3 项与强制完整 app 671 项测试全部成功；目标 diff 精确 3/3 行，`git diff --check`、暂存区与 tracked assets 检查通过，状态改为 fixed且未使用补救。
- RH-138 候选登记与红灯：锁定 coroutines 1.10.2 字节码证明 Job/timeout cancellation 均继承四处 overlay catch 使用的 JVM CancellationException；四个 awaitState 调用、两个真实挂起 tool catch、WorkflowExecutor Failure/Cancelled 分流及引入历史已完整追踪。三项取消/专用信号契约先行加入后，固定环境聚焦编译仅因专用停止类型与取消门控共 4 处 unresolved reference 失败，得到有效 RED；生产代码尚未修改。
- RH-138 绿灯闭环：专用普通 overlay 停止信号接入四个调用点，两层真实挂起 tool broad catch 在日志/映射前原样重抛 coroutine cancellation；聚焦 AgentModule 6 项、确定性结构断言及强制完整 app 674 项测试全部成功。32 个 Gradle task 全部实际执行，`git diff --check`、暂存区与 tracked assets 检查通过，状态改为 fixed且未使用补救。
- RH-139 红绿闭环：历史迁移、编辑器默认写入/恢复链与执行端 URL 直读共同证明默认 BigModel/GLM 仍搭配 DashScope endpoint；真实 `getInputs()` 测试先以期望 BigModel URL、实际 DashScope URL失败。只替换一行 `base_url` default 后，聚焦 AgentModule 7 项成功，默认/UI/请求静态断言通过；固定环境强制完整 app JVM 测试的 32 个 task 全部实际执行，XML 为 146 suites/675 tests/0 failures/0 errors/0 skipped。`git diff --check`、暂存区与 tracked assets 检查通过，状态改为 fixed且未使用补救。
- RH-140 删除型红绿闭环：目标文件的 Handler/HandlerThread imports、字段、启动与清理在兼容 Ruby 结构断言中先以 9 处命中、exit 1 真实变红；删除无人消费的线程状态后同一断言转绿，create/failure-close/capture/destroy/release 九项结构不变量保持。固定环境 AgentModule 聚焦 7 项与强制完整 app 675 项测试全部成功，32 个 Gradle task 全部实际执行；`git diff --check`、暂存区与 tracked assets 检查通过，状态改为 fixed且未使用补救。
- RH-141 红绿闭环：Agent/AutoGLM 的 acquisition 原先都位于 outer finally 之前，兼容 Ruby 断言先以 exit 1 分别报告 `owner=nil`、try 晚于 acquire 且无 ownership release；两个 execute 只前移现有清理边界并设置局部所有权后，同一结构断言转绿。固定环境 AgentModule 聚焦 7 项与强制完整 app 675 项测试全部成功，32 个 Gradle task 全部实际执行；JUnit XML 精确为 0 failures/errors/skipped，`git diff --check`、暂存区和 tracked assets 检查通过，状态改为 fixed且未使用补救。恢复后的首个结构脚本因命令换行转义产生 Ruby 语法错误，纠正脚本后同一不变量通过，未计为生产验证失败。
- Agent editor 剩余分类：全仓生产搜索确认 `ModuleUIProvider.createEditor` 只由 `ActionEditorSheet` 调用；其 `onCreate` 按 defaults→existing parameters 初始化，`ActionEditorUiModelBuilder` 将 corrected snapshot 作为 effective parameters，render 再原样传给 provider。Agent 六个 handled 输入均有非 null default，provider 的缺键兜底因而不进入该链；服务商恢复早于 listener，Custom 分支不改 URL/model，readback 覆盖六项。完整阅读 `RichTextView` 与 `CustomEditorViewHolder` 后确认当前 holder 没有额外资源清理契约。max steps 的 1～50 UI 范围与无上限运行期之间缺少可选择唯一修复的产品证据，未登记修改项。该分类只更新账本，没有生产/测试 diff；`git diff --check` 通过，暂存区为空，tracked assets 无差异，账本直接搜索无 `candidate` 状态。
- RH-142 红绿闭环：Agent/AutoGLM 的模型字符串参数可直接到达 Root/Shizuku shell；真实 shell 测试先只因 quoting 入口缺失而编译失败。一行 POSIX 参数引用 helper 接入 package、component 与 virtual text 三处后，AgentTools 聚焦 1 项和 AgentModule 聚焦 7 项均成功；固定环境强制完整 app JVM 测试的 32 个 task 全部实际执行，147 suites/676 tests/0 skipped/0 failures/0 errors。三处正向/旧构造否定检查、`git diff --check`、暂存区与强制 buildDex 后 tracked assets 均通过，状态改为 fixed且未使用补救。
- RH-143 日志字段红绿闭环：模型工具的精确 UI target 原先在 click/OCR 六个可达阶段重新进入无条件 system/crash logs，OCR Failure 还复制含 target 的错误正文；六组字段的确定性静态断言先以 exit 1 精确失败，最小替换为 target/error 长度、失败标题、display 与坐标后转绿。AgentTools/AgentModule 聚焦共 8 项与强制完整 app 676 项测试全部成功，147 份 XML 同秒生成且无失败/错误/跳过；目标/结果与无调用等待日志静态不变量、`git diff --check`、暂存区和 tracked assets 检查通过，状态改为 fixed且未使用补救。
- RH-144 红绿闭环：compileSdk 36 签名、Android 官方返回契约、两个仓内正确实现及 AgentModule/AutoGLM 的真实反馈消费共同证明丢弃 Boolean 会制造错误 UI 状态；两项映射测试先只因 `agentGlobalActionResult` 缺失而编译失败。最小结果边界接入后，AgentTools 聚焦与 AgentTools+AgentModule 联合测试成功；固定环境强制完整 app JVM 测试的 32 个 task 全部实际执行，XML 为 147 suites/678 tests/0 skipped/0 failures/0 errors。十项分支/调用不变量、`git diff --check`、暂存区与 tracked assets 检查通过，状态改为 fixed且未使用补救。
- RH-145 红绿闭环：旧字符串 API 的 KDoc 与 29 个文件/92 个生产调用共同要求精确 `Error:` 失败前缀，而 Shizuku 的三类 `success=false` output 不满足该契约；三项兼容测试先只因五处 `legacyShellCommandOutput` 缺失而编译失败。共享旧输出边界接入后，聚焦 ShellManager 5 项成功；固定环境强制完整 app JVM 测试的 32 个 task 全部实际执行，XML 为 147 suites/681 tests/0 failures/0 errors/0 skipped。结构化 output/exitCode/success、调用数、`git diff --check`、暂存区与强制 buildDex 后 tracked assets 检查均通过，状态改为 fixed且未使用补救。
- AgentTools 剩余扫描闭环：逐段核对 force-stop→launch、wait、clipboard、坐标/scroll、无障碍节点、截图 callee 和全部本地资源所有权；除 RH-135/RH-138/RH-142～RH-145 外没有达到门槛的新项。节点 recycle 只涉及 API 29～32 的可选 Java 对象池复用且没有持续引用/profile，其他行为线索缺少唯一契约或调用方；无生产 diff。`AgentUtils.captureScreen` 的 cancellation/Bitmap.compress 两个信号移交下一文件独立调查，不在本批提前修改。
- RH-146 候选登记：`getCurrentUIInfo` 的 suspend Shell 调用、Shizuku/withContext 取消传播、AutoGLM 实际执行链、WorkflowExecutor 终态边界及引入历史已完整追踪；确认 broad catch 会把父 Job/timeout cancellation 暂时降级为普通 probe failure，并继续无障碍读取/请求构造。`AgentUtils.kt` 当前无 diff，下一步先运行结构 RED 与既有取消行为测试，生产代码尚未为本项修改。
- RH-146 红绿闭环：一次性结构断言先以 exit 1 报告取消门控缺失，既有 `AgentModuleTest` 同时新鲜通过并固定共享 helper 语义；仅在目标 catch 的 warning 前增加一行 `rethrowAgentCancellation(e)` 后，结构断言转绿，聚焦测试成功。固定环境强制完整 app JVM 测试的 32 个 task 全部实际执行，XML 为 147 suites/681 tests/0 failures/0 errors/0 skipped；Shell probe/fallback/Unknown UI 静态不变量、`git diff --check`、暂存区与 tracked assets 检查均通过，状态改为 fixed且未使用补救。
- RH-147 红灯：两条 `AgentUtilsTest` 先行加入，固定环境聚焦编译只因 JPEG 门控入口两处 unresolved reference 失败；独立结构断言同时报告 `wrapped_jpeg_compressions=0, uri_bitmap_finally=false`。生产代码尚未为本项修改，下一步只接入已登记的最小门控和 URI finally。
- RH-147 绿灯闭环：同一个包内门控消费两条 JPEG compress Boolean，URI Bitmap 进入成功/异常共享 finally；聚焦 AgentUtils 2 项、interaction 相关 41 项及结构断言全部通过。固定环境强制完整 app JVM 测试的 32 个 task 全部实际执行，XML 为 148 suites/683 tests/0 failures/0 errors/0 skipped；`git diff --check`、暂存区与强制 buildDex 后 tracked assets 检查通过，状态改为 fixed且未使用生产补救。
- AgentUtils 余项闭环：完整追踪 Agent/AutoGLM/AgentTools、Chat rerun/pending/benchmark 的 dispatcher 返回边界后，确认 `captureShellScreenshot` 的内部 IO catch 不会让父取消越过 `withContext` prompt-cancellation 检查；最多产生一次瞬时误导 warning，低于独立修复门槛。其余应用 ID/路径信任、NonCancellable cleanup、可选节点对象池、locale/`!!` warning 与普通流对象均无达到门槛的证据。该文件无开放 candidate，扫描位置推进到 `AutoGLMModule.kt`。
- RH-148 红绿闭环：AutoGLM 协议中的任意字符串参数、八条完整 content/answer/message/instruction/body 诊断、DebugLogger 的无条件 system/crash buffer 以及 WorkflowExecutor→详细日志/通知的 raw progress 消费链已完整追踪；结构 RED 为 `unsafe_remaining=8/8`、`safe_missing=8/8`。七条日志改为长度/status/动作名摘要，进度只显示同一次解析得到的 actionName 后，结构 GREEN 为旧内容 0/8、安全替代齐全 8/8、用户可见/Context 不变量缺失 0/6。固定环境三类 interaction 聚焦测试 `BUILD SUCCESSFUL in 3s`；强制完整 app JVM 测试的 32 个 task 全部实际执行并 `BUILD SUCCESSFUL in 27s`，XML 为 148 suites/683 tests/0 failures/0 errors/0 skipped。上下文恢复后重新读取 XML、复跑结构检查，并确认 `git diff --check`、暂存区与 tracked assets 均通过；状态改为 fixed且未使用补救。
- RH-149 候选登记与红灯：`actionFeedback` 的引入与 Swipe 修复历史、九类返回 String 的 AgentTools 调用、无效参数未派发分支、固定 history 写入及相邻 Agent 正确模式已完整追踪；确认真实失败和显式 Swipe 失败均被固定成功覆盖。两项最终反馈选择测试先行加入后，固定环境聚焦编译只在 `resolveAutoGlmActionFeedback` 两处 unresolved reference 失败，得到有效 RED；生产代码尚未为本项修改，下一步接入最小结果传播。
- RH-149 绿灯闭环：nullable 反馈、九类真实 AgentTools 返回值、原有自定义反馈和唯一 history 选择入口接通后，强制聚焦 2 项与四类 interaction 联合 14 项测试均成功；结构不变量检查确认未执行 failure、`role=user`、parser、坐标与 prompt 保持。固定环境强制完整 app JVM 测试的 32 个任务全部实际执行，XML 为 149 suites/685 tests/0 failures/0 errors/0 skipped；`git diff --check`、暂存区与强制 buildDex 后 tracked assets 检查通过，状态改为 fixed且未使用补救。
- AutoGLM editor 余项闭环：完整读取 `AutoGLMModuleUIProvider.kt`、共享 `RichTextView`/布局、AutoGLM inputs、ActionEditor 的 custom holder 创建、magic-variable 定位与最终 `readFromEditor` 保存链，并复核 provider 历史；instruction 的实时 callback 不影响保存或动态结构，holder 无独立资源，provider normalization/default/readback 一致。工具标题留白和 max-steps 范围歧义均低于门槛，无生产/测试 diff、无新 RH 记录；`git diff --check`、暂存区与 tracked assets 检查通过，扫描位置推进到 `ClickModule.kt`。
- RH-150 候选登记：完整读取 `ClickModule.kt`、RH-135 当前 diff、view-ID/pointer 引入历史及同仓 `IThomeCheckInModule.clickNode`；确认 ACTION_CLICK 失败后的空 `Rect` 会以 `(0,0)` 通过现有非负坐标检查并派发与目标无关的手势，而既有契约只允许在节点边界中心 fallback。生产与测试尚未修改；下一步先运行纯边界谓词 RED。
- RH-150 红绿闭环：纯边界测试先只因 `canGestureClickNodeBounds` 四处 unresolved reference 失败；正面积判定与 ACTION_CLICK 失败后的最小守卫接入后，Click 聚焦 1 项、Click+共享手势联合 4 项及结构顺序断言全部成功。固定环境强制完整 app JVM 测试的 32 个任务全部实际执行并 `BUILD SUCCESSFUL in 34s`，XML 为 150 suites/686 tests/0 failures/0 errors/0 skipped；`git diff --check`、暂存区与强制 buildDex 后 tracked assets 检查通过，状态改为 fixed且未使用补救。
- RH-151 红绿闭环：功能提交与当前遍历证明几何包含无法表达真实祖先关系；两项叶过滤决策测试先只因 `shouldEmitFindElementMatch` 三处 unresolved reference 失败。现有 DFS 改为沿真实 child 返回子树匹配状态后，聚焦 2 项、强制 interaction 联合 17 项及结构顺序断言全部成功；固定环境强制完整 app JVM 测试的 32 个任务全部实际执行并 `BUILD SUCCESSFUL in 31s`，XML 为 151 suites/688 tests/0 failures/0 errors/0 skipped。旧 `bounds.contains`/二次 `filterNot` 归零，普通前序与叶模式后代判断保持，`git diff --check`、暂存区与强制 buildDex 后 tracked assets 检查通过，状态改为 fixed且未使用补救。
- RH-152 红灯：三项正则编译边界测试先行加入，固定环境聚焦编译只因 `compileFindElementRegex` 三处缺失及其返回类型未知造成的三处 `matcher` 级联错误而失败，exit 1；生产代码尚未为本项修改，下一步只接入已登记的预编译 Pattern 传递。
- RH-152 绿灯闭环：三份不可变 regex 在遍历前按原错误边界编译并沿现有调用链复用，节点热路径只保留 matcher/find。聚焦 5 项、强制 interaction 20 项及源码不变量检查均成功；固定环境强制完整 app JVM 测试的 32 个 task 全部实际执行，XML 为 151 suites/691 tests/0 failures/0 errors/0 skipped。`git diff --check`、暂存区、强制 buildDex 后 tracked assets 与单一 compile 检查均通过，状态改为 fixed且未使用补救。
- FindElement 余项闭环：无条件宽扫描由当前 direct-tool 明确需要，删除失效旧守卫只属清理；checked/depth 越界缺少唯一产品契约，节点 recycle、中心距离溢出与快照大小均无真实资源/坐标证据或需要改变公开输出。均低于门槛，不登记新项，扫描位置推进到 `FindImageModule.kt`。
- RH-153 候选登记：完整读取 FindImage execute、旧/OpenCV matcher、历史和 BitmapFactory 所有权；确认外部截图加载失败确定性跳过模板回收，屏幕取得后的进度/取消/匹配异常也绕过仅有的成功后清理。三个目标文件当前无 diff，下一步先运行缺失统一清理入口的纯 JVM RED。
- RH-153 红灯：两项 Bitmap 清理测试在把测试方法引用噪声收敛为显式类型后，固定环境聚焦编译只因 `releaseFindImageBitmaps` 两处 unresolved reference 失败；生产代码尚未为本项修改，下一步只接入已登记的单一 finally 清理边界。
- RH-153 绿灯闭环：nullable screen owner 与单一 finally 覆盖模板成功后的全部截图/匹配退出，聚焦 2 项、强制 interaction 22 项和源码所有权断言通过。第一次强制全量在读取被 interaction 子集覆盖的旧 Gradle HTML 报告时以 `NoSuchFileException` 失败且未进入全量断言；不改代码、关闭 configuration cache 后重跑的 32 个 task 全部实际执行，152 suites/693 tests/0 failures/0 errors/0 skipped。`git diff --check`、暂存区与强制 buildDex 后 tracked assets 检查通过，状态改为 fixed且未使用生产补救。
- RH-154 候选登记与红灯：编辑器 Base64 持久化、三个加载调用点、`DebugLogger` 无条件 system/crash buffer 和引入历史已完整追踪；确认异常日志会复制完整图片/URI及可能重复输入的 throwable message。源码断言先以 `unsafe_payload_log=true safe_summary=false`、exit 1 精确失败；生产代码尚未为本项修改，下一步只替换一条日志。
- RH-154 绿灯闭环：一行日志改为输入长度与异常类型后，同一源码断言转绿；强制聚焦 2 项、interaction 22 项及完整 app 693 项测试全部成功，三轮均 32 个 task 实际执行。RH-153 结构不变量、`git diff --check`、暂存区与强制 buildDex 后 tracked assets 检查通过，状态改为 fixed且未使用补救。
- FindImage capture/临时文件分类：`captureScreen` 的 broad catch 位于其返回用的最外层 `withContext(IO)` 内；WorkflowExecutor 在 Default scope 直接调用模块并显式重抛 CancellationException，父 Job 取消时 IO→调用 dispatcher 的 prompt-cancellation 会丢弃 catch 的 null，因此不会进入截图 Failure/重试，只可能在退出前多写一条“截图异常”日志，和已关闭的 AgentUtils 同类线索一样低于独立修复门槛。自动截图文件只在成功解码后立即删除，但失败/取消时仍位于 RH-053 已验证的每次执行独有 workDir，WorkflowExecutor finally 会递归清理；改变为额外局部删除没有持续文件、公开结果或资源收益。两项均不登记 RH、不修改代码。追踪同时发现 `ShellManager.executeRootCommand/awaitProcessOutput` 对长时 blocking 子进程的取消响应需独立核对，这是已关闭 services 批次之后出现的新调用链证据，已列入后续动作而不混入当前 FindImage 修复。
- RH-155 候选登记与红灯：OpenCV 4.13.0 本地 bytecode、六个 Mat acquisition、既有 catch/fallback、两个正确 finally 参考及引入历史已完整核对；确认异常会使 native 图像数据等待 GC，且 legacy fallback 期间仍占用。两项部分/完整所有权测试先行加入后，聚焦编译仅以 `releaseOpenCvMatchMats` 两处 unresolved reference 失败，得到有效 RED；生产代码尚未为本项修改。
- RH-155 绿灯闭环：五个 nullable owner、outer finally 和结果副本 finally 接入后，两项 Mat 回收顺序测试、OpenCV＋interaction 24 项及完整 app 695 项测试全部成功，后两轮各 32 个 task 实际执行。源码结构、RH-153/RH-154、`git diff --check`、暂存区与强制 buildDex 后 tracked assets 检查通过；首次结构脚本只因选中早期 fallback 误报，修正脚本后未改生产代码即通过。状态改为 fixed且未使用补救。
- RH-156 候选登记与红灯：legacy fallback 唯一调用、滑窗/step 边界和 `listOf` 字节级分配来源已追踪，并对三种真实尺寸计算出 9.4 万～1540 万个最小短命对象。两项五点数值测试先行加入后，聚焦编译仅以 `findImageQuickCheckDiff` 两处 unresolved reference 失败；生产代码尚未为本项修改。
- RH-156 绿灯闭环：固定五点改为纯索引计算，每个滑窗不再创建 Pair/list；聚焦 4 项、OpenCV＋interaction 联合 26 项和完整 app 697 项测试全部成功，后两轮均强制执行 32 个 task。全量 XML 为 153 suites/0 failures/0 errors/0 skipped，无分配/原坐标阈值、RH-153～RH-155、`git diff --check`、空暂存区与 tracked assets 检查通过；状态改为 fixed，未使用补救。
- Legacy matcher 余项分类：CPU/native 取消根因横跨不可中断的 `Imgproc.matchTemplate` 与多段同步循环，仅修 legacy 会留下同一根因，已登记 RH-157 deferred；密集 8×8 候选下原 NMS 的 `removeAll` 谓词下界为 3,727,235,525 次且 `removeAt(0)` 有同阶搬移，已登记 RH-158 candidate。分类前工作区仍为 101 tracked/65 untracked、空暂存区和无 tracked asset diff。
- RH-158 红灯：严格边界/稳定 tie 与 2,000 个确定性随机候选的原算法精确对比测试先行加入；聚焦编译仅因计划中空间抑制 helper 的两处 unresolved reference 失败，30 个 task 全部执行、exit 1。生产 NMS 尚未修改。
- RH-158 绿灯闭环：以阈值向上取整单元网格替代剩余全表删除，原 stable sort/严格重叠规则保持；聚焦 6 项、OpenCV＋interaction 联合 28 项和完整 app 699 项测试全部成功，三轮均强制执行 32 个 task。全量 XML 为 153 suites/0 failures/0 errors/0 skipped，复杂度结构、RH-153～RH-156/OpenCV、`git diff --check`、空暂存区与 tracked assets 检查通过；状态改为 fixed，未使用补救。
- Legacy matcher 剩余分配分类：`sourcePixels`/`templatePixels` 是 `quickCheck`、采样 diff 与 7×7 refine 对同一像素反复随机访问的唯一批量数据，去除它们会退化为高频 Bitmap JNI 访问或改变算法；`matches` 必须保留全部通过 refine 的候选，才能按全局稳定 diff 顺序执行 RH-158 已验证的非传递抑制。仓库没有 profile、内存故障或行为不变的更小替代方案，故两项低于修复门槛，不登记 RH、不修改代码。
- RH-159 候选登记：完整读取 FindImage provider、holder 基类、ActionEditor 两个 cleanup 调用、相邻 AdjustImage 正确模式/测试和 provider 历史；确认独立 `SupervisorJob` 的所有 launch 均由旧 holder 拥有而 `onDestroy` 当前为空。目标 provider 无 diff，下一步只增加生命周期行为 RED，生产代码尚未为本项修改。
- RH-159 红灯：真实 `SupervisorJob` 中的挂起工作在 holder `onDestroy()` 后没有收到取消，新增测试精确超时失败；聚焦类其余 6 项通过，32 个 Gradle task 全部执行，XML 为 7 tests/1 failure/0 errors/0 skipped。测试 finally 清理 scope，生产 provider 尚未修改。
- RH-159 绿灯闭环：holder 只增加 cancel+null cleanup，同一聚焦 7 项、interaction＋OpenCV 29 项和完整 app 700 项全部成功，三轮均强制执行 32 个 task。scope/launch/ActionEditor cleanup 与 RH-153～RH-158 结构不变量、`git diff --check`、空暂存区和 tracked assets 均通过；状态改为 fixed且未使用补救。
- RH-160 候选登记：完整追踪两条 UI 调用、重复编码实现、Bitmap/stream acquisition、仓内 RH-106/RH-147 正确门控与对应测试；确认 false 会发布非 null Base64，且异常跳过输入流或 Bitmap cleanup。provider 编码区块无已有 diff，下一步只增加三个计划 helper RED，生产代码尚未为本项修改。
- RH-160 红灯：四项布尔/Bitmap 测试先行加入；消除测试 lambda 推断噪声后，聚焦编译只因两个计划 helper 的四处引用缺失而失败，30 个 Gradle task 全部执行、exit 1。生产编码逻辑尚未修改。
- RH-160 绿灯闭环：两条入口共用一次 JPEG 事务，compress false 经门控进入既有 null 失败路径，输入流由 `use` 关闭，源图与可选缩放图由 finally 按 identity 逆序回收。聚焦 11 项、interaction＋OpenCV 33 项和完整 app 704 项测试全部成功，三轮均强制执行 32 个 task；16 项事务/RH-153～RH-159 结构不变量、`git diff --check`、空暂存区与强制 buildDex 后 tracked assets 检查通过，状态改为 fixed且未使用补救。
- RH-001～RH-160 提交检查点：在代码内容不变且 704 项完整 app JVM 验证仍为新鲜依据的前提下，按配置、Core、服务宿主、数据更新、执行引擎、脚本模块、数据模块、图像模块、网络模块、外部集成和交互自动化拆为 11 个中文 Conventional Commits；每批暂存前均核对精确文件集合并通过 `git diff --cached --check`。提交后工作区只剩本账本，代码提交点为 `b43d0e81`。
- RH-161 红绿闭环：三项 overlay 退出行为测试经测试类型噪声收敛后，只因计划 helper 缺失而 RED；最小 finally 边界接入后，聚焦 3 项、FindImage 联合、interaction＋overlay 34 项及完整 app 707 项测试全部成功，后四轮均强制执行 32 个 task。源码接线、`git diff --check`、空暂存区与 tracked assets 检查通过，状态改为 fixed 且未使用补救。
- RH-162 单行日志闭环：提交点源码门控以 `unsafe=true/safe=false`、exit 1 精确 RED；只把 gallery 编码 throwable 改为异常类型摘要后，当前门控以 `unsafe=false/safe=true` 转绿。固定环境聚焦、interaction＋overlay 与强制完整 app JVM 三轮均成功；上下文恢复后提交前又强制重跑聚焦与全量两轮，最终完整 XML 为 154 suites/707 tests/0 failures/0 errors/0 skipped。`git diff --check`、空暂存区与 tracked assets 检查通过，状态改为 fixed 且未使用补救。
- RH-162 提交检查点：`1ace9970 fix(图像编辑器): 收敛相册编码异常日志` 精确提交 provider 一行安全日志与当时账本；提交后生产代码、测试和暂存区为空，仅后补的提交检查点与恢复后复验记录留在账本工作区。
- RH-163 红绿闭环：最小行为测试先因 helper 缺失得到 unresolved-reference RED；逐视图独立 best-effort 边界接入后，2026-08-25 固定环境聚焦测试强制执行 32 个 task 并成功，状态改为 fixed。

## 下一轮具体动作

1. 继续按 interaction 目录基线文件清单逐文件扫描；先查账本关闭指纹，不重复处理 RH-137～RH-163。
2. 继续按 interaction 目录基线文件清单逐文件扫描；先查账本关闭指纹，不重复处理 RH-137～RH-160。
3. 后续到达 `core/utils` 时复查 `VFlowImeManager` 完整 Base64/明文发送日志信号。
4. 新候选仍须先登记证据、不变量和工作区归属，再按 TDD 与最小补丁逐项闭环；低于门槛的线索只分类，不修改。
5. 已关闭 RH-001～RH-163 不重复打开，除非出现新测试失败、分析结果、性能数据或相关代码变化；RH-157 只按其条目的新证据条件重开。
6. 整个健康目标满足终止条件后，提交剩余账本/代码批次，重新核对干净的 `ai/master` 工作树，合并本分支并在合并结果上完成全量验证；随后先导出并校验手机当前 base/split APK 回滚包，再构建、安装和验证新包。设备未连接时不得伪报备份或安装完成。
