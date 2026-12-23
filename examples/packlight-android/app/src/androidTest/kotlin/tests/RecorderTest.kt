package tests
import ai.assertum.examples.packlight.MainActivity
import ai.assertum.recorderclient.annotation.RecorderTest
import ai.assertum.recorderclient.runRecorder
import com.atiurin.ultron.core.compose.config.UltronComposeConfig
import com.atiurin.ultron.core.compose.createUltronComposeRule
import org.junit.BeforeClass
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

class RecorderTest {
    @get:Rule
    val composeRule = createUltronComposeRule<MainActivity>()

    @Test
    @RecorderTest
    fun startAssertum() {
        runRecorder()
    }

    companion object {
        @JvmStatic
        @BeforeClass
        fun configUltron() {
            UltronComposeConfig.applyRecommended()
        }
    }
}
