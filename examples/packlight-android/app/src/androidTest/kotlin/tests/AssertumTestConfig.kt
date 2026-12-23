package tests

import com.atiurin.ultron.core.config.UltronConfig
import com.atiurin.ultron.core.compose.config.UltronComposeConfig

fun UltronComposeConfig.configureAssertum() {
    applyRecommended()
    params.useUnmergedTree = true
    params.operationTimeoutMs = 10000
    UltronConfig.apply { operationTimeoutMs = 10000 }
}