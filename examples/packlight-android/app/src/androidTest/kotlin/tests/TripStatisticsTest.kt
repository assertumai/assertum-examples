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
 * An empty trip does not count as complete.
 */
class TripStatisticsTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun tripStatisticsTest() {
        PackingScreen {
            trips.click()
        }
        TripsScreen {
            tripStats.click()
        }
        StatisticsScreen {
            total.hasText("1")
            completed.hasText("0")
            packed.hasText("0")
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
