package tests

import ai.assertum.examples.packlight.MainActivity
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions
import androidx.test.espresso.matcher.RootMatchers.isPlatformPopup
import com.atiurin.ultron.core.compose.config.UltronComposeConfig
import com.atiurin.ultron.core.compose.createUltronComposeRule
import com.atiurin.ultron.extensions.click
import com.atiurin.ultron.extensions.isDisplayed
import org.junit.BeforeClass
import org.junit.Rule
import org.junit.Test
import ui.screens.PackingScreen

/**
 * Test scenario:
 * Assign a document category to a passport.
 */
class ItemCategoryTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    fun itemCategoryTest() {
        PackingScreen {
            passportButton.click()
            editPassportButton.click()
            category.click()
            // The spinner popup is a separate window above the edit dialog.
            onView(documentsOption).inRoot(isPlatformPopup()).perform(ViewActions.click())
            confirmButton.click()
            documents.isDisplayed()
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
