# Assertum Examples

Explore how to record actions in a working app, turn them into reusable Kotlin steps, and replay the resulting UI tests with Assertum. Each example includes its own app, configuration and tests.

## Android · [Packlight](examples/packlight-android/)

Start with a trip template, sort and search your packing list, then see how many trips are ready. Packlight runs offline and needs no account or backend.

**Full test run** · 2 min 28 sec · [Download MP4 (6 MB)](https://raw.githubusercontent.com/assertumai/assertum-examples/master/examples/packlight-android/docs/packlight-tests.mp4)

https://github.com/user-attachments/assets/57675e8c-d79d-47a5-9de8-cebcdbc19324

Follow all 34 UI scenarios on the emulator alongside Kotlin excerpts. The opening and closing reports cover the 9 model tests and 3 storage tests.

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

## How we recorded Packlight

Codex drove the app on an Android 17 emulator through the Assertum CLI (0.0.15). It read the live UI tree, chose controls, and recorded actions and assertions. For the larger suite, local scripts repeated those CLI calls in a fresh session for each scenario. The repository includes the resulting Kotlin tests and [screen objects](examples/packlight-android/app/src/androidTest/kotlin/ui/screens/).

### From a failing check to a reusable step

1. **Connect the recorder.** We ran `assertum init --no-input` with the app and instrumentation IDs to generate [assertum.json](examples/packlight-android/assertum.json) and [RecorderTest.kt](examples/packlight-android/app/src/androidTest/kotlin/tests/RecorderTest.kt). We added internet access to the debug manifest so the recorder could connect to the host.
2. **Record the first interaction.** In the [initial build](https://github.com/assertumai/assertum-examples/commit/959925b872deec8fa44ebbc986d9c4759c168dd8), the Add button had no logic yet. We created `PackingScreen` from the live tree, used `REPLACE_TEXT` to enter Passport and `CLICK` to tap Add. The counter stayed at `0 of 0 packed`. The check for `0 of 1 packed` timed out.
3. **Extract the two successful actions.** We used the command below to turn them into [`addToBag(name)`](examples/packlight-android/app/src/androidTest/kotlin/ui/screens/PackingScreen.kt). The first template makes the item name a parameter. The second keeps the click unchanged.

   ```sh
   assertum step create addToBag --from 0 --count 2 \
     --arg name --template '{{name}}' --template ''
   ```

4. **Save and replay.** Once adding items worked, we ran the step again, checked the count, tapped the passport and verified the completion message. We reviewed the actions with `assertum scenario view`, saved `PackPassportTest` and replayed it with `assertum test run PackPassportTest`.

Replay exposed a problem the recording missed. The packed passport could carry over into the next test. [EmptyBagListener](examples/packlight-android/app/src/androidTest/kotlin/tests/EmptyBagListener.kt) now clears the list before each instrumented test. We also [refined some generated checks](examples/packlight-android/README.md#changes-after-recording) for dialogs, scrolling and validation errors.

### Try the same workflow

Packlight is already initialized. With [Assertum set up](examples/packlight-android/README.md#replay-the-recordings) and one emulator connected, run these commands from the repository root. **Starting a session clears Packlight data on the selected device.**

```sh
cd examples/packlight-android
assertum session start --wait --timeout 120s
assertum screen select --name PackingScreen
assertum step run addToBag --arg name=Jacket
assertum tree find --text progress_label
```

Replace `<uid>` with the current UID of the `progress_label` TextView. The UID identifies the live node. The saved Kotlin test locates it by Android resource ID.

```sh
assertum assert run --uid '<uid>' --type HAS_TEXT --value '0 of 1 packed'
assertum scenario view
assertum scenario save AddJacketTest --prompt "Add a jacket and verify the unpacked count."
assertum session stop
assertum test run AddJacketTest
```

For a recording that crosses screens, follow [NewTripTest](examples/packlight-android/app/src/androidTest/kotlin/tests/NewTripTest.kt). It opens the trip library, enters a destination in a dialog and checks that the new list is empty.

[Run the app](examples/packlight-android/README.md) · [Run the entire suite](examples/packlight-android/README.md#run-the-suite) · [Explore the configuration](examples/packlight-android/assertum.json)
