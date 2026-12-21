# Simple 2D Puzzle - Unity for Android

A portrait 2D sliding puzzle for Android, built with Unity UI and touch controls.

## Requirements

- Unity 2022.3 LTS
- Android Build Support
- Android SDK/NDK configured in Unity

## Open and run

1. Open this folder in Unity Hub.
2. Open `Assets/Scenes/Main.unity`.
3. Press Play to test.

## Export APK

From Unity:

1. Choose **Simple Puzzle > Build Android APK**.
2. The APK is written to `Builds/Android/Simple2DPuzzle.apk`.

Or run the command-line build:

```bash
UNITY_EDITOR=/path/to/Unity ./build_android.sh
```

The build script sets a portrait orientation, Android API 24 minimum, Mono
scripting backend, and a debug-compatible Gradle APK build.

The current environment does not include a Unity editor, so the project and
build command are ready but an APK cannot be produced here. Run the build
command on a machine with Unity 2022.3 LTS and Android Build Support installed.
