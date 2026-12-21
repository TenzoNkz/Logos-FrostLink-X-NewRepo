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

    def test_android_workflows_pin_all_actions_and_gate_build(self):
        import re
        docs = (ROOT / ".github/workflows/documentation-validation.yml").read_text()
        source = (ROOT / ".github/workflows/android-validation.yml").read_text()
        debug = (ROOT / ".github/workflows/android-debug-apk.yml").read_text()
        history = (ROOT / ".github/workflows/import-legacy-history.yml").read_text()
        for workflow in (docs, source, debug, history):
            revisions = re.findall(r"^\s*uses: [^\s]+@([^\s]+)$", workflow, re.MULTILINE)
            self.assertTrue(revisions)
            for revision in revisions:
                self.assertRegex(revision, r"^[0-9a-f]{40}$")
        self.assertIn("READY_FOR_BUILD_COMMAND", debug)
        self.assertIn("Exact source SHA", debug)
        self.assertIn("Exact source tree SHA", debug)
        self.assertIn("Documentation Validation run/job/result", debug)
        self.assertIn("Source Validation run/job/result", debug)
        self.assertNotIn("Import Status: VERIFIED", debug)
        self.assertIn("WAITING_OWNER_DECISION", (ROOT / "archive/import-request.md").read_text())
        self.assertNotIn("import-legacy-history.yml", source)
        self.assertIn("cmp ", debug)
        self.assertIn("mismatched algorithms", history)

    def test_local_only_manifest_and_debug_identity(self):
        manifest = (ROOT / "app/src/main/AndroidManifest.xml").read_text()
        build = (ROOT / "app/build.gradle.kts").read_text()
        for permission in ("android.permission.INTERNET", "android.permission.BLUETOOTH", "android.permission.ACCESS_WIFI_STATE"):
            self.assertNotIn(permission, manifest)
        self.assertIn('applicationIdSuffix = ".debug"', build)
        self.assertNotIn("signingConfig", build)
        self.assertNotIn("com.horizon.logoss10ultra.debug", build.split("applicationIdSuffix")[0])

    def test_actions_checkout_initializes_the_repository_sha256_object_format(self):
        for path in (
            ".github/workflows/documentation-validation.yml",
            ".github/workflows/android-validation.yml",
            ".github/workflows/import-legacy-history.yml",
            ".github/workflows/android-debug-apk.yml",
        ):
            content = (ROOT / path).read_text()
            with self.subTest(path=path):
                self.assertIn('GIT_CONFIG_COUNT: "1"', content)
                self.assertIn("GIT_CONFIG_KEY_0: init.defaultObjectFormat", content)
                self.assertIn("GIT_CONFIG_VALUE_0: sha256", content)

    def test_repository_scoped_agent_is_offline_local_and_keeps_chatgpt_starters(self):
        prompt = (ROOT / "brain/operations/AI_AGENT_MASTER_PROMPT.md").read_text(encoding="utf-8")
        state = (ROOT / "brain/operations/AI_AGENT_SESSION_STATE.md").read_text(encoding="utf-8")
        starters = (ROOT / "brain/operations/CHAT_TRANSFER_PROMPTS.md").read_text(encoding="utf-8")
        self.assertIn("TenzoNkz/Logos-FrostLink-X-NewRepo", prompt)
        self.assertIn("offline/local SIM-only", prompt)
        self.assertIn("CHAT_CREATED | false", state)
        self.assertIn("PROMPT_COUNTER | 0", state)
        self.assertIn("ACTIVE_MODE | NONE", state)
        self.assertEqual(3, starters.count("~~~text"))
