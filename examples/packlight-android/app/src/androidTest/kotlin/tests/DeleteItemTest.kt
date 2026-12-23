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

/**
 * Test scenario:
 * Deleting a packed item adjusts the total and leaves the other row.
 */
class DeleteItemTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun deleteItemTest() {
        PackingScreen {
            passportButton.click()
            packItem.click()
            addToBag("Camera")
            editPassportButton.click()
            deleteButton.click()
            progressLabel.hasText("0 of 1 packed")
            packItem.hasText("Camera")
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
