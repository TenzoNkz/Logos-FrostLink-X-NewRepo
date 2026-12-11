package com.horizon.logoss10ultra.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkScheme = darkColorScheme(
    primary = LogosDesignTokens.Cyan,
    secondary = LogosDesignTokens.Violet,
    tertiary = LogosDesignTokens.Blue,
    background = LogosDesignTokens.Background,
    surface = LogosDesignTokens.SurfaceStrong,
    onPrimary = LogosDesignTokens.Background,
    onSecondary = LogosDesignTokens.Background,
    onBackground = LogosDesignTokens.TextPrimary,
    onSurface = LogosDesignTokens.TextPrimary
)

@Composable
fun LogosTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = DarkScheme, content = content)
}
