package com.horizon.logoss10ultra.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.horizon.logoss10ultra.ui.theme.LogosDesignTokens

@Composable
fun TelemetryPreview(modifier: Modifier = Modifier) {
    GlassPanel(modifier.padding(4.dp)) {
        Row(modifier = Modifier.padding(18.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Metric("Temperature", "SIM 5.8 °C")
            Metric("Power", "SIM 12 W")
        }
    }
}

@Composable
private fun Metric(title: String, value: String) {
    Column {
        Text(title, style = MaterialTheme.typography.labelMedium, color = LogosDesignTokens.TextSecondary)
        Text(value, style = MaterialTheme.typography.titleLarge, color = LogosDesignTokens.TextPrimary)
    }
}
