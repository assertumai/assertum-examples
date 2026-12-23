package tests

import androidx.test.platform.app.InstrumentationRegistry
import org.junit.runner.Description
import org.junit.runner.notification.RunListener

/** Reset before activity launch, including when Gradle reuses an installed debug APK. */
class EmptyBagListener : RunListener() {
    override fun testStarted(description: Description) {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        context.deleteSharedPreferences("packing")
    }
}
