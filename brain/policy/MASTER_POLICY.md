# Logos FrostLink X — Local Master Policy

Parent authority: `TenzoNkz/Brain-Memory`, decisions DEC-BRAIN-026 / DEC-BRAIN-027. Canonical Parent Master Prompt Standard: https://github.com/TenzoNkz/Brain-Memory/blob/b5aa9cf2408fe07f9c8557e818c8761a66bf2b2b/brain/operations/MASTER_PROMPT_STANDARD.md

## Role separation

Three separate Child conversations are mandatory: Diskusi!, Eksekusi Code Full!, Eksekusi Build App!. Each has its own canonical starter and 10-owner-message counter. Do not import the Parent's two-chat topology into a Child repo. Diskusi prepares; Code Full implements; Build App validates/builds from a linked READY task.

## Product truth

This native Kotlin/Compose repository is the successor to the legacy LOGOS simulator. It is local-only and offline, with exactly Control and Lighting destinations. All generated data remains explicitly SIM-only. No hardware, sensors, telemetry, battery or thermal safety is represented.

The single simulator state owner and pure reducer enforce:
1. Peltier OFF means output exactly 0%.
2. Peltier ON forces Pump and Fan ON and locks their individual OFF switches.
3. Turning Peltier OFF unlocks Pump/Fan without resetting retained states or speeds.
4. Peltier output, Pump speed, Fan speed and RGB brightness are clamped and quantized to 10-point increments.
5. Adaptive response is deterministic demo behavior only; its target is not a safe operating setpoint.
6. Lighting state mirrors into a read-only telemetry preview. The preview never issues commands.

## Build and distribution boundary

Use pinned stable Kotlin/AGP/Gradle/Compose dependencies and pinned GitHub Actions. Debug is non-publishing and uses applicationId suffix `.debug`. No signing credentials, production Release, AAB, Play publishing or physical hardware interfaces.

## Archive integrity

Legacy import is one-time, history-preserving and confined to `archive/legacy/Logos-S10-App/`. No snapshot/squash import, force-push, source-repo write, secret migration or LFS-pointer-only substitution. If secrets or missing LFS objects are found, stop that import stage and record the blocker.
