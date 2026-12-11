#!/usr/bin/env python3
from pathlib import Path
import subprocess
import sys

BANNED_SUFFIXES = (".apk", ".aab", ".jks", ".keystore", ".p12", ".pfx")
BANNED_NAMES = {"local.properties", "secrets.properties", "google-services.json"}

def validate_paths(paths: list[str]) -> list[str]:
    errors, seen = [], set()
    for path in paths:
        if path in seen:
            errors.append(f"duplicate tracked path: {path}")
        seen.add(path)
        name = Path(path).name
        if name in BANNED_NAMES or path.lower().endswith(BANNED_SUFFIXES):
            errors.append(f"forbidden build/secret artifact is tracked: {path}")
    return errors

def list_tracked(root: Path) -> list[str]:
    result = subprocess.run(["git", "ls-files", "-z"], cwd=root, check=True, capture_output=True)
    return [item.decode("utf-8") for item in result.stdout.split(b"\0") if item]

def main() -> int:
    root = Path(__file__).resolve().parents[1]
    errors = validate_paths(list_tracked(root))
    for error in errors:
        print(error, file=sys.stderr)
    if errors:
        return 1
    print("Tracked-file inventory validation passed.")
    return 0

if __name__ == "__main__":
    raise SystemExit(main())
