package tests

import ai.assertum.examples.packlight.MainActivity
import com.atiurin.ultron.core.compose.config.UltronComposeConfig
import com.atiurin.ultron.core.compose.createUltronComposeRule
import com.atiurin.ultron.extensions.click
import com.atiurin.ultron.extensions.hasText
import com.atiurin.ultron.extensions.replaceText
import org.junit.BeforeClass
import org.junit.Rule
import org.junit.Test
import ui.screens.PackingScreen
import ui.screens.StatisticsScreen
import ui.screens.TripEditor
import ui.screens.TripsScreen

/**
 * Test scenario:
 * Cancel a trip draft and verify that the total stays at one.
 */
class CancelTripCreationTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun cancelTripCreationTest() {
        PackingScreen {
            trips.click()
        }
        TripsScreen {
            newTrip.click()
        }
        TripEditor {
            tripName.replaceText("Lisbon")
            cancelButton.click()
        }
        TripsScreen {
            tripStats.click()
        }
        StatisticsScreen {
            total.hasText("1")
        }
    }

    companion object {
        @JvmStatic
        @BeforeClass
        fun configUltron() {
            UltronComposeConfig.configureAssertum()
        }
    }
}
