# Caf-Amazon — Share Form

A minimal Android Studio app whose main screen is a vertical form for sharing text.

## Screen contents (`app/src/main/res/layout/activity_main.xml`)

A vertical `LinearLayout` containing:

1. **Plain text field** — single-line `EditText` (`inputType="text"`), used as the share title/subject.
2. **Multiline text field** — `EditText` (`inputType="textMultiLine"`), used as the share body.
3. **Checkbox** — "Include title as subject"; when checked the title is sent as the share subject.
4. **Button** — "Share"; opens the Android share sheet (`ACTION_SEND`) with the entered text.

## Build & run

Open the project in **Android Studio** (Giraffe/Hedgehog or newer) and run on an emulator or device.

From the command line:

```bash
./gradlew assembleDebug      # build the debug APK
./gradlew lint               # run Android lint
```

The debug APK is produced at `app/build/outputs/apk/debug/app-debug.apk`.

## Project setup

- Gradle 8.7, Android Gradle Plugin 8.5.2, Kotlin 1.9.24
- `compileSdk`/`targetSdk` 34, `minSdk` 21
- View Binding enabled
