<h1 align="center">Sol Next</h1>

<p align="center"><strong>能操作手机应用的 Android 个人助理</strong><br>
在同一段对话里提问、交办任务，也能在执行途中补一句，改时间、换条件或查看进度。</p>

<p align="center">
  <a href="https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.6/Sol-Next-v0.3.6-arm64.apk"><strong>下载 Android 版 · ARM64</strong></a>　·
  <a href="https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.6/Sol-Next-v0.3.6-universal.apk">通用 APK</a>　·
  <a href="https://github.com/chongyangzhang92-hub/Sol-Next/releases/tag/v0.3.6">v0.3.6 发布页</a>　·
  <a href="README.en.md">English</a>
</p>

<p align="center"><sub>Build 1035　·　Android 10 及以上　·　Apache-2.0　·　<a href="https://solnext.app/?lang=zh">官网</a>　·　<a href="docs/guides/v036.md">使用手册</a>　·　<a href="https://github.com/chongyangzhang92-hub/Sol-Next/discussions">社区讨论</a></sub></p>

**先试一条本机笔记**　完成首次引导后，输入 `/notes 周五确认送货日期`，点「保存笔记」。无需调用模型。点 **＋ → 个人助理** 或输入 `/assist`，还可找到转录、阅读和相片编辑等工具。

[![Sol Next 安卓界面依次展示对话与任务入口、个人助理、圈选目标和四个虚拟屏的独立结果。](docs/media/v036/overview.png)](docs/media/v036/overview.png)

<sub>Android 模拟器实测画面。圈搜示例使用本机绘制的测试图。最右一图中，第四屏仍标为“未完成”，可以直接看出哪一项还要处理。</sub>

## 安装与更新

| 选一个安装包 | 适用设备 | GitHub | 官网镜像 |
| --- | --- | --- | --- |
| **ARM64** · 200.1 MiB | 大多数 64 位安卓手机 | [下载 ARM64](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.6/Sol-Next-v0.3.6-arm64.apk) | [官网直连](https://dl.solnext.app/v0.3.6/Sol-Next-v0.3.6-arm64.apk) |
| **通用包** · 353.0 MiB | ARM64 和 x86_64，含兼容的模拟器 | [下载通用包](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.6/Sol-Next-v0.3.6-universal.apk) | [官网直连](https://dl.solnext.app/v0.3.6/Sol-Next-v0.3.6-universal.apk) |

已装正式版的用户请先保存草稿，打开 **设置 → 检查更新**，或直接用签名 APK 覆盖安装 `ai.sol.next`。保留旧应用和数据，按系统提示确认安装。Beta 测试包使用独立的应用标识。

[SHA-256 校验值](SHA256SUMS.txt) · [更新日志](CHANGELOG.md) · [Obtainium 配置](https://solnext.app/obtainium/sol-next.json) · [模型设置](docs/guides/BYOK_SETUP.md)

## 从一件手头的事开始

[17 个工具的操作与依赖](docs/guides/assistant-036.md) · [圈选范围与用量指标](docs/guides/meter-036.md)

| 你想做什么 | 从哪里开始 | 哪一步由你决定 |
| --- | --- | --- |
| 对比两张报价截图 | 点 **＋** 一次选择 1–6 张图。核对顺序，裁切、实色遮盖或加箭头。 | 确认替换后再发送。视觉模型可比较图像，纯文本模型接收逐图编号的文字摘录。 |
| 查照片里的某个物件 | 输入 `/circle` 选图，点候选目标或手动画圈。 | 搜索前核对实际矩形范围。搜索服务收到关键词，支持图片的模型可能收到确认过的裁片。输入“仅本机”可只看本地线索。 |
| 把录音整理成会议记录 | 进入 `/meeting`，导入录音，校对转写，提取原句摘要，再点「送到笔记」。 | 先下载离线听写包。核对人名和日期后保存。要进一步智能排版，可在笔记中调用已配置的文本模型。 |
| 查资料后继续追问 | 输入 `/ask`，点「搜索并回答」，再按同一组编号来源追问。 | 回答依据网页摘要生成。可点开原网页查证，也可重新搜索。转到笔记时会保留来源网址。 |
| 记下正在等的答复 | 登录后输入 `/followups`，填写等待对象、事项和期限。 | 人工核对候选答复后结案。满 48 小时未登记答复或逾期时会有标记，不会自动联系对方。 |

<details>
<summary><strong>展开 17 个个人助理工具与快捷指令</strong></summary>

| 分组 | 工具 |
| --- | --- |
| 今天 | 今日简报 `/brief` |
| 通话与翻译 | 通话助手 `/call` · 语音翻译 `/speech` · 会议助手 `/meeting` · 旅行助手 `/travel` |
| 表达与整理 | 写作助手 `/write` · 笔记助手 `/notes` · 转录助手 `/transcript` · 社交编辑器 `/social` |
| 阅读与发现 | 浏览助手 `/browse` · 询问 AI `/ask` · 触控助手 `/read` · 智能剪贴板 `/clipboard` |
| 影像与声音 | 相片助手 `/photo` · 创意工作室 `/creative` · 音频消除器 `/clean` · 生成式壁纸 `/wallpaper` |

加密笔记、相片局部编辑、草图转绘、山景壁纸和音轨降噪可在本机处理。导入录音转写需要约 239 MB 的离线听写包，离线翻译另需对应语言包。通话功能依赖 Android 12 及以上兼容手机、电话授权和可用的通话音轨，具体条件因设备而异。

</details>

## 让多个应用一起办事

可以试着说 **“在两个购物应用里查同一款耳机，列出价格和保修条件，只查不下单。”** 如果 Sol 建议分屏，先看分工，再选单屏依次做、多屏并行或取消。30 秒内没有选择时，默认使用单屏。

- **看进度**　输入 `/status` 查看当前任务。`/screens` 可在兼容设备上查看最多四块虚拟屏，逐屏暂停、答复、接管或交还。一项受阻时，其他独立项可以继续。
- **看步骤**　用 `/plan` 规划，进 `/steps` 检查前后依赖。修改步骤后重新审阅，已核验的结果会保留。涉及提交却没收到回执时，先核实再决定是否重试。
- **看成果**　输入 `/results` 查看版本，或从已授权的只读文件夹选择资料导入。导入的副本进入本机共用成果中心，其他 Sol 账号也可能看到。
- **看用量**　点开任务用量栏，查看传输中的每秒字节数、服务商回报的 Token 和缓存读取量。数据缺失会显示破折号。历史文字精简量单独计算，费用请以服务商账单为准。

**先做一次只读检查**　按引导完成设备授权和模型配置，试试“打开系统设置，查看屏幕亮度，不要修改”。在手机上核对结果，再尝试更长的任务。

AI 任务可使用兼容的本地或远程模型。远程服务可能收到相关文字和图像，也可能计费。屏幕操作、悬浮窗与后台虚拟屏各有设备和授权要求。登录、验证码和最后确认请自己处理。[隐私说明](PRIVACY_POLICY.md) · [安全说明](SECURITY.md)

## 这版测到了哪一步

Android 端共通过 **1,031 项独立单元测试**。在 Android 13 和 16 的 ARM64 模拟器上检查了安装和交互，还在 Android 16 模拟器上从正式版 0.3.5 直接覆盖升级，测试数据保留。签名包的用量显示和选区发送范围使用本地测试服务核对。

17 个工具已逐页检查入口和操作界面。各厂商手机的通话音轨、第三方账号登录和在线模型回答质量，仍需结合实际设备与服务判断。[查看测试范围与限制](docs/guides/v036-verification.md)

### 往期真机演示

[<img src="docs/media/v031/demo-v031-asktao-quests-preview.gif" width="285" align="right" alt="用户录制的《问道》悬浮小窗任务演示">](https://solnext.app/media/v031/demo-v031-asktao-quests.mp4)

**[观看用户录制的《问道》任务视频](https://solnext.app/media/v031/demo-v031-asktao-quests.mp4)**

玩家用语音交代任务，在悬浮小窗里查看执行过程。视频录制于 v0.3.1，界面和操作表现可能与当前版本不同。

[淘宝查价](https://solnext.app/media/v030/demo-v030-taobao.mp4) · [抖音搜索](https://solnext.app/media/v030/demo-v030-douyin.mp4) · [多屏任务](https://solnext.app/media/v030/demo-v030-multiscreen.mp4) · [早期游戏演示](https://solnext.app/media/v030/demo-v030-asktao.mp4) · [起草消息](https://solnext.app/media/demo/sol-next-demo.mp4)

<br clear="right">

## Mac 配套应用 · 源码试用

[Sol Next Mirror](mirror-macos/README.md) 使用 Swift 和 scrcpy 5.1。需要 Apple 芯片及 macOS 14 或更高版本。通过 USB 或无线调试授权连接安卓手机后，可用键鼠控制手机主屏，对比操作前后两帧，分别查看或录制虚拟屏。要操作虚拟屏，请回到手机端接管。

本次提供 [Swift 源码与构建脚本](mirror-macos/)。试用版采用临时签名，尚未通过 Apple 公证，本次不发布 Mac 成品安装包。安卓应用可独立使用。

## 文档与社区

[使用手册](docs/guides/v036.md) · [可导入的技能模板](https://solnext.app/recipes/) · [Android 智能体技能](skills/sol-next-android-agent/SKILL.md) · [Agensi 技能页](https://www.agensi.io/skills/sol-next-background-android-agent) · [媒体资料](https://solnext.app/press.html)

<details>
<summary>更多语言</summary>

<a href="docs/i18n/README.en.md">English</a> · <a href="docs/i18n/README.zh-CN.md">简体中文</a> · <a href="docs/i18n/README.zh-TW.md">繁體中文</a> · <a href="docs/i18n/README.ja.md">日本語</a> · <a href="docs/i18n/README.ko.md">한국어</a> · <a href="docs/i18n/README.es.md">Español</a> · <a href="docs/i18n/README.fr.md">Français</a> · <a href="docs/i18n/README.de.md">Deutsch</a> · <a href="docs/i18n/README.pt.md">Português</a> · <a href="docs/i18n/README.it.md">Italiano</a> · <a href="docs/i18n/README.ru.md">Русский</a> · <a href="docs/i18n/README.ar.md">العربية</a> · <a href="docs/i18n/README.hi.md">हिन्दी</a> · <a href="docs/i18n/README.id.md">Bahasa Indonesia</a> · <a href="docs/i18n/README.vi.md">Tiếng Việt</a> · <a href="docs/i18n/README.th.md">ไทย</a> · <a href="docs/i18n/README.tr.md">Türkçe</a> · <a href="docs/i18n/README.nl.md">Nederlands</a> · <a href="docs/i18n/README.pl.md">Polski</a> · <a href="docs/i18n/README.ms.md">Bahasa Melayu</a> · <a href="docs/i18n/README.uk.md">Українська</a> · <a href="docs/i18n/README.sv.md">Svenska</a> · <a href="docs/i18n/README.bn.md">বাংলা</a> · <a href="docs/i18n/README.ur.md">اردو</a> · <a href="docs/i18n/README.fa.md">فارسی</a> · <a href="docs/i18n/README.fil.md">Filipino</a>

部分译文介绍的是较早版本。当前安装包和校验值请以本页为准。

</details>

[加入社区讨论](https://github.com/chongyangzhang92-hub/Sol-Next/discussions) · [贡献者交流帖](https://github.com/chongyangzhang92-hub/Sol-Next/discussions/13) · [反馈问题](https://github.com/chongyangzhang92-hub/Sol-Next/issues) · [参与贡献](CONTRIBUTING.md) · [适合入门的问题](https://github.com/chongyangzhang92-hub/Sol-Next/labels/good%20first%20issue)

由 [重阳（Chongyang）](https://github.com/chongyangzhang92-hub) 创作并维护。感谢 [@Zockim](https://github.com/chongyangzhang92-hub/Sol-Next/issues/7) 早期提供英文界面反馈，[@tanbopp](https://github.com/chongyangzhang92-hub/Sol-Next/issues/11) 参与印尼语本地化和从右到左的界面布局工作，也感谢分享真机录像的玩家和参与测试的用户。[查看全部贡献者](https://github.com/chongyangzhang92-hub/Sol-Next/graphs/contributors)

[项目与教育公益算力咨询](https://solnext.app/creator.html#researchGrantsTitle) · [配套研究与阅读申请](https://solnext.app/paper.html)

© 2026 重阳（Chongyang）。项目代码适用 [Apache-2.0](LICENSE)，请保留适用的版权和 [NOTICE 声明](NOTICE)。第三方组件和另行授权的研究文稿各自适用原有条款。
