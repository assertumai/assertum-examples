#!/usr/bin/env bash
# Run only saved scenarios. The interactive recorder would wait for a host.
set -euo pipefail
cd "$(dirname "$0")/.."
serial=${ANDROID_SERIAL:-$(adb get-serialno)}
adb -s "$serial" get-state
./gradlew :app:testDebugUnitTest :app:lintDebug :app:assembleDebug :app:assembleDebugAndroidTest

app=ai.assertum.examples.packlight
adb -s "$serial" install -r app/build/outputs/apk/debug/app-debug.apk
adb -s "$serial" install -r app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk
classes=()
for file in app/src/androidTest/kotlin/tests/*Test.kt; do
    name=$(basename "$file" .kt)
    if [[ "$name" != RecorderTest ]]; then
        classes+=("tests.$name")
    fi
done
mkdir -p app/build/reports
report=app/build/reports/packlight.txt
adb -s "$serial" shell am instrument -w \
    -e listener tests.EmptyBagListener \
    -e class "$(IFS=,; echo "${classes[*]}")" \
    "$app.test/androidx.test.runner.AndroidJUnitRunner" | tee "$report"

grep -Fq "OK (${#classes[@]} tests)" "$report"
adb -s "$serial" shell am instrument -w \
    -e listener tests.EmptyBagListener \
    -e class storage.TripStorageTest \
    "$app.test/androidx.test.runner.AndroidJUnitRunner" | tee app/build/reports/storage.txt
grep -Fq "OK (3 tests)" app/build/reports/storage.txt
