from pathlib import Path
import unittest

ROOT = Path(__file__).resolve().parents[2]
STANDARD = "https://github.com/TenzoNkz/Brain-Memory/blob/b5aa9cf2408fe07f9c8557e818c8761a66bf2b2b/brain/operations/MASTER_PROMPT_STANDARD.md"

class AdoptionTests(unittest.TestCase):
    def test_parent_standard_and_decisions_are_loaded(self):
        for path in ("AGENTS.md", "README.md", "brain/policy/MASTER_POLICY.md",
                     "brain/policy/OPERATING_MODEL.md", "brain/policy/CHAT_RULES.md",
                     "brain/maps/REPOSITORY_LOAD_MANIFEST.md",
                     "brain/operations/CHAT_TRANSFER.md",
                     "brain/operations/CHAT_TRANSFER_PROMPTS.md",
                     "brain/integration/PARENT_BRAIN.md"):
            with self.subTest(path=path):
                self.assertIn("MASTER_PROMPT_STANDARD", (ROOT / path).read_text())
        self.assertIn(STANDARD, (ROOT / "brain/integration/PARENT_BRAIN.md").read_text())

    def test_three_role_starters_are_independent(self):
        text = (ROOT / "brain/operations/CHAT_TRANSFER_PROMPTS.md").read_text()
        self.assertEqual(text.count("~~~text"), 3)
        for role in ("Diskusi!", "Eksekusi Code Full!", "Eksekusi Build App!"):
            self.assertIn(role, text)

    def test_product_boundary_and_debug_identity_are_explicit(self):
        policy = (ROOT / "brain/policy/MASTER_POLICY.md").read_text()
        build = (ROOT / "app/build.gradle.kts").read_text()
        manifest = (ROOT / "app/src/main/AndroidManifest.xml").read_text()
        self.assertIn("local-only", policy.lower())
        self.assertIn('applicationId = "com.horizon.logoss10ultra"', build)
        self.assertIn('applicationIdSuffix = ".debug"', build)
        self.assertNotIn("android.permission.INTERNET", manifest)
