package tests

import ai.assertum.examples.packlight.MainActivity
import com.atiurin.ultron.core.compose.config.UltronComposeConfig
import com.atiurin.ultron.core.compose.createUltronComposeRule
import com.atiurin.ultron.extensions.click
import com.atiurin.ultron.extensions.isDisplayed
import com.atiurin.ultron.extensions.replaceText
import org.junit.BeforeClass
import org.junit.Rule
import org.junit.Test
import ui.screens.PackingScreen

/**
 * Test scenario:
 * A conflicting rename leaves the editor open.
 */
class RejectDuplicateRenameTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun rejectDuplicateRenameTest() {
        PackingScreen {
            passportButton.click()
            addToBag("Camera")
            editPassportButton.click()
            editName.replaceText("camera")
            confirmButton.click()
            alerttitle.isDisplayed()
            cancelButton.click()
            editPassportButton.isDisplayed()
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