package tests

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.PositionAssertions.isCompletelyAbove
import androidx.test.espresso.matcher.ViewMatchers.withText

import ai.assertum.examples.packlight.MainActivity
import com.atiurin.ultron.core.compose.config.UltronComposeConfig
import com.atiurin.ultron.core.compose.createUltronComposeRule
import com.atiurin.ultron.extensions.click
import com.atiurin.ultron.extensions.isDisplayed
import org.junit.BeforeClass
import org.junit.Rule
import org.junit.Test
import ui.screens.PackingScreen
import ui.screens.SettingsScreen
import ui.screens.TripsScreen

/**
 * Test scenario:
 * Sort by name and check the first visible item.
 */
class AlphabeticalOrderTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun alphabeticalOrderTest() {
        PackingScreen {
            keysButton.click()
            addToBag("Charger")
            trips.click()
        }
        TripsScreen {
            settings.click()
        }
        SettingsScreen {
            sort.click()
            back.click()
        }
        TripsScreen {
            back.click()
        }
        PackingScreen {
            editChargerButton.isDisplayed()
        }
        // Both rows are visible in either order. Check their relative position.
        onView(withText("Charger")).check(isCompletelyAbove(withText("Keys")))
    }

    companion object {
        @JvmStatic
        @BeforeClass
        fun configUltron() {
            UltronComposeConfig.configureAssertum()
        }
    }
}
