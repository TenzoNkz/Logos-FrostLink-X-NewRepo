# Validation Plan

## Static/repository gates

- Python repository checker unit tests.
- Required layout, source-contract and no-hardware-permission checks.
- Internal Markdown relative links/fragments and tracked inventory.
- Official Gradle wrapper JAR SHA-256 and Gradle 9.8.1 distribution checksum.
- Version catalog contains pinned stable versions.

## Android Source Validation

On the exact main source SHA, run JDK 17, Gradle wrapper, lint, deterministic unit tests, debug compilation and emulator instrumentation. Record source commit/tree, workflow run/job and exact results. Do not promote Build App from a failed/different SHA.

## Build App

Build task becomes READY only after source validation SUCCESS on its recorded source SHA/tree and successful history import. Build the Debug variant only. Verify applicationId suffix .debug, exactly one non-empty APK, byte size and SHA-256; upload it, download it and compare byte-for-byte. Record artifact ID/name/run/job/source SHA/tree/size/SHA-256. No Release/AAB/signing/store/device install.

## History import

Pinned gitleaks scans all reachable source Git history and imported LFS payloads. Verify every LFS object, non-squashed source-main ancestry, exact archive subtree tree SHA, full commit count and namespaced tag parity. Secret/object uncertainty blocks only the import stage.
