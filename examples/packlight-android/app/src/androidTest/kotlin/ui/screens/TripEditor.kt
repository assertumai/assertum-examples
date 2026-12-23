package ui.screens

import ai.assertum.examples.packlight.R
import androidx.test.espresso.matcher.ViewMatchers.*
import com.atiurin.ultron.page.Screen

object TripEditor : Screen<TripEditor>() {
    // <assertum-generated>
    val tripName = withId(R.id.trip_name)
    val start = withText("Start with")
    val emptyListRadioButton = withText("Empty list")
    val beachRadioButton = withText("Beach")
    val businessRadioButton = withText("Business")
    val hikingRadioButton = withText("Hiking")
    val cancelButton = withId(android.R.id.button2)
    val confirmButton = withId(android.R.id.button1)
    val deleteButton = withId(android.R.id.button3)
    // </assertum-generated>
}
