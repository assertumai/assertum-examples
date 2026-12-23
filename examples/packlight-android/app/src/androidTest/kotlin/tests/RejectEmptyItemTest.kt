package tests

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.hasErrorText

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
 * Empty or whitespace-only input keeps the list empty and suggestions visible.
 */
class RejectEmptyItemTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun rejectEmptyItemTest() {
        PackingScreen {
            addItem.click()
            progressLabel.hasText("0 of 0 packed")
            startEssentials.isDisplayed()
            onView(itemName).check(matches(hasErrorText("Enter an item")))

            // CLI argument parsing trims whitespace. Pass it directly to the recorded step.
            addToBag("   ")
            itemName.hasText("   ")
            progressLabel.hasText("0 of 0 packed")
            onView(itemName).check(matches(hasErrorText("Enter an item")))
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
