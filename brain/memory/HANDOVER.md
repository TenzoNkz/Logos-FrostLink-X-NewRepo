# Handover

Current work is the unified Parent migration package. Complete successor docs/workflows and exact-SHA validation. Keep the LOGOS successor offline and SIM-only. Do not alter legacy source, hardware or Firmware.

History import is pending. It must use non-squashed Git subtree under `archive/legacy/Logos-S10-App/`, scan all reachable Git history and LFS objects with pinned gitleaks, verify source main ancestry and subtree tree equality, and record counts.

Build App is blocked until imported source passes Android Source Validation on the exact same commit. Then set the Build task READY with exact run/job and build one Debug APK, verify round-trip and record artifact ID/size/SHA-256. No Release.
