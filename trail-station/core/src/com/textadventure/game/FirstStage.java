package com.textadventure.game;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import java.util.Arrays;

/** The mission hub and the four missions: question, hint on a wrong answer, then a concept recap. */
public class FirstStage extends BaseScreen {

    private static final float CONTENT_WIDTH = 640;
    private static final float TEXT_WIDTH = CONTENT_WIDTH - 52;

    private static final class Mission {
        final String name, prompt, first, second, retry, concept, explanation, example;
        final boolean firstIsCorrect;

        Mission(String name, String prompt, String first, String second, boolean firstIsCorrect,
                String retry, String concept, String explanation, String example) {
            this.name = name;
            this.prompt = prompt;
            this.first = first;
            this.second = second;
            this.firstIsCorrect = firstIsCorrect;
            this.retry = retry;
            this.concept = concept;
            this.explanation = explanation;
            this.example = example;
        }
    }

    private static final Mission[] MISSIONS = {
        new Mission("Signal the beacon",
                "The beacon responds when the terminal displays LIGHT. Which command sends that message?",
                "print('LIGHT')", "print(LIGHT)", true,
                "Without quotes, Python looks for a variable called LIGHT. Try again.",
                "Printing text",
                "Quotes mark text. Parentheses pass that text to print().",
                "print('Hello!')"),
        new Mission("Name the score",
                "Your robot needs a label for its score. Which name can Python use?",
                "class", "robot_score", false,
                "class is a keyword Python uses to define classes. Try another name.",
                "Variable names",
                "A variable name is a label for a value. Use names that describe what they store.",
                "robot_score = 10"),
        new Mission("Unlock the vault",
                "The vault expects a text code. Which value does Python treat as text?",
                "'42'", "42", true,
                "42 without quotes is an integer. Look for the value with quotes.",
                "Strings and integers",
                "A string is text. An integer is a whole number. Quotes make '42' text.",
                "print(type('42'))"),
        new Mission("Share the power",
                "Two robots share 5 units of power equally. What does 5 / 2 give each robot?",
                "2", "2.5", false,
                "In Python, / keeps the fractional part. Try again.",
                "Division and floats",
                "The / operator gives a float. A float can represent a number with a decimal part.",
                "energy = 5 / 2  # 2.5"),
    };

    /** Missions solved in this session. Cleared when a player signs in. */
    private static final boolean[] solved = new boolean[MISSIONS.length];

    static void resetProgress() {
        Arrays.fill(solved, false);
    }

    private Label kicker;
    private Label heading;
    private Table card;
    private Table buttonTable;
    private Table hints;
    private Table progress;

    @Override
    public void initialize() {
        AdventureUi.fit(this);
        AdventureUi.backdrop(this, "missions");

        kicker = AdventureUi.kicker("", AdventureUi.ACCENT);
        heading = AdventureUi.label("", 0.72f, true);
        card = AdventureUi.cardTable();
        buttonTable = new Table();
        hints = new Table();
        progress = new Table();

        Table topBar = new Table();
        topBar.add(AdventureUi.button(null, "Menu", "ESC", AdventureUi.MUTED, AdventureUi.Kind.QUIET,
                this::mainMenu)).size(130, 36);
        topBar.add().expandX();
        topBar.add(progress);

        uiTable.top();
        uiTable.add(topBar).width(CONTENT_WIDTH + 40).padTop(14);
        uiTable.row();
        uiTable.add(kicker).padTop(10);
        uiTable.row();
        uiTable.add(heading).padBottom(12);
        uiTable.row();
        uiTable.add(card).width(CONTENT_WIDTH);
        uiTable.row();
        uiTable.add(buttonTable).width(CONTENT_WIDTH - 80).padTop(16).expandY().top();
        uiTable.row();
        uiTable.add(hints).padBottom(14);

        missionList();
    }

    // ---- states --------------------------------------------------------------------

    private void missionList() {
        boolean allDone = solvedCount() == MISSIONS.length;
        setKicker("TRAIL STATION", false);
        heading.setText(allDone ? "Every system is back online" : "Choose your mission");
        setCard(allDone
                ? "You unlocked all four Python skills. Replay any mission to practice."
                : "The station needs your help. Pick a mission to solve a puzzle and unlock a Python skill.",
                null, null);
        buttonTable.clearChildren();
        for (int i = 0; i < MISSIONS.length; i++) {
            final int index = i;
            addChoice(AdventureUi.button(String.valueOf(i + 1), MISSIONS[i].name,
                    solved[i] ? "DONE" : null, AdventureUi.SUCCESS, AdventureUi.Kind.NORMAL,
                    () -> startMission(index)));
        }
        showHints(MISSIONS.length);
    }

    private void startMission(int index) {
        Mission mission = MISSIONS[index];
        setKicker("MISSION " + (index + 1) + " OF " + MISSIONS.length, false);
        heading.setText(mission.name);
        setCard(mission.prompt, null, null);
        buttonTable.clearChildren();
        final Button[] answers = new Button[2];
        answers[0] = addChoice(AdventureUi.button("1", mission.first,
                () -> answer(index, mission.firstIsCorrect, answers[0])));
        answers[1] = addChoice(AdventureUi.button("2", mission.second,
                () -> answer(index, !mission.firstIsCorrect, answers[1])));
        addChoice(AdventureUi.button("3", "Back to missions", null, null, AdventureUi.Kind.QUIET,
                this::missionList));
        showHints(3);
    }

    private void answer(int index, boolean correct, Button choice) {
        if (correct) {
            showConcept(index);
            return;
        }
        Mission mission = MISSIONS[index];
        AdventureUi.markWrong(choice);
        setCard(mission.prompt, mission.retry, null);
    }

    private void showConcept(int index) {
        Mission mission = MISSIONS[index];
        solved[index] = true;
        setKicker("SKILL UNLOCKED   " + solvedCount() + " OF " + MISSIONS.length, true);
        heading.setText(mission.concept);
        setCard(mission.explanation, null, mission.example);
        buttonTable.clearChildren();
        final int next = nextUnsolved(index);
        int number = 1;
        if (next >= 0) {
            addChoice(AdventureUi.button(String.valueOf(number++), "Next mission: " + MISSIONS[next].name,
                    null, null, AdventureUi.Kind.PRIMARY, () -> startMission(next)));
        }
        addChoice(AdventureUi.button(String.valueOf(number++), "All missions", this::missionList));
        addChoice(AdventureUi.button(String.valueOf(number), "Main menu", null, null, AdventureUi.Kind.QUIET,
                this::mainMenu));
        showHints(number);
    }

    private void mainMenu() {
        BaseGame.setActiveScreen(new MenuScreen());
    }

    // ---- building blocks -------------------------------------------------------------

    private void setKicker(String text, boolean success) {
        kicker.setText(text);
        kicker.setColor(success ? AdventureUi.SUCCESS : AdventureUi.ACCENT);
    }

    private void setCard(String text, String hint, String example) {
        card.clearChildren();
        card.add(AdventureUi.body(text, 0.46f)).width(TEXT_WIDTH);
        if (hint != null) {
            Table box = new Table();
            box.setBackground(AdventureUi.hintPanel());
            box.add(AdventureUi.label("NOT QUITE", 0.28f, AdventureUi.ERROR)).left();
            box.row();
            box.add(AdventureUi.body(hint, 0.40f)).width(TEXT_WIDTH - 28).padTop(2);
            card.row();
            card.add(box).width(TEXT_WIDTH).padTop(14);
        }
        if (example != null) {
            card.row();
            card.add(AdventureUi.label("TRY IT", 0.28f, AdventureUi.SUCCESS)).padTop(14);
            card.row();
            card.add(AdventureUi.codeBlock(example, TEXT_WIDTH - 28)).width(TEXT_WIDTH).padTop(6);
        }
        updateProgress();
    }

    private Button addChoice(Button button) {
        buttonTable.add(button).growX().height(50).padBottom(10);
        buttonTable.row();
        button.getColor().a = 0;
        button.addAction(Actions.sequence(
                Actions.delay(0.05f * (buttonTable.getChildren().size - 1)),
                Actions.fadeIn(0.2f)));
        return button;
    }

    private void showHints(int choices) {
        hints.clearChildren();
        hints.add(AdventureUi.keyHints("1-" + choices, "Choose", "ESC", "Main menu"));
    }

    private void updateProgress() {
        progress.clearChildren();
        String player = PythonTextAdventure.playerName == null ? "Explorer" : PythonTextAdventure.playerName;
        Label name = AdventureUi.label(player, 0.34f, AdventureUi.TEXT);
        name.setEllipsis(true);
        progress.add(name).maxWidth(220).padRight(14);
        progress.add(AdventureUi.label("SKILLS", 0.27f, AdventureUi.MUTED)).padRight(4);
        for (boolean done : solved) {
            Table pip = new Table();
            pip.setBackground(AdventureUi.pip(done));
            progress.add(pip).size(16, 10).padLeft(4);
        }
    }

    private static int solvedCount() {
        int count = 0;
        for (boolean done : solved) {
            if (done) {
                count++;
            }
        }
        return count;
    }

    /** The next unsolved mission after the given one, wrapping around, or -1 when all are solved. */
    private static int nextUnsolved(int after) {
        for (int step = 1; step <= MISSIONS.length; step++) {
            int index = (after + step) % MISSIONS.length;
            if (!solved[index]) {
                return index;
            }
        }
        return -1;
    }

    @Override
    public void update(float dt) {
    }

    @Override
    public boolean keyDown(int keyCode) {
        if (keyCode == Input.Keys.ESCAPE || keyCode == Input.Keys.M) {
            mainMenu();
            return true;
        }
        int index = -1;
        if (keyCode >= Input.Keys.NUM_1 && keyCode <= Input.Keys.NUM_9) {
            index = keyCode - Input.Keys.NUM_1;
        } else if (keyCode >= Input.Keys.NUMPAD_1 && keyCode <= Input.Keys.NUMPAD_9) {
            index = keyCode - Input.Keys.NUMPAD_1;
        }
        if (index < 0 || index >= buttonTable.getChildren().size) {
            return false;
        }
        Actor choice = buttonTable.getChildren().get(index);
        if (choice instanceof Button && !((Button) choice).isDisabled()) {
            choice.fire(new ChangeListener.ChangeEvent());
        }
        return true;
    }

    @Override
    public void resize(int width, int height) {
        mainStage.getViewport().update(width, height, true);
        uiStage.getViewport().update(width, height, true);
    }

    @Override
    public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean scrolled(float amountX, float amountY) {
        return false;
    }
}
