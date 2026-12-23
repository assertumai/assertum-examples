package ui.screens

import ai.assertum.examples.packlight.R
import androidx.test.espresso.matcher.ViewMatchers.*
import com.atiurin.ultron.extensions.click
import com.atiurin.ultron.extensions.replaceText
import com.atiurin.ultron.page.Screen

object PackingScreen : Screen<PackingScreen>() {
    // <assertum-generated>
    val progressLabel = withId(R.id.progress_label)
    val itemName = withId(R.id.item_name)
    val addItem = withId(R.id.add_item)
    val packItem = withId(R.id.pack_item)
    val allPackedSafeTravels = withText("All packed. Safe travels!")

    fun addToBag(name: String) {
        itemName.replaceText(name)
        addItem.click()
    }
    // </assertum-generated>
}