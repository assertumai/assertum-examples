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
 * Delete the active trip after confirmation and check the remaining count.
 */
class DeleteTripTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun deleteTripTest() {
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
            trips.click()
        }
        TripsScreen {
            editLisbonButton.click()
        }
        TripEditor {
            deleteButton.click()
            confirmButton.click()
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
