package com.horizon.logoss10ultra.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

@Composable
fun PumpCard(enabled: Boolean, speed: Int, locked: Boolean, onChange: (Boolean) -> Unit, onSpeed: (Int) -> Unit) {
    GlassPanel {
        Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(Modifier.fillMaxWidth().heightIn(min = 48.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("Pump", style = MaterialTheme.typography.titleMedium)
                    Text(if (locked) "LOCKED ON BY PELTIER · SIM" else if (enabled) "ON · SIM" else "OFF · SIM", style = MaterialTheme.typography.bodySmall)
                }
                Switch(checked = enabled, enabled = !locked, onCheckedChange = onChange, modifier = Modifier.semantics { contentDescription = "Pump switch" })
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Pump speed", style = MaterialTheme.typography.labelLarge)
                Text("$speed% · SIM", style = MaterialTheme.typography.labelLarge)
            }
            Slider(
                value = speed.toFloat(),
                onValueChange = { onSpeed(((it / 10f).toInt()) * 10) },
                valueRange = 0f..100f,
                steps = 9,
                modifier = Modifier.semantics { contentDescription = "Pump speed slider" }
            )
        }
    }
}
