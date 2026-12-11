package com.horizon.logoss10ultra.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.horizon.logoss10ultra.domain.model.SimulatorEvent
import com.horizon.logoss10ultra.domain.model.SimulatorState
import com.horizon.logoss10ultra.ui.components.RgbControls

@Composable
fun LightingScreen(state: SimulatorState, dispatch: (SimulatorEvent) -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("Lighting", style = MaterialTheme.typography.headlineMedium)
        Text("All controls are SIM-only", style = MaterialTheme.typography.bodySmall)
        RgbControls(
            enabled = state.rgbOn,
            brightness = state.brightnessPercent,
            onEnabled = { dispatch(SimulatorEvent.SetRgbEnabled(it)) },
            onBrightness = { dispatch(SimulatorEvent.SetBrightnessPercent(it)) }
        )
    }
}
