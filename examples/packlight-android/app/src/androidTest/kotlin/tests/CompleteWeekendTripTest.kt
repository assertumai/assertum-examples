package tests

import ai.assertum.examples.packlight.MainActivity
import com.atiurin.ultron.core.compose.config.UltronComposeConfig
import com.atiurin.ultron.core.compose.createUltronComposeRule
import com.atiurin.ultron.extensions.click
import com.atiurin.ultron.extensions.hasText
import com.atiurin.ultron.extensions.isDisplayed
import org.junit.BeforeClass
import org.junit.Rule
import org.junit.Test
import ui.screens.PackingScreen

/**
 * Test scenario:
 * Pack everything, reset the list, and start again.
 */
class CompleteWeekendTripTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun completeWeekendTripTest() {
        PackingScreen {
            passportButton.click()
            packItem.click()
            addToBag("Camera")
            cameraCheckbox.click()
            progressLabel.hasText("2 of 2 packed")
            allPackedSafeTravels.isDisplayed()
            resetList.click()
            confirmButton.click()
            progressLabel.hasText("0 of 2 packed")
            cameraCheckbox.click()
            progressLabel.hasText("1 of 2 packed")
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