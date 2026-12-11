import sys
import tempfile
import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "scripts"))
from check_markdown_links import scan_links, validate_links

class MarkdownTests(unittest.TestCase):
    def test_fenced_code_links_are_ignored(self):
        self.assertEqual(["docs/A.md"], scan_links("[local](docs/A.md)\n```\n[ignored](none.md)\n```"))

    def test_relative_file_and_fragment_are_checked(self):
        with tempfile.TemporaryDirectory() as temp:
            root = Path(temp)
            (root / "docs").mkdir()
            (root / "README.md").write_text("# Home\n\n[Guide](docs/guide.md#overview)")
            (root / "docs/guide.md").write_text("# Overview\n")
            self.assertEqual([], validate_links(root))
            (root / "README.md").write_text("[Broken](docs/missing.md)")
            self.assertTrue(validate_links(root))
