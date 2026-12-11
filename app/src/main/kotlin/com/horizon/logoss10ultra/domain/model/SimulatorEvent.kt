package com.horizon.logoss10ultra.domain.model

sealed interface SimulatorEvent {
    data class SetPeltier(val enabled: Boolean) : SimulatorEvent
    data class SetPump(val enabled: Boolean) : SimulatorEvent
    data class SetFan(val enabled: Boolean) : SimulatorEvent
    data class SetOutputPercent(val value: Int) : SimulatorEvent
    data class SetRgbEnabled(val enabled: Boolean) : SimulatorEvent
    data class SetBrightnessPercent(val value: Int) : SimulatorEvent
    data class SetColorHex(val value: String) : SimulatorEvent
}
