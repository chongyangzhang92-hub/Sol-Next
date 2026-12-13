# Changelog

## v0.3.6 (Build 1035) — 2026-12-13

[Android 发布页 / Android release](https://github.com/chongyangzhang92-hub/Sol-Next/releases/tag/v0.3.6) · [SHA-256](SHA256SUMS.txt) · [User guide](docs/guides/v036-en.md) · [使用手册](docs/guides/v036.md) · [实测记录](docs/guides/v036-verification.md)

### 中文

**对话与任务**

- 提问、交办手机任务、语音补充和查询进度共用一个入口。执行中可单独提问或追加独立工作。你修改约束后，旧选择会失效。发送、付款、删除及授权仍需单独核对。
- 在 `/plan` 中生成待审阅的步骤，进入 `/steps` 查看依赖、调整顺序和核验结果。只有前置项已核验，后续步骤才能引用它的结果。可从规划历史建立分支，撤回尚未开始的请求。配对电脑的文件变更可在 `/review` 中按区块审阅。
- 悬浮窗收起时显示进度和待答数。展开后可选屏、暂停、接管、交还或逐条回答。独立分支可以继续，最后区分已核验、未完成和待处理的项目。
- 操作前检查目标文字、周边线索和页面状态。遇到同名按钮、失效页面和延迟回执时重新观察，减少重复点击和无依据返回。新增最多五指的分时曲线、缩放与旋转组合，以及指针和落点提示。派发动作后仍需核实目标应用的实际响应。

**个人助理、图片与文件**

- 点 **＋ → 个人助理** 或输入 `/assist` 打开 17 个工具。今日简报汇总待办和跟进。会议、转录、写作、浏览、问答、触控阅读及创作可分别使用。连续离线听写和导入录音需要听写包，离线翻译另需语言包。通话能力依赖机型和通话音轨。
- 用 `/circle` 在本机定位候选区域，再由你确认范围。网页检索使用文字线索。视觉模型可接收已确认的矩形裁片，纯文本模型接收提取出的证据。明确选择仅本机时跳过外部检索和模型请求。
- 一条消息可附 1–6 张静态图片，支持逐张预览、移除、裁切、遮盖和标注。成果中心增加只读文件夹授权、子目录检索和选择性导入。同机其他账号可能看到已导入的副本。
- `/followups` 可记录等待对象、事项和期限。满 48 小时未登记答复或逾期时标出，候选答复由你核对后结案。消息值守可在本机用最多 200 条样本对照新旧规则，列出回复草稿、冲突和转人工结果。试跑不发送消息。

**计量、兼容性与升级**

- 按任务显示流式吞吐、Token、缓存读取和可核验的历史文字精简量。传输时显示每秒字节数，回执完整后可查看平均输出 Token/s。未上报的数字保留为空，缓存读取和少发文字分别计算。
- 内置 Codex CLI 更新至 0.177.4，ONNX Runtime 更新至 1.32.0。调整本机识别的并发、取消与图像资源释放，减少不必要的重复处理。
- [Sol Next Mirror](mirror-macos/README.md) 提供 Swift 源码和构建脚本。支持在 Apple 芯片 Mac 上操作已授权手机的主屏，观察或录制虚拟屏，并核对前后两帧。试用版未经 Apple 公证，本次不提供 Mac 成品下载。
- 正式版用户可覆盖安装，升级前请保存草稿。Android 16 ARM64 模拟器已完成从正式版 0.3.5 到 1035 的直接升级检查，测试数据保留。具体机型、账号和模型服务仍需分别核对。

### English

**Conversation and task control**

- Ask a question, request a phone action, add a voice correction or check progress from one conversation. An independent question can run alongside an active task. Changed constraints invalidate earlier choices. Sending, payment, deletion and permission decisions stay separate.
- Use `/plan` to prepare a draft and `/steps` to review dependencies and results. A dependent step uses verified prerequisite results. Branch from an earlier plan, withdraw a queued request or inspect a paired computer’s file changes by hunk with `/review`.
- The collapsed floating panel shows progress and pending questions. Expand it to select a screen, pause, take over, return control or reply to a specific prompt. Independent branches can continue and the final report preserves unfinished work.
- Target checks now use labels, nearby context and current page state. Sol rechecks ambiguous controls and delayed responses before trying another action. Gesture support includes timed curves for up to five fingers, combined pinch and rotation, and pointer feedback. A visible pointer indicates dispatch. The destination app still has to confirm the result.

**Personal assistant, photos and files**

- Open **＋ → Personal assistant** or type `/assist` for 17 tools, including a daily brief, meeting notes, transcription, writing, web research, touch reading and creative tools. Offline dictation and recording imports need a speech pack. Translation uses separate language packs. Call support depends on the device and available audio path.
- With `/circle`, review the selected rectangle before searching. Web search uses text clues. Vision models can receive the approved crop, while text-only models receive extracted evidence. An explicit offline request skips external search and model calls.
- Attach 1–6 photos to a message. Review, remove, crop, cover or annotate individual images before sending. Results can search subfolders of an authorized read-only folder and import selected copies. Other Sol accounts on that device may see the imported copies.
- Track outstanding replies with `/followups`, including overdue items and waits of at least 48 hours without a recorded reply. Review a candidate response before closing an item. Replay up to 200 samples locally to compare reply rules, drafts, conflicts and handoffs without sending messages.

**Usage, compatibility and updates**

- Each task tracks streaming bytes per second, tokens, cache reads and measurable reductions in history text. Average output tokens per second are available after complete usage reports arrive. Missing fields stay unknown. Cache reads and text reductions are reported separately.
- Updated the bundled Codex CLI to 0.177.4 and ONNX Runtime to 1.32.0. Revised local recognition scheduling, cancellation and image lifetimes to reduce redundant processing.
- [Sol Next Mirror](mirror-macos/README.md) ships as Swift source and build scripts for Apple silicon. Control the authorized phone’s main screen, observe or record virtual displays and compare two frames. The preview has not been notarized by Apple, so this release does not include a Mac binary.
- Save drafts before updating the public app in place. A direct upgrade from public 0.3.5 to Build 1035 on an Android 16 ARM64 emulator retained test data. Hardware, third-party accounts and model services require separate checks.

## v0.3.5 (Build 1026) — 2026-12-13

- 巴黎蓝调新界面，重做首页、登录引导、侧栏、设置、输入区和悬浮窗。从首页进入工作区，集中打开任务规划、执行与教学、虚拟屏、自动化、成果中心和电脑工作台。可以搜索工具、置顶会话和按项目整理对话。
- Sol Next 支持规划、对话、逐行审核和复用流程。底层集成 Codex CLI 0.173.0。官方目录收录 65 项，按需准备选中插件。部分扩展需要单独登录、外部程序、Git 或电脑环境。
- 沿用常用模型设置。补充本机空间关系、连续画面和图像语义线索。视觉推断不单独作为操作完成的凭据。
- 消息值守默认关闭。可在本机试跑规则，选定会话后准备草稿。需要明确确认才能开启 30 分钟模板自动回复。模型建议稿需要人工确认。
- Sol Next 的自有源代码从本版起按 Apache-2.0 开源。第三方组件遵循各自许可。
- Sol 建议多屏时会先说明原因、屏数和分工。可以单屏依次做、多屏并行或取消。30 秒未选择时使用单屏。普通队列可在执行中切回单屏。
- 一项遇到问题时，其他独立项继续。任务中心区分已核验和待处理的结果，支持补做符合条件的独立查询。悬浮窗可以按屏补充指令、接管、交还或结束，并分别回复多个问题。
- 在首页打开任务中心，管理限期记忆、提醒与待办，粘贴通知并确认改期。可逐站修改行程，沿用同一会话近期仍有效的查询结果。
- 成果中心支持文件快照、来源备注、校验和恢复副本。支持图片和 PDF 前三页的本地票据 OCR、纠错、去重、日历候选匹配、CSV 与来源报告。内置浏览器可保存正文摘录和首张可见表格，用户确认公开页面后可批量对比最多 6 个标签页，也可逐个收集最多 12 页。
- 内置 12 个技能模板。可用“教你一个流程”编写有参数的步骤，修改未执行步骤时保留已核验结果。拖入悬浮窗的文字或可读取图片先进入草稿。双击悬浮球改为语音，支持避让键盘与前台焦点。
- 增加事件待办、技能运行条件检查、电脑交接记录和手动触控体检。修复后台服务连续启停时可能崩溃的问题。页面加载较慢或控件失效时会重新核对，减少重复操作。

实际结果取决于设备、权限、应用状态和模型配置。部分新增界面及指令目前以中文为主。系统可能要求确认安装。

### English

- The redesigned home, sign-in, navigation and composer share a new light and dark palette. Open the workspace from home for planning, step-by-step workflows, virtual screens, automations, files and the paired desktop. Search tools and organize conversations into projects.
- Includes Codex CLI 0.173.0, a catalog of 65 entries, the existing model settings and local visual cues. Some plugins require accounts, Git, a desktop or additional software.
- Test reply rules locally. Inbox duty is off by default. Template replies require an explicit, time-limited opt-in. Model suggestions stay in drafts until reviewed.
- Sol Next project code is now available under Apache-2.0. Third-party software retains its licenses.
- Sol explains the proposed screen assignments before starting. Choose one screen, opt into parallel work or cancel. No reply in 30 seconds defaults to one screen.
- Independent steps continue when one step is blocked. Review individual results, retry eligible unfinished queries, and control individual screens from the floating panel.
- Task Center adds scoped memories, reminders, notification review and itinerary date comparisons. Some new screens and commands are currently in Chinese.
- Use 12 built-in skill templates, editable steps and local OCR for images or the first three pages of each PDF. Check amounts, correct duplicates and export reviewed expenses with a source report.
- Compare public tabs, match receipts to calendar dates, export tables and excerpts, review file versions, track a desktop handoff or measure manual tap accuracy. Drag text or a readable image to the floating panel for review. Double-tap the companion for voice input.

## v0.3.4 (Build 1024) — 2026-12-13

本次更新围绕复杂任务完整性与执行期间的交互。

- 多应用计划保留步骤顺序、往返、过夜和指定 App 等要求。
- 某一步需要你回复时，无依赖的步骤可以继续。回答回到对应任务。
- 改进长任务中断恢复，区分已经完成与仍待处理的工作。
- 支持日程简报与偏好记录，减少重复说明。
- 改进游戏画面变化下的输入处理、多虚拟屏协作和人工接管。

实际结果取决于设备、应用、权限及模型配置。本版不承诺任意任务全部成功或连续多年游戏运行。

### English

This update focuses on completing longer tasks and keeping your instructions together.

- Multi-app plans retain ordered steps, return journeys, overnight stays and the apps you specify.
- When a step needs your reply, independent steps can continue. Your answer returns to the relevant task.
- Long-running tasks improve recovery after interruption and keep completed work separate from unfinished work.
- Daily briefings and saved preferences help with recurring requests.
- Game input and multiple virtual screens improve handling of changing frames and manual takeover.

Available results depend on the device, app, permissions and configured model. This release does not claim universal task completion or years of uninterrupted gameplay.


## v0.3.3 (Build 1014) — 2026-12-04

- **正式全球域名上线 (`solnext.app`)**：启用全球 8 语言官网（`https://solnext.app`）、云端接口（`https://api.solnext.app`）与高速下载镜像（`https://dl.solnext.app`），老地址继续永久兼容。
- **国际邮箱验证码登录**：新增全球 6 位邮箱验证码免密登录（支持中 / 英 / 日 / 阿拉伯语 RTL 邮件模板）与无密码账号自助注销。
- **一键 QR 分享海报**：闪念应用、开源插件广场与全球广场一键生成 `1080×1350` 高清二维码分享海报。
- **全球多国支付钱包确认保护**：新增日 / 欧美 / 东南亚 / 印度 / 中东主流支付钱包确认保护，日常浏览零误报。
- **多虚拟屏并发多任务稳定性全面升级**：大幅降低多虚拟屏同时运行时的内存占用与并发渲染冲突，彻底解决多虚拟屏并发多任务偶发闪退问题。
- **多渠道全球分发包**：支持 Obtainium 一键订阅更新、F-Droid/IzzyOnDroid 配置、8 语言商店元数据与双语隐私政策页。

## v0.3.2 (Build 1013) — 2026-12-04

- **144Hz 极速操控与独立虚拟屏直通渲染**：支持最高 144Hz 极速触控响应与高帧率独立虚拟屏实时同屏预览，多屏并行操作、滑屏切换与跨应用执行丝滑跟手，同时支持超低功耗静默待机。
- **200 步超长程预判任务规划**：支持提前规划并预判后续多达 200 步的复杂任务链路，自动拆解步骤依赖、批量连续推进，遇到页面变化可即时局部重规划。
- **持续自我进化引擎（RSI 引擎）**：支持从真实执行轨迹中离线复盘、自动提炼高频操作策略与避错经验并持续固化可靠技能，让常用 App 越用越快、越用越稳。
- **“仅付款询问用户”36 国语言全局智能门控**：支持 36 国语言全场景精准识别付款、转账与结账节点——日常任务全程自动无打扰完成，仅在涉及真实资金付款前弹窗确认；遇到验证码时自动暂停交由人工完成。
- **全新 Rust 原生云端服务与跨平台桌面加密桥接（`sol-bridge`）**：新增 macOS 与 Linux 单文件零依赖桌面桥接程序，通过 `solbridge://v2` 端到端加密配对，随时在手机上安全远程操控电脑代码仓库、终端命令与开发工作流。
- **全界面 36 国语言与端侧算力自检**：完整覆盖抽屉导航、多虚拟屏控制墙、设置中心、深浅色主题与阿拉伯语 RTL 镜像排版；新增端侧算力自检面板，实时查看本机 ARM64 向量指令集与 Vulkan GPU 加速管线。

## v0.3.1 (Build 1012) — 2026-12-04

- **Interactive 3D Roaming Pet & Live Task Phone-Operating Animation**: Full-stage 3D living pet roaming freely across the main screen (playing soccer, dancing, coding on a holographic mini laptop, napping, drag-and-throw physics, long-press action dock) plus automatic phone-operating animation during live tasks.
- **Model Hub Upgrade**: Authentic vector brand logos for all major providers, 1-tap connectivity + multi-vendor live balance probe, and Hybrid Subscription + API Co-Routing (*Subscription First + API Fallback*, *Smart Split*, *API First + Subscription Fallback*).
- **Zero-Blindspot 36-Language UI & Full-Power Multilingual Capability**: Instant full-app localization across 36 languages while keeping 100% full reasoning, multi-screen parallelism, voice, and multi-script OCR power in every language.
- **Open-Source Plugin Ecosystem, Global Square & Bump-to-Friend**: Open-source Plugin Plaza (`sol-plugin.json` v1 SDK, 1-tap install & developer submit) + mature X-style Global Square + phone-to-phone NFC / BLE Nearby / QR Bump-to-Friend.
- **Efficiency & Privacy Toolbox**: 1-tap AI chat history migration from mainstream AI apps, local `127.0.0.1` transparent token consumption auditor, and all-app privacy & 30+ tracker SDK monitor.
- **Built-in Official OAuth Services & Cross-Page Settings Search**: Guided official OAuth 2.1 integration (Notion, Sentry, GitHub, Cloudflare Workers AI, Linear, Figma, Supabase, Vercel, Stripe, Groq, Slack) and instant Settings Search with scroll & highlight.
- **Core Stability**: True 4-screen simultaneous execution, Display-0 IME isolation, OEM real-time voice fixes, and multi-mirror Wi-Fi / 4G / 5G OTA updates.


## v0.3.1 (Latest Build)

- **修复 GKD 规则导入后不生效的问题**：导入各类 GKD 订阅规则或自定义规则后即可正常生效，帮你稳定自动跳过应用开屏广告与弹窗，打开手机更清爽省心。
- **新增 GKD 规则自动更新**：已导入的 GKD 订阅规则会自动在后台保持最新，无需反复手动删除重导，广告跳过效果持续跟上应用更新，也可随时一键检查更新或自由开关。

### English
- **Fixed Imported GKD Rules Not Taking Effect**: Imported GKD subscriptions and custom rules now work reliably right after import, automatically skipping splash ads and intrusive pop-ups across your apps.
- **Automatic GKD Rule Updates**: Subscribed GKD rules now stay up to date automatically in the background—no need to manually re-import lists again—with a simple toggle and one-tap manual check whenever you want.

---

## v0.3.1 (2026-12-03)

## 新增功能与实用价值（中文）

- **会玩游戏，更能玩得好**：不仅能帮你打开游戏，更能看懂当前局势、主动推进任务、躲避危险、配合走位与操作，主流手游和小游戏都能更稳地托管；充值入口依然全程锁定防误触。
- **随时人机无缝轮流接管**：后台做任务或玩游戏时，你随时可以亲自点两下（如过验证、挑商品或打关键操作），松手交回后 Sol 会接着你的进度继续完成，无需重头来过。
- **内置顺滑浏览器 + 电脑版/手机版一键切换**：在软件内即可流畅浏览网页、查资料、填表格，需要完整电脑页面时一键切换电脑版视图，并支持随时与助手轮流操作同一网页。
- **普通对话直接做软件、生图生视频，还能顺手指挥后台任务**：聊天时即可制作实用小软件、调用你配置的生图与生视频模型直接出图出片，还能一边聊一边查看、调整、暂停或新开后台任务，互不打扰、更快更顺手；做软件支持单独指定模型，未指定时会先征求你同意后再自动选用列表中能力最强的模型。
- **影音中心全面升级（视频播放 + 画质自适应 + 影院音质 + 磁力种子）**：
  - 彻底修复视频播放，手机本地视频、在线视频与生成的视频都能顺滑播放，支持全屏与倍速；
  - 新增视频画质自适应增强（自适应、影院、锐亮、护眼），让不同清晰度的视频观感都更清晰舒适；
  - 所有音乐（包含你上传导入的本地音乐）与视频均支持杜比空间音效、高解析音质与精强母带优化，并会根据你的手机扬声器、耳机或车载音响自动调整声音，让每一首歌和每一段视频都更好听；
  - 新增磁力种子中心，支持搜索公开磁力资源、解析磁力链接与本地种子文件、查看种子内文件列表、一键复制或唤起手机下载工具，支持直接播放的资源还能一键在线看/听。
- **百度 CarLife+ 等国内主流车机全自动连接与车载语音呼唤**：上车连接车载蓝牙或数据线后自动识别并连接百度 CarLife+、HiCar、CarWith、Car+、Jovi InCar、亿连等主流车机投屏，并支持直接通过车机语音助手呼唤 Sol 帮你导航、查信息、发消息或放音乐。
- **外部软件一键联动**：支持手机或电脑上的其他软件、快捷指令或语音工具直接把任务交给 Sol 执行，开关简单、配置方便。
- **一键接入火山引擎 Coding Plan 与 Agent Plan**：新增火山方舟两大套餐快捷配置入口，填入对应套餐密钥即可直接使用。
- **首页新版本自动弹窗提醒与全面细节打磨**：有新版本时首页温和弹窗提醒一键升级；多屏并行更流畅、规则订阅导入更省心、多语言体验更完整，全面适配 Android 10–17。

---

## What's New & How It Helps You (English)

- **Smarter Gameplay That Plays Well**: Understands objectives, avoids hazards, and plays smoothly across mini-games and full mobile titles while keeping top-up and payment doors locked.
- **Seamless Human-and-Assistant Takeover**: Step in anytime to handle a check or tricky move, then hand control right back—Sol continues from your progress without restarting.
- **Smooth Built-In Browser with Desktop/Mobile Toggle**: Browse, research, and fill out web pages smoothly in-app, switch between mobile and desktop layouts in one tap, and share page control seamlessly.
- **Create Apps, Images & Videos in Chat + Live Task Coordination**: Build handy mini-apps, generate images and videos with your configured models, and check, steer, pause, or launch background tasks right from chat without interrupting running work. Includes a dedicated app-building model selector with clear user confirmation before auto-selecting your strongest model.
- **Upgraded Media Center (Video + Adaptive Picture + Spatial Sound + Magnet Hub)**:
  - Smooth local and online video playback with fullscreen and playback speed controls;
  - Adaptive picture enhancement (Adaptive, Cinema, Vivid, Eye-Comfort) for clearer, more enjoyable viewing;
  - Spatial surround sound, high-fidelity clarity, and adaptive mastering automatically tuned to your phone speaker, headphones, or car stereo across all music (including every uploaded song) and videos;
  - Built-in Magnet & Torrent Hub to search open magnet resources, inspect magnet links and local torrent files, browse file lists, copy or open in your downloader app, or stream directly playable items.
- **Automatic Car-Link Projection & Car Voice Control**: Automatically recognizes and connects to Baidu CarLife+ and major car-link systems when you get in the car, and responds directly to your car voice assistant.
- **Easy External App Triggering**: Let other mobile or desktop apps and voice shortcuts send tasks straight to Sol with a simple one-tap switch.
- **One-Tap Volcengine Coding Plan & Agent Plan Presets**: Quick presets ready for both plans.
- **Home-Screen Update Popup & Everyday Polish**: Gentle update reminder on the home screen, smoother multi-screen multitasking, improved rule imports, fuller multilingual support, and broad Android 10–17 compatibility.

---

## v0.3.0

这次更新让 Sol Next 不只能帮你办日常杂事，更能陪你玩任何手游、同时在后台帮你多线干活，而且主屏完全不耽误你正常用手机。

- **任何手游都能帮你玩，还能一起玩**：不再挑游戏，横屏、竖屏或刚出的新游戏都能直接上手。放大画中画就能左手按着摇杆、右手同时放技能，想自己操作随时接手，累了再交回给 Sol 继续玩；玩游戏期间自动拦住充值入口，不用担心误充。
- **后台最多同时跑 4 件事，主屏照常使用**：新增多虚拟屏并行，最多可以同时在后台打开 4 个独立画面各自干活——一边帮你比价、查资料、整理待办，一边还能挂着游戏，你在主屏照常刷视频、聊天、打字，互不抢屏、不打断打字。
- **跨应用办事更快、更稳、更少打扰**：说一句话就能自动跨多个软件查信息、填内容、保存结果，遇到广告或弹窗会自动处理，做完还会帮你检查有没有真正办妥。平时干活不再频繁弹窗要你点头，只有真正涉及付款、转账、结账时才会停下来让你滑动确认。
- **新增闪应用工坊，一句话做自己的小工具**：想要专注计时器、记账本、背单词卡片或小游戏，用大白话说一遍就能立刻生成，离线就能用，还能固定到手机桌面。
- **语音指挥、AI 电话、消息遥控和办公更顺手**：可以边看后台画面边开口改指令；支持 AI 帮接陌生来电或代打电话；新增微信、飞书、Telegram、WhatsApp 远程发消息指挥手机并回传结果；支持车机投屏导航、本机直接改 Word / Excel / PPT 和连接电脑传文件继续干活。
- **支持 36 种语言与免费体验额度**：界面支持 36 种语言随时搜索切换；新增独立计费的 `¥5.00` 公益体验额度，装好就能直接体验，也可以随时换成你自己的模型账号。全球 16 岁以下困境儿童、教师与学生可联系 [项目维护者](https://solnext.app/creator.html) 申请公益算力资助。
- **新机适配与一键升级**：支持最新安卓手机，已安装 v0.2.0 的用户在 App 内「设置 → 检查更新」即可直接升级，聊天记录与设置完整保留。

[ARM64 安装包（82.3 MB）](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-arm64.apk) · [通用安装包（142.9 MB）](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-universal.apk) · [v0.3.0 发布页](https://github.com/chongyangzhang92-hub/Sol-Next/releases/tag/v0.3.0)

## v0.2.0

- 新增本地无损音乐播放、离线语音识别与朗读、离线地图、离线二维码、本地办公文档编辑、车机互联以及 54 项日常离线小工具。

## v0.1.0-beta

- 首个公开测试版本，支持跨应用自动办事与后台虚拟屏。
