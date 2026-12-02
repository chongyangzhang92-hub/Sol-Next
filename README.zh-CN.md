**[English](README.md) · [简体中文](README.zh-CN.md)**

<details>
<summary>切换 26 种文档语言</summary>

<a href="docs/i18n/README.en.md">English</a> · <a href="docs/i18n/README.zh-CN.md">简体中文</a> · <a href="docs/i18n/README.zh-TW.md">繁體中文</a> · <a href="docs/i18n/README.ja.md">日本語</a> · <a href="docs/i18n/README.ko.md">한국어</a> · <a href="docs/i18n/README.es.md">Español</a> · <a href="docs/i18n/README.fr.md">Français</a> · <a href="docs/i18n/README.de.md">Deutsch</a> · <a href="docs/i18n/README.pt.md">Português</a> · <a href="docs/i18n/README.it.md">Italiano</a> · <a href="docs/i18n/README.ru.md">Русский</a> · <a href="docs/i18n/README.ar.md">العربية</a> · <a href="docs/i18n/README.hi.md">हिन्दी</a> · <a href="docs/i18n/README.id.md">Bahasa Indonesia</a> · <a href="docs/i18n/README.vi.md">Tiếng Việt</a> · <a href="docs/i18n/README.th.md">ไทย</a> · <a href="docs/i18n/README.tr.md">Türkçe</a> · <a href="docs/i18n/README.nl.md">Nederlands</a> · <a href="docs/i18n/README.pl.md">Polski</a> · <a href="docs/i18n/README.ms.md">Bahasa Melayu</a> · <a href="docs/i18n/README.uk.md">Українська</a> · <a href="docs/i18n/README.sv.md">Svenska</a> · <a href="docs/i18n/README.bn.md">বাংলা</a> · <a href="docs/i18n/README.ur.md">اردو</a> · <a href="docs/i18n/README.fa.md">فارسی</a> · <a href="docs/i18n/README.fil.md">Filipino</a>

</details>

# Sol Next v0.3.0 · 爱与和平

**四部手机在后台做事，主屏留给你。**

Sol Next 是为 **Android 10–17** 打造的 **100% 自研端侧自主移动 AI 操作系统与超级伙伴**。用语音或文字交代任务，它会看屏幕，在真实应用里点按、输入、跨应用传递信息，做完再核对结果。**最多四部独立、硬件加速的 1080p 虚拟手机**可以同时在本机后台运行，你照常使用主屏。

可以让 Sol 接着玩游戏，也可以放大画中画一起操作，可以边看同一块虚拟屏边说下一步。它还能接打真实电话，把路线投到车机，编辑办公文档，再把成品交到桌面电脑。

**[ARM64 安装包](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-arm64.apk) · [通用安装包](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-universal.apk) · [v0.3.0 发布页](https://github.com/chongyangzhang92-hub/Sol-Next/releases/tag/v0.3.0)**

正式版现已全球发布：**ARM64（82.3 MB）** 与 **通用包（142.9 MB）**，支持 Android 10–17（16 KB 页大小就绪），与 v0.2.0 同签名可直接应用内 OTA 无损升级；校验和见 [SHA256SUMS.txt](SHA256SUMS.txt)。

[看实机演示](#live-demos) · [四类方案对比](#why-sol-next) · [游戏与任务](#capabilities) · [实机界面](#screenshots) · [公益资助](#grants) · [交互官网](https://chongyangzhang92-hub.github.io/Sol-Next/?lang=zh)

<a href="https://chongyangzhang92-hub.github.io/Sol-Next/?lang=zh">
<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/media/v030/hero-love-peace-zh-dark.png">
  <img src="docs/media/v030/hero-love-peace-zh-light.png" width="100%" alt="爱与和平原版横幅上的粉色灵狐">
</picture>
</a>

<sub>原版封面 · 本版适配目标为 Android 10–17。</sub>

<a name="why-sol-next"></a>

## 四类方案，逐项对照

同样是查路线、操作游戏或跑后台任务，实际差别在于谁来动手、占用哪块屏幕、账号放在哪里，以及模型由谁选择。

| 方案类别 | 你想做的事 | 这类方案如何处理 | Sol Next v0.3.0 |
| --- | --- | --- | --- |
| **纯对话云端 AI** | 把日程里的地址交给地图 | 文字对话能列出步骤。打开日历、复制地址、开始导航仍需自己操作，游戏也没有可操作的触点。 | Sol 读屏找到地址，切换到地图并核对地点。游戏也可以放在独立虚拟屏里操作。 |
| **传统单屏脚本／无障碍 RPA** | 任务在跑，自己继续看书 | 前台脚本占用主屏。按钮一移动，或界面换成 Flutter、网页、小程序、游戏画布，固定坐标就可能点错，也可能一直等在静止画面。 | 最多四块独立 1080p 后台屏，可读原生、Compose、Flutter 和网页界面，能操作 60 FPS 游戏画面，预览停滞时会尝试恢复。 |
| **付费云手机** | 使用已经登录的账号 | 租用远端设备需要月租，触控多一次网络往返。在云手机登录微信或银行应用，登录会话也留在远端。 | 应用、登录会话和触控都留在自己的手机上，云手机月租为零。选用远程模型时，会向所选端点发送任务所需的上下文。 |
| **封闭单模型助手** | 换模型，或离线做事 | 模型和价格由单一服务决定。没有自带密钥或本地推理选项时，服务一停，任务也得等。 | 可用自己的密钥接入任一兼容标准 API 的模型，也可连接私有推理服务，或单独选择 ¥5.00 公益体验额度。54+ 项端侧工具不消耗模型额度。 |

<details>
<summary>展开原版优势图</summary>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/media/v030/sol-next-v030-advantages-dark.png">
  <img src="docs/media/v030/sol-next-v030-advantages-light.png" width="100%" alt="原版优势图，展示后台多屏、读屏、本地工作台与任务恢复">
</picture>

保留本版原始美术图。平台范围和付款确认规则以正文为准。

</details>

<a name="capabilities"></a>

## 在后台玩游戏、做任务

### 全游戏通用引擎

左手按住摇杆走位，右手同时瞄准、放技能。放大画中画，或在多屏墙中聚焦一块屏幕，就能和 Sol 一起玩。想让它继续时，一键交还控制。

- **新游戏也能识别画面** 目标是任何手游都能玩。Sol 根据正在绘制的画面识别游戏区域，无需预先收录游戏名。覆盖 Unity、Unreal、Cocos、Godot、Vulkan、OpenGL ES、H5，以及微信和抖音小游戏。竖屏、横屏和局中旋转时，触点跟随画面。
- **五指触控，摇杆不断** 在支持的硬件上以 120 Hz 转发最多五个触点。左手持续压住摇杆，其他手指仍可操作技能。青色触点标记以 0 ms 额外等待为目标，落点直接可见。
- **画面停住后自动恢复** 预览停滞时会启动三级自动恢复。渲染通路以游玩期间零垃圾回收（0-GC）为目标，连续观察 20 分钟的画面更新是这一版的验收项目。
- **点按之后还要看结果** 1280p 游戏界面文字识别兼顾暗色和霓虹色 HUD。60 Hz 视觉跟随配合点按后的画面复核，目标耗时 &lt;25 ms。游戏中锁住充值入口，避免代玩误充。

### 全场景极速任务引擎

让 Sol 从消息里找到场馆，切到地图定位，再把地址写进行程单。Sol 可在 460+ 项应用工作流中传递这类信息。它记着场馆名核对地图结果，写完还会回读地址，确认保存成功才交差。

- **界面一就绪，马上继续** 按界面事件判断何时可以操作，稳定等待目标为 180–260 ms，读屏与其他准备工作并行。能用系统意图或深链接的控制项走第零步直达，目标 &lt;400 ms。
- **连续操作，遇到异常及时停** 常规步骤可合成一段原子动作链。中途设有七道异常检查，遇到意外弹窗或页面跳转会中止这段操作，避免下一次点按落错位置。
- **输入之后逐字回读** 四级输入方式覆盖中文、英文和表情符号。写入后回读核对，适用于原生、Compose、Flutter、WebView 和小程序界面。
- **跨应用记得住，几件事能并行** 40 步工作记忆保存地址、已选商品和目标页面等线索。两到四项独立任务可分到不同虚拟屏并行执行，各自核对屏幕上的真实结果才报完成。

### Android 10–17

v0.3.0 面向 Android 10–17，覆盖原生 16 KB 内存页、Android 17 虚拟显示与窗口管理适配，以及通过 ADPF 按温度与负载调整节奏。兼容的 Android 16 和 17 设备可用状态栏 Live Updates 实时进度胶囊。

下方实录展示了本版界面和早期版本的一次计时任务。刷新率、响应时间、20 分钟画面连续性及 Android 17 适配属于本版验收目标，相关逐机实测结果尚待公布。

<a name="live-demos"></a>

## 看 Sol 在真机上做事

| 20 步，26.2 秒 | v0.3.0 界面实录 |
| --- | --- |
| [<img src="docs/media/demo/sol-next-demo-preview.gif" width="232" alt="淘宝任务实录">](https://chongyangzhang92-hub.github.io/Sol-Next/media/demo/sol-next-demo.mp4) | [<img src="docs/media/v030/demo-v030-walkthrough.gif" width="232" alt="v0.3.0 界面实录">](docs/media/v030/demo-v030-walkthrough.gif) |
| 这段未加速的 **v0.1.0** 实录中，Sol 打开淘宝、找到一位卖 5090 的商家并拟好讲价消息。原演示标注的任务用时包含两次人工确认，视频文件全长 27.36 秒。 [播放原始视频](https://chongyangzhang92-hub.github.io/Sol-Next/media/demo/sol-next-demo.mp4) | 从首页进入虚拟屏和闪应用工坊，再看看语言选择和公益额度页面。 [打开实录](docs/media/v030/demo-v030-walkthrough.gif) |

<a name="companion"></a>

## 通话、出行、办公，都在同一部手机上

| 使用场景 | 可以怎样用 |
| --- | --- |
| **实时语音与虚拟屏共驾** | 和 Sol 看同一个应用，随时开口改指令，也可以伸手接管，再把下一步交还给它。 |
| **AI 电话** | 拨打和接听真实电话，让 Sol 先接陌生来电，你随时可以接手。在设备和当地规则允许时，可录音并回听。 |
| **办公与浏览器** | 内置高速浏览器智能体帮你查资料。可在本地编辑 DOCX、XLSX、PPTX，预览和导出 PDF。受支持的文档元素以原样往返保存为目标。 |
| **地图与车机** | 联网找地点、离线看地图，再通过多协议投屏，把导航送到兼容的车载屏幕。 |
| **高解析音频与媒体** | 播放本地无损音乐，用十段均衡器调音，也能连接兼容的 USB-C 解码器。听歌时，后台任务照常进行。 |
| **个人记忆与本地知识库** | 保存偏好和之前作出的决定。把文档加入本地知识库，下次任务可以检索并沿用。 |
| **闪应用工坊与 3D 星宠** | 说出你要的计时器、记忆卡或小游戏，生成后可离线使用、固定到桌面或导出工程。也可以开启陪在屏幕上的 3D 星宠。 |
| **桌面桥接与消息连接** | 配对电脑，传文件、继续项目。连接微信、飞书、Telegram 或 WhatsApp，就能发来指令并收取手机的任务报告。 |

<a name="screenshots"></a>

## 实机界面

[![从首页打开闪应用工坊，直到生成的小应用在手机上运行。](docs/media/v030/showcase-workbench-miniapps.png)](docs/media/v030/showcase-workbench-miniapps.png)

从首页打开闪应用工坊，直到生成的小应用在手机上运行。

[![后台虚拟屏工作区、消息连接与设置。](docs/media/v030/showcase-vscreen-connectors.png)](docs/media/v030/showcase-vscreen-connectors.png)

后台虚拟屏工作区、消息连接与设置。

[![儿童关爱入口、界面语言与独立的公益体验余额。](docs/media/v030/showcase-love-peace-global.png)](docs/media/v030/showcase-love-peace-global.png)

儿童关爱入口、界面语言与独立的公益体验余额。

## 付款、隐私与模型选择

普通任务直接执行。本版仅在真实付款、转账或结账时要求滑动确认，遇到人机验证码就交还给你。代玩期间锁住游戏充值入口。

虚拟手机完全运行在你自己的实体手机上，应用登录会话也留在本机。无需云手机月租，无广告、无行为追踪。可以用自己的密钥接入兼容标准 API 的模型，或连接本地私有推理服务。选择远程模型时，任务所需的输入会发给该端点，费用按服务方规则计算。54+ 项离线工具不消耗模型额度。

<a name="grants"></a>

## 爱与和平 · 公益算力资助

每个人都可以主动选择 **¥5.00 公益体验额度**。它有独立余额、独立用量记录，绝不扣取自备密钥的费用，切回自己的模型也不会混用两笔账。

**专属公益资助仅面向全球处境困难的未满 16 岁儿童，以及全球教师和学生。** 可以用自己熟悉的语言写给重阳，聊聊你想学什么、教什么。 [chongyangzhang92@gmail.com](mailto:chongyangzhang92@gmail.com)

应用内有可搜索的 36 种界面语言，支持从右向左排版，提供暖樱浅色与深色主题。首页也能直达联合国儿童基金会的儿童关爱资源。

<a name="release"></a>

## 获取 Sol Next v0.3.0

64 位 ARM 手机可选 **ARM64**，不确定适配版本时可选 **通用包**。安装官方包后，在设置中选择模型或公益额度，再打开虚拟屏交代第一项任务。

[下载 ARM64 安装包](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-arm64.apk) · [下载通用安装包](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-universal.apk) · [版本发布页](https://github.com/chongyangzhang92-hub/Sol-Next/releases/tag/v0.3.0) · [更新日志](CHANGELOG.md)

正式版现已全球发布：**ARM64（82.3 MB）** 与 **通用包（142.9 MB）**，支持 Android 10–17（16 KB 页大小就绪），与 v0.2.0 同签名可直接应用内 OTA 无损升级；校验和见 [SHA256SUMS.txt](SHA256SUMS.txt)。

<details>
<summary>爱与和平版本横幅</summary>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/media/v030/sol-next-v030-banner-dark.png">
  <img src="docs/media/v030/sol-next-v030-banner-light.png" width="100%" alt="Sol Next v0.3.0 版本横幅">
</picture>

</details>

## 许可与研究

© 2026 重阳（Chongyang）。根据 Sol Next Source-Available License v1.0，个人非商业使用、安装官方版本、学习以及隐私或安全审计均免费。修改、衍生开发、再分发、集成或商业使用均须取得作者事先书面同意。 [许可协议](LICENSE) · [版权声明](NOTICE)

有关技术原理与学术研究，请联系作者申请阅读 AES-256-GCM 加密论文。 [加密阅读页](https://chongyangzhang92-hub.github.io/Sol-Next/paper.html) · [chongyangzhang92@gmail.com](mailto:chongyangzhang92@gmail.com)
