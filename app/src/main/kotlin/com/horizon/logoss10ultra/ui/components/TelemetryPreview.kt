package com.horizon.logoss10ultra.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.horizon.logoss10ultra.domain.model.SimulatorState
import com.horizon.logoss10ultra.ui.theme.LogosDesignTokens

@Composable
fun TelemetryPreview(state: SimulatorState, modifier: Modifier = Modifier) {
    GlassPanel(modifier) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("1.8-INCH DISPLAY PREVIEW · READ ONLY", style = MaterialTheme.typography.labelSmall, color = LogosDesignTokens.Cyan)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Metric("Temperature", "SIM ${"%.1f".format(state.simulatedTemperatureC)} °C")
                Metric("Power", "SIM ${"%.1f".format(state.simulatedPowerW)} W")
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Metric("Peltier output", "${state.outputPercent}%")
                Metric("Pump / Fan", "${state.pumpSpeed}% / ${state.fanSpeed}%")
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Metric("RGB state", state.rgbLabel)
                Metric("Lighting effect", state.lightingEffect.name)
            }
        }
    }
}

@Composable
private fun Metric(title: String, value: String) {
    Column {
        Text(title, style = MaterialTheme.typography.labelMedium, color = LogosDesignTokens.TextSecondary)
        Text(value, style = MaterialTheme.typography.titleMedium, color = LogosDesignTokens.TextPrimary)
    }
}
