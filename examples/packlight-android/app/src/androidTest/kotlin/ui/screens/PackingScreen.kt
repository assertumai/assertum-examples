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
    val confirmButton = withId(android.R.id.button1)
    val cancelButton = withId(android.R.id.button2)
    val editName = withId(R.id.edit_name)
    val startEssentials = withText("Start with the essentials")
    val cameraCheckbox = allOf(withId(R.id.pack_item), withText("Camera"))
    val remaining = withId(R.id.remaining_only)
    val editDialogTitle = withText("Edit item")
    val trips = withId(R.id.trips)
    val tripTitle = withId(R.id.trip_title)
    val editLaptopButton = withContentDescription("Edit Laptop")
    val editWaterButton = withContentDescription("Edit Water")
    val guide = withId(R.id.guide)
    val showSearch = withId(R.id.show_search)
    val search = withId(R.id.search)
    val emptyResult = withId(R.id.empty_result)
    val clearFilters = withId(R.id.clear_filters)
    val category = withId(R.id.category)
    val documentsOption = allOf(withId(android.R.id.text1), withText("Documents"))
    val documents = withText("Documents")
    val keysButton = withText("Keys")
    val editChargerButton = withContentDescription("Edit Charger")
    val compassCheckbox = allOf(withId(R.id.pack_item), withText("Compass"))
    val pageScroll = withId(R.id.page_scroll)

    fun addToBag(name: String) {
        itemName.replaceText(name)
        addItem.click()
    }
    // </assertum-generated>
}
