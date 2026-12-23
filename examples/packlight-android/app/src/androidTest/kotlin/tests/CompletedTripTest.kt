package tests

import ai.assertum.examples.packlight.MainActivity
import com.atiurin.ultron.core.compose.config.UltronComposeConfig
import com.atiurin.ultron.core.compose.createUltronComposeRule
import com.atiurin.ultron.extensions.click
import com.atiurin.ultron.extensions.hasText
import org.junit.BeforeClass
import org.junit.Rule
import org.junit.Test
import ui.screens.PackingScreen
import ui.screens.StatisticsScreen
import ui.screens.TripsScreen

/**
 * Test scenario:
 * One completed list contributes to both trip and item totals.
 */
class CompletedTripTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun completedTripTest() {
        PackingScreen {
            passportButton.click()
            packItem.click()
            trips.click()
        }
        TripsScreen {
            tripStats.click()
        }
        StatisticsScreen {
            completed.hasText("1")
            packed.hasText("1")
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
