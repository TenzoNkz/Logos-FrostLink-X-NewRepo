package com.horizon.logoss10ultra.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import com.horizon.logoss10ultra.domain.model.SimulatorEvent
import com.horizon.logoss10ultra.domain.model.SimulatorState
import com.horizon.logoss10ultra.ui.components.FanCard
import com.horizon.logoss10ultra.ui.components.PeltierCard
import com.horizon.logoss10ultra.ui.components.PumpCard
import com.horizon.logoss10ultra.ui.components.TelemetryPreview

@Composable
fun ControlScreen(state: SimulatorState, dispatch: (SimulatorEvent) -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("Logos FrostLink X", style = MaterialTheme.typography.headlineMedium)
        Text("SIMULATOR · OFFLINE", style = MaterialTheme.typography.labelSmall)
        TelemetryPreview()
        PeltierCard(state.peltierOn) { dispatch(SimulatorEvent.SetPeltier(it)) }
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("Peltier output · " + state.outputPercent + "%", style = MaterialTheme.typography.titleSmall)
            Slider(
                value = state.outputPercent.toFloat(),
                onValueChange = { dispatch(SimulatorEvent.SetOutputPercent((it / 10f).toInt() * 10)) },
                valueRange = 0f..100f,
                steps = 9,
                enabled = state.peltierOn,
                modifier = Modifier.semantics { contentDescription = "Peltier output slider" }
            )
        }
        PumpCard(state.pumpOn, locked = state.peltierOn) { dispatch(SimulatorEvent.SetPump(it)) }
        FanCard(state.fanOn, locked = state.peltierOn) { dispatch(SimulatorEvent.SetFan(it)) }
        Spacer(Modifier.height(8.dp))
    }
}
