# Logos FrostLink X — Local Master Policy

Parent authority: `TenzoNkz/Brain-Memory`, decisions DEC-BRAIN-026 / DEC-BRAIN-027. Canonical Parent Master Prompt Standard: https://github.com/TenzoNkz/Brain-Memory/blob/b5aa9cf2408fe07f9c8557e818c8761a66bf2b2b/brain/operations/MASTER_PROMPT_STANDARD.md

## Role separation

Three separate Child conversations are mandatory: Diskusi!, Eksekusi Code Full!, Eksekusi Build App!. Each has its own canonical starter and role-specific counter under DEC-BRAIN-032: `Diskusi!` 10 owner messages, `Eksekusi Code Full!` 5 and `Eksekusi Build App!` 5. Do not import the Parent's two-chat topology into a Child repo. Diskusi prepares; Code Full implements; Build App validates/builds from a linked READY task.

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

 
## DEC-BRAIN-031 — repository-scoped Logos FrostLink X Agent

Logos-FrostLink-X-NewRepo owns one independent Agent conversation, local `AI_AGENT_MASTER_PROMPT.md`, local `AI_AGENT_SESSION_STATE.md` and monotonic counter. Diskusi, Code Full and Build App are internal modes in that single repository-bound chat. Do not create role-based Agent subchats, emulate legacy Logos-S10-App or another repository, or act as the global Parent Agent. Parent work is delegated only through an exact current READY Parent package naming this repository and its exact task, phase, paths, operations and gates.

Preserve FrostLink X as an offline/local SIM-only Kotlin/Compose simulator with exactly Control and Lighting destinations. No BLE, Wi-Fi/network, backend/cloud/accounts, physical telemetry, USB/serial/GPIO, sensors, actuators, Firmware, hardware/device or physical operation is implied. Preserve completed Debug evidence and history-import WAITING_OWNER_DECISION. Do not infer Release/signing authority.

Initial state is CHAT_CREATED=false; SESSION_STATUS=NOT STARTED; PROMPT_COUNTER=0; ACTIVE_MODE=NONE. No Agent chat is created by this adoption. The repository-local counter is monotonic, uncapped at 10 and subject to actual platform limits. ChatGPT's three separate Child chats/starters and independent maximum-10 counters remain unchanged. DEC-BRAIN-030's global Agent topology is superseded; its counter/cross-surface continuity semantics remain.

## DEC-BRAIN-032 — role-specific ChatGPT prompt budgets

| ChatGPT conversation role | Maximum | Lifecycle |
|---|---:|---|
| `Diskusi!` | 10 | 1–7 NORMAL; 8 WARNING; 9 TRANSFER REQUIRED; 10 LIMIT REACHED / close |
| `Eksekusi Code Full!` | 5 | 1–3 NORMAL; 4 WARNING / complete handoff; 5 LIMIT REACHED / close |
| `Eksekusi Build App!` | 5 | 1–3 NORMAL; 4 WARNING / complete handoff; 5 LIMIT REACHED / close |

Adoption changes only the ChatGPT prompt budget. Preserve FrostLink X as an offline/local SIM-only Kotlin/Compose simulator with exactly Control and Lighting destinations: no BLE, Wi-Fi/network, backend/cloud/accounts, physical telemetry, USB/serial/GPIO, sensors, actuators, Firmware, hardware/device or physical operation. Preserve completed Debug evidence, immutable failed tasks 002/003 and history import `WAITING_OWNER_DECISION`. Counters are never reset, truncated or borrowed; the local Agent counter stays uncapped.
