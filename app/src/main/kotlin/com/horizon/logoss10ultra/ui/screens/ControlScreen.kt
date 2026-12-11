package com.horizon.logoss10ultra.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.horizon.logoss10ultra.domain.model.OperatingMode
import com.horizon.logoss10ultra.domain.model.SimulatorEvent
import com.horizon.logoss10ultra.domain.model.SimulatorState
import com.horizon.logoss10ultra.ui.components.FanCard
import com.horizon.logoss10ultra.ui.components.ModeSelector
import com.horizon.logoss10ultra.ui.components.PeltierCard
import com.horizon.logoss10ultra.ui.components.PumpCard
import com.horizon.logoss10ultra.ui.components.TelemetryPreview

@Composable
fun ControlScreen(state: SimulatorState, dispatch: (SimulatorEvent) -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Logos FrostLink X", style = MaterialTheme.typography.headlineMedium)
            Text("SIM", style = MaterialTheme.typography.labelLarge)
        }
        Text("LOCAL SIMULATOR · OFFLINE", style = MaterialTheme.typography.labelSmall)
        ModeSelector(state.mode, { dispatch(SimulatorEvent.SetMode(it)) })
        if (state.mode == OperatingMode.Adaptive) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Demo target · ${"%.1f".format(state.adaptiveTargetC)} °C", style = MaterialTheme.typography.titleSmall)
                Slider(
                    value = state.adaptiveTargetC.toFloat(),
                    onValueChange = { dispatch(SimulatorEvent.SetAdaptiveTarget(it.toDouble())) },
                    valueRange = 20f..40f,
                    steps = 19,
                    modifier = Modifier.semantics { contentDescription = "Adaptive demo target slider" }
                )
                Text("SIMULATION INPUT ONLY · NOT A SAFETY SETPOINT", style = MaterialTheme.typography.labelSmall)
                Text("Adaptive response · ${state.adaptiveDemoOutput}%", style = MaterialTheme.typography.bodySmall)
            }
        }
        PeltierCard(state.peltierOn) { dispatch(SimulatorEvent.SetPeltier(it)) }
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("Peltier Output · ${state.outputPercent}%", style = MaterialTheme.typography.titleSmall)
            Slider(
                value = state.outputPercent.toFloat(),
                onValueChange = { dispatch(SimulatorEvent.SetOutputPercent(((it / 10f).toInt()) * 10)) },
                valueRange = 0f..100f,
                steps = 9,
                enabled = state.peltierOn && state.mode == OperatingMode.Manual,
                modifier = Modifier.semantics { contentDescription = "Peltier output slider" }
            )
            Text("Fixed-voltage supply indicator · SIM", style = MaterialTheme.typography.labelSmall)
        }
        PumpCard(state.pumpOn, state.pumpSpeed, state.peltierOn,
            { dispatch(SimulatorEvent.SetPump(it)) },
            { dispatch(SimulatorEvent.SetPumpSpeed(it)) })
        FanCard(state.fanOn, state.fanSpeed, state.peltierOn,
            { dispatch(SimulatorEvent.SetFan(it)) },
            { dispatch(SimulatorEvent.SetFanSpeed(it)) })
        TelemetryPreview(state)
        Spacer(Modifier.height(8.dp))
    }
}
