package com.horizon.logoss10ultra.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.horizon.logoss10ultra.domain.model.OperatingMode

@Composable
fun ModeSelector(selected: OperatingMode, onSelect: (OperatingMode) -> Unit, modifier: Modifier = Modifier) {
    Row(modifier = modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        FilterChip(selected = selected == OperatingMode.Manual, onClick = { onSelect(OperatingMode.Manual) }, label = { Text("Manual") })
        FilterChip(selected = selected == OperatingMode.Adaptive, onClick = { onSelect(OperatingMode.Adaptive) }, label = { Text("Adaptive") })
    }
}
