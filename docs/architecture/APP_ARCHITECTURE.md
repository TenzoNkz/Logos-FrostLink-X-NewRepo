# Android App Architecture

## Runtime composition

`MainActivity` installs `LogosTheme` and one `LogosS10App` composition. `LogosS10App` owns `SimulatorState`; typed `SimulatorEvent` values are reduced by the pure `SimulatorReducer`. No ViewModel, persistence, network or platform integration is needed.

## Domain model

- `SimulatorState`: immutable mode, Peltier, Pump/Fan, speed, adaptive demo target and RGB presentation.
- `SimulatorEvent`: closed typed event set.
- `SimulatorReducer`: deterministic transitions and quantization.
- `TelemetryPreview`: read-only derived values; it does not dispatch events or perform I/O.

## UI structure

- Exactly two destinations: Control and Lighting.
- Reusable components: GlassPanel, PeltierCard, PumpCard, FanCard, ModeSelector, RgbControls and TelemetryPreview.
- Screens render state and dispatch typed events; no duplicate domain state is owned by screens.
- Material 3 interactive sizing plus 48 dp minimum row heights protects touch targets.
- Motion uses a subtle 200 ms navigation-surface transition and honors Android animator duration scale; zero scale is immediate.

## Platform and identity

No device service, BLE, permission, network, USB, serial, GPIO, sensor or actuator adapter exists. Debug identity is `com.horizon.logoss10ultra.debug`. No production signing configuration exists.
