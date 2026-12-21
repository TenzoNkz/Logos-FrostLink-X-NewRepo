import sys
import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "scripts"))
from check_repository_inventory import REQUIRED_AGENT_PATHS, missing_required_agent_paths, validate_paths

class InventoryTests(unittest.TestCase):
    def test_repository_agent_prompt_and_state_are_required(self):
        self.assertEqual([], missing_required_agent_paths(list(REQUIRED_AGENT_PATHS)))
        self.assertEqual(list(REQUIRED_AGENT_PATHS), missing_required_agent_paths([]))

    def test_clean_source_paths_pass(self):
        self.assertEqual([], validate_paths(["README.md", "app/src/main/AndroidManifest.xml"]))

    def test_release_and_secret_artifacts_are_rejected(self):
        self.assertEqual(3, len(validate_paths(["app-debug.apk", "release.jks", "secrets.properties"])))

    def test_duplicate_paths_are_rejected(self):
        self.assertTrue(any("duplicate" in item for item in validate_paths(["README.md", "README.md"])))
