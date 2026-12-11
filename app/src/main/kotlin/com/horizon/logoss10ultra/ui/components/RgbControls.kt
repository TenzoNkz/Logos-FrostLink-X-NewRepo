package com.horizon.logoss10ultra.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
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
import com.horizon.logoss10ultra.domain.model.LightingEffect
import com.horizon.logoss10ultra.domain.model.RgbPreset

@Composable
fun RgbControls(
    enabled: Boolean,
    brightness: Int,
    preset: RgbPreset,
    effect: LightingEffect,
    onEnabled: (Boolean) -> Unit,
    onBrightness: (Int) -> Unit,
    onPreset: (RgbPreset) -> Unit,
    onEffect: (LightingEffect) -> Unit
) {
    GlassPanel {
        Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(Modifier.heightIn(min = 48.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("RGB lighting", style = MaterialTheme.typography.titleMedium)
                    Text(if (enabled) "ON · SIM ONLY" else "OFF · SIM ONLY", style = MaterialTheme.typography.bodySmall)
                }
                Switch(checked = enabled, onCheckedChange = onEnabled, modifier = Modifier.semantics { contentDescription = "RGB switch" })
            }
            Text("Color preset", style = MaterialTheme.typography.titleSmall)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(RgbPreset.values()) { item ->
                    FilterChip(selected = preset == item, onClick = { onPreset(item) }, label = { Text(item.name) })
                }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Brightness", style = MaterialTheme.typography.labelLarge)
                Text("$brightness% · SIM", style = MaterialTheme.typography.labelLarge)
            }
            Slider(
                value = brightness.toFloat(),
                onValueChange = { onBrightness(((it / 10f).toInt()) * 10) },
                valueRange = 0f..100f,
                steps = 9,
                enabled = enabled,
                modifier = Modifier.semantics { contentDescription = "RGB brightness slider" }
            )
            Text("Effect", style = MaterialTheme.typography.titleSmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                LightingEffect.values().forEach { item ->
                    FilterChip(selected = effect == item, onClick = { onEffect(item) }, label = { Text(item.name) })
                }
            }
        }
    }
}
