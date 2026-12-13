# Python Text Adventure · Trail Station

> **Moving to Godot.** Trail Station is being rebuilt in Godot 4 as
> **[Pyventure Quest](https://github.com/LeftTrigger23/pyventure-quest)**.
> This repository stays public as the reference version; new work happens there.
>
> **Why move?**
> - **From menus to an adventure.** The game is growing from a menu-and-text
>   game into a 2D top-down pixel-art adventure: walk around, talk to
>   characters, and solve Python challenges along the way.
> - **Built-in 2D tools.** Godot comes with tile maps, sprite animation, a UI
>   system and touch input, which this kind of game needs and which LibGDX
>   leaves you to build yourself.
> - **One project, more platforms.** The same Godot project exports to
>   Windows, macOS, Android and iOS, with a web version possible later so
>   students can play in a browser.
> - **Easier to open.** Godot is free and open source, and the project opens
>   in its editor without a Java, Gradle or Android Studio setup.
>
> The four missions here (`print()`, variable names, strings vs. integers,
> division) carry over, and the [2023 design docs](docs/design-2023/) still
> set the order of later topics.

A Java and LibGDX game for middle and high school students. Restore a trail station by solving short Python puzzles. Each mission gives a hint after a wrong answer and explains the Python concept with an example after a correct answer.

- Signal the beacon with `print()`.
- Choose a valid variable name for a robot's score.
- Distinguish strings from integers to open a vault.
- Use division to share power between two robots.

Open [trail-station/](trail-station/) in Android Studio to work on the game.

## macOS desktop

Use JDK 17. From the repository root, run the desktop-only LWJGL 3 build:

```sh
cd trail-station
./gradlew -p mac-build run
```

Click a choice or press its number. In the prologue, click the text panel or press C, Space or Enter: the first press finishes the typing, the next one turns the page. Esc returns to the main menu from the prologue, the missions and the credits. After a correct answer, **Next mission** goes straight to the next unsolved mission; the bar at the top shows your skills so far.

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

## Earlier version

The original goal, three-stage content plan, flowcharts and 2023 findings (including why running real Python was dropped) are in [docs/design-2023](docs/design-2023/README.md).

The original 2023 edition (more lesson screens, a save system and UML class/sequence diagrams) used to sit at the repository root. It was removed to leave one copy of the game. It is kept in history under the tag `legacy-2023`:

```sh
git checkout legacy-2023 -- core/src/com/textadventure/game/UML\ Diagrams   # restore one folder
git switch --detach legacy-2023                                               # browse the whole old tree
```
