package com.horizon.logoss10ultra

import android.provider.Settings
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.horizon.logoss10ultra.domain.SimulatorReducer
import com.horizon.logoss10ultra.domain.model.SimulatorEvent
import com.horizon.logoss10ultra.domain.model.SimulatorState
import com.horizon.logoss10ultra.ui.screens.ControlScreen
import com.horizon.logoss10ultra.ui.screens.LightingScreen
import com.horizon.logoss10ultra.ui.theme.LogosDesignTokens

enum class LogosDestination { Control, Lighting }

@Composable
fun LogosS10App() {
    var state by remember { mutableStateOf(SimulatorState()) }
    var destination by remember { mutableStateOf(LogosDestination.Control) }
    val context = LocalContext.current
    val animationDuration = remember {
        val animatorScale = runCatching {
            Settings.Global.getFloat(context.contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f)
        }.getOrDefault(1f)
        if (animatorScale <= 0f) 0 else 200
    }
    val activeColor by animateColorAsState(
        targetValue = if (destination == LogosDestination.Control) LogosDesignTokens.SurfaceStrong
            else LogosDesignTokens.Surface,
        animationSpec = tween(durationMillis = animationDuration),
        label = "navigation-surface"
    )
    val dispatch: (SimulatorEvent) -> Unit = { event -> state = SimulatorReducer.reduce(state, event) }

    Scaffold(bottomBar = {
        NavigationBar(containerColor = activeColor) {
            NavigationBarItem(
                selected = destination == LogosDestination.Control,
                onClick = { destination = LogosDestination.Control },
                icon = { Icon(Icons.Rounded.Tune, contentDescription = "Control tab") },
                label = { Text("Control") }
            )
            NavigationBarItem(
                selected = destination == LogosDestination.Lighting,
                onClick = { destination = LogosDestination.Lighting },
                icon = { Icon(Icons.Rounded.Lightbulb, contentDescription = "Lighting tab") },
                label = { Text("Lighting") }
            )
        }
    }) { padding ->
        when (destination) {
            LogosDestination.Control -> ControlScreen(state, dispatch, Modifier.padding(padding))
            LogosDestination.Lighting -> LightingScreen(state, dispatch, Modifier.padding(padding))
        }
    }
}
