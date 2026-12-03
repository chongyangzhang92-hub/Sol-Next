#!/usr/bin/env python3
"""
Sol Next Android Agent Controller (Zero-Dependency Standard Library Edition).

Provides deterministic JSON control over locally connected Android 10-17 devices
running Sol Next (ai.sol.next) via local `adb`. Makes zero outbound network calls,
reads zero secret environment variables, and uses strict argument-list execution
(shell=False) on every command.
"""

from __future__ import annotations

import argparse
import hashlib
import json
import os
import re
import shutil
import subprocess
import sys
from typing import Any, Dict, List, Optional, Tuple

PACKAGE_ID = "ai.sol.next"
MAIN_ACTIVITY = "ai.sol.next/ai.sol.next.canvas.SolCanvasActivity"
RELEASE_TAG = "v0.3.0"

OFFICIAL_SHA256 = {
    "arm64": "78266cb5defeaf02072199e79390ca63157e7373a9b57fc5147b26e9fb471426",
    "universal": "4e93b173efc26b95f5228b6971f25ed9a7a829eed9aae1bb97456a87213618a7",
}

ALLOWED_TABS = ("chat", "personal_twin", "brain_cockpit", "control")


def find_adb() -> Optional[str]:
    return shutil.which("adb")


def run_adb(args: List[str], serial: Optional[str] = None, timeout: int = 20) -> Tuple[int, str, str]:
    adb = find_adb()
    if not adb:
        return 127, "", "adb not found in PATH"
    cmd = [adb]
    if serial:
        cmd.extend(["-s", serial])
    cmd.extend(args)
    try:
        proc = subprocess.run(
            cmd,
            capture_output=True,
            text=True,
            timeout=timeout,
            shell=False,
            check=False,
        )
        return proc.returncode, proc.stdout.strip(), proc.stderr.strip()
    except subprocess.TimeoutExpired:
        return 124, "", f"adb command timed out after {timeout}s"
    except OSError as exc:
        return 1, "", str(exc)


def list_devices() -> List[Dict[str, str]]:
    code, out, _ = run_adb(["devices", "-l"], timeout=10)
    if code != 0:
        return []
    devices: List[Dict[str, str]] = []
    for line in out.splitlines()[1:]:
        parts = line.strip().split()
        if len(parts) >= 2:
            serial, state = parts[0], parts[1]
            meta = " ".join(parts[2:])
            devices.append({"serial": serial, "state": state, "details": meta})
    return devices


def resolve_serial(requested: Optional[str]) -> Tuple[Optional[str], Optional[str]]:
    devices = list_devices()
    authorized = [d["serial"] for d in devices if d["state"] == "device"]
    if requested:
        if requested in authorized:
            return requested, None
        return None, f"Requested device '{requested}' is not authorized/connected. Connected: {devices}"
    if not authorized:
        return None, f"No authorized Android device found. Connected: {devices}"
    if len(authorized) > 1:
        return None, f"Multiple Android devices connected ({authorized}); pass --serial <id>."
    return authorized[0], None


def parse_virtual_displays(dumpsys_output: str) -> List[Dict[str, Any]]:
    displays: List[Dict[str, Any]] = []
    for line in dumpsys_output.splitlines():
        if "DisplayDeviceInfo{" in line:
            name_m = re.search(r'DisplayDeviceInfo\{"([^"]+)"', line)
            size_m = re.search(r"(\d+)\s*x\s*(\d+)", line)
            dpi_m = re.search(r"density\s+(\d+)", line)
            name = name_m.group(1) if name_m else "unknown"
            entry: Dict[str, Any] = {
                "name": name,
                "width": int(size_m.group(1)) if size_m else None,
                "height": int(size_m.group(2)) if size_m else None,
                "density_dpi": int(dpi_m.group(1)) if dpi_m else None,
                "is_sol_virtual": ("sol" in name.lower() or "virtual" in name.lower()),
            }
            displays.append(entry)
    return displays


def cmd_status(serial: Optional[str]) -> Dict[str, Any]:
    adb = find_adb()
    if not adb:
        return {
            "ok": False,
            "adb_available": False,
            "error": "adb not found in PATH. Install Android Platform Tools and authorize USB or Wireless Debugging.",
        }
    devices = list_devices()
    target, err = resolve_serial(serial)
    if not target:
        return {
            "ok": False,
            "adb_available": True,
            "devices": devices,
            "error": err,
        }

    code, pkg_out, _ = run_adb(["shell", "pm", "path", PACKAGE_ID], serial=target)
    installed = code == 0 and "package:" in pkg_out

    version_name = None
    version_code = None
    if installed:
        _, dump_pkg, _ = run_adb(["shell", "dumpsys", "package", PACKAGE_ID], serial=target)
        vn_m = re.search(r"versionName=([^\s]+)", dump_pkg)
        vc_m = re.search(r"versionCode=(\d+)", dump_pkg)
        if vn_m:
            version_name = vn_m.group(1)
        if vc_m:
            version_code = int(vc_m.group(1))

    _, disp_out, _ = run_adb(["shell", "dumpsys", "display"], serial=target)
    displays = parse_virtual_displays(disp_out)
    sol_displays = [d for d in displays if d["is_sol_virtual"]]

    return {
        "ok": True,
        "adb_available": True,
        "selected_serial": target,
        "devices": devices,
        "package_id": PACKAGE_ID,
        "installed": installed,
        "version_name": version_name,
        "version_code": version_code,
        "target_release": RELEASE_TAG,
        "displays": displays,
        "virtual_displays": sol_displays,
    }


def cmd_verify_sha256(apk_path: str) -> Dict[str, Any]:
    if not os.path.isfile(apk_path):
        return {"ok": False, "error": f"APK file not found: {apk_path}"}
    h = hashlib.sha256()
    with open(apk_path, "rb") as f:
        for chunk in iter(lambda: f.read(1024 * 1024), b""):
            h.update(chunk)
    digest = h.hexdigest().lower()
    matched_abi = None
    for abi, expected in OFFICIAL_SHA256.items():
        if digest == expected:
            matched_abi = abi
            break
    return {
        "ok": matched_abi is not None,
        "apk_path": os.path.abspath(apk_path),
        "sha256": digest,
        "matched_official_release": RELEASE_TAG if matched_abi else None,
        "matched_abi": matched_abi,
        "official_digests": OFFICIAL_SHA256,
    }


def cmd_launch(
    serial: Optional[str],
    tab: Optional[str],
    open_calls: bool,
    open_virtual_phone: bool,
) -> Dict[str, Any]:
    target, err = resolve_serial(serial)
    if not target:
        return {"ok": False, "error": err}
    args = ["shell", "am", "start", "-n", MAIN_ACTIVITY]
    if tab:
        if tab not in ALLOWED_TABS:
            return {"ok": False, "error": f"Invalid tab '{tab}'. Allowed: {list(ALLOWED_TABS)}"}
        args.extend(["--es", "sol_next_initial_tab", tab])
    if open_calls:
        args.extend(["--ez", "sol_next_open_calls", "true"])
    if open_virtual_phone:
        args.extend(["--ez", "sol_next_open_virtual_phone", "true"])
    code, out, stderr = run_adb(args, serial=target)
    return {
        "ok": code == 0,
        "serial": target,
        "stdout": out,
        "stderr": stderr,
    }


def cmd_start_helper(serial: Optional[str]) -> Dict[str, Any]:
    target, err = resolve_serial(serial)
    if not target:
        return {"ok": False, "error": err}
    run_adb(["shell", "am", "start", "-n", MAIN_ACTIVITY], serial=target)
    script_path = f"/sdcard/Android/data/{PACKAGE_ID}/files/usb-start.sh"
    code, out, stderr = run_adb(["shell", "sh", script_path], serial=target, timeout=25)
    return {
        "ok": code == 0,
        "serial": target,
        "helper_script": script_path,
        "stdout": out,
        "stderr": stderr,
    }


def cmd_verify_vdisplay(serial: Optional[str]) -> Dict[str, Any]:
    target, err = resolve_serial(serial)
    if not target:
        return {"ok": False, "error": err}
    code, out, stderr = run_adb(["shell", "dumpsys", "display"], serial=target)
    if code != 0:
        return {"ok": False, "serial": target, "error": stderr or "dumpsys display failed"}
    displays = parse_virtual_displays(out)
    virtual = [d for d in displays if d["is_sol_virtual"]]
    return {
        "ok": True,
        "serial": target,
        "display_count": len(displays),
        "virtual_display_count": len(virtual),
        "displays": displays,
        "virtual_displays": virtual,
    }


def cmd_run(serial: Optional[str], intent: str) -> Dict[str, Any]:
    cleaned = intent.strip()
    if not cleaned:
        return {"ok": False, "error": "intent must not be empty"}
    if len(cleaned) > 1200:
        return {"ok": False, "error": "intent exceeds 1200 character safety limit"}
    target, err = resolve_serial(serial)
    if not target:
        return {"ok": False, "error": err}
    code, out, stderr = run_adb(
        ["shell", "am", "start", "-n", MAIN_ACTIVITY, "--es", "sol_next_initial_intent", cleaned],
        serial=target,
    )
    return {
        "ok": code == 0,
        "serial": target,
        "dispatched_intent": cleaned,
        "stdout": out,
        "stderr": stderr,
    }


def build_parser() -> argparse.ArgumentParser:
    parser = argparse.ArgumentParser(
        prog="sol_next_ctl.py",
        description="Deterministic local ADB controller for Sol Next (ai.sol.next) on Android 10-17.",
    )
    parser.add_argument("--serial", help="Optional ADB device serial when multiple phones are connected")
    sub = parser.add_subparsers(dest="command", required=True)

    sub.add_parser("status", help="Inspect connected Android devices, Sol Next install state, and virtual displays")

    p_sha = sub.add_parser("verify-sha256", help="Verify a local Sol Next v0.3.0 APK against official SHA-256 digests")
    p_sha.add_argument("--apk", required=True, help="Path to local APK file")

    p_launch = sub.add_parser("launch", help="Open Sol Next on the connected Android phone")
    p_launch.add_argument("--tab", choices=ALLOWED_TABS, help="Optional initial tab")
    p_launch.add_argument("--open-calls", action="store_true", help="Open AI Calls view")
    p_launch.add_argument("--open-virtual-phone", action="store_true", help="Open Virtual Phone PiP view")

    sub.add_parser("start-helper", help="Start the local Background VirtualDisplay helper on the phone")
    sub.add_parser("verify-vdisplay", help="Inspect physical and virtual display dimensions and DPI alignment")

    p_run = sub.add_parser("run", help="Dispatch a natural-language task intent to Sol Next")
    p_run.add_argument("--intent", required=True, help="Natural-language task instruction for the Android phone")

    return parser


def main(argv: Optional[List[str]] = None) -> int:
    parser = build_parser()
    args = parser.parse_args(argv)

    if args.command == "status":
        payload = cmd_status(args.serial)
    elif args.command == "verify-sha256":
        payload = cmd_verify_sha256(args.apk)
    elif args.command == "launch":
        payload = cmd_launch(args.serial, args.tab, args.open_calls, args.open_virtual_phone)
    elif args.command == "start-helper":
        payload = cmd_start_helper(args.serial)
    elif args.command == "verify-vdisplay":
        payload = cmd_verify_vdisplay(args.serial)
    elif args.command == "run":
        payload = cmd_run(args.serial, args.intent)
    else:
        payload = {"ok": False, "error": f"Unknown command: {args.command}"}

    print(json.dumps(payload, indent=2, ensure_ascii=False))
    return 0 if payload.get("ok") else 1


if __name__ == "__main__":
    sys.exit(main())
