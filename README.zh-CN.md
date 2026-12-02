**[English](README.md) · [简体中文](README.zh-CN.md)**

<details>
<summary>切换 26 种文档语言</summary>

<a href="docs/i18n/README.en.md">English</a> · <a href="docs/i18n/README.zh-CN.md">简体中文</a> · <a href="docs/i18n/README.zh-TW.md">繁體中文</a> · <a href="docs/i18n/README.ja.md">日本語</a> · <a href="docs/i18n/README.ko.md">한국어</a> · <a href="docs/i18n/README.es.md">Español</a> · <a href="docs/i18n/README.fr.md">Français</a> · <a href="docs/i18n/README.de.md">Deutsch</a> · <a href="docs/i18n/README.pt.md">Português</a> · <a href="docs/i18n/README.it.md">Italiano</a> · <a href="docs/i18n/README.ru.md">Русский</a> · <a href="docs/i18n/README.ar.md">العربية</a> · <a href="docs/i18n/README.hi.md">हिन्दी</a> · <a href="docs/i18n/README.id.md">Bahasa Indonesia</a> · <a href="docs/i18n/README.vi.md">Tiếng Việt</a> · <a href="docs/i18n/README.th.md">ไทย</a> · <a href="docs/i18n/README.tr.md">Türkçe</a> · <a href="docs/i18n/README.nl.md">Nederlands</a> · <a href="docs/i18n/README.pl.md">Polski</a> · <a href="docs/i18n/README.ms.md">Bahasa Melayu</a> · <a href="docs/i18n/README.uk.md">Українська</a> · <a href="docs/i18n/README.sv.md">Svenska</a> · <a href="docs/i18n/README.bn.md">বাংলা</a> · <a href="docs/i18n/README.ur.md">اردو</a> · <a href="docs/i18n/README.fa.md">فارسی</a> · <a href="docs/i18n/README.fil.md">Filipino</a>

</details>

# Sol Next v0.3.0

**四部手机在后台做事，主屏留给你。**

Sol Next 是为 **Android 10–17** 打造的 **100% 自研端侧自主移动 AI 操作系统与超级伙伴**。用语音或文字交代任务，它会看屏幕，在真实应用里点按、输入、跨应用传递信息，做完再核对结果。**最多四部独立、硬件加速的 1080p 虚拟手机**可以同时在本机后台运行，你照常使用主屏，互不干扰。

不限任何手游，既可以让 Sol 在后台代玩，也可以放大画中画五指共驾，或边看同一块虚拟屏边语音指挥下一步。它还能接打真实电话、把路线投到车机、本地编辑办公文档，再把成品直接交付到你的桌面电脑。

**[ARM64 安装包（82.3 MB）](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-arm64.apk) · [通用安装包（142.9 MB）](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-universal.apk) · [v0.3.0 发布页](https://github.com/chongyangzhang92-hub/Sol-Next/releases/tag/v0.3.0)**

正式版现已全球发布，适配 **Android 10–17（16 KB 页大小就绪）**，与 v0.2.0 同签名可直接应用内 OTA 无损升级；校验和见 [SHA256SUMS.txt](SHA256SUMS.txt)。

[看实机演示](#live-demos) · [四类方案对比](#why-sol-next) · [游戏与任务](#capabilities) · [实机界面](#screenshots) · [公益资助](#grants) · [交互官网](https://chongyangzhang92-hub.github.io/Sol-Next/?lang=zh)

<a href="https://chongyangzhang92-hub.github.io/Sol-Next/?lang=zh">
<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/media/v030/hero-v030-zh-dark.png">
  <img src="docs/media/v030/hero-v030-zh-light.png" width="100%" alt="Sol Next v0.3.0 — 四屏并行、主屏照用（Android 10–17）">
</picture>
</a>

<sub>Sol Next v0.3.0 · 已通过 Android 13（API 33）与 Android 17（API 37，16 KB ARM64）双实机全套验证 · 559/559 自动化测试 100% 通过。</sub>

<a name="why-sol-next"></a>

## 四类方案，逐项对照

同样是查路线、跨应用办事、操作游戏或跑后台任务，真正的代差在于谁来动手、占用哪块屏幕、账号放在哪里，以及模型由谁选择。

| 方案类别 | 你想做的事 | 这类方案如何处理 | Sol Next v0.3.0 |
| --- | --- | --- | --- |
| **纯对话云端 AI** | 把日程里的地址交给地图，或帮你跑一段游戏 | 文字对话只能列出步骤。打开日历、复制地址、启动导航仍需自己动手，在真实应用与游戏里既没有眼睛也没有手。 | Sol 自己读屏找到地址、切到地图完成定位并核对结果；也能在独立虚拟屏里直接操作或共驾任何手游。 |
| **传统单屏脚本／无障碍 RPA** | 任务在跑，自己继续刷手机 | 前台脚本霸占主屏，切出去就断；按钮位移、Flutter / 网页 / 小程序或 60 FPS 游戏画布极易点偏或卡死在静止帧。 | **最多四块独立 1080p 后台屏**并行干活，主屏完全自由且零焦点抢占；通吃原生、Compose、Flutter、WebView 与 60 FPS 游戏画面，停滞自动恢复。 |
| **付费云手机** | 使用自己已经登录的账号 | 租用远端云机需要持续月租，触控多一层网络往返；在远端登录微信或金融应用，登录会话直接留在别人服务器上。 | 应用、登录会话和触控 100% 留在本机实体手机上，**云手机月租为零**。仅在选用远程模型时向所选端点发送任务上下文。 |
| **封闭单模型助手** | 自由换模型、控成本，或离线办事 | 模型、限额和价格完全由单一厂商绑定；没有自带密钥或本地兜底，一旦停服或涨价就束手无策。 | **完全自由 BYOK**：自带密钥接入任一兼容标准 API 的模型，或直连私有本地/局域网推理服务，也可单独选用 ¥5.00 公益体验额度。**54+ 项端侧工具零 Token 消耗。** |

<details>
<summary>展开六大核心优势总览图</summary>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/media/v030/sol-next-v030-advantages-dark.png">
  <img src="docs/media/v030/sol-next-v030-advantages-light.png" width="100%" alt="Sol Next v0.3.0 六大核心生产力优势对比图">
</picture>

</details>

<a name="capabilities"></a>

## 在后台玩游戏、做任务

### 全游戏通用引擎

左手按住虚拟摇杆走位，右手同时瞄准、拖拽卡牌或放技能。放大画中画，或在多屏墙中聚焦任意一块屏幕，就能和 Sol 同屏共驾；随时一键交还控制，让 Sol 继续推进而你照常使用主屏。

- **不限游戏名单，新游戏也能识别画布** 目标是任何手游都能玩。Sol 根据实时渲染画面自动识别游戏画布，即便面对从未收录的未知包名或非标准游戏也能精准适配。覆盖 Unity、Unreal、Cocos、Godot、Vulkan、OpenGL ES、H5 及微信/抖音小游戏，竖屏、横屏与局中动态旋转（`2400×1080 ↔ 1080×2400`）触点毫秒对齐。
- **五指 120 Hz 实时触控，摇杆不断** 在支持的硬件上以 120 Hz 并发转发最多五个触点。左手持续按住摇杆走位的同时，其余手指照常瞄准与放技能；青色触点反馈零额外延迟，落点清晰可见。
- **60 FPS 防冻结渲染与零焦点抢占** 预览停滞时触发三级自愈恢复，底层渲染路径零 GC 抖动，游戏期间自动保护动画安全，并在 Android 10–17 虚拟屏上实现零主屏焦点/输入法抢占。
- **1280p 游戏 HUD 识别与硬充值拦截** 暗色与霓虹色游戏界面文字精准识别，配合 60 Hz 视觉伺服与点按后复核（目标 &lt;25 ms）；内置不可绕过的游戏充值/付费硬拦截，代玩绝不误充。

### 全场景极速任务引擎

让 Sol 从聊天消息里提取场馆名、切到地图定位，再把准确地址写进行程单——或者在四块独立虚拟屏上同时推进四个互不干扰的跨应用任务。覆盖 460+ 结构化应用工作流，跨应用记忆不断链，做完逐项核对真实画面才交差。

- **事件驱动极速推进与第零步直达** 按界面事件判断就绪（稳定等待目标 180–260 ms），叠加静默无动画加速租约与并行读屏；支持系统意图/深链接的控制项走第零步直达（目标 &lt;400 ms）。
- **原子动作链与七道异常守卫** 常规连续步骤合并执行，中途内置七道异常检查——一旦出现意外弹窗、权限框或页面跳变立刻中止并自适应纠偏，杜绝误点。
- **四级输入引擎与逐字回读校验** 全面覆盖中文、英文、符号与表情输入，兼容原生、Compose、Flutter、WebView 与小程序；每次输入后自动回读校验，确保一字不差。
- **40 步跨应用工作记忆与四屏并发** 牢记地址、已选商品、筛选条件与执行上下文，两到四项独立任务可分配至不同 1080p 虚拟屏并行推进，全部实屏复核后报完成。

### Android 10–17 · 双实机实测通过

v0.3.0 全面支持 **Android 10–17**，具备原生 **16 KB 页大小对齐**、Android 17 虚拟显示横竖屏动态旋转与无焦点抢占适配、ADPF 温控性能协同，以及适配 Android 16–17 的状态栏 Live Updates 实时进度胶囊。

已在 **Android 13（API 33）** 与 **Android 17（API 37，16 KB ARM64）** 实机内核上完成全套游戏与跨应用压测：**559/559 自动化测试 100% 通过**，60.0 FPS 虚拟屏长稳运行，横竖屏与未知包名触控映射误差 0.0 px，主屏输入法零抢占，零崩溃、零 ANR。

<a name="live-demos"></a>

## 看 Sol 在真机上做事

| 20 步，26.2 秒 | v0.3.0 Android 17 与全界面实录 |
| --- | --- |
| [<img src="docs/media/demo/sol-next-demo-preview.gif" width="232" alt="淘宝任务实录">](https://chongyangzhang92-hub.github.io/Sol-Next/media/demo/sol-next-demo.mp4) | [<img src="docs/media/v030/demo-v030-walkthrough.gif" width="232" alt="v0.3.0 Android 17 实机实录">](docs/media/v030/demo-v030-walkthrough.gif) |
| 未加速的 **v0.1.0** 真机实录：Sol 打开淘宝、筛选 5090 商家并拟好讲价消息（26.2 秒含两次人工确认，原视频全长 27.36 秒）。v0.3.0 在 460+ 应用流程上进一步全面提速。 [播放原始视频](https://chongyangzhang92-hub.github.io/Sol-Next/media/demo/sol-next-demo.mp4) | Android 17 实机实拍：多虚拟屏矩阵墙、横屏与竖屏 60 FPS 游戏放大画中画、虚拟屏系统设置直控、闪应用工坊与 36 语言切换。 [打开完整实录](docs/media/v030/demo-v030-walkthrough.gif) |

<a name="companion"></a>

## 通话、出行、办公，都在同一部手机上

| 使用场景 | 可以怎样用 |
| --- | --- |
| **实时语音与虚拟屏共驾** | 和 Sol 看同一块虚拟屏，随时开口打断改指令，也可以伸手接管操作，再一键交还给它继续。 |
| **AI 电话** | 拨打和接听真实电话，让 Sol 先接陌生来电或代为沟通，你随时可以无缝接手；在设备与当地法规允许时支持录音回听。 |
| **办公与浏览器** | 内置高速浏览器智能体查资料；本地编辑 DOCX、XLSX、PPTX，预览和导出 PDF，受支持文档元素原样往返保存。 |
| **地图与车机** | 联网找地点、离线看矢量地图，并通过多协议车机投屏把导航直接送到兼容车载屏幕。 |
| **高解析音频与媒体** | 播放本地无损音乐，十段均衡器精细调音，兼容 USB-C 外置解码器；听歌时后台多屏任务照常推进。 |
| **个人记忆与本地知识库** | 跨会话记住偏好与历史决策；把本地文档加入端侧知识库，后续任务随搜随用。 |
| **闪应用工坊与 3D 星宠** | 一句话生成计时器、记忆卡或小游戏，离线即点即用、固定到桌面或导出工程；可选开启桌面 3D 星宠陪伴。 |
| **桌面桥接与消息连接** | 端到端加密配对电脑，跨设备传文件与远程协作开发；连接微信、飞书、Telegram 或 WhatsApp 远程发令并接收任务报告。 |

<a name="screenshots"></a>

## 实机界面

[![Android 17 实机三联屏：60 FPS 横屏游戏放大画中画、竖屏游戏摇杆画中画、未知非游戏包名动态横屏识别。](docs/media/v030/showcase-game-multiscreen.png)](docs/media/v030/showcase-game-multiscreen.png)

Android 17 实机三联屏：60 FPS 横屏游戏放大画中画（上方附带 5.6 秒 4 步任务回放）、竖屏 60 FPS 游戏摇杆/技能画中画、未知非游戏包名动态横屏识别。

[![Android 17 多虚拟屏矩阵墙、独立虚拟屏画中画直控系统设置、Sol Next v0.3.0 导航侧边栏。](docs/media/v030/showcase-vscreen-connectors.png)](docs/media/v030/showcase-vscreen-connectors.png)

Android 17 多虚拟屏矩阵墙（多屏并行待命）、独立虚拟屏画中画直控系统设置（零主屏焦点抢占）、Sol Next v0.3.0 导航侧边栏。

[![闪应用工坊、生成的离线可交互小应用运行界面、36 种全球语言可搜索切换器。](docs/media/v030/showcase-workbench-miniapps.png)](docs/media/v030/showcase-workbench-miniapps.png)

闪应用工坊、生成的离线可交互小应用运行界面，以及支持从右向左排版的 36 种全球语言可搜索切换器。

## 付款保护、隐私与模型自由

普通应用任务直接极速执行，不被无意义弹窗打断；仅在真实付款、转账或结账环节要求滑动确认，遇到人机验证码直接交还本人，游戏代玩期间硬性锁死充值入口。

所有虚拟手机 100% 运行在你自己的实体手机上，应用登录会话与触控数据绝不上云手机，**零云手机月租、零广告、零行为追踪**。可自由自带密钥（BYOK）接入任何兼容标准 API 的模型，或直连私有本地推理服务；仅在选用远程模型时发送任务上下文，**54+ 项端侧离线工具完全不消耗模型额度**。

<a name="grants"></a>

## 全球无障碍与公益算力资助

每位用户都可以按需主动选用 **¥5.00 公益体验额度**，余额与用量完全独立核算，绝不扣取个人 API 密钥费用，随时切换互不干扰。

**专属公益算力资助仅面向全球处境困难的未满 16 岁儿童，以及全球教师和学生。** 可用任意语言写信给重阳，聊聊你想学什么、教什么：[chongyangzhang92@gmail.com](mailto:chongyangzhang92@gmail.com)。

应用内置可搜索的 36 种界面语言（完整支持 RTL 从右向左排版）、浅色与深色双主题，以及首页儿童关爱资源直达入口。

<a name="release"></a>

## 获取 Sol Next v0.3.0

现代 64 位安卓手机推荐下载 **ARM64（82.3 MB）**；不确定芯片架构时请选择 **通用包（142.9 MB）**。已安装 **v0.2.0** 的用户可直接在 App 内 **设置 → 检查更新** 一键 OTA 无损升级，数据与配置完整保留。

[下载 ARM64 安装包](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-arm64.apk) · [下载通用安装包](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-universal.apk) · [版本发布页](https://github.com/chongyangzhang92-hub/Sol-Next/releases/tag/v0.3.0) · [SHA256SUMS.txt](SHA256SUMS.txt) · [更新日志](CHANGELOG.md)

<details>
<summary>v0.3.0 版本横幅</summary>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/media/v030/sol-next-v030-banner-dark.png">
  <img src="docs/media/v030/sol-next-v030-banner-light.png" width="100%" alt="Sol Next v0.3.0 版本横幅">
</picture>

</details>

## 许可与研究

© 2026 重阳（Chongyang）。根据 Sol Next Source-Available License v1.0，个人非商业使用、安装官方版本、学习以及隐私或安全审计均免费。修改、衍生开发、再分发、集成或商业使用均须取得作者事先书面同意。 [许可协议](LICENSE) · [版权声明](NOTICE)

有关技术原理与学术研究，请联系作者申请阅读 AES-256-GCM 加密论文。 [加密阅读页](https://chongyangzhang92-hub.github.io/Sol-Next/paper.html) · [chongyangzhang92@gmail.com](mailto:chongyangzhang92@gmail.com)
