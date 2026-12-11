#!/usr/bin/env python3
from pathlib import Path
import re
import sys
from urllib.parse import unquote

LINK_RE = re.compile(r"(?<!!)\[[^\]]*\]\(([^)]+)\)")
HEADING_RE = re.compile(r"^#{1,6}\s+(.+?)\s*#*\s*$")

def slug(text: str) -> str:
    tick = chr(96)
    text = re.sub(tick + r"([^" + tick + r"]*)" + tick, r"\1", text).lower()
    text = re.sub(r"[^\w\- ]", "", text, flags=re.UNICODE)
    return re.sub(r"[\s]+", "-", text.strip())

def scan_links(text: str) -> list[str]:
    results, in_fence = [], False
    for line in text.splitlines():
        if line.lstrip().startswith("~~~") or line.lstrip().startswith(chr(96) * 3):
            in_fence = not in_fence
            continue
        if not in_fence:
            results.extend(match.group(1).split()[0].strip("<>") for match in LINK_RE.finditer(line))
    return results

def heading_anchors(text: str) -> set[str]:
    result, counts = set(), {}
    for line in text.splitlines():
        match = HEADING_RE.match(line)
        if match:
            base = slug(match.group(1))
            count = counts.get(base, 0)
            counts[base] = count + 1
            result.add(base if count == 0 else f"{base}-{count}")
    return result

def validate_links(root: Path, markdown_files: list[Path] | None = None) -> list[str]:
    files = markdown_files if markdown_files is not None else list(root.rglob("*.md"))
    errors = []
    for source in files:
        try:
            text = source.read_text(encoding="utf-8")
        except UnicodeDecodeError:
            continue
        for link in scan_links(text):
            if not link or link.startswith(("https://", "http://", "mailto:", "tel:")):
                continue
            raw_path, _, fragment = link.partition("#")
            target = (source.parent / unquote(raw_path)).resolve() if raw_path else source.resolve()
            if not target.exists():
                errors.append(f"{source.relative_to(root)}: missing target {link}")
                continue
            if fragment and target.is_file() and target.suffix.lower() == ".md":
                if unquote(fragment) not in heading_anchors(target.read_text(encoding="utf-8")):
                    errors.append(f"{source.relative_to(root)}: missing fragment {link}")
    return errors

def main() -> int:
    root = Path(__file__).resolve().parents[1]
    errors = validate_links(root)
    for error in errors:
        print(error, file=sys.stderr)
    if errors:
        return 1
    print("Markdown link validation passed.")
    return 0

if __name__ == "__main__":
    raise SystemExit(main())
