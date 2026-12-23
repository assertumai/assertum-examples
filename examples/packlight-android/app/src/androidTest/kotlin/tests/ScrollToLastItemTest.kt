package tests

import ai.assertum.examples.packlight.MainActivity
import androidx.test.platform.app.InstrumentationRegistry
import com.atiurin.ultron.core.compose.config.UltronComposeConfig
import com.atiurin.ultron.core.compose.createUltronComposeRule
import com.atiurin.ultron.extensions.click
import com.atiurin.ultron.extensions.isChecked
import com.atiurin.ultron.extensions.isDisplayed
import com.atiurin.ultron.extensions.replaceText
import com.atiurin.ultron.extensions.swipeUp
import org.junit.BeforeClass
import org.junit.Rule
import org.junit.Test
import ui.screens.PackingScreen
import ui.screens.TripEditor
import ui.screens.TripsScreen

/**
 * Test scenario:
 * Scroll to the compass at the end of the hiking checklist and pack it.
 */
class ScrollToLastItemTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun scrollToLastItemTest() {
        PackingScreen {
            trips.click()
        }
        TripsScreen {
            newTrip.click()
        }
        TripEditor {
            tripName.replaceText("Lisbon")
            hikingRadioButton.click()
            confirmButton.click()
        }
        PackingScreen {
            pageScroll.swipeUp()
            // The edge stretch can still intercept a tap after the last row becomes visible.
            InstrumentationRegistry.getInstrumentation().uiAutomation.waitForIdle(1000, 5000)
            compassCheckbox.isDisplayed()
            compassCheckbox.click()
            compassCheckbox.isChecked()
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