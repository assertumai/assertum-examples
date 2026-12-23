package ui.screens

import ai.assertum.examples.packlight.R
import androidx.test.espresso.matcher.ViewMatchers.*
import com.atiurin.ultron.page.Screen

object StatisticsScreen : Screen<StatisticsScreen>() {
    // <assertum-generated>
    val back = withId(R.id.back)
    val title = withId(R.id.title)
    val totalTrips = withText("Total trips")
    val total = withId(R.id.total)
    val tripsCompleted = withText("Trips completed")
    val completed = withId(R.id.completed)
    val itemsPacked = withText("Items packed")
    val packed = withId(R.id.packed)
    // </assertum-generated>
}
