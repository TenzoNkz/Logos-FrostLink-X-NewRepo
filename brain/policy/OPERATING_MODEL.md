# Child Operating Model

All requests use Parent standard https://github.com/TenzoNkz/Brain-Memory/blob/b5aa9cf2408fe07f9c8557e818c8761a66bf2b2b/brain/operations/MASTER_PROMPT_STANDARD.md. Ordinary owner language is compiled internally into a role-aware Master Prompt; no prefix is required and compilation adds no authorization.

- Diskusi!: research, design, requirements, decisions, memory and exact READY task packets.
- Eksekusi Code Full!: one READY CODE_WORK_PACKAGE, implementation, regression tests and exact-SHA Source Validation.
- Eksekusi Build App!: one linked READY BUILD_APP_TASK, read-only Android Debug build, artifact QC and round-trip verification.

Each workspace has its own counter and canonical starter. Do not infer another chat's counter.

 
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

Each conversation keeps its own counter; adoption never resets, truncates or borrows one. Execution starters are 1/5 with 4/5 WARNING and 5/5 LIMIT REACHED. The local Agent counter remains monotonic and uncapped, and the offline/local SIM-only product invariants are unchanged.
