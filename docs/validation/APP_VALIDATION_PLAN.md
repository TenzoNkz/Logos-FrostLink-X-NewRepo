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

Build task becomes READY only after source validation SUCCESS on its recorded source SHA/tree and successful history import. Build the Debug variant only. Verify applicationId suffix .debug, exactly one non-empty APK, byte size and SHA-256; upload it, download it and compare byte-for-byte. Record artifact ID/name/run/job/source SHA/tree/size/SHA-256. No Release/AAB/signing/store/device install.

## History import

Pinned gitleaks scans all reachable source Git history and imported LFS payloads. Verify every LFS object, non-squashed source-main ancestry, exact archive subtree tree SHA, full commit count and namespaced tag parity. Secret/object uncertainty blocks only the import stage.

## History import blocker

The legacy repository uses SHA-1 Git objects (40-character IDs) and the successor repository uses SHA-256 Git objects (64-character IDs). Git rejects direct cross-format fetch with a mismatched-algorithms error. Therefore the package-required same-source-commit ancestry proof and non-squashed subtree import cannot be satisfied in the current repository configuration. Do not snapshot, squash or rewrite legacy history. A separate owner-approved preservation design is required.

The emulator step first validates `/dev/kvm`, assigns the ephemeral runner user ownership of that device node, verifies read/write access, and requests hardware acceleration explicitly. An unavailable KVM device is a hard failure; emulator instrumentation is never skipped or treated as success.

Compose instrumentation diagnostics run after the test task so an emulator/UI assertion failure is captured. Failure output includes bounded device logcat and parsed JUnit XML summaries/stack traces; the XML and HTML report directories are uploaded as a short-retention CI artifact before emulator cleanup.
