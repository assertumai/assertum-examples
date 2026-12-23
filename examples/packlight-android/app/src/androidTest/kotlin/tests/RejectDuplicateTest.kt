package tests

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.hasErrorText

import ai.assertum.examples.packlight.MainActivity
import com.atiurin.ultron.core.compose.config.UltronComposeConfig
import com.atiurin.ultron.core.compose.createUltronComposeRule
import com.atiurin.ultron.extensions.hasText
import org.junit.BeforeClass
import org.junit.Rule
import org.junit.Test
import ui.screens.PackingScreen

/**
 * Test scenario:
 * Adding charger twice with different casing keeps one item and preserves the rejected input.
 */
class RejectDuplicateTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun rejectDuplicateTest() {
        PackingScreen {
            addToBag("Charger")
            addToBag("charger")
            progressLabel.hasText("0 of 1 packed")
            packItem.hasText("Charger")
            itemName.hasText("charger")
            onView(itemName).check(matches(hasErrorText("Already on the list")))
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
