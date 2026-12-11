# Logos FrostLink X

Native Android companion-app successor for the LOGOS S10 ULTRA product family. This repository is the Kotlin / Jetpack Compose destination; the legacy `TenzoNkz/Logos-S10-App` repository remains immutable and is imported under `archive/legacy/Logos-S10-App/`.

## Product boundary

The app is an **offline, local-only simulator** with exactly two destinations: **Control** and **Lighting**. Generated data is explicitly labelled `SIM`, `SIM °C` or `SIM W`. It does not connect to hardware, firmware, Bluetooth, Wi-Fi, USB, serial, GPIO, sensors, actuators, a backend, accounts or telemetry services. No cooling, battery-safety or electrical-control claim is made.

The reducer preserves the legacy invariants: Peltier OFF forces output to zero; percentages snap to 10-point increments; Peltier ON forces Pump and Fan ON and disables their OFF switches; turning Peltier OFF preserves pump/fan state and speed. The read-only 1.8-inch preview is derived from the same simulator state as both screens.

## Build

Requirements: JDK 17 and Android SDK platform 37. Gradle Wrapper 9.9.4 verifies the official SHA-256 distribution checksum (b2e9488498a2495d12f499d55c9a16fc48b1961ef051d384e13276e333de9f9b). Wrapper JAR bytes are sourced from upstream Gradle tag v9.9.4. Version catalog pins AGP 9.4.1, Kotlin 2.5.0 and Compose BOM 2026.12.00.

```bash
./gradlew --no-daemon lint testDebugUnitTest assembleDebug
```

The non-publishing Debug variant uses `com.horizon.logoss10ultra.debug`. There is no configured production signing, Release, AAB or store-publishing path.

## Repository authority

Read `AGENTS.md`, `brain/policy/MASTER_POLICY.md`, `brain/operations/CHAT_TRANSFER.md` and the current `BUILD_APP_TASK` before execution. Parent Brain governs cross-repository policy; this repo owns Kotlin source, simulator behavior, build and test evidence.

Canonical Parent Master Prompt Standard: https://github.com/TenzoNkz/Brain-Memory/blob/b5aa9cf2408fe07f9c8557e818c8761a66bf2b2b/brain/operations/MASTER_PROMPT_STANDARD.md
Parent decisions: DEC-BRAIN-026 / DEC-BRAIN-027.
