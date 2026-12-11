package com.horizon.logoss10ultra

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
import com.horizon.logoss10ultra.domain.SimulatorReducer
import com.horizon.logoss10ultra.domain.model.SimulatorEvent
import com.horizon.logoss10ultra.domain.model.SimulatorState
import com.horizon.logoss10ultra.ui.screens.ControlScreen
import com.horizon.logoss10ultra.ui.screens.LightingScreen

enum class LogosDestination { Control, Lighting }

@Composable
fun LogosS10App() {
    var state by remember { mutableStateOf(SimulatorState()) }
    var destination by remember { mutableStateOf(LogosDestination.Control) }
    val dispatch: (SimulatorEvent) -> Unit = { event ->
        state = SimulatorReducer.reduce(state, event)
    }
    Scaffold(bottomBar = {
        NavigationBar {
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
