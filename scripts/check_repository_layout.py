#!/usr/bin/env python3
from pathlib import Path
import re
import sys

REQUIRED = (
    "AGENTS.md", "README.md", "build.gradle.kts", "settings.gradle.kts",
    "gradle.properties", "gradle/libs.versions.toml", "gradle/wrapper/gradle-wrapper.jar",
    "app/build.gradle.kts", "app/src/main/AndroidManifest.xml",
    "app/src/main/kotlin/com/horizon/logoss10ultra/MainActivity.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/LogosS10App.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/domain/SimulatorReducer.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/domain/model/SimulatorState.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/domain/model/SimulatorEvent.kt",
    "app/src/test/kotlin/com/horizon/logoss10ultra/SimulatorReducerTest.kt",
    "app/src/androidTest/kotlin/com/horizon/logoss10ultra/SimulatorUiTest.kt",
    ".github/workflows/documentation-validation.yml", ".github/workflows/android-validation.yml",
    ".github/workflows/android-debug-apk.yml", ".github/workflows/import-legacy-history.yml",
    "brain/operations/CHAT_TRANSFER.md",
    "brain/operations/AI_AGENT_MASTER_PROMPT.md", "brain/operations/AI_AGENT_SESSION_STATE.md",
    "docs/product/APP_SPECIFICATION.md",
)

def validate_layout(root: Path) -> list[str]:
    errors = [f"missing required path: {p}" for p in REQUIRED if not (root / p).exists()]
    build_path = root / "app/build.gradle.kts"
    manifest_path = root / "app/src/main/AndroidManifest.xml"
    nav_path = root / "app/src/main/kotlin/com/horizon/logoss10ultra/LogosS10App.kt"
    gradle = build_path.read_text(encoding="utf-8") if build_path.exists() else ""
    manifest = manifest_path.read_text(encoding="utf-8") if manifest_path.exists() else ""
    nav = nav_path.read_text(encoding="utf-8") if nav_path.exists() else ""
    if 'applicationId = "com.horizon.logoss10ultra"' not in gradle:
        errors.append("base applicationId must be com.horizon.logoss10ultra")
    if 'applicationIdSuffix = ".debug"' not in gradle:
        errors.append("Debug applicationIdSuffix .debug is required")
    if any(term in manifest for term in ("android.permission.INTERNET", "android.permission.BLUETOOTH", "android.permission.ACCESS_WIFI_STATE")):
        errors.append("simulator manifest must not request network/Bluetooth/Wi-Fi permissions")
    destination_match = re.search(
        r"\benum\s+class\s+LogosDestination\s*\{([^}]*)\}", nav, re.DOTALL
    )
    if destination_match is None:
        errors.append("the navigation must declare the LogosDestination enum")
    else:
        destinations = [item.strip() for item in destination_match.group(1).split(",") if item.strip()]
        if destinations != ["Control", "Lighting"]:
            errors.append("the only primary destinations must be Control and Lighting")
    return errors

def main() -> int:
    errors = validate_layout(Path(__file__).resolve().parents[1])
    for error in errors:
        print(error, file=sys.stderr)
    if errors:
        return 1
    print("Repository layout validation passed.")
    return 0

if __name__ == "__main__":
    raise SystemExit(main())
