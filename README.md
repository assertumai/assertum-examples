# Assertum Examples

Explore how to record actions in a working app, turn them into reusable Kotlin steps, and replay the resulting UI tests with Assertum. Each example includes its own app, configuration and tests.

## Android · [Packlight](examples/packlight-android/)

Build a packing list, check off your passport and see when you're ready to leave. Packlight runs offline and needs no account or backend.

<p>
  <img src="examples/packlight-android/docs/start.png" width="240" alt="Packlight with an empty list and three suggested items">
  <img src="examples/packlight-android/docs/complete.png" width="240" alt="Passport checked off and the trip ready">
</p>

The first [recorded test](examples/packlight-android/app/src/androidTest/kotlin/tests/PackPassportTest.kt) reads like the steps you take on the phone.

```kotlin
PackingScreen {
    addToBag("Passport")
    progressLabel.hasText("0 of 1 packed")
    packItem.click()
    progressLabel.hasText("1 of 1 packed")
    allPackedSafeTravels.isDisplayed()
}
```

[Run the app and record a test](examples/packlight-android/README.md) · [Inspect the screen object](examples/packlight-android/app/src/androidTest/kotlin/ui/screens/PackingScreen.kt) · [Explore the configuration](examples/packlight-android/assertum.json)
