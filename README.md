# Assertum Examples

Explore how to record actions in a working app, turn them into reusable Kotlin steps, and replay the resulting UI tests with Assertum. Each example includes its own app, configuration and tests.

## Android · [Packlight](examples/packlight-android/)

Start with a trip template, sort and search your packing list, then see how many trips are ready. Packlight runs offline and needs no account or backend.

<p>
  <img src="examples/packlight-android/docs/start.png" width="240" alt="Packlight with an empty list and three suggested items">
  <img src="examples/packlight-android/docs/beach.png" width="240" alt="Beach checklist with a passport and swimwear">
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

Try a second example with [NewTripTest](examples/packlight-android/app/src/androidTest/kotlin/tests/NewTripTest.kt). It opens the trip library, enters a destination in a dialog and checks that the new list is empty. Follow the generated calls across [screen objects](examples/packlight-android/app/src/androidTest/kotlin/ui/screens/) or [run the entire suite](examples/packlight-android/README.md#run-the-suite) on an emulator.

[Run the app and record a test](examples/packlight-android/README.md) · [Inspect the screen object](examples/packlight-android/app/src/androidTest/kotlin/ui/screens/PackingScreen.kt) · [Explore the configuration](examples/packlight-android/assertum.json)
