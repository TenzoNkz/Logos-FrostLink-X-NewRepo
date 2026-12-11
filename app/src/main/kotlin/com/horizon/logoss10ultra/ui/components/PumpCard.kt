package com.horizon.logoss10ultra.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

@Composable
fun PumpCard(enabled: Boolean, locked: Boolean, onChange: (Boolean) -> Unit) {
    GlassPanel {
        Row(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Pump", style = MaterialTheme.typography.titleMedium)
                Text(if (locked) "Locked ON by Peltier" else if (enabled) "ON · SIM" else "OFF · SIM", style = MaterialTheme.typography.bodySmall)
            }
            Switch(checked = enabled, enabled = !locked, onCheckedChange = onChange, modifier = Modifier.semantics { contentDescription = "Pump switch" })
        }
    }
}
