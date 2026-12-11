package com.horizon.logoss10ultra.domain.model

sealed interface SimulatorEvent {
    data class SetMode(val mode: OperatingMode) : SimulatorEvent
    data class SetPeltier(val enabled: Boolean) : SimulatorEvent
    data class SetPump(val enabled: Boolean) : SimulatorEvent
    data class SetPumpSpeed(val value: Int) : SimulatorEvent
    data class SetFan(val enabled: Boolean) : SimulatorEvent
    data class SetFanSpeed(val value: Int) : SimulatorEvent
    data class SetOutputPercent(val value: Int) : SimulatorEvent
    data class SetAdaptiveTarget(val value: Double) : SimulatorEvent
    data class SetRgbEnabled(val enabled: Boolean) : SimulatorEvent
    data class SetRgbPreset(val preset: RgbPreset) : SimulatorEvent
    data class SetBrightnessPercent(val value: Int) : SimulatorEvent
    data class SetLightingEffect(val effect: LightingEffect) : SimulatorEvent
}
