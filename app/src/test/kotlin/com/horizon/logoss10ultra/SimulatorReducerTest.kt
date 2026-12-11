package com.horizon.logoss10ultra

import com.horizon.logoss10ultra.domain.SimulatorReducer
import com.horizon.logoss10ultra.domain.model.LightingEffect
import com.horizon.logoss10ultra.domain.model.OperatingMode
import com.horizon.logoss10ultra.domain.model.RgbPreset
import com.horizon.logoss10ultra.domain.model.SimulatorEvent
import com.horizon.logoss10ultra.domain.model.SimulatorState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SimulatorReducerTest {
    @Test fun peltierOffAlwaysForcesOutputToZero() {
        val running = SimulatorState(peltierOn = true, pumpOn = true, fanOn = true, outputPercent = 70)
        val stopped = SimulatorReducer.reduce(running, SimulatorEvent.SetPeltier(false))
        assertFalse(stopped.peltierOn)
        assertEquals(0, stopped.outputPercent)
    }

    @Test fun peltierOnForcesPumpAndFanOn() {
        val running = SimulatorReducer.reduce(SimulatorState(), SimulatorEvent.SetPeltier(true))
        assertTrue(running.peltierOn)
        assertTrue(running.pumpOn)
        assertTrue(running.fanOn)
    }

    @Test fun pumpAndFanCannotBeTurnedOffWhilePeltierIsOn() {
        val locked = SimulatorReducer.reduce(SimulatorState(), SimulatorEvent.SetPeltier(true))
        assertEquals(locked, SimulatorReducer.reduce(locked, SimulatorEvent.SetPump(false)))
        assertEquals(locked, SimulatorReducer.reduce(locked, SimulatorEvent.SetFan(false)))
    }

    @Test fun peltierOffUnlocksControlsWithoutResettingPumpFanStateOrSpeeds() {
        val before = SimulatorState(peltierOn = true, pumpOn = true, fanOn = true, pumpSpeed = 80, fanSpeed = 60, outputPercent = 70)
        val after = SimulatorReducer.reduce(before, SimulatorEvent.SetPeltier(false))
        assertFalse(after.peltierOn)
        assertEquals(0, after.outputPercent)
        assertTrue(after.pumpOn)
        assertTrue(after.fanOn)
        assertEquals(80, after.pumpSpeed)
        assertEquals(60, after.fanSpeed)
    }

    @Test fun outputAndSpeedsClampAndQuantizeInTenPointSteps() {
        val running = SimulatorReducer.reduce(SimulatorState(), SimulatorEvent.SetPeltier(true))
        assertEquals(40, SimulatorReducer.reduce(running, SimulatorEvent.SetOutputPercent(44)).outputPercent)
        assertEquals(50, SimulatorReducer.reduce(running, SimulatorEvent.SetOutputPercent(53)).outputPercent)
        assertEquals(100, SimulatorReducer.reduce(running, SimulatorEvent.SetOutputPercent(150)).outputPercent)
        assertEquals(0, SimulatorReducer.reduce(running, SimulatorEvent.SetOutputPercent(-5)).outputPercent)
        assertEquals(80, SimulatorReducer.reduce(running, SimulatorEvent.SetPumpSpeed(84)).pumpSpeed)
        assertEquals(100, SimulatorReducer.reduce(running, SimulatorEvent.SetFanSpeed(150)).fanSpeed)
        assertEquals(0, SimulatorReducer.reduce(running, SimulatorEvent.SetFanSpeed(-5)).fanSpeed)
    }

    @Test fun adaptiveModeUsesDeterministicDemoResponseAndBlocksManualSlider() {
        val adaptive = SimulatorReducer.reduce(SimulatorState(), SimulatorEvent.SetMode(OperatingMode.Adaptive))
        val on = SimulatorReducer.reduce(adaptive, SimulatorEvent.SetPeltier(true))
        assertEquals(on.adaptiveDemoOutput, on.outputPercent)
        assertEquals(on, SimulatorReducer.reduce(on, SimulatorEvent.SetOutputPercent(90)))
        assertEquals(on, SimulatorReducer.reduce(on, SimulatorEvent.SetAdaptiveTarget(Double.NaN)))
    }

    @Test fun pumpAndFanSpeedsRemainAdjustableWhilePeltierInterlockIsActive() {
        val active = SimulatorReducer.reduce(SimulatorState(), SimulatorEvent.SetPeltier(true))
        val changedPump = SimulatorReducer.reduce(active, SimulatorEvent.SetPumpSpeed(84))
        val changedFan = SimulatorReducer.reduce(changedPump, SimulatorEvent.SetFanSpeed(36))
        assertTrue(changedFan.peltierOn)
        assertEquals(80, changedFan.pumpSpeed)
        assertEquals(40, changedFan.fanSpeed)
        assertEquals(changedFan, SimulatorReducer.reduce(changedFan, SimulatorEvent.SetPump(false)))
        assertEquals(changedFan, SimulatorReducer.reduce(changedFan, SimulatorEvent.SetFan(false)))
    }

    @Test fun adaptiveDemoTargetRejectsOutOfRangeAndNonFiniteInputs() {
        val adaptive = SimulatorReducer.reduce(SimulatorState(), SimulatorEvent.SetMode(OperatingMode.Adaptive))
        for (value in listOf(0.0, 99.0, Double.NaN, Double.POSITIVE_INFINITY)) {
            val after = SimulatorReducer.reduce(adaptive, SimulatorEvent.SetAdaptiveTarget(value))
            assertEquals(adaptive.adaptiveTargetC, after.adaptiveTargetC, 0.0)
        }
        assertTrue(adaptive.adaptiveDemoOutput in 0..100)
    }

    @Test fun lightingRemainsLocalTypedStateAndBrightnessIsQuantized() {
        val changed = SimulatorReducer.reduce(SimulatorState(), SimulatorEvent.SetRgbPreset(RgbPreset.Violet))
        val effect = SimulatorReducer.reduce(changed, SimulatorEvent.SetLightingEffect(LightingEffect.Pulse))
        assertEquals(RgbPreset.Violet, effect.rgbPreset)
        assertEquals(LightingEffect.Pulse, effect.lightingEffect)
        assertEquals(70, SimulatorReducer.reduce(effect, SimulatorEvent.SetBrightnessPercent(74)).brightnessPercent)
    }
}
