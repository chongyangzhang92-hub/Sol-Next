**[English](README.md) · [简体中文](README.zh-CN.md)**

<details>
<summary>Read in 26 languages</summary>

<a href="docs/i18n/README.en.md">English</a> · <a href="docs/i18n/README.zh-CN.md">简体中文</a> · <a href="docs/i18n/README.zh-TW.md">繁體中文</a> · <a href="docs/i18n/README.ja.md">日本語</a> · <a href="docs/i18n/README.ko.md">한국어</a> · <a href="docs/i18n/README.es.md">Español</a> · <a href="docs/i18n/README.fr.md">Français</a> · <a href="docs/i18n/README.de.md">Deutsch</a> · <a href="docs/i18n/README.pt.md">Português</a> · <a href="docs/i18n/README.it.md">Italiano</a> · <a href="docs/i18n/README.ru.md">Русский</a> · <a href="docs/i18n/README.ar.md">العربية</a> · <a href="docs/i18n/README.hi.md">हिन्दी</a> · <a href="docs/i18n/README.id.md">Bahasa Indonesia</a> · <a href="docs/i18n/README.vi.md">Tiếng Việt</a> · <a href="docs/i18n/README.th.md">ไทย</a> · <a href="docs/i18n/README.tr.md">Türkçe</a> · <a href="docs/i18n/README.nl.md">Nederlands</a> · <a href="docs/i18n/README.pl.md">Polski</a> · <a href="docs/i18n/README.ms.md">Bahasa Melayu</a> · <a href="docs/i18n/README.uk.md">Українська</a> · <a href="docs/i18n/README.sv.md">Svenska</a> · <a href="docs/i18n/README.bn.md">বাংলা</a> · <a href="docs/i18n/README.ur.md">اردو</a> · <a href="docs/i18n/README.fa.md">فارسی</a> · <a href="docs/i18n/README.fil.md">Filipino</a>

</details>

# Sol Next v0.3.0 · Love & Peace

**Four virtual phones. Your own screen stays free.**

Sol Next is a **100% self-developed, on-device autonomous mobile AI OS and super companion for Android 10–17**. Give it a task by voice or text. It sees what is on screen, taps and types in real apps, carries information from one app to the next and checks what happened. Up to **four isolated, hardware-accelerated 1080p virtual phones** do the work in the background while you keep using your main screen.

Keep a game running, join it with a held joystick, or speak to Sol while you both watch its virtual screen. The same companion can answer a real call, open a route on a car screen, edit your documents and hand the finished file to your desktop.

**[ARM64 APK](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-arm64.apk) · [Universal APK](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-universal.apk) · [v0.3.0 release](https://github.com/chongyangzhang92-hub/Sol-Next/releases/tag/v0.3.0)**

Official release live now: **ARM64 (82.3 MB)** & **Universal (142.9 MB)** for Android 10–17 (16 KB page-size ready), signed with the same key as v0.2.0 for seamless in-app OTA upgrade. Verify with [SHA256SUMS.txt](SHA256SUMS.txt).

[Watch the demo](#live-demos) · [Compare four alternatives](#why-sol-next) · [Games and tasks](#capabilities) · [Screenshots](#screenshots) · [Compute grants](#grants) · [Interactive website](https://chongyangzhang92-hub.github.io/Sol-Next/)

<a href="https://chongyangzhang92-hub.github.io/Sol-Next/">
<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/media/v030/hero-love-peace-dark.png">
  <img src="docs/media/v030/hero-love-peace-light.png" width="100%" alt="Pink Sol fox on the original Love &amp; Peace release artwork">
</picture>
</a>

<sub>Original cover artwork · v0.3.0 targets Android 10–17.</sub>

<a name="why-sol-next"></a>

## Head-to-head comparison

The same four questions come up when choosing a phone assistant. Each row compares Sol with the defining setup of one category.

| Category | What you want to do | How the category handles it | Sol Next v0.3.0 |
| --- | --- | --- | --- |
| **Cloud chatbots** | Ask for a schedule and a route | A text-only chat returns instructions. You still open the apps, copy the address and start navigation. It has no controls for a game. | Sol reads the screen, looks up the address, opens the map and checks the result. It can also operate a game in its own window. |
| **Single-screen macros / accessibility RPA** | Keep reading while a task runs | A foreground script takes over the display. A moved button, a Flutter or web view, a mini-program or an animated game can leave a coordinate script tapping the wrong spot or waiting on a still frame. | Up to four isolated 1080p screens leave the main screen free. Sol reads native, Compose, Flutter and web interfaces, handles 60 FPS game surfaces and recovers a stalled preview. |
| **Paid cloud phone farms** | Use an app where you are already signed in | A rented handset adds a monthly bill and a network round trip for input. Signing in to messaging or banking there places that session on a remote device. | Apps, sign-ins and touch input stay on your own handset. There is no cloud-phone rent. A remote model receives the task context you choose to send to it. |
| **Closed single-vendor assistants** | Switch models or work offline | A vendor-locked service sets the model and price. Without a key option or local fallback, work depends on that service. | Bring your own key (BYOK) for any compatible standard API, connect a private local inference server, or select the separate ¥5.00 credit. 54+ on-device tools use zero model tokens. |

<details>
<summary>View the original advantages graphic</summary>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/media/v030/sol-next-v030-advantages-en-dark.png">
  <img src="docs/media/v030/sol-next-v030-advantages-en-light.png" width="100%" alt="Original release illustration of background screens, screen reading, the local workbench and task recovery">
</picture>

Original release artwork. The platform range and confirmation policy for this edition are given in the text.

</details>

<a name="capabilities"></a>

## Playing and working in the background

### Universal Any-Game Engine

Hold the joystick with your left thumb and cast a skill with your right. Enlarge the picture-in-picture (PiP) window or focus one tile in the multi-screen wall to play alongside Sol. Hand control back when you want it to carry on.

- **Any game surface.** Built to play any mobile game, Sol detects the active canvas from what is drawn, even in an unfamiliar title. The scope covers Unity, Unreal, Cocos, Godot, Vulkan, OpenGL ES and H5, plus WeChat and Douyin mini-games. Portrait, landscape and mid-game rotation keep controls aligned.
- **Five fingers at once.** Forward up to five contacts at 120 Hz on supported hardware. A held joystick stays down while other fingers aim or tap skills. Cyan contact marks have a 0 ms added-delay target so you can see where each finger landed.
- **When a frame stops moving.** Three-stage automatic recovery aims to restore the live preview. The render path targets zero garbage collection (0-GC) during play. A 20-minute uninterrupted preview is the release check for a stuck frame.
- **Read the result of a tap.** 1280p HUD text recognition covers dark and neon overlays. A 60 Hz visual servo follows changes on screen, with a target of &lt;25 ms for post-tap visual verification. The in-game recharge lock blocks top-ups during play.

### Ultra-Fast Task Engine

Ask Sol to find a venue in a message, open it in Maps and save the address to your itinerary. Across its catalog of 460+ app workflows, Sol can carry details such as the venue name from one app to the next. It checks the search result and reads back the saved entry before marking this task complete.

- **Move when the screen is ready.** Event-driven settling targets 180–260 ms. Screen reading overlaps other work, and Step-0 intents or deep links target &lt;400 ms for eligible system controls.
- **Catch a wrong turn.** Routine steps can run as an atomic action chain. Seven mid-chain anomaly checks interrupt it when the live screen no longer matches, so a pop-up cannot silently turn the next tap into a different action.
- **Enter the text you meant.** Four input paths handle Chinese, English and emoji. Sol reads the field back after entry, including on native, Compose, Flutter, WebView and mini-program screens.
- **Keep the thread across apps.** A 40-step working memory carries details such as the address, selected item and destination. Two to four independent jobs can run on separate virtual screens. Each checks the live result before reporting completion.

### Android 10–17

Android 10–17 is the v0.3.0 platform target. It includes 16 KB native page-size support, Android 17 virtual-display and window-manager compatibility, thermal and performance pacing through ADPF, and promoted Live Updates status chips on eligible Android 16 and 17 devices.

The recordings below show the interface and an earlier timed task. Refresh rates, response times, the 20-minute frame check and Android 17 compatibility are release targets. Device-level results for those targets have yet to be published.

<a name="live-demos"></a>

## See it on a phone

| 20 steps in 26.2 seconds | v0.3.0 interface walkthrough |
| --- | --- |
| [<img src="docs/media/demo/sol-next-demo-preview.gif" width="232" alt="Taobao task recording">](https://chongyangzhang92-hub.github.io/Sol-Next/media/demo/sol-next-demo.mp4) | [<img src="docs/media/v030/demo-v030-walkthrough.gif" width="232" alt="v0.3.0 interface walkthrough">](docs/media/v030/demo-v030-walkthrough.gif) |
| In the unaccelerated **v0.1.0** recording, Sol opens Taobao, finds a 5090 seller and drafts a price negotiation. The reported task time includes two human confirmations. The full video lasts 27.36 seconds. [Play the original video](https://chongyangzhang92-hub.github.io/Sol-Next/media/demo/sol-next-demo.mp4) | Follow the recorded Home, virtual screen, Mini-App Studio, language and credit screens. [Open the walkthrough](docs/media/v030/demo-v030-walkthrough.gif) |

<a name="companion"></a>

## One companion for the rest of your day

| Use it for | What you can do |
| --- | --- |
| **Live Voice + virtual screen** | Watch the same app as Sol, interrupt by voice to change the next step, or take over by touch and hand it back. |
| **AI phone calls** | Place and answer real phone calls. Screen an unknown caller, take over the conversation, and record or replay a call where your phone and local rules permit. |
| **Office + browser** | Find a source with the built-in browser agent. Edit DOCX, XLSX or PPTX locally, then preview or export a PDF. Lossless Office round-tripping is the goal for supported document elements. |
| **Maps + car projection** | Find a place online, consult an offline map, and move navigation to a compatible dashboard using multi-protocol car projection. |
| **Hi-Res audio + media** | Play local lossless music, adjust the ten-band equalizer and use a compatible USB-C DAC. Keep listening while a background task finishes. |
| **Personal memory + knowledge** | Keep preferences and past decisions across sessions. Add a local document to your knowledge base, search it later and use it in a new task. |
| **Flash Mini-App Studio + 3D Star Pet** | Describe a timer, a flashcard deck or a small game. Run the resulting mini-app offline, pin it to Home, or export its project. The optional 3D Star Pet lives on your screen. |
| **Desktop Bridge + messaging** | Pair your computer to exchange files and continue a project. Connect WeChat, Feishu, Telegram or WhatsApp to send instructions and receive task reports. |

<a name="screenshots"></a>

## Inside Sol Next

[![Home → Mini-App Studio → a generated app running on the phone.](docs/media/v030/showcase-workbench-miniapps.png)](docs/media/v030/showcase-workbench-miniapps.png)

Home → Mini-App Studio → a generated app running on the phone.

[![Background screen workspace, messaging connections and Settings.](docs/media/v030/showcase-vscreen-connectors.png)](docs/media/v030/showcase-vscreen-connectors.png)

Background screen workspace, messaging connections and Settings.

[![UNICEF entry, language selection and the dedicated trial balance.](docs/media/v030/showcase-love-peace-global.png)](docs/media/v030/showcase-love-peace-global.png)

UNICEF entry, language selection and the dedicated trial balance.

## Payments, privacy and model choice

Ordinary app tasks run straight through. The v0.3.0 payment-only guard reserves slide-to-confirm for a real payment, transfer or checkout. A CAPTCHA returns control to you. During game play the recharge lock blocks a top-up.

The virtual phones run entirely on your physical handset. App sign-ins stay there, with no cloud-phone rent, ads or behavioral tracking. Choose your own standard-API endpoint or private local inference server. A remote provider receives the input needed for its request and may bill for it. The 54+ offline tools spend zero model tokens.

<a name="grants"></a>

## Love & Peace public-welfare grants

Anyone can select the **¥5.00 public-welfare trial credit (公益体验额度)**. It has its own balance and accounting. Selecting it never charges your own API key, and switching to your key keeps the balances separate.

**Grant eligibility is limited to underprivileged children under 16, teachers, and students worldwide.** Write in your own language and tell Chongyang what you want to learn or teach. [chongyangzhang92@gmail.com](mailto:chongyangzhang92@gmail.com)

The app has a searchable 36-language picker with right-to-left layouts, light and dark Sakura themes, and an entry on Home for UNICEF’s child-care resources.

<a name="release"></a>

## Get Sol Next v0.3.0

Use **ARM64** for a 64-bit ARM phone. Use **Universal** when you are unsure which build matches your device. Install the official package, choose a model or trial credit in Settings, and open a virtual screen for your first task.

[Download ARM64 APK](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-arm64.apk) · [Download Universal APK](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.0/Sol-Next-v0.3.0-universal.apk) · [Release page](https://github.com/chongyangzhang92-hub/Sol-Next/releases/tag/v0.3.0) · [Changelog](CHANGELOG.md)

Official release live now: **ARM64 (82.3 MB)** & **Universal (142.9 MB)** for Android 10–17 (16 KB page-size ready), signed with the same key as v0.2.0 for seamless in-app OTA upgrade. Verify with [SHA256SUMS.txt](SHA256SUMS.txt).

<details>
<summary>Love & Peace release banner</summary>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/media/v030/sol-next-v030-banner-en-dark.png">
  <img src="docs/media/v030/sol-next-v030-banner-en-light.png" width="100%" alt="Sol Next v0.3.0 release banner">
</picture>

</details>

## License and research

© 2026 重阳 (Chongyang). Personal non-commercial use, installing official builds, study and privacy or security audits are free under the Sol Next Source-Available License v1.0. Modification, derivative development, redistribution, integration and commercial use require the author’s prior written consent. [License](LICENSE) · [Notice](NOTICE)

For technical and academic inquiries, request access to the AES-256-GCM encrypted companion paper. [Encrypted reader](https://chongyangzhang92-hub.github.io/Sol-Next/paper.html) · [chongyangzhang92@gmail.com](mailto:chongyangzhang92@gmail.com)
