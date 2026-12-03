# Sol Next Commands, Verification & MCP Reference

## 1. Bundled Controller Script (`scripts/sol_next_ctl.py`)

Zero external dependencies (Python 3.9+ standard library only). Makes zero outbound network calls; only communicates with locally connected Android devices via `adb`.

### Inspect Connected Devices & Sol Next Status
```bash
python3 scripts/sol_next_ctl.py status
python3 scripts/sol_next_ctl.py --serial <DEVICE_ID> status
```

Returns JSON with:
- `adb_available`: whether `adb` was found in `PATH`
- `devices`: list of authorized connected Android devices
- `selected_serial`: target device serial
- `installed`: whether `ai.sol.next` is installed
- `version_name` / `version_code`: installed Sol Next build
- `virtual_displays`: active Sol virtual display metadata parsed from `dumpsys display`

### Verify Official v0.3.0 APK SHA-256 Digest (Offline)
After the user downloads an official APK from `https://github.com/chongyangzhang92-hub/Sol-Next/releases/tag/v0.3.0`, verify its integrity offline before installing:

```bash
python3 scripts/sol_next_ctl.py verify-sha256 --apk /path/to/Sol-Next-v0.3.0-arm64.apk
```

Official **Sol Next v0.3.0 (Build 1008)** SHA-256 digests:
- **ARM64 APK (`Sol-Next-v0.3.0-arm64.apk`, recommended, 82.5 MB)**:
  `78266cb5defeaf02072199e79390ca63157e7373a9b57fc5147b26e9fb471426`
- **Universal APK (`Sol-Next-v0.3.0-universal.apk`, 143.1 MB)**:
  `4e93b173efc26b95f5228b6971f25ed9a7a829eed9aae1bb97456a87213618a7`

### Launch Sol Next UI
```bash
python3 scripts/sol_next_ctl.py launch --tab chat
python3 scripts/sol_next_ctl.py launch --open-virtual-phone
python3 scripts/sol_next_ctl.py launch --open-calls
```

### Start Background Virtual Display Helper
```bash
python3 scripts/sol_next_ctl.py start-helper
```

Starts Sol Next and executes the app-generated local USB helper at `/sdcard/Android/data/ai.sol.next/files/usb-start.sh` via `adb shell` so isolated 1080p background virtual displays can run without occupying the phone's main screen.

### Verify 1:1 Virtual Display Alignment
```bash
python3 scripts/sol_next_ctl.py verify-vdisplay
```

Parses `adb shell dumpsys display` and reports active physical and virtual display dimensions and DPI alignment.

### Dispatch a Natural-Language Phone Task
```bash
python3 scripts/sol_next_ctl.py run --intent "<clear task description>"
```

Launches `ai.sol.next/ai.sol.next.canvas.SolCanvasActivity` with `--es sol_next_initial_intent "<intent>"` so Sol Next executes the task on-device using its autonomous screen engine and virtual displays.

## 2. Optional Native Stdio MCP Server (`sol-mcp`)

For users who also want direct MCP tool calls alongside this skill, the official Sol Next repository (`https://github.com/chongyangzhang92-hub/Sol-Next`) includes a zero-dependency stdio MCP server exposing:
- `sol_device_status`
- `sol_install_public_apk`
- `sol_start_virtual_display_helper`
- `sol_run_phone_task`

## 3. Links & Licensing

- **Repository**: `https://github.com/chongyangzhang92-hub/Sol-Next`
- **Website**: `https://chongyangzhang92-hub.github.io/Sol-Next/`
- **Releases**: `https://github.com/chongyangzhang92-hub/Sol-Next/releases/tag/v0.3.0`
- **License**: Sol Next Source-Available License v1.0 (free for personal non-commercial use, official installation, study, and security/privacy audits; prior written consent required for commercial redistribution or derivative works).
