from pathlib import Path
import sys

ROOT = Path(__file__).resolve().parents[1]
REQUIRED = [
    ".gitignore",
    "settings.gradle.kts",
    "build.gradle.kts",
    "gradle.properties",
    "gradle/libs.versions.toml",
    "gradle/wrapper/gradle-wrapper.properties",
    "gradlew",
    "gradlew.bat",
    "app/build.gradle.kts",
    "app/src/main/AndroidManifest.xml",
    "app/src/main/kotlin/com/horizon/logoss10ultra/MainActivity.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/LogosS10App.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/navigation/LogosNavigation.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/ui/theme/LogosDesignTokens.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/ui/theme/LogosTheme.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/domain/model/SimulatorState.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/domain/model/SimulatorEvent.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/domain/SimulatorReducer.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/ui/components/GlassPanel.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/ui/components/TelemetryPreview.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/ui/components/ModeSelector.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/ui/components/PeltierCard.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/ui/components/PumpCard.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/ui/components/FanCard.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/ui/components/RgbControls.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/ui/screens/ControlScreen.kt",
    "app/src/main/kotlin/com/horizon/logoss10ultra/ui/screens/LightingScreen.kt",
    "app/src/test/kotlin/com/horizon/logoss10ultra/SimulatorReducerTest.kt",
    "app/src/androidTest/kotlin/com/horizon/logoss10ultra/SimulatorUiTest.kt"
]

def main():
    missing = [name for name in REQUIRED if not (ROOT / name).is_file()]
    if missing:
        print("Missing required files:\n" + "\n".join(missing), file=sys.stderr)
        return 1
    if not (ROOT / "gradle/wrapper/gradle-wrapper.jar").is_file():
        print("Missing official Gradle wrapper JAR", file=sys.stderr)
        return 1
    print(f"Repository layout passed: {len(REQUIRED) + 2} required paths.")
    return 0

if __name__ == "__main__":
    raise SystemExit(main())
