# Logos FrostLink X

Native Android companion-app successor for the LOGOS S10 ULTRA product family. This repository is the Kotlin / Jetpack Compose destination; the legacy `TenzoNkz/Logos-S10-App` repository remains an immutable, separate read-only repository. No legacy history import or vendored copy is included; `archive/import-request.md` remains `WAITING_OWNER_DECISION`.

## Product boundary

The app is an **offline, local-only simulator** with exactly two destinations: **Control** and **Lighting**. Generated data is explicitly labelled `SIM`, `SIM °C` or `SIM W`. It does not connect to hardware, firmware, Bluetooth, Wi-Fi, USB, serial, GPIO, sensors, actuators, a backend, accounts or telemetry services. No cooling, battery-safety or electrical-control claim is made.

The reducer preserves the legacy invariants: Peltier OFF forces output to zero; percentages snap to 10-point increments; Peltier ON forces Pump and Fan ON and disables their OFF switches; turning Peltier OFF preserves pump/fan state and speed. The read-only 1.8-inch preview is derived from the same simulator state as both screens.

## Build

Requirements: JDK 17 and Android SDK platform 37.2. Gradle Wrapper 9.8.1 verifies the official SHA-256 distribution checksum (dce76f55f8e251a3a1f130eb120f30b3d271de2b76c9b0729d316b5a1b6dc01f). Wrapper JAR bytes are sourced from upstream Gradle tag v9.8.1 and verified against the official wrapper-JAR checksum. Verified wrapper JAR raw SHA-256: `238e777fcddd7e34f9708186085def2abd6e08e658505b38718d79d74c21abd5`. Version catalog pins AGP 9.4.1, Kotlin 2.5.0 and Compose BOM 2026.12.00.

```bash
./gradlew --no-daemon lint testDebugUnitTest assembleDebug
```

The non-publishing Debug variant uses `com.horizon.logoss10ultra.debug`. There is no configured production signing, Release, AAB or store-publishing path.

## Repository authority

Read `AGENTS.md`, `brain/policy/MASTER_POLICY.md`, `brain/operations/CHAT_TRANSFER.md` and the current `BUILD_APP_TASK` before execution. Parent Brain governs cross-repository policy; this repo owns Kotlin source, simulator behavior, build and test evidence.

Canonical Parent Master Prompt Standard: https://github.com/TenzoNkz/Brain-Memory/blob/b5aa9cf2408fe07f9c8557e818c8761a66bf2b2b/brain/operations/MASTER_PROMPT_STANDARD.md
Parent decisions: DEC-BRAIN-026 / DEC-BRAIN-027.
