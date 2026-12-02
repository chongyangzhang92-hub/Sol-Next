**[English](README.md) · [简体中文](README.zh-CN.md)**

<details>
<summary>Read in 26 languages</summary>

<a href="docs/i18n/README.en.md">English</a> · <a href="docs/i18n/README.zh-CN.md">简体中文</a> · <a href="docs/i18n/README.zh-TW.md">繁體中文</a> · <a href="docs/i18n/README.ja.md">日本語</a> · <a href="docs/i18n/README.ko.md">한국어</a> · <a href="docs/i18n/README.es.md">Español</a> · <a href="docs/i18n/README.fr.md">Français</a> · <a href="docs/i18n/README.de.md">Deutsch</a> · <a href="docs/i18n/README.pt.md">Português</a> · <a href="docs/i18n/README.it.md">Italiano</a> · <a href="docs/i18n/README.ru.md">Русский</a> · <a href="docs/i18n/README.ar.md">العربية</a> · <a href="docs/i18n/README.hi.md">हिन्दी</a> · <a href="docs/i18n/README.id.md">Bahasa Indonesia</a> · <a href="docs/i18n/README.vi.md">Tiếng Việt</a> · <a href="docs/i18n/README.th.md">ไทย</a> · <a href="docs/i18n/README.tr.md">Türkçe</a> · <a href="docs/i18n/README.nl.md">Nederlands</a> · <a href="docs/i18n/README.pl.md">Polski</a> · <a href="docs/i18n/README.ms.md">Bahasa Melayu</a> · <a href="docs/i18n/README.uk.md">Українська</a> · <a href="docs/i18n/README.sv.md">Svenska</a> · <a href="docs/i18n/README.bn.md">বাংলা</a> · <a href="docs/i18n/README.ur.md">اردو</a> · <a href="docs/i18n/README.fa.md">فارسی</a> · <a href="docs/i18n/README.fil.md">Filipino</a>

</details>

# Sol Next v0.3.0

**Four virtual phones. Your own screen stays free.**

Sol Next is a **100% self-developed, on-device autonomous mobile AI OS and super companion for Android 10–17**. Give it a task by voice or text. It sees what is on screen, taps and types in real apps, carries information from one app to the next and checks what happened. Up to **four isolated, hardware-accelerated 1080p virtual phones** do the work in the background while you keep using your main screen.

Keep any mobile game running, join it with a held joystick and simultaneous skill taps, or speak to Sol while you both watch its virtual screen. The same companion can answer a real call, project navigation to a car screen, edit Office documents locally and hand the finished files straight to your desktop.

**[ARM64 APK (82.3 MB)](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-arm64.apk) · [Universal APK (142.9 MB)](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-universal.apk) · [v0.3.0 Release](https://github.com/chongyangzhang92-hub/Sol-Next/releases/tag/v0.3.0)**

Official release live now for **Android 10–17 (16 KB page-size ready)**, signed with the same key as v0.2.0 for seamless in-app OTA upgrade. Verify checksums in [SHA256SUMS.txt](SHA256SUMS.txt).

[Watch the demo](#live-demos) · [Compare four alternatives](#why-sol-next) · [Games and tasks](#capabilities) · [Screenshots](#screenshots) · [Compute grants](#grants) · [Interactive website](https://chongyangzhang92-hub.github.io/Sol-Next/)

<a href="https://chongyangzhang92-hub.github.io/Sol-Next/">
<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/media/v030/hero-v030-dark.png">
  <img src="docs/media/v030/hero-v030-light.png" width="100%" alt="Sol Next v0.3.0 — Four private 1080p virtual phones on Android 10–17">
</picture>
</a>

<sub>Sol Next v0.3.0 · Verified live on Android 13 (API 33) and Android 17 (API 37, 16 KB ARM64) · 559/559 automated tests passing.</sub>

<a name="why-sol-next"></a>

## Head-to-head comparison

The same four questions come up when choosing a mobile AI assistant. Each row compares Sol Next with the defining limitations of one competing category.

| Category | What you want to do | How the category handles it | Sol Next v0.3.0 |
| --- | --- | --- | --- |
| **Cloud chatbots** | Ask for a schedule, a route, or a game run | A text-only chat returns instructions. You still open the apps, copy the address and start navigation. It has no eyes or hands inside real apps or games. | Sol reads the screen, looks up the address, opens Maps, executes every tap and checks the result. It can also play or co-drive any mobile game inside its own virtual display. |
| **Single-screen macros / accessibility RPA** | Keep using your phone while a task runs | A foreground script hijacks your main display. A moved button, a Flutter or web view, a mini-program or a 60 FPS game leaves a coordinate script tapping the wrong spot or stalling on a frozen frame. | Up to **four isolated 1080p virtual screens** leave your main display completely free with zero focus theft. Sol handles native, Compose, Flutter, WebView and 60 FPS game canvases and auto-recovers stalled previews. |
| **Paid cloud phone farms** | Operate apps where you are already signed in | A rented remote handset adds recurring monthly fees and network round-trip latency for every touch. Signing into messaging or banking there puts your live session on someone else's server. | Apps, sign-ins and touch input stay 100% on your physical handset with **zero cloud-phone rent**. A remote model only receives the task context you choose to send to it. |
| **Closed single-vendor assistants** | Switch models, cut token burn, or work offline | A vendor-locked assistant dictates the model, limits and pricing. Without bring-your-own-key or local fallback, your workflow stops whenever that vendor fails. | **Bring your own key (BYOK)** for any compatible standard API, connect a private local/LAN inference server, or select the separate ¥5.00 starter credit. **54+ on-device tools use zero model tokens.** |

<details>
<summary>View the 6-pillar advantages graphic</summary>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/media/v030/sol-next-v030-advantages-en-dark.png">
  <img src="docs/media/v030/sol-next-v030-advantages-en-light.png" width="100%" alt="Six core daily-driver productivity advantages of Sol Next v0.3.0">
</picture>

</details>

<a name="capabilities"></a>

## Playing and working in the background

### Universal Any-Game Engine

Hold the joystick with your left thumb and cast a skill with your right. Enlarge the picture-in-picture (PiP) window or focus one tile in the multi-screen wall to play alongside Sol, then hand control back with one tap so Sol keeps playing while your main screen stays free.

- **Any game, known or unseen.** Built to play any mobile game — not a hardcoded whitelist. Sol detects the active game canvas from live rendering, even on unknown non-game package names. Coverage spans Unity, Unreal, Cocos, Godot, Vulkan, OpenGL ES, H5, and WeChat/Douyin mini-games across portrait, landscape, and dynamic mid-game rotation (`2400×1080 ↔ 1080×2400`).
- **Five-finger 120 Hz co-driving.** Forward up to five simultaneous contacts at 120 Hz on supported hardware. A held virtual joystick stays locked down while other fingers aim, drag cards, or cast skills. Cyan touch markers render with 0 ms added touch latency.
- **Anti-freeze 60 FPS pipeline.** Three-stage automatic preview recovery restores stalled frames, backed by a zero-GC render path, zero-animation game safety, and zero foreground focus theft on Android 10–17.
- **1280p HUD perception & recharge lock.** High-resolution game HUD text recognition reads dark and neon overlays, paired with a 60 Hz visual servo (<25 ms post-tap verification target) and a hard in-game recharge/top-up block so auto-play can never spend money.

### Ultra-Fast Task Engine

Ask Sol to pull a venue from a chat message, locate it in Maps, and save the address to your itinerary — or run up to four independent jobs in parallel across four private virtual phones. Across its catalog of 460+ structured app workflows, Sol carries context cleanly from app to app and verifies the live outcome before reporting completion.

- **Event-driven speed & Step-0 shortcuts.** Event-driven UI settling (180–260 ms target) overlaps screen perception with silent zero-animation acceleration leases, while eligible system controls jump directly via Step-0 intents and deep links (<400 ms target).
- **Atomic action chains with 7 anomaly guards.** Routine multi-step actions execute in fast bursts while seven mid-chain anomaly checks immediately abort on unexpected pop-ups, permission dialogs, or page jumps so taps never land on the wrong target.
- **4-tier text input with readback verification.** Handles Chinese, English, symbols and emoji across native, Compose, Flutter, WebView and mini-program inputs, reading the field back after entry to guarantee exact text delivery.
- **40-step cross-app working memory & 4-screen concurrency.** Retains addresses, selected items, filter rules and progress across apps without amnesia; up to four independent jobs run side-by-side on isolated 1080p virtual screens.

### Android 10–17 · Live Verified

Sol Next v0.3.0 supports **Android 10 through Android 17**, including native **16 KB page-size alignment**, Android 17 virtual-display landscape rotation and non-focus-stealing input compatibility, ADPF thermal/performance pacing, and promoted Live Updates status chips on eligible Android 16–17 devices.

Verified live on both **Android 13 (API 33)** and **Android 17 (API 37, 16 KB ARM64)** with **559/559 automated unit tests passing**, 60.0 FPS virtual-display game soak, 0.0 px touch mapping error across portrait/landscape/unknown packages, zero foreground IME theft, and zero crashes or ANRs.

<a name="live-demos"></a>

## See it on a phone

| 20 steps in 26.2 seconds | v0.3.0 Android 17 & UI walkthrough |
| --- | --- |
| [<img src="docs/media/demo/sol-next-demo-preview.gif" width="232" alt="Taobao task recording">](https://chongyangzhang92-hub.github.io/Sol-Next/media/demo/sol-next-demo.mp4) | [<img src="docs/media/v030/demo-v030-walkthrough.gif" width="232" alt="v0.3.0 Android 17 & UI walkthrough">](docs/media/v030/demo-v030-walkthrough.gif) |
| Unaccelerated **v0.1.0** real-device recording: Sol opens Taobao, finds a 5090 seller and drafts a price negotiation (26.2s including two human confirmations; video duration 27.36s). v0.3.0 accelerates further across 460+ workflows. [Play the original video](https://chongyangzhang92-hub.github.io/Sol-Next/media/demo/sol-next-demo.mp4) | Live Android 17 captures: multi-virtual-screen wall, landscape & portrait 60 FPS game PiP, live virtual-screen Settings control, Flash Mini-App Studio and 36-language picker. [Open the walkthrough](docs/media/v030/demo-v030-walkthrough.gif) |

<a name="companion"></a>

## One companion for the rest of your day

| Use it for | What you can do |
| --- | --- |
| **Live Voice + virtual screen** | Watch the same app as Sol, interrupt by voice to steer the next step, or take over by touch and hand it back. |
| **AI phone calls** | Place and answer real phone calls. Screen an unknown caller, take over the conversation, and record or replay a call where your phone and local rules permit. |
| **Office + browser** | Research with the built-in browser agent. Edit DOCX, XLSX or PPTX locally, then preview or export PDFs with lossless round-tripping for supported document elements. |
| **Maps + car projection** | Find places online, consult offline vector maps, and project navigation onto compatible vehicle dashboards via multi-protocol car projection. |
| **Hi-Res audio + media** | Play local lossless music with a 10-band equalizer and compatible USB-C DACs while background tasks keep running uninterrupted. |
| **Personal memory + knowledge** | Retain preferences and decisions across sessions; index local documents into an on-device knowledge base for instant retrieval in future tasks. |
| **Flash Mini-App Studio + 3D Star Pet** | Describe a timer, flashcard deck or mini-game in one sentence — run it offline, pin it to Home, or export its project. Optionally enable the 3D Star Pet on screen. |
| **Desktop Bridge + messaging** | Pair your computer over an encrypted bridge to exchange files and continue coding projects. Connect WeChat, Feishu, Telegram or WhatsApp to send remote commands and receive task reports. |

<a name="screenshots"></a>

## Inside Sol Next v0.3.0

[![Android 17 live captures: 60 FPS landscape game PiP, portrait game PiP, and dynamic unknown-package canvas detection.](docs/media/v030/showcase-game-multiscreen.png)](docs/media/v030/showcase-game-multiscreen.png)

Android 17 live captures: 60 FPS landscape game PiP (with 5.6s 4-step task replay above), portrait game PiP with virtual joystick/skills, and dynamic unknown-package canvas detection.

[![Android 17 multi-virtual-screen wall, live virtual-screen Settings PiP, and Sol Next v0.3.0 navigation drawer.](docs/media/v030/showcase-vscreen-connectors.png)](docs/media/v030/showcase-vscreen-connectors.png)

Android 17 multi-virtual-screen wall (concurrent isolated displays), live virtual-screen Settings PiP without stealing main-screen focus, and the v0.3.0 navigation drawer.

[![Flash Mini-App Studio, a generated interactive mini-app running offline, and the searchable 36-language picker.](docs/media/v030/showcase-workbench-miniapps.png)](docs/media/v030/showcase-workbench-miniapps.png)

Flash Mini-App Studio, a generated interactive mini-app running offline, and the searchable 36-language picker with full RTL support.

## Payments, privacy and model freedom

Ordinary app tasks run straight through without tedious pop-up friction. The v0.3.0 payment-only guard reserves slide-to-confirm strictly for real payments, money transfers, and checkouts. CAPTCHAs hand control directly back to you, and the in-game recharge lock blocks top-ups during gameplay.

Every virtual phone runs 100% locally on your physical handset. App sign-ins stay on your device with zero cloud-phone rent, zero ads, and zero behavioral tracking. Plug in any compatible standard-API endpoint (BYOK) or private local inference server; a remote model only receives the task context you send to it, while **54+ offline tools use zero tokens**.

<a name="grants"></a>

## Global access & public-welfare compute grants

Anyone can optionally select the **¥5.00 public-welfare trial credit (公益体验额度)** with completely separate balance tracking — selecting it never charges your personal API key, and switching back to your own key keeps both accounts isolated.

**Dedicated compute grants are reserved strictly for underprivileged children under 16, teachers, and students worldwide.** Write in any language and tell Chongyang what you want to learn or teach: [chongyangzhang92@gmail.com](mailto:chongyangzhang92@gmail.com).

The app ships with a searchable 36-language interface including right-to-left (RTL) layouts, light/dark themes, and direct child-care resources on Home.

<a name="release"></a>

## Get Sol Next v0.3.0

Choose **ARM64 (82.3 MB)** for modern 64-bit Android phones, or **Universal (142.9 MB)** if you are unsure of your device ABI. Existing **v0.2.0** users can upgrade directly inside the app via **Settings → Check for Updates** with all data and settings preserved.

[Download ARM64 APK](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-arm64.apk) · [Download Universal APK](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-universal.apk) · [Release page](https://github.com/chongyangzhang92-hub/Sol-Next/releases/tag/v0.3.0) · [SHA256SUMS.txt](SHA256SUMS.txt) · [Changelog](CHANGELOG.md)

<details>
<summary>v0.3.0 release banner</summary>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/media/v030/sol-next-v030-banner-en-dark.png">
  <img src="docs/media/v030/sol-next-v030-banner-en-light.png" width="100%" alt="Sol Next v0.3.0 release banner">
</picture>

</details>

## License and research

© 2026 重阳 (Chongyang). Personal non-commercial use, installing official builds, study and privacy or security audits are free under the Sol Next Source-Available License v1.0. Modification, derivative development, redistribution, integration and commercial use require the author’s prior written consent. [License](LICENSE) · [Notice](NOTICE)

For technical and academic inquiries, request access to the AES-256-GCM encrypted companion paper. [Encrypted reader](https://chongyangzhang92-hub.github.io/Sol-Next/paper.html) · [chongyangzhang92@gmail.com](mailto:chongyangzhang92@gmail.com)
