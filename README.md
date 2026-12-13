<h1 align="center">Sol Next</h1>

<p align="center"><strong>An Android assistant that can use your apps.</strong><br>
Ask a question, give Sol a task, or change the instructions while it works, all in one conversation.</p>

<p align="center">
  <a href="https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.6/Sol-Next-v0.3.6-arm64.apk"><strong>Download for Android · ARM64</strong></a>　·
  <a href="https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.6/Sol-Next-v0.3.6-universal.apk">Universal APK</a>　·
  <a href="https://github.com/chongyangzhang92-hub/Sol-Next/releases/tag/v0.3.6">v0.3.6 release</a>　·
  <a href="README.zh-CN.md">简体中文</a>
</p>

<p align="center"><sub>Build 1035　·　Android 10+　·　Apache-2.0　·　<a href="https://solnext.app/">Website</a>　·　<a href="docs/guides/v036-en.md">User guide</a>　·　<a href="https://github.com/chongyangzhang92-hub/Sol-Next/discussions">Community</a></sub></p>

**Start with a local note.** After setup, type `/notes Check the delivery date on Friday` and tap **Save note**. This works without a model. Open **＋ → Personal assistant** or type `/assist` for the rest of the tools.

[![Sol Next on Android. One conversation, the personal assistant, a selected search region and four virtual screens with separate task results.](docs/media/v036/overview.png)](docs/media/v036/overview.png)

<sub>Android emulator captures. The search example uses a synthetic image. The fourth screen shows an unfinished task, so you can see what still needs attention.</sub>

## Install or update

| Choose one APK | Works on | GitHub | Official mirror |
| --- | --- | --- | --- |
| **ARM64** · 200.1 MiB | Most 64-bit Android phones | [Download ARM64](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.6/Sol-Next-v0.3.6-arm64.apk) | [Direct link](https://dl.solnext.app/v0.3.6/Sol-Next-v0.3.6-arm64.apk) |
| **Universal** · 353.0 MiB | ARM64 and x86_64, including compatible emulators | [Download Universal](https://github.com/chongyangzhang92-hub/Sol-Next/releases/download/v0.3.6/Sol-Next-v0.3.6-universal.apk) | [Direct link](https://dl.solnext.app/v0.3.6/Sol-Next-v0.3.6-universal.apk) |

Already using the public app? Save any drafts, then use **Settings → Check for updates** or install the signed APK over your existing copy of `ai.sol.next`. Keep the existing app and its data in place. Android may ask you to confirm installation. Beta builds use a separate package ID.

[SHA-256 checksums](SHA256SUMS.txt) · [Release notes](CHANGELOG.md) · [Obtainium configuration](https://solnext.app/obtainium/sol-next.json) · [Model setup (中文)](docs/guides/BYOK_SETUP.md)

## What to try next

[Guide to all 17 tools (中文)](docs/guides/assistant-036.md) · [Usage and image search (中文)](docs/guides/meter-036.md)

| Goal | Start here | What you control |
| --- | --- | --- |
| Compare two screenshots | Tap **＋** and select 1–6 photos. Review their order, crop, cover private details or draw an arrow. | Confirm each edit. A vision model can compare images. A text-only model gets numbered text extracted from each image. |
| Look up one object | Type `/circle`, choose an image, then select a candidate or draw around the subject. | Check the actual rectangle before searching. The search service receives keywords. A vision model may receive the approved crop. Enter `offline` to keep this lookup on the device. |
| Turn a recording into notes | In `/meeting`, import a recording, review the transcript, extract key sentences and tap **To notes**. | Download the offline dictation pack first. Correct names and deadlines, then save. AI formatting in Notes uses your chosen text model. |
| Research a question | Enter `/ask`, search, then follow up against the same numbered sources. | Open the original pages or start a new search. The answer is based on search excerpts. Source links travel with the answer when you move it to Notes. |
| Track a reply | Sign in, open `/followups` and record who owes you what and when. | Review candidate replies and close the item yourself. A 48-hour or overdue flag never messages the other person. |

<details>
<summary><strong>All 17 personal assistant tools and their shortcuts</strong></summary>

| Area | Tools |
| --- | --- |
| Today | Daily brief `/brief` |
| Conversations | Calls `/call` · Interpreter `/speech` · Meetings `/meeting` · Travel `/travel` |
| Writing | Writing `/write` · Notes `/notes` · Transcription `/transcript` · Social drafts `/social` |
| Reading | Web reader `/browse` · Ask AI `/ask` · Touch reader `/read` · Clipboard `/clipboard` |
| Media | Photo editor `/photo` · Creative studio `/creative` · Audio cleanup `/clean` · Wallpaper `/wallpaper` |

Local options include encrypted notes, photo edits, sketch rendering, landscape wallpapers and audio cleanup. Recording transcription requires the offline dictation pack (about 239 MB). Offline translation uses separate language packs. Phone calls require a compatible Android 12+ handset, phone permissions and a working call audio path. Availability varies by device.

</details>

## Run a task across apps

Try asking Sol to **compare the same headphones in two shopping apps, list the prices and warranties, and stop before checkout**. If Sol offers multiple screens, review the assignments and choose a single screen, parallel work or cancel. With no selection after 30 seconds it uses one screen.

- **Check progress** with `/status`. In `/screens`, watch up to four virtual screens on supported devices. Pause a screen, answer its question, take control or hand it back. Independent work can continue when another step is blocked.
- **Review the steps** with `/plan` and `/steps`. Set dependencies, edit a step and review the new plan. Verified results stay attached. Check uncertain submissions before retrying.
- **Check the result** with `/results`. Browse versions or import selected files from a folder you authorize for reading. Copies in Results may be visible to other Sol accounts on the same device.
- **Check usage** by tapping the task meter. It shows streaming bytes per second, provider-reported tokens and cache reads when available. A dash means a value is unavailable. Counted reductions in history text are separate from cache hits and billing.

**Start with a read-only check.** After configuring a model and granting the required device permissions, try “Open Settings and check my screen brightness. Leave it unchanged.” Compare the answer with the setting on your phone.

Use a compatible local or remote model for AI tasks. Remote services may receive relevant text and images and may charge for use. Screen control, the floating panel and background virtual screens need the corresponding device permissions and setup. Keep sign-ins, verification codes and final decisions under your control. [Privacy](PRIVACY_POLICY.md) · [Security](SECURITY.md)

## What we checked

The Android test run passed **1,031 distinct unit tests**. Android 13 and 16 ARM64 emulators were used for installation and interaction checks. An Android 16 emulator also upgraded directly from the public 0.3.5 build with test data intact. The signed build was exercised with a local test service for usage reporting and crop delivery.

These checks cover specific workflows. Opening all 17 tools does not establish call audio compatibility, third-party sign-in or provider accuracy. [Test scope and limitations](docs/guides/v036-verification.md)

### Earlier recordings from Android phones

[<img src="docs/media/v031/demo-v031-asktao-quests-preview.gif" width="285" align="right" alt="AskTao running in a floating Android window">](https://solnext.app/media/v031/demo-v031-asktao-quests.mp4)

**[Watch the community AskTao (问道) recording](https://solnext.app/media/v031/demo-v031-asktao-quests.mp4)**

A player gives a voice instruction and follows the quest in a floating window. This recording is from v0.3.1. The layout and behavior can differ in the current build.

[Shopping on Taobao](https://solnext.app/media/v030/demo-v030-taobao.mp4) · [Douyin search](https://solnext.app/media/v030/demo-v030-douyin.mp4) · [Multiple screens](https://solnext.app/media/v030/demo-v030-multiscreen.mp4) · [Earlier gameplay](https://solnext.app/media/v030/demo-v030-asktao.mp4) · [Drafting a message](https://solnext.app/media/demo/sol-next-demo.mp4)

<br clear="right">

## Mac companion · source preview

[Sol Next Mirror](mirror-macos/README.md) uses Swift and scrcpy 5.1. On an Apple silicon Mac running macOS 14 or later, authorize your Android phone over USB or wireless debugging. Control the phone’s main screen with a mouse and keyboard, compare two frames, and view or record virtual screens in separate windows. To control a virtual screen, take over on the phone.

This release includes [Swift source and build scripts](mirror-macos/). The preview has a temporary signature and has not been notarized by Apple. There is no prebuilt Mac download in this release. The Android app works independently.

## Documentation and community

[User guide](docs/guides/v036-en.md) · [中文手册](docs/guides/v036.md) · [Skill templates](https://solnext.app/recipes/) · [Android agent skill](skills/sol-next-android-agent/SKILL.md) · [Agensi listing](https://www.agensi.io/skills/sol-next-background-android-agent) · [Press kit](https://solnext.app/press.html)

<details>
<summary>More languages</summary>

<a href="docs/i18n/README.en.md">English</a> · <a href="docs/i18n/README.zh-CN.md">简体中文</a> · <a href="docs/i18n/README.zh-TW.md">繁體中文</a> · <a href="docs/i18n/README.ja.md">日本語</a> · <a href="docs/i18n/README.ko.md">한국어</a> · <a href="docs/i18n/README.es.md">Español</a> · <a href="docs/i18n/README.fr.md">Français</a> · <a href="docs/i18n/README.de.md">Deutsch</a> · <a href="docs/i18n/README.pt.md">Português</a> · <a href="docs/i18n/README.it.md">Italiano</a> · <a href="docs/i18n/README.ru.md">Русский</a> · <a href="docs/i18n/README.ar.md">العربية</a> · <a href="docs/i18n/README.hi.md">हिन्दी</a> · <a href="docs/i18n/README.id.md">Bahasa Indonesia</a> · <a href="docs/i18n/README.vi.md">Tiếng Việt</a> · <a href="docs/i18n/README.th.md">ไทย</a> · <a href="docs/i18n/README.tr.md">Türkçe</a> · <a href="docs/i18n/README.nl.md">Nederlands</a> · <a href="docs/i18n/README.pl.md">Polski</a> · <a href="docs/i18n/README.ms.md">Bahasa Melayu</a> · <a href="docs/i18n/README.uk.md">Українська</a> · <a href="docs/i18n/README.sv.md">Svenska</a> · <a href="docs/i18n/README.bn.md">বাংলা</a> · <a href="docs/i18n/README.ur.md">اردو</a> · <a href="docs/i18n/README.fa.md">فارسی</a> · <a href="docs/i18n/README.fil.md">Filipino</a>

Some translated pages describe earlier versions. Use the downloads and checksums on this page for the current build.

</details>

[Join the discussion](https://github.com/chongyangzhang92-hub/Sol-Next/discussions) · [Contributor welcome thread](https://github.com/chongyangzhang92-hub/Sol-Next/discussions/13) · [Report an issue](https://github.com/chongyangzhang92-hub/Sol-Next/issues) · [Contributing](CONTRIBUTING.md) · [Good first issues](https://github.com/chongyangzhang92-hub/Sol-Next/labels/good%20first%20issue)

Created and maintained by [重阳 (Chongyang)](https://github.com/chongyangzhang92-hub). Thanks to [@Zockim](https://github.com/chongyangzhang92-hub/Sol-Next/issues/7) for early English-language feedback, [@tanbopp](https://github.com/chongyangzhang92-hub/Sol-Next/issues/11) for Indonesian localization and right-to-left layout work, and the players and testers who shared device recordings. [All contributors](https://github.com/chongyangzhang92-hub/Sol-Next/graphs/contributors)

[Project and education grant inquiries](https://solnext.app/creator.html#researchGrantsTitle) · [Companion research and access requests](https://solnext.app/paper.html)

© 2026 重阳 (Chongyang). Project code is available under [Apache-2.0](LICENSE). Retain applicable copyright and [NOTICE](NOTICE) statements. Third-party components and the separately licensed research manuscript retain their own terms.
