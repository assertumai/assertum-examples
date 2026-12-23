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
 * Rename a packed item without losing progress.
 */
class RenameItemTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun renameItemTest() {
        PackingScreen {
            passportButton.click()
            packItem.click()
            editPassportButton.click()
            passportEdittext.replaceText("Travel ID")
            resetButton.click()
            packItem.hasText("Travel ID")
            progressLabel.hasText("1 of 1 packed")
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