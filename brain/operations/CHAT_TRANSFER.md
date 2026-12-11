# Active Checkpoint — Logos FrostLink X

Only content between the markers below authorizes current work. Superseded records remain history.

<!-- ACTIVE_CHECKPOINT_START -->
## LOGOS-FROSTLINK-ANDROID-MIGRATION-001 — IN_PROGRESS

- Parent package: BRAIN-JE-LOGOS-UNIFIED-MIGRATION-001.
- Owner scaffold: `3311502b1730ffa4078cc3d4063fc23cf08ff714df741b92bfe60b261489ff75`.
- App implementation checkpoint: `7aebd7c7cfc7498ea213e1b4de74c50a1c9e293629cbbe35e80e317d3c257b73`.
- Code scope: Kotlin/Compose source, tests, Gradle build, governance/docs/workflows in the Parent package's exact allowlist.
- Product: exactly Control and Lighting; single simulator state owner; pure typed reducer; offline SIM-only; no permissions/network/device/hardware code.
- History import: PENDING. Exact prefix: `archive/legacy/Logos-S10-App/`.
- Source Validation: pending on final imported source commit.
- CODE_WORK_PACKAGE: IN_PROGRESS — `LOGOS-FROSTLINK-ANDROID-MIGRATION-001`.
- BUILD_APP_TASK: BLOCKED_UNTIL_SOURCE_VALIDATION — `LOGOS-FROSTLINK-ANDROID-DEBUG-001`.

### BUILD_APP_TASK — LOGOS-FROSTLINK-ANDROID-DEBUG-001

- Status: BLOCKED_UNTIL_SOURCE_VALIDATION.
- Source SHA/tree: unbound until final history-import commit is validated.
- Source Validation run/job: terminal SUCCESS required on exact source SHA/tree.
- Operation: non-publishing Debug APK build only.
- Write scope: NONE for app source; post-build evidence may update only this task's status/artifact fields.
- Acceptance: exactly one APK, .debug application ID, byte size and SHA-256 recorded, uploaded/downloaded and byte-for-byte identical.
- No Release, signing, AAB, store publication, device install or physical validation.

### History import

- Source main: resolve from live `TenzoNkz/Logos-S10-App/main` at import time.
- Prefix: `archive/legacy/Logos-S10-App/`.
- Method: non-squashed Git subtree; full commit graph, namespaced tags and LFS objects.
- Required checks: gitleaks across reachable history and LFS objects; source main ancestry; archive tree SHA equals source main tree SHA; commit/tag/LFS counts recorded.
<!-- ACTIVE_CHECKPOINT_END -->
