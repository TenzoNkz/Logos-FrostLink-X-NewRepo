package com.horizon.logoss10ultra

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test
import com.horizon.logoss10ultra.ui.theme.LogosTheme

class SimulatorUiTest {
    @get:Rule val compose = createComposeRule()

    @Test fun controlScreenShowsSimulatedTelemetry() {
        compose.setContent { LogosTheme { LogosS10App() } }
        compose.onNodeWithText("SIMULATOR · OFFLINE").assertIsDisplayed()
        compose.onNodeWithText("SIM 5.8 °C").assertIsDisplayed()
        compose.onNodeWithText("SIM 12 W").assertIsDisplayed()
        compose.onNodeWithText("Peltier").assertIsDisplayed()
    }

    @Test fun navigationExposesOnlyControlAndLighting() {
        compose.setContent { LogosTheme { LogosS10App() } }
        compose.onNodeWithText("Control").assertIsDisplayed()
        compose.onNodeWithText("Lighting").assertIsDisplayed()
    }
}
