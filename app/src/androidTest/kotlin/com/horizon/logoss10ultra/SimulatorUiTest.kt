package com.horizon.logoss10ultra

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import org.junit.Rule
import org.junit.Test
import com.horizon.logoss10ultra.ui.theme.LogosTheme

class SimulatorUiTest {
    @get:Rule val compose = createComposeRule()

    @Test fun controlScreenShowsSimulatedTelemetryAndInterlock() {
        compose.setContent { LogosTheme { LogosS10App() } }
        compose.onNodeWithText("LOCAL SIMULATOR · OFFLINE").assertIsDisplayed()
        compose.onNodeWithContentDescription("Peltier switch").performScrollTo().assertIsEnabled().performClick()
        compose.onNodeWithContentDescription("Pump switch").performScrollTo().assertIsNotEnabled()
        compose.onNodeWithContentDescription("Fan switch").performScrollTo().assertIsNotEnabled()
        compose.onNodeWithText("1.8-INCH DISPLAY PREVIEW · READ ONLY").performScrollTo().assertIsDisplayed()
        compose.onNodeWithText("Temperature").performScrollTo().assertIsDisplayed()
        compose.onNodeWithText("Power").performScrollTo().assertIsDisplayed()
    }

    @Test fun navigationExposesOnlyControlAndLightingAndLightingMirrorsState() {
        compose.setContent { LogosTheme { LogosS10App() } }
        compose.onNodeWithText("Control").assertIsDisplayed()
        compose.onNodeWithText("Lighting").performClick()
        compose.onNodeWithText("RGB CONTROLS · SIM ONLY · OFFLINE").assertIsDisplayed()
        compose.onNodeWithText("1.8-INCH DISPLAY PREVIEW · READ ONLY").performScrollTo().assertIsDisplayed()
        compose.onNodeWithText("RGB state").performScrollTo().assertIsDisplayed()
    }
}
