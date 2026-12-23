package tests

import ai.assertum.examples.packlight.MainActivity
import com.atiurin.ultron.core.compose.config.UltronComposeConfig
import com.atiurin.ultron.core.compose.createUltronComposeRule
import com.atiurin.ultron.extensions.click
import com.atiurin.ultron.extensions.isChecked
import org.junit.BeforeClass
import org.junit.Rule
import org.junit.Test
import ui.screens.PackingScreen
import ui.screens.SettingsScreen
import ui.screens.TripsScreen

/**
 * Test scenario:
 * Enable dark mode and verify it after revisiting settings.
 */
class DarkThemeTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun darkThemeTest() {
        PackingScreen {
            trips.click()
        }
        TripsScreen {
            settings.click()
        }
        SettingsScreen {
            night.click()
            back.click()
        }
        TripsScreen {
            settings.click()
        }
        SettingsScreen {
            night.isChecked()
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
