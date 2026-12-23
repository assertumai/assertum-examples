package ui.screens

import ai.assertum.examples.packlight.R
import androidx.test.espresso.matcher.ViewMatchers.*
import com.atiurin.ultron.page.Screen

object GuideScreen : Screen<GuideScreen>() {
    // <assertum-generated>
    val guideHeading = withId(R.id.guide_heading)
    val confirmButton = withId(android.R.id.button1)
    // </assertum-generated>
}
