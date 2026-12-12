# 2023 design: Python Text Adventure

These are the design documents for the original 2023 edition of the game, written during a research-assistant semester (fall 2023). That edition is kept in history under the tag `legacy-2023`. The current game, Trail Station, lives in [`trail-station/`](../../trail-station). It takes a smaller slice of the same plan: four short missions on `print()`, variable names, strings vs. integers, and division.

## Project goal

Teach Python through a cross-platform Java/LibGDX game. The player logs in, works through dialog that explains computers and Python, and is tested at the end of each module with multiple-choice questions and typed answers. The player can save and exit at any time and continue later.

Java and LibGDX were chosen so one codebase runs on desktop and Android.

## Planned content (three stages)

| Stage | Flowchart | Modules |
|---|---|---|
| 1. Start and prologue | [PDF](flowcharts/stage-1-start-and-prologue.pdf) | Prologue (intro to computers and programming), history of computers and programming, knowledge test. Content can be skipped straight to the test. |
| 2. Basic Python | [PDF](flowcharts/stage-2-basic-python.pdf) | Prerequisites: starting Python, data types. Basic topics: sequence types (mutable, immutable, strings), other data types, dictionaries, files. |
| 3. Advanced Python | [PDF](flowcharts/stage-3-advanced-python.pdf) | A topic menu: functions, commonly used modules, statements, classes; optional error handling and Python debugger. The game ends when the required topics are complete. |

Each module has its own "expand and complete" flowchart in [`flowcharts/modules/`](flowcharts/modules): a brief dialog, the subtopics, then a test. The full topic list is in [`content-outline.md`](content-outline.md).

![Stage 1 flowchart](images/stage-1-start-and-prologue.png)
![Stage 2 flowchart](images/stage-2-basic-python.png)
![Stage 3 flowchart](images/stage-3-advanced-python.png)

## What was built in 2023

- A login screen and menu (Start, Quit, Credits) built with VisUI.
- Test scenes that greet the player by the name entered at login.
- Saving and loading player data to a JSON save file.
- Screen classes for every planned module (mostly placeholders), grouped into packages.
- PlantUML class and sequence diagrams of the screens and base classes.

## Findings worth keeping

- **Running real Python (pty4j).** About two weeks went into running Python in a pseudo-terminal through pty4j. It hit Java-version and Android SDK compatibility problems and missing dependencies, and it was dropped. It is also unclear whether pty4j works on Android, which would defeat the cross-platform reason for using Java.
- **"Faking" Python in Java** works for simple concepts (strings, simple functions, basic types) but not for Python-specific features such as dictionaries. Trail Station takes this route: each mission checks a choice, and the recap shows real Python.
- **VisUI** gives richer UI widgets than plain scene2d.ui and is still used by Trail Station.

## Deliverables that were still open at the end of 2023

- Saving and loading player data (started), and multiple users with their own data.
- The Python learning content: computer and Python background, typed answers, letting players pick topics.
- A way to run Python from a Java application.

## Tools used

- `gdx-setup.jar` to generate the LibGDX project.
- GDX Texture Packer (`gdx-texturepacker.jar`) to pack sprite sheets.
- The flowcharts were drawn on an online whiteboard and exported to PDF.
