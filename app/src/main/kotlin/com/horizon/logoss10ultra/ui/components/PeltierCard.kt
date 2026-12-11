package com.horizon.logoss10ultra.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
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
fun PeltierCard(enabled: Boolean, onChange: (Boolean) -> Unit) {
    GlassPanel {
        Row(
            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Peltier", style = MaterialTheme.typography.titleMedium)
                Text(if (enabled) "ON · SIM · Pump/Fan forced ON" else "OFF · SIM · Output 0%", style = MaterialTheme.typography.bodySmall)
            }
            Switch(checked = enabled, onCheckedChange = onChange, modifier = Modifier.semantics { contentDescription = "Peltier switch" })
        }
    }
}
