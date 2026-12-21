import sys
import tempfile
import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "scripts"))
from check_repository_layout import validate_layout

class LayoutTests(unittest.TestCase):
    def _root(self):
        temp = tempfile.TemporaryDirectory()
        root = Path(temp.name)
        paths = (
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
            "brain/operations/CHAT_TRANSFER.md", "brain/operations/AI_AGENT_MASTER_PROMPT.md",
            "brain/operations/AI_AGENT_SESSION_STATE.md", "docs/product/APP_SPECIFICATION.md",
        )
        for path in paths:
            f = root / path
            f.parent.mkdir(parents=True, exist_ok=True)
            f.write_text("ok")
        (root / "app/build.gradle.kts").write_text('applicationId = "com.horizon.logoss10ultra"\napplicationIdSuffix = ".debug"')
        (root / "app/src/main/AndroidManifest.xml").write_text("<manifest/>")
        (root / "app/src/main/kotlin/com/horizon/logoss10ultra/LogosS10App.kt").write_text("enum class LogosDestination { Control, Lighting }")
        return temp, root

    def test_repository_agent_prompt_and_state_are_required(self):
        from scripts.check_repository_layout import REQUIRED
        self.assertIn("brain/operations/AI_AGENT_MASTER_PROMPT.md", REQUIRED)
        self.assertIn("brain/operations/AI_AGENT_SESSION_STATE.md", REQUIRED)

    def test_full_layout_and_debug_identity_are_accepted(self):
        temp, root = self._root()
        with temp:
            self.assertEqual([], validate_layout(root))

    def test_network_permission_is_rejected(self):
        temp, root = self._root()
        with temp:
            manifest = root / "app/src/main/AndroidManifest.xml"
            manifest.write_text('<manifest><uses-permission android:name="android.permission.INTERNET"/></manifest>')
            self.assertTrue(any("permission" in item for item in validate_layout(root)))

    def test_android_settings_api_is_not_misclassified_as_a_destination(self):
        temp, root = self._root()
        with temp:
            nav = root / "app/src/main/kotlin/com/horizon/logoss10ultra/LogosS10App.kt"
            nav.write_text(
                "import android.provider.Settings\n"
                "enum class LogosDestination { Control, Lighting }\n"
                "val animatorScale = Settings.Global.ANIMATOR_DURATION_SCALE"
            )
            self.assertEqual([], validate_layout(root))

    def test_unapproved_primary_destination_is_rejected(self):
        temp, root = self._root()
        with temp:
            nav = root / "app/src/main/kotlin/com/horizon/logoss10ultra/LogosS10App.kt"
            nav.write_text("enum class LogosDestination { Control, Lighting, Settings }")
            self.assertTrue(any("only primary destinations" in item for item in validate_layout(root)))
