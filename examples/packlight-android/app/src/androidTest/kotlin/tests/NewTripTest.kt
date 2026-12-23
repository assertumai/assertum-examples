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
import ui.screens.TripEditor
import ui.screens.TripsScreen

/**
 * Test scenario:
 * Create a blank trip and check its title and count.
 */
class NewTripTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun newTripTest() {
        PackingScreen {
            trips.click()
        }
        TripsScreen {
            newTrip.click()
        }
        TripEditor {
            tripName.replaceText("Lisbon")
            confirmButton.click()
        }
        PackingScreen {
            tripTitle.hasText("Lisbon")
            progressLabel.hasText("0 of 0 packed")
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
