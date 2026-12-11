package com.horizon.logoss10ultra

import com.horizon.logoss10ultra.domain.SimulatorReducer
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

    @Test fun peltierOffUnlocksPumpAndFanWithoutResettingTheirStates() {
        val running = SimulatorReducer.reduce(SimulatorState(), SimulatorEvent.SetPeltier(true))
        val unlocked = SimulatorReducer.reduce(running, SimulatorEvent.SetPeltier(false))
        assertFalse(unlocked.peltierOn)
        assertTrue(unlocked.pumpOn)
        assertTrue(unlocked.fanOn)
        assertEquals(0, unlocked.outputPercent)
        assertFalse(SimulatorReducer.reduce(unlocked, SimulatorEvent.SetPump(false)).pumpOn)
        assertFalse(SimulatorReducer.reduce(unlocked, SimulatorEvent.SetFan(false)).fanOn)
    }

    @Test fun outputSnapsToTenPercentStepsAndClamps() {
        val running = SimulatorReducer.reduce(SimulatorState(), SimulatorEvent.SetPeltier(true))
        assertEquals(40, SimulatorReducer.reduce(running, SimulatorEvent.SetOutputPercent(44)).outputPercent)
        assertEquals(50, SimulatorReducer.reduce(running, SimulatorEvent.SetOutputPercent(53)).outputPercent)
        assertEquals(100, SimulatorReducer.reduce(running, SimulatorEvent.SetOutputPercent(150)).outputPercent)
        assertEquals(0, SimulatorReducer.reduce(running, SimulatorEvent.SetOutputPercent(-5)).outputPercent)
    }

    @Test fun rgbBrightnessIsClampedAndInvalidColorRejected() {
        val bright = SimulatorReducer.reduce(SimulatorState(), SimulatorEvent.SetBrightnessPercent(130))
        assertEquals(100, bright.brightnessPercent)
        val invalid = SimulatorReducer.reduce(bright, SimulatorEvent.SetColorHex("cyan"))
        assertEquals(bright.colorHex, invalid.colorHex)
        assertEquals("#AABBCC", SimulatorReducer.reduce(bright, SimulatorEvent.SetColorHex("#aabbcc")).colorHex)
    }
}
