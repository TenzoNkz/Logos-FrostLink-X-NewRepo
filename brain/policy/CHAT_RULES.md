# Child Chat Rules

Use the Parent Master Prompt Standard (https://github.com/TenzoNkz/Brain-Memory/blob/b5aa9cf2408fe07f9c8557e818c8761a66bf2b2b/brain/operations/MASTER_PROMPT_STANDARD.md) before substantive work. Keep three separate conversations: Diskusi!, Eksekusi Code Full!, Eksekusi Build App!. Each owns an independent role-specific counter and starter under DEC-BRAIN-032: `Diskusi!` 10 owner messages; `Eksekusi Code Full!` and `Eksekusi Build App!` 5 with 4/5 WARNING and 5/5 LIMIT REACHED.

Diskusi prepares; Code Full implements; Build App consumes one linked READY build task and does not alter Kotlin source. A task is executable only when the current checkpoint and exact scope authorize it.

Preserve SIM-only/offline behavior, no hardware interfaces or runtime permissions, exact two-screen navigation, state reducer invariants, Debug-only .debug identity and no production signing.

 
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

Execution conversations use `PROMPT n/5 — STATUS`; `Diskusi!` continues `PROMPT n/10 — STATUS`. An execution conversation verified below 5 keeps that count under the `n/5` denominator; one at or above 5 closes at the next safe response with a complete handoff. The local Agent counter stays monotonic and uncapped.
