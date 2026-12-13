# Python Text Adventure · Trail Station

A Java and LibGDX game for middle and high school students. Restore a trail station by solving short Python puzzles. Each mission gives a hint after a wrong answer and explains the Python concept with an example after a correct answer.

- Signal the beacon with `print()`.
- Choose a valid variable name for a robot's score.
- Distinguish strings from integers to open a vault.
- Use division to share power between two robots.

| Main menu | Hint after a wrong answer | Skill unlocked |
|---|---|---|
| ![Main menu](docs/screenshots/menu.jpg) | ![A hint after a wrong answer](docs/screenshots/mission-hint.jpg) | ![Concept recap with a Python example](docs/screenshots/skill-unlocked.jpg) |

## macOS desktop

Use JDK 17. From this directory, run the desktop-only LWJGL 3 build:

```sh
./gradlew -p mac-build run
```

Click a choice or press its number. In the prologue, click the text panel or press C, Space or Enter: the first press finishes the typing, the next one turns the page. Esc returns to the main menu from the prologue, the missions and the credits. After a correct answer, **Next mission** goes straight to the next unsolved mission; the bar at the top shows your skills so far.

To check every screen automatically, run `./gradlew -p mac-build playtest`. A window opens for about two minutes and plays through the game with keyboard and mouse (it ignores your own input). It saves a screenshot after each step to `mac-build/build/playtest/` and ends with `PLAYTEST PASSED` or a list of failures.

## Android

Use JDK 17 and Android SDK Platform 34 with Build Tools 34.0.0. Set `ANDROID_HOME` to the Android SDK directory or configure the SDK in Android Studio.

```sh
./gradlew :android:assembleDebug
```

The debug APK is written to `android/build/outputs/apk/debug/android-debug.apk`. The game runs in landscape and supports touch controls. Use **Play as Explorer** to skip typing, or choose **Enter a player name** to open Android's text prompt.

The Android build was installed and played on a Pixel 7. The APK and 64-bit native libraries passed 16 KB alignment checks. Runtime testing on a 16 KB device remains open.

## Artwork

Backgrounds use photography. See [photo credits and source links](assets/adventure/PHOTO-CREDITS.txt).
