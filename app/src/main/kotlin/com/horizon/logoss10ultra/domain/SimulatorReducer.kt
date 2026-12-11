package com.horizon.logoss10ultra.domain

import com.horizon.logoss10ultra.domain.model.SimulatorEvent
import com.horizon.logoss10ultra.domain.model.SimulatorState

object SimulatorReducer {
    fun reduce(state: SimulatorState, event: SimulatorEvent): SimulatorState = when (event) {
        is SimulatorEvent.SetPeltier -> if (event.enabled) {
            state.copy(peltierOn = true, pumpOn = true, fanOn = true)
        } else {
            state.copy(peltierOn = false, outputPercent = 0)
        }
        is SimulatorEvent.SetPump -> if (state.peltierOn) state else state.copy(pumpOn = event.enabled)
        is SimulatorEvent.SetFan -> if (state.peltierOn) state else state.copy(fanOn = event.enabled)
        is SimulatorEvent.SetOutputPercent -> {
            if (!state.peltierOn) state
            else state.copy(outputPercent = (((event.value.coerceIn(0, 100) + 5) / 10) * 10).coerceIn(0, 100))
        }
        is SimulatorEvent.SetRgbEnabled -> state.copy(rgbOn = event.enabled)
        is SimulatorEvent.SetBrightnessPercent -> state.copy(brightnessPercent = event.value.coerceIn(0, 100))
        is SimulatorEvent.SetColorHex -> if (event.value.matches(Regex("#[0-9A-Fa-f]{6}"))) {
            state.copy(colorHex = event.value.uppercase())
        } else state
    }
}
