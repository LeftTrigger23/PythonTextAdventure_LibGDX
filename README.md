# Python Text Adventure · Trail Station

A Java and LibGDX game for middle and high school students. Restore a trail station by solving short Python puzzles. Each mission gives a hint after a wrong answer and explains the Python concept with an example after a correct answer.

- Signal the beacon with `print()`.
- Choose a valid variable name for a robot's score.
- Distinguish strings from integers to open a vault.
- Use division to share power between two robots.

The current edition lives in [trail-station/](trail-station/).

## macOS desktop

Use JDK 17. From the repository root, run the desktop-only LWJGL 3 build:

```sh
cd trail-station
./gradlew -p mac-build run
```

Click a choice or press its number. In the prologue, click the C icon or press C to advance.

## Android

Use JDK 17 and Android SDK Platform 34 with Build Tools 34.0.0. Set `ANDROID_HOME` to the Android SDK directory or configure the SDK in Android Studio.

```sh
cd trail-station
./gradlew :android:assembleDebug
```

The debug APK is written to `trail-station/android/build/outputs/apk/debug/android-debug.apk`. The game runs in landscape and supports touch controls. Use **Play as Explorer** to skip typing, or choose **Enter a player name** to open Android's text prompt.

The Android build was installed and played on a Pixel 7. The APK and 64-bit native libraries passed 16 KB alignment checks. Runtime testing on a 16 KB device remains open.

## Artwork

Backgrounds use photography. See [photo credits and source links](trail-station/assets/adventure/PHOTO-CREDITS.txt).

## Original LibGDX project

The earlier work-in-progress edition remains at the repository root. Open [trail-station/](trail-station/) in Android Studio to work on the current edition.
