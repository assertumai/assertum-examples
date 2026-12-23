plugins {
    id("com.android.application") version "9.5.3"
}

android {
    namespace = "ai.assertum.examples.packlight"
    compileSdk = 36

    defaultConfig {
        applicationId = "ai.assertum.examples.packlight"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        testInstrumentationRunnerArguments["listener"] = "tests.EmptyBagListener"
    }
}

dependencies {
    testImplementation("junit:junit:4.13.2")
    implementation("androidx.activity:activity:1.12.0")
    androidTestImplementation("androidx.test:runner:1.7.0")
    androidTestImplementation("ai.assertum:recorderclient:0.0.15")
}
