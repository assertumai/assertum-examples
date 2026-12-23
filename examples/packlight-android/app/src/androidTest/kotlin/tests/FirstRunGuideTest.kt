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
import ui.screens.GuideScreen
import ui.screens.PackingScreen

/**
 * Test scenario:
 * Read all three onboarding pages and finish.
 */
class FirstRunGuideTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun firstRunGuideTest() {
        PackingScreen {
            guide.click()
        }
        GuideScreen {
            guideHeading.hasText("Add your essentials")
            confirmButton.click()
            guideHeading.hasText("Find what is left")
            confirmButton.click()
            guideHeading.hasText("Plan another trip")
            confirmButton.click()
        }
        PackingScreen {
            addItem.isDisplayed()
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
