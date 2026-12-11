package com.horizon.logoss10ultra.domain

import com.horizon.logoss10ultra.domain.model.LightingEffect
import com.horizon.logoss10ultra.domain.model.OperatingMode
import com.horizon.logoss10ultra.domain.model.RgbPreset
import com.horizon.logoss10ultra.domain.model.SimulatorEvent
import com.horizon.logoss10ultra.domain.model.SimulatorState
import com.horizon.logoss10ultra.domain.model.quantizePercentage

object SimulatorReducer {
    fun reduce(state: SimulatorState, event: SimulatorEvent): SimulatorState = when (event) {
        is SimulatorEvent.SetMode -> {
            val next = state.copy(mode = event.mode)
            if (next.mode == OperatingMode.Adaptive && next.peltierOn) {
                next.copy(outputPercent = next.adaptiveDemoOutput)
            } else next
        }
        is SimulatorEvent.SetPeltier -> {
            if (!event.enabled) {
                state.copy(peltierOn = false, outputPercent = 0)
            } else {
                val next = state.copy(peltierOn = true, pumpOn = true, fanOn = true)
                if (next.mode == OperatingMode.Adaptive) {
                    next.copy(outputPercent = next.adaptiveDemoOutput)
                } else next
            }
        }
        is SimulatorEvent.SetPump -> if (state.peltierOn && !event.enabled) state
            else state.copy(pumpOn = event.enabled)
        is SimulatorEvent.SetPumpSpeed -> state.copy(pumpSpeed = quantizePercentage(event.value))
        is SimulatorEvent.SetFan -> if (state.peltierOn && !event.enabled) state
            else state.copy(fanOn = event.enabled)
        is SimulatorEvent.SetFanSpeed -> state.copy(fanSpeed = quantizePercentage(event.value))
        is SimulatorEvent.SetOutputPercent -> {
            if (!state.peltierOn || state.mode == OperatingMode.Adaptive) state
            else state.copy(outputPercent = quantizePercentage(event.value))
        }
        is SimulatorEvent.SetAdaptiveTarget -> {
            if (!event.value.isFinite() || event.value !in 20.0..40.0) state
            else {
                val next = state.copy(adaptiveTargetC = event.value)
                if (next.mode == OperatingMode.Adaptive && next.peltierOn) {
                    next.copy(outputPercent = next.adaptiveDemoOutput)
                } else next
            }
        }
        is SimulatorEvent.SetRgbEnabled -> state.copy(rgbOn = event.enabled)
        is SimulatorEvent.SetRgbPreset -> state.copy(rgbPreset = event.preset)
        is SimulatorEvent.SetBrightnessPercent -> state.copy(brightnessPercent = quantizePercentage(event.value))
        is SimulatorEvent.SetLightingEffect -> state.copy(lightingEffect = event.effect)
    }
}
