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

/**
 * Test scenario:
 * Search case insensitively and keep the original total.
 */
class SearchItemsTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun searchItemsTest() {
        PackingScreen {
            passportButton.click()
            addToBag("Camera")
            showSearch.click()
            search.replaceText("CAM")
            packItem.hasText("Camera")
            progressLabel.hasText("0 of 2 packed")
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
