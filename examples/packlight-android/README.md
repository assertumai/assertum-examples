# Packlight for Android

Packlight keeps a packing list for each trip on your device. Add a passport, check it off, then open **Trips** to start a second list. Switching back restores the original list and its progress. A trip counts as complete when it has at least one item and every item is packed.

<p>
  <img src="docs/start.png" width="210" alt="Packing list and quick suggestions">
  <img src="docs/editor.png" width="210" alt="Create a trip from a template">
  <img src="docs/beach.png" width="210" alt="Beach checklist with categories">
</p>

- **Trips → New trip** creates an empty list or a copy of the Beach, Business or Hiking template. Use **Edit** beside a trip to rename or delete it. You always have at least one list.
- **Edit** beside an item changes its name or category. **Find** combines a search term with a category. **Unpacked only** hides items that are ready. The counter always covers the entire trip.
- **Reset** asks before removing checkmarks. It preserves the list. **Trips → Trip statistics** counts completed lists and packed items across trips.
- **Trips → Settings** switches the theme, language and sort order. The first-run guide is optional and can be reopened in Settings.

## Start the app

Open this directory in Android Studio or use the commands below from the repository root. The example was tested with JDK 25, Android SDK Platform 36, a running API 37 emulator and Assertum CLI 0.0.15. The app supports API 26 and up. Set `ANDROID_HOME` to your SDK directory and put its `platform-tools` on your PATH. The wrapper downloads Gradle and the first build fetches dependencies.

```sh
cd examples/packlight-android
adb devices
./gradlew :app:installDebug
adb shell am start -n ai.assertum.examples.packlight/.MainActivity
```

Run the rest of the commands from this directory. The Gradle commands work without signing into Assertum.

## Replay the recordings

Use a disposable emulator. **Recording and replay clear Packlight data.** The app itself keeps the list between normal launches.

Install Assertum Studio with its CLI and host. Check the installation, sign in if needed and start the project host. Skip the restart if a recording session is in progress.

```sh
assertum doctor env
assertum auth status
# If signed out, run assertum auth login
assertum host restart
assertum device list
assertum test list
assertum test run PackPassportTest
assertum test run RejectDuplicateTest
```

If several devices are connected, use `assertum device select <id>` before recording and pass `--device <id>` to each test run.

## Run the suite

**Full test run** · 2 min 28 sec · [Download MP4 (6 MB)](https://raw.githubusercontent.com/assertumai/assertum-examples/master/examples/packlight-android/docs/packlight-tests.mp4)

https://github.com/user-attachments/assets/57675e8c-d79d-47a5-9de8-cebcdbc19324

All 46 tests passed on [revision c60e45a](https://github.com/assertumai/assertum-examples/commit/c60e45aa705b88e56209e83e56d5b4f6cb6b9a3f). We captured the Android 17 emulator with `adb shell screenrecord` and matched each scenario to AndroidJUnitRunner timestamps. The silent video slows the UI footage to two-thirds speed, trims transitions between tests and holds the results for readability. Model and storage tests appear as report summaries.

| Time | What to watch |
| --- | --- |
| 0:00 | Nine JVM model tests |
| 0:06 | All 34 UI scenarios in execution order |
| 1:24 | Pack a passport and check the completion message |
| 1:53 | Swipe to the last item in the hiking list |
| 2:19 | Three Android storage tests |
| 2:23 | Combined results |

Stop the recorder first if it is active. The script below builds both APKs, runs JVM tests and lint, installs on one device, and runs all saved UI tests followed by the storage checks. Set `ANDROID_SERIAL` to a device ID from `adb devices` if several are connected.

```sh
./scripts/check.sh
```

[check.sh](scripts/check.sh) selects the classes in [tests](app/src/androidTest/kotlin/tests/) and skips [RecorderTest](app/src/androidTest/kotlin/tests/RecorderTest.kt), which waits for a recording session. Each saved class contains one scenario. The script checks the reported count so a skipped class cannot silently pass. See `app/build/reports/packlight.txt` and `app/build/reports/storage.txt`.

For the standard Android HTML report on a single emulator, run the Gradle task with the recorder excluded.

```sh
./gradlew :app:connectedDebugAndroidTest \
  -Pandroid.testInstrumentationRunnerArguments.notClass=tests.RecorderTest
```

Open `app/build/reports/androidTests/connected/debug/index.html` for the report. The generated tests can run without the Assertum host.

## What to explore

The suite includes 34 recorded UI scenarios, 9 model tests and 3 device storage tests. For a live walkthrough, start with the passport, then create a hiking trip and scroll to the compass.

| Start with | What to look for |
| --- | --- |
| [PackPassportTest](app/src/androidTest/kotlin/tests/PackPassportTest.kt) | The generated `addToBag(name)` step combines typing and tapping Add. |
| [PackMultipleItemsTest](app/src/androidTest/kotlin/tests/PackMultipleItemsTest.kt) | Two rows share the same ID. The camera matcher combines the row ID with its text. |
| [RejectDuplicateRenameTest](app/src/androidTest/kotlin/tests/RejectDuplicateRenameTest.kt) | A conflicting edit leaves the dialog open. Cancelling leaves the original name in place. |
| [FilterUnpackedTest](app/src/androidTest/kotlin/tests/FilterUnpackedTest.kt) | Hiding a packed passport leaves only the camera visible while the total stays at two. |
| [NewTripTest](app/src/androidTest/kotlin/tests/NewTripTest.kt) | The scenario passes from PackingScreen through TripsScreen and TripEditor and back to the new list. |
| [CompletedTripTest](app/src/androidTest/kotlin/tests/CompletedTripTest.kt) | The final assertions belong to StatisticsScreen and reflect the earlier packing actions. |
| [ScrollToLastItemTest](app/src/androidTest/kotlin/tests/ScrollToLastItemTest.kt) | A swipe on the page reveals the compass. The test checks its visibility before tapping it and verifies its checked state. |
| [CompleteWeekendTripTest](app/src/androidTest/kotlin/tests/CompleteWeekendTripTest.kt) | Pack two items, confirm completion, reset both and start packing again. |

### Changes after recording

The recordings provide the actions, assertions and screen objects. The checked-in Kotlin also includes reviewed edits. Dialog buttons with a shared Android ID use the name `confirmButton`. Selectors for the item editor and the camera row identify the intended field or row. [AlphabeticalOrderTest](app/src/androidTest/kotlin/tests/AlphabeticalOrderTest.kt) adds an Espresso position assertion to verify the order of two visible rows. [ItemCategoryTest](app/src/androidTest/kotlin/tests/ItemCategoryTest.kt) targets the spinner popup explicitly because it sits above a dialog. [DeleteLastItemTest](app/src/androidTest/kotlin/tests/DeleteLastItemTest.kt) restores the Edit action lost when the recorder disconnected. [ScrollToLastItemTest](app/src/androidTest/kotlin/tests/ScrollToLastItemTest.kt) waits for Android UI events to settle after a swipe so the first tap reaches the checkbox. The validation tests check Android error messages. [RejectEmptyItemTest](app/src/androidTest/kotlin/tests/RejectEmptyItemTest.kt) calls the recorded step with three literal spaces in Kotlin because the CLI treats a whitespace-only argument as missing.

The [Kotlin model tests](app/src/test/kotlin/ai/assertum/examples/packlight/) exercise naming, filtering, sorting and template isolation. [TripStorageTest](app/src/androidTest/kotlin/storage/TripStorageTest.kt) uses the Android preferences and JSON implementations to verify reloads, settings and upgrades from the single-list app.

## Record your own scenario

Try adding a jacket. The [screen object](app/src/androidTest/kotlin/ui/screens/PackingScreen.kt) already contains the reusable step.

```sh
assertum session start --wait --timeout 120s
assertum screen select --name PackingScreen
assertum step run addToBag --arg name=Jacket
assertum tree find --text progress_label
```

Copy the current UID of the TextView with id `progress_label`. Replace `<uid>` below. UIDs can change after any interaction. The saved test uses a resource ID.

```sh
assertum assert run --uid '<uid>' --type HAS_TEXT --value '0 of 1 packed'
assertum scenario view
assertum scenario save AddJacketTest --prompt "Add a jacket and verify the unpacked count."
assertum session stop
assertum test run AddJacketTest
```

Start a fresh session for each recording. If the device stops responding, inspect `assertum session status`, `assertum doctor project` and `assertum host logs`.

## How the first test shaped the app

The first commit contains a screen with an inert Add button, the recorded step and [unit tests](app/src/test/kotlin/ai/assertum/examples/packlight/PackingListTest.kt) for the missing model. On that screen, entering Passport and tapping Add left the count at 0 of 0. The expected 0 of 1 check timed out. Assertum saved the successful actions as a reusable step. The complete UI test was saved once the feature worked.

To reproduce the step extraction on a fresh screen, record a `REPLACE_TEXT` action on the input followed by a `CLICK` on Add. Run this command when those are the first two actions.

```sh
assertum step create addToBag --from 0 --count 2 --arg name --template '{{name}}' --template ''
```

The first template supplies the input. The second keeps the click unchanged. Both tests reuse this step.

## Integration details

- [assertum.json](assertum.json) maps the launcher, Gradle tasks, test sources and generated files. It requests a clean recording session.
- [app/build.gradle.kts](app/build.gradle.kts) scopes the recorder client to Android tests. The [debug manifest](app/src/debug/AndroidManifest.xml) adds internet access for the recorder socket.
- [EmptyBagListener](app/src/androidTest/kotlin/tests/EmptyBagListener.kt) clears the saved list before each Gradle test, even when two tests share a process. The [test manifest](app/src/androidTest/AndroidManifest.xml) removes the redundant startup provider from the separate test APK.
- To set up another Android project, run `assertum init --no-input` from its Gradle root and review the generated files. This example is already initialized.
