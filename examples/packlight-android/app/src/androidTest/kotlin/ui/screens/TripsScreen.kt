package ui.screens

import ai.assertum.examples.packlight.R
import androidx.test.espresso.matcher.ViewMatchers.*
import com.atiurin.ultron.page.Screen

object TripsScreen : Screen<TripsScreen>() {
    // <assertum-generated>
    val back = withId(R.id.back)
    val title = withId(R.id.title)
    val newTrip = withId(R.id.new_trip)
    val tripStats = withId(R.id.trip_stats)
    val settings = withId(R.id.settings)
    val myTrip = withContentDescription("My trip")
    val emptyProgress = withText("0 of 0 packed")
    val editMyTripButton = withContentDescription("Edit My trip")
    val editLisbonButton = withContentDescription("Edit Lisbon")
    // </assertum-generated>
}
