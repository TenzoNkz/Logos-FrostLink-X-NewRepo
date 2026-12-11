# Project State — Logos FrostLink X

## Successor purpose

Native Android Kotlin/Jetpack Compose successor for the LOGOS S10 ULTRA local simulator. Legacy Flutter source `TenzoNkz/Logos-S10-App` is the behavior source of truth, preserved under the archive subtree after verified import.

## Application contract

- Exactly two destinations: Control and Lighting.
- Local-only, offline, no Android runtime permissions.
- Single explicit simulator state owner and pure typed-event reducer.
- Peltier ON forces Pump/Fan ON and locks their OFF switches; Peltier OFF sets output to zero and retains pump/fan state/speed.
- Peltier output, pump/fan speed and brightness are clamped/quantized to 10 points.
- Manual and Adaptive are demonstrations only; target is not safety guidance.
- Lighting state mirrors to a read-only telemetry preview.
- Generated values are always SIM-labelled.
- State resets on relaunch; no persistence/network.
- Debug application ID: `com.horizon.logoss10ultra.debug`; no production signer/release.

## Migration work

Owner scaffold commit: `3311502b1730ffa4078cc3d4063fc23cf08ff714df741b92bfe60b261489ff75`.
Simulator correction commit: `7aebd7c7cfc7498ea213e1b4de74c50a1c9e293629cbbe35e80e317d3c257b73`.
Remaining: governance, import, exact-SHA CI and Debug artifact.
