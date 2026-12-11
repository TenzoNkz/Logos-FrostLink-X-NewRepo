package com.horizon.logoss10ultra.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.horizon.logoss10ultra.ui.theme.LogosDesignTokens

@Composable
fun GlassPanel(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        border = BorderStroke(1.dp, LogosDesignTokens.Stroke),
        colors = CardDefaults.cardColors(containerColor = LogosDesignTokens.Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) { Column(content = content) }
}
