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
 * Rename the initial trip and check the banner.
 */
class RenameTripTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun renameTripTest() {
        PackingScreen {
            trips.click()
        }
        TripsScreen {
            editMyTripButton.click()
        }
        TripEditor {
            tripName.replaceText("Oslo")
            confirmButton.click()
        }
        TripsScreen {
            back.click()
        }
        PackingScreen {
            tripTitle.hasText("Oslo")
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
