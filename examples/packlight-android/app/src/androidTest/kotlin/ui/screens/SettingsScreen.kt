package ui.screens

import ai.assertum.examples.packlight.R
import androidx.test.espresso.matcher.ViewMatchers.*
import com.atiurin.ultron.page.Screen

object SettingsScreen : Screen<SettingsScreen>() {
    // <assertum-generated>
    val back = withId(R.id.back)
    val title = withId(R.id.title)
    val sort = withId(R.id.sort)
    val night = withId(R.id.night)
    val russian = withId(R.id.russian)
    val howPackButton = withText("How to pack")
    // </assertum-generated>
}
