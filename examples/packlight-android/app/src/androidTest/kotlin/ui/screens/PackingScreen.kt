package ui.screens

import ai.assertum.examples.packlight.R
import androidx.test.espresso.matcher.ViewMatchers.*
import com.atiurin.ultron.extensions.click
import com.atiurin.ultron.extensions.replaceText
import com.atiurin.ultron.page.Screen
import org.hamcrest.Matchers.allOf

object PackingScreen : Screen<PackingScreen>() {
    // <assertum-generated>
    val progressLabel = withId(R.id.progress_label)
    val itemName = withId(R.id.item_name)
    val addItem = withId(R.id.add_item)
    val packItem = withId(R.id.pack_item)
    val allPackedSafeTravels = withText("All packed. Safe travels!")
    val passportButton = withText("Passport")
    val editPassportButton = withContentDescription("Edit Passport")
    val deleteButton = withId(android.R.id.button3)
    val resetList = withId(R.id.reset_list)
    val resetButton = withId(android.R.id.button1)
    val cancelButton = withId(android.R.id.button2)
    val passportEdittext = allOf(withText("Passport"), isDescendantOfA(withId(android.R.id.custom)))
    val startEssentials = withText("Start with the essentials")
    val packItem2 = allOf(withId(R.id.pack_item), withText("Camera"))
    val remaining = withId(R.id.remaining_only)

    fun addToBag(name: String) {
        itemName.replaceText(name)
        addItem.click()
    }
    // </assertum-generated>
}