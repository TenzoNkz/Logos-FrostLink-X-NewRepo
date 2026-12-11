# Logos FrostLink X — App Specification

## Purpose and destinations

Native Android local simulator for the LOGOS S10 ULTRA companion UI. Exactly two primary destinations:
1. Control.
2. Lighting.

Do not add settings, connection, firmware, device or telemetry destinations.

## Design system

Restrained dark Liquid Glass presentation: deep navy/charcoal background, low-opacity translucent surfaces, thin luminous borders, muted cyan/blue/violet accents and readable hierarchy. Keep cards compact with clear title/value/state separation. Interactive targets are at least 48 dp. Use subtle ~200 ms transitions unless Android animator duration scale is zero; zero scale disables transitions. Never use color alone to convey state.

## Control destination

Order: brand/SIM status; Manual/Adaptive selector; Peltier master card; Peltier Output slider; Pump card; Fan card; read-only 1.8-inch telemetry preview.

- Peltier Output is 0–100% in 10-point increments. Do not label it Speed or expose an unapproved voltage.
- Pump and Fan each have ON/OFF and 0–100% speed sliders in 10-point increments.
- Peltier ON forces Pump/Fan ON and disables their individual OFF controls. Speed sliders remain usable.
- Peltier OFF forces output to 0%, unlocks independent pump/fan control and preserves their state/speed.
- Adaptive is deterministic demo behavior only. Its target is not a battery limit, safe temperature or validated cooling target.

## Lighting destination

RGB ON/OFF, color presets, brightness and Steady/Pulse/Spectrum effects. All changes are local state only. Mirror RGB enabled/preset/brightness/effect into the read-only telemetry preview.

## SIM-only behavior

One explicit state owner dispatches typed events into a pure reducer. Derived temperature/wattage are generated estimates, always labelled SIM/SIM °C/SIM W. Never call them measured, actual, connected or hardware-derived. State resets at relaunch; no persistence is needed.

No network, Bluetooth/BLE, Wi-Fi, USB, serial, GPIO, sensors, actuators, physical LED/Peltier/Pump/Fan output, Firmware, accounts, backend, analytics or permissions.
