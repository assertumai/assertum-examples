package tests

import ai.assertum.examples.packlight.MainActivity
import com.atiurin.ultron.core.compose.config.UltronComposeConfig
import com.atiurin.ultron.core.compose.createUltronComposeRule
import com.atiurin.ultron.extensions.click
import com.atiurin.ultron.extensions.hasText
import com.atiurin.ultron.extensions.isDisplayed
import com.atiurin.ultron.extensions.replaceText
import org.junit.BeforeClass
import org.junit.Rule
import org.junit.Test
import ui.screens.PackingScreen
import ui.screens.TripEditor
import ui.screens.TripsScreen

/**
 * Test scenario:
 * Create a business trip and verify its laptop.
 */
class WorkTemplateTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun workTemplateTest() {
        PackingScreen {
            trips.click()
        }
        TripsScreen {
            newTrip.click()
        }
        TripEditor {
            tripName.replaceText("Lisbon")
            businessRadioButton.click()
            confirmButton.click()
        }
        PackingScreen {
            progressLabel.hasText("0 of 4 packed")
            editLaptopButton.isDisplayed()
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
