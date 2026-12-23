# Packlight for Android

Packlight saves one packing list on the device. Type an item or pick a suggestion, tap a row to pack it and use **Unpacked only** to see what remains. **Edit** lets you rename or delete an item. **Reset** clears checkmarks after confirmation and keeps the list for your next trip.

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

| Generated test | Expected result |
| --- | --- |
| [PackPassportTest](app/src/androidTest/kotlin/tests/PackPassportTest.kt) | The count goes from 0 of 1 to 1 of 1 and the completion message appears. |
| [RejectDuplicateTest](app/src/androidTest/kotlin/tests/RejectDuplicateTest.kt) | Adding Charger and then charger keeps the first spelling, one row and the rejected input for correction. |

For a Gradle-only run, select the two classes explicitly. The third test class, [RecorderTest](app/src/androidTest/kotlin/tests/RecorderTest.kt), starts an interactive recorder and waits for the host.

```sh
./gradlew :app:testDebugUnitTest :app:lintDebug
./gradlew :app:connectedDebugAndroidTest \
  -Pandroid.testInstrumentationRunnerArguments.class=tests.PackPassportTest,tests.RejectDuplicateTest
```

Open `app/build/reports/androidTests/connected/debug/index.html` for the device report.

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
