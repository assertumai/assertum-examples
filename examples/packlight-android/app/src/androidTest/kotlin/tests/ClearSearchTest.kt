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

/**
 * Test scenario:
 * Clear an empty search result to see the original item.
 */
class ClearSearchTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun clearSearchTest() {
        PackingScreen {
            passportButton.click()
            showSearch.click()
            search.replaceText("Socks")
            emptyResult.isDisplayed()
            clearFilters.click()
            packItem.hasText("Passport")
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
