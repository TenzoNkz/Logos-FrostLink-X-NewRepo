# Validation Plan

## Static/repository gates

- Python repository checker unit tests.
- Required layout, source-contract and no-hardware-permission checks.
- Internal Markdown relative links/fragments and tracked inventory.
- Official Gradle v9.8.1 wrapper JAR (raw SHA-256 `238e777fcddd7e34f9708186085def2abd6e08e658505b38718d79d74c21abd5`) and distribution SHA-256 checksum `dce76f55f8e251a3a1f130eb120f30b3d271de2b76c9b0729d316b5a1b6dc01f`.
- Version catalog contains pinned stable versions.

## Android Source Validation

On the exact main source SHA, run JDK 17, Gradle wrapper, lint, deterministic unit tests, debug compilation and emulator instrumentation. Record source commit/tree, workflow run/job and exact results. Do not promote Build App from a failed/different SHA.

The emulator job sets explicit ANDROID_AVD_HOME and ANDROID_SDK_HOME values, supplies an AVD data path, verifies the metadata INI and config.ini plus emulator -list-avds before launch, bounds adb wait-for-device and each boot-property request independently, bounds failure diagnostics, and always terminates the emulator and ADB.

## Build App

Build task becomes READY only after Android Source Validation and Documentation Validation both have terminal SUCCESS on the same exact source SHA/tree and the active checkpoint records their matching run/job provenance. History import remains WAITING_OWNER_DECISION and does not block this independent local-only Debug build. Build the Debug variant only. Verify applicationId suffix .debug, exactly one non-empty APK, byte size and SHA-256; upload it, download it and compare byte-for-byte. Record artifact ID/name/run/job/source SHA/tree/size/SHA-256. No Release/AAB/signing/store/device install.

## History import

Pinned gitleaks scans all reachable source Git history and imported LFS payloads. Verify every LFS object, non-squashed source-main ancestry, exact archive subtree tree SHA, full commit count and namespaced tag parity. Secret/object uncertainty blocks only the import stage.

## History import blocker

The legacy repository uses SHA-1 Git objects (40-character IDs) and the successor repository uses SHA-256 Git objects (64-character IDs). Git rejects direct cross-format fetch with a mismatched-algorithms error. Therefore the package-required same-source-commit ancestry proof and non-squashed subtree import cannot be satisfied in the current repository configuration. Do not snapshot, squash or rewrite legacy history. A separate owner-approved preservation design is required.

The emulator step first validates `/dev/kvm`, assigns the ephemeral runner user ownership of that device node, verifies read/write access, and requests hardware acceleration explicitly. An unavailable KVM device is a hard failure; emulator instrumentation is never skipped or treated as success.

Compose instrumentation diagnostics run after the test task so an emulator/UI assertion failure is captured. Failure output includes bounded device logcat and parsed JUnit XML summaries/stack traces; the XML and HTML report directories are uploaded as a short-retention CI artifact before emulator cleanup.

## AndroidX dependency baseline — 2026-12-21

- Core KTX is pinned to stable 1.20.0 (released 16 December 2026); Activity Compose is pinned to stable 1.13.1 (released 18 December 2026).
- The existing toolchain remains AGP 9.4.1, Kotlin Gradle Plugin 2.5.0, Compose BOM 2026.12.00, Gradle Wrapper 9.8.1, JDK 17, compile SDK 37.2 / Build Tools 36.0.0, target SDK 36 and min SDK 26.
- Kotlin Gradle Plugin 2.5.0 fully supports Gradle 8.14–9.8.1 and AGP 8.8.2–9.4.1. Retain this tested upper bound; do not raise AGP or Gradle independently of the Kotlin plugin compatibility matrix.
- Lifecycle and kotlinx.coroutines remain absent because the app does not declare or use them; do not introduce unused libraries.
- Official release and compatibility references: https://developer.android.com/jetpack/androidx/releases/core ; https://developer.android.com/jetpack/androidx/releases/activity ; https://kotlinlang.org/docs/gradle-configure-project.html#apply-the-plugin ; https://developer.android.com/build/releases/gradle-plugin .
- This dependency-only update preserves the app's offline/local SIM-only boundary, Control and Lighting destinations, no-network permissions, and explicit SIM telemetry semantics.
