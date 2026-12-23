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
import ui.screens.SettingsScreen
import ui.screens.TripsScreen

/**
 * Test scenario:
 * Change the interface language and verify translated settings.
 */
class LanguageTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun languageTest() {
        PackingScreen {
            trips.click()
        }
        TripsScreen {
            settings.click()
        }
        SettingsScreen {
            russian.click()
            title.hasText("Настройки")
            sort.hasText("По алфавиту")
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
