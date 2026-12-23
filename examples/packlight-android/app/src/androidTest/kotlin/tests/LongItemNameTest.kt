package tests

import ai.assertum.examples.packlight.MainActivity
import com.atiurin.ultron.core.compose.config.UltronComposeConfig
import com.atiurin.ultron.core.compose.createUltronComposeRule
import com.atiurin.ultron.extensions.hasText
import com.atiurin.ultron.extensions.replaceText
import org.junit.BeforeClass
import org.junit.Rule
import org.junit.Test
import ui.screens.PackingScreen

/**
 * Test scenario:
 * The field limits an item name to eighty characters.
 */
class LongItemNameTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun longItemNameTest() {
        PackingScreen {
            itemName.replaceText("Lightweight cotton shirt for the evening and a spare pair of socks for the flight home")
            itemName.hasText("Lightweight cotton shirt for the evening and a spare pair of socks for the fligh")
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
