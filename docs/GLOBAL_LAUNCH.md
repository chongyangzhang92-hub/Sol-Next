# Sol Next 0.3.6 · Global press kit

**Android 10+ · Build 1035 · `ai.sol.next`**

Sol Next 0.3.6 is an open-source Android assistant that lets you assign a task, watch its progress in an app and take over when needed.

[Website](https://solnext.app/) · [Press room](https://solnext.app/press.html) · [Release](https://github.com/chongyangzhang92-hub/Sol-Next/releases/tag/v0.3.6) · [Source](https://github.com/chongyangzhang92-hub/Sol-Next) · [English guide](guides/v036-en.md) · [中文指南](guides/v036.md)

For interviews and original assets, contact [Chongyang](mailto:chongyangzhang92@gmail.com) with your outlet, subject and deadline.

## Distribution

| APK | Bytes | SHA-256 |
| --- | ---: | --- |
| [ARM64 · 200.1 MiB](https://dl.solnext.app/v0.3.6/Sol-Next-v0.3.6-arm64.apk) · [GitHub](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.6/Sol-Next-v0.3.6-arm64.apk) | 209854106 | `48c272b0a3523370dc2c33500a2bb37bfc2cfb7b3839bf0289f472c18d3bd3d2` |
| [Universal · 353.0 MiB](https://dl.solnext.app/v0.3.6/Sol-Next-v0.3.6-universal.apk) · [GitHub](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.6/Sol-Next-v0.3.6-universal.apk) | 370123185 | `6371ab12f07b31ceb15ba9ef10cb8e75991c250ab7e9df1fae130378c73f9c91` |

Choose ARM64 for most recent Android phones. Universal includes ARM64 and x86_64. Verify the file against the [release checksums](../SHA256SUMS.txt). For an update, keep the public app installed and save drafts first.

[Sol Next Mirror for Mac](../mirror-macos/) is an optional companion for Apple Silicon and macOS 14 or later. This release provides the source and [build script](../mirror-macos/script/build_and_run.sh) only. There is no Mac installer in this release.

## Short descriptions

Sol Next puts conversation and app controls in one place on Android. In version 0.3.6, you can compare up to six images, choose the part of a photo to look up and turn a recording into editable notes. On compatible devices, you can watch tasks on up to four virtual screens.

Sol Next 把对话和应用操作放在一起。0.3.6 版支持按顺序比较最多六张图片、圈选照片中的对象，还能把录音整理成可校对的笔记。设备支持时，可在最多四块虚拟屏上分别查看任务。

Sol Next 0.3.6, Build 1035, adds 17 personal assistant tools to its Android app. A reader can import a recording, correct the transcript, extract key sentences and save them in Notes. Recording transcription runs on the device after a separate speech pack is installed. Other features can use a configured model or search service. On supported phones, tasks can run across up to four virtual screens. Each shows its own progress, including unfinished work. A usage panel separates streaming throughput from token and cache counts reported by the model provider.

Sol Next 0.3.6（构建号 1035）在安卓端提供 17 项个人助手工具。用户可以导入录音、校对转写、提取关键原句，再送到笔记中保存。录音转写需要先下载本机语音包。其他功能可使用配置的模型或搜索服务。在兼容设备上，任务可分到最多四块虚拟屏，每块屏单独显示进度和未完成事项。用量面板将流式传输速度与模型服务商返回的令牌和缓存数据分开显示。

## What reviewers can check

| Feature | Try this | Check before publishing |
| --- | --- | --- |
| Personal assistant | Open /assist or tap ＋, then Personal assistant. The 17 tools include notes, transcription, travel and photo editing. | Try /notes with a reminder to yourself. Save it, then look for it in My notes. Saving a plain note needs no model. |
| Images | Attach 1–6 images in order. With /circle, check the proposed region or draw your own before searching. | A vision model can receive images. Text-only models use numbered text extracted locally. Search can send keywords, and a vision lookup may send the approved crop. |
| Audio | Import a recording with /meeting. The offline dictation pack is about 239 MB. Translation uses separate language packs. | Confirm names and dates before saving. Live calls require a compatible Android 12+ phone, permissions and an accessible call audio path. |
| Virtual screens | On compatible devices, open /screens to follow up to four virtual screens. Pause one task or take control. | Available screens depend on permissions, device resources and app restrictions. An unfinished step stays visible for follow-up. |
| Usage | The task meter shows streaming bytes per second. It can also show input, output and cache reads reported by the provider. | A dash indicates missing data. Text removed from previous messages is recorded separately. Check provider invoices for actual charges. |
| Test scope | The project reports 1,031 distinct unit tests passed and selected workflow checks on Android 13 and 16 ARM64 emulators. | An Android 16 upgrade retained the test file. Repeat checks on your own phone for call audio, third-party sign-in and display support. |

The emulator results are project tests. The 1,031 total counts each unit test once across build variants. In one controlled Android 16 emulator test, a button took about 700 ms to change the screen. Across 20 trials Build 1035 produced one activation per trial. A different app can acknowledge a tap on a different schedule. [Test notes in Chinese](guides/v036-verification.md)

Some workflows require a model. Remote providers can receive relevant text and images and may charge for use. For a local demonstration, save a plain note and open it again. [Privacy policy](../PRIVACY_POLICY.md)

## Media with suggested captions

[![Build 1035 on an Android emulator](media/v036/overview.png)](https://solnext.app/media/v036/overview.png)

The five current images are Android emulator captures. The circle example uses a synthetic picture. The fourth task in the four-screen demonstration was intentionally left incomplete. Credit the product as **Sol Next**. Keep the capture type and test context in captions.

| Asset | Caption |
| --- | --- |
| [Build 1035 at a glance](https://solnext.app/media/v036/overview.png) | Four emulator captures showing the conversation, tools, selected area and task wall. |
| [Starting a conversation](https://solnext.app/media/v036/home.png) | Android emulator capture of the home screen. |
| [Personal assistant](https://solnext.app/media/v036/assist.png) | The tool picker opened from the conversation. |
| [Checking a selection](https://solnext.app/media/v036/circle.png) | A synthetic example used to show how a search region is chosen. |
| [Four task results](https://solnext.app/media/v036/wall.png) | The fourth task was deliberately left unfinished to show partial completion. |
| [Sol Next icon](https://solnext.app/media/v030/sol-next-pink-logo-512.png) | Square PNG for an article or video credit. |
| [Archive · AskTao](https://solnext.app/media/v031/demo-v031-asktao-quests.mp4) | An earlier Android gameplay recording from the v031 collection. |
| [Archive · Search](https://solnext.app/media/v030/demo-v030-douyin.mp4) | Search in Douyin from the v030 collection. |
| [Archive · Two screens](https://solnext.app/media/v030/demo-v030-multiscreen.mp4) | Two Android app views from the v030 collection. |
| [Archive · Shopping](https://solnext.app/media/v030/demo-v030-taobao.mp4) | A Taobao workflow from the v030 collection. |
| [Archive · Picture in picture](https://solnext.app/media/v030/demo-v030-asktao.mp4) | An earlier AskTao session from the v030 collection. |

The archive contains earlier recordings. Use their original context if you include them in a retrospective. For current performance claims, record a fresh run and give the device, Android version, provider and task.

## Posts in 12 languages

The copy below is available in English, Simplified Chinese, Japanese, Korean, Spanish, German, French, Arabic, Russian, Brazilian Portuguese, Indonesian and Hindi. Choose a matching channel, identify any project affiliation and respect the community’s posting rules. The [interactive press page](https://solnext.app/press.html#copy) has a copy button for each block.

### X / Twitter

**Release post**

On Android, Sol Next 0.3.6 lets you pick one object in a photo, review a transcript or take over a task while it runs. Try the 17 personal assistant tools with /assist. https://solnext.app/press.html#download

**Screen tour**

What does a partly finished task look like? Open the four-screen view in Sol Next 0.3.6. The fourth task in this emulator example deliberately stops short, so you can see where to step in. https://solnext.app/media/v036/wall.png

**Image selection**

Two lookalike objects in one photo? Open /circle in Sol Next 0.3.6 and check the selected area before searching. You can draw your own box or choose an offline lookup. https://solnext.app/

### Hacker News

**Show HN title**

Show HN: Sol Next, an Android assistant with inspectable virtual screens

**Project introduction**

Sol Next 0.3.6 lets you interrupt an Android task and inspect its progress screen by screen. The example in the repository deliberately leaves one branch unfinished.

One engineering problem is when to retry a tap. In a test app that updates about 700 ms after a click, Build 1035 received one activation in each of 20 main-screen trials. That is a controlled test. I’d be interested in cases where an app acknowledges an action but takes much longer to show the result.

https://github.com/chongyangzhang92-hub/Sol-Next

### Product Hunt

**Tagline**

An Android assistant you can pause and take over

**Description**

Sol Next 0.3.6 combines 17 personal tools with Android app control. Pick an object to look up, turn a recording into notes or compare screenshots. On supported phones, follow tasks on up to four virtual screens and take over when needed.

**A place to start**

Try /notes first. Save a sentence and open My notes to check it. Then try /meeting with a short recording you have permission to use. After installing the speech pack, you can correct the transcript and save the lines you want to keep. Which part would you want to review before moving on?

**Gallery captions**

1. Sol Next 0.3.6 on an Android emulator
2. Begin in a conversation
3. Choose a personal assistant tool
4. Review the region selected in a synthetic image
5. Find the unfinished task among four virtual screens

### Reddit

**r/Android**

Sol Next 0.3.6 can show up to four virtual screens on compatible Android devices. I’m interested in what happens after a rotation or when a task needs input. If you try /screens, which phone, Android version and number of screens worked for you?

https://github.com/chongyangzhang92-hub/Sol-Next

**r/androidapps**

For anyone organizing meeting recordings on Android, Sol Next 0.3.6 has a local transcription workflow. Open /meeting, download the offline dictation pack, import a recording and correct the text. You can extract sentences and send them to Notes to save. The pack is about 239 MB.

https://solnext.app/

**r/LocalLLaMA**

Sol Next 0.3.6 separates streaming throughput from provider-reported tokens and cache reads. A missing count appears as a dash. I’m curious which local endpoints report cache usage reliably when a response includes tool calls.

https://github.com/chongyangzhang92-hub/Sol-Next

### 小红书

**标题**

一段会议录音，怎样整理成能核对的笔记？

**正文**

在安卓手机上打开 Sol Next 0.3.6，输入 /meeting。先下载约 239 MB 的离线听写包，再选一段已获授权的录音。

转写出来后，我建议先对照原声改好人名、日期和金额。点“提取摘要”，看看哪些原句提到了决定和待办。最后点“送到笔记”，补上负责人再保存。

只想先试记事，也可以输入 /notes 写一句话，在“我的笔记”里确认保存成功。

**话题**

#安卓应用 #会议记录 #开源软件 #SolNext

**配图顺序**

首页 → 个人助手 → 圈选示例 → 四屏任务 → 界面总览。图注请标明安卓模拟器截图，圈选使用合成示例图。

### B站 / 抖音

**口播稿**

同一张照片里有两个很像的东西，怎么告诉手机你想查哪一个？打开 Sol Next 0.3.6，输入 /circle。这里用的是合成示例图。先看候选框，如果选偏了，就自己重新画框。确认要查的区域，再决定是否联网。搜索会用到关键词，视觉模型也可能收到你确认的裁片。

再看这张模拟器截图。四块虚拟屏都有各自的结果。我们特意让第四个任务停下来，看看还有哪一步没完成。设备支持时，你可以接管其中一块屏，处理好以后再交还。

**视频简介**

Sol Next 0.3.6 安卓体验｜先看圈选范围，再看四屏任务怎么接手
演示素材来自 Android 模拟器。屏幕数量、权限和功能支持因设备而异。https://solnext.app/press.html?lang=zh

### 知乎

**怎样判断手机助手有没有把任务做完？**

可以把任务拆成可以分别核对的结果。例如，让助手查两款商品的保修期，注明出处，找到资料后就停下。先看能否打开出处，再看有一项没找到时，界面能不能把缺口指出来。

Sol Next 0.3.6 的多屏示例中，第四项被刻意设置成未完成。其他结果仍可查看，需要处理的那一步也保留下来。支持虚拟屏的设备上，可用 /screens 暂停或接管，再用 /results 复查成果。

如果还要比较费用，请把流式传输速度、服务商返回的令牌数量和最终账单分开核对。没有回传的数据会显示横线。

https://solnext.app/press.html?lang=zh#facts

### International editions

**日本語**

Android 用の Sol Next 0.3.6 では、写真の一部を囲んで検索したり、録音の文字起こしを確認してメモに保存したりできます。対応端末では最大4つの仮想画面で作業の進み具合を確認できます。https://solnext.app/

**日本語 · Zenn / Qiita**

ボタンを押しても表示がすぐに変わらないとき、アプリはどう判断すべきでしょうか。Sol Next 0.3.6 では、操作の受け付けと結果の確認を分けています。リポジトリには Android の実装とテストが公開されています。https://github.com/chongyangzhang92-hub/Sol-Next

**한국어**

안드로이드용 Sol Next 0.3.6에서 사진의 원하는 부분을 직접 표시해 검색하거나, 녹음 내용을 글로 옮겨 확인한 뒤 메모로 저장해 보세요. 지원 기기에서는 가상 화면을 최대 4개까지 확인할 수 있습니다. https://solnext.app/

**Español**

Con Sol Next 0.3.6 para Android puedes marcar una zona de una foto para buscarla o revisar una transcripción antes de guardarla en tus notas. En dispositivos compatibles puedes seguir las tareas en hasta cuatro pantallas virtuales. https://solnext.app/

**Deutsch**

Mit Sol Next 0.3.6 für Android kannst du einen Bildausschnitt für die Suche markieren und Transkripte vor dem Speichern prüfen. Auf geeigneten Geräten lassen sich Aufgaben auf bis zu vier virtuellen Bildschirmen verfolgen. https://solnext.app/

**Français**

Sol Next 0.3.6 pour Android permet de sélectionner une zone dans une photo et de relire une transcription avant de la conserver dans ses notes. Sur les appareils compatibles, on peut suivre les tâches sur quatre écrans virtuels au maximum. https://solnext.app/

**العربية**

مع Sol Next 0.3.6 على أندرويد، يمكنك تحديد جزء من صورة للبحث عنه ومراجعة نص التسجيل قبل حفظه في الملاحظات. وعلى الأجهزة المتوافقة، يمكنك متابعة المهام على ما يصل إلى أربع شاشات افتراضية. https://solnext.app/

**Русский**

В Sol Next 0.3.6 для Android можно выделить область фотографии для поиска и проверить расшифровку записи перед сохранением в заметках. На совместимых устройствах доступны до четырёх виртуальных экранов. https://solnext.app/

**Português**

Com o Sol Next 0.3.6 para Android, dá para selecionar parte de uma foto para pesquisar e revisar a transcrição de um áudio antes de salvá-la nas notas. Em aparelhos compatíveis, acompanhe até quatro telas virtuais. https://solnext.app/

**Bahasa Indonesia**

Di Sol Next 0.3.6 untuk Android, pilih bagian foto yang ingin dicari atau periksa transkrip rekaman sebelum menyimpannya ke catatan. Perangkat yang mendukung fitur ini dapat menampilkan hingga empat layar virtual. https://solnext.app/

**हिन्दी**

Android के लिए Sol Next 0.3.6 में आप तस्वीर का कोई हिस्सा चुनकर खोज सकते हैं और रिकॉर्डिंग से बने पाठ को नोट्स में सहेजने से पहले जाँच सकते हैं। जिन फ़ोन में यह सुविधा उपलब्ध है, उन पर चार वर्चुअल स्क्रीन तक देख सकते हैं। https://solnext.app/

### YouTube Shorts, TikTok and Reels

**Opening shot** · Show two similar objects in a picture you have permission to use.

> Which one should the assistant look up? In Sol Next 0.3.6 on Android, open /circle. Check the suggested region, or draw your own. Decide whether you want to send search keywords or keep this lookup offline.

**Second shot** · Cut to the four-screen emulator example and label it on screen.

> Look at the fourth screen. We deliberately interrupted one task so you can see what still needs attention. On supported devices, you can pick a screen, take over and hand it back.

**Closing shot** · Show the assistant menu and the release link.

> If you want to start without a model, try /notes. Save a sentence and check it in My notes. You can find the Android package and its checksum at solnext.app/press.html.

### V2EX · 少数派 · 即刻 · 公众号

**手机助手做了一半，怎么接着做？**

让手机查两家店的同一款商品，列出价格、保修期和出处，在结算前停下。如果一家店进不去，先看另一家的结果能否保留，再判断还缺什么。Sol Next 0.3.6 的四屏示例特意保留了第四项未完成的状态。兼容设备上，可以打开 /screens 选中一块屏，暂停、接管，再交还。

想从更简单的操作开始，可以在输入框打 /assist，试试 17 项个人助手工具。普通笔记无需配置模型。录音转写要先下载离线听写包，在线搜索和远程模型会用到网络。

[安卓安装包与校验值](https://solnext.app/press.html?lang=zh#download) · [中文指南](guides/v036.md)

## Credits

Sol Next © 2026 重阳 (Chongyang). See the [Apache-2.0 license](../LICENSE) and [NOTICE](../NOTICE). Third-party components and the research manuscript retain their own terms.
