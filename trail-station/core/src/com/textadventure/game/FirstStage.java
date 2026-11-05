package com.textadventure.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.Align;

public class FirstStage extends BaseScreen {

    DialogBox dialogBox;

    Table buttonTable;
    private Label heading;
    @Override
    public void initialize() {

        AdventureUi.fit(this);

        AdventureUi.backdrop(this, "missions");

        dialogBox = new DialogBox(0, 0, uiStage, true);
        dialogBox.setDialogSize(640, 184);
        dialogBox.setFontScale(0.55f);
        dialogBox.alignTopLeft();

        heading = new Label("", BaseGame.labelStyle);
        heading.setAlignment(Align.center);
        heading.setFontScale(0.82f);
        heading.setColor(Color.valueOf("FFE3A3"));

        Label footer = new Label("PYTHON TEXT ADVENTURE  /  CLICK OR PRESS A NUMBER", BaseGame.labelStyle);
        footer.setAlignment(Align.center);
        footer.setFontScale(0.34f);

        buttonTable = new Table();
        uiTable.top().padTop(36);
        uiTable.add(heading).width(640).padBottom(12);
        uiTable.row();
        uiTable.add(dialogBox).size(640, 184).padBottom(18);
        uiTable.row();
        uiTable.add(buttonTable).width(640).top().expandY();
        uiTable.row();
        uiTable.add(footer).width(640).padBottom(20);

        resize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        intro();
    }

    @Override
    public void resize(int width, int height) {
        mainStage.getViewport().update(width, height, true);
        uiStage.getViewport().update(width, height, true);
    }

    private void intro() {
        heading.setText("Choose your mission");
        dialogBox.setText("The station needs your help. Pick a mission to solve a puzzle and unlock a Python skill.");
        buttonTable.clearChildren();
        addChallengeChoice("Signal the beacon", () -> startLesson(
                "The beacon responds when the terminal displays LIGHT. Which command sends that message?",
                "print('LIGHT')", "print(LIGHT)", true,
                "Without quotes, Python looks for a variable called LIGHT. Try again.",
                "Printing text",
                "Quotes mark text. Parentheses pass that text to print().",
                "print('Hello!')"));
        addChallengeChoice("Name the score", () -> startLesson(
                "Your robot needs a label for its score. Which name can Python use?",
                "class", "robot_score", false,
                "class is a keyword Python uses to define classes. Try another name.",
                "Variable names",
                "A variable name is a label for a value. Use names that describe what they store.",
                "robot_score = 10"));
        addChallengeChoice("Unlock the vault", () -> startLesson(
                "The vault expects a text code. Which value does Python treat as text?",
                "'42'", "42", true,
                "42 without quotes is an integer. Look for the value with quotes.",
                "Strings and integers",
                "A string is text. An integer is a whole number. Quotes make '42' text.",
                "print(type('42'))"));
        addChallengeChoice("Share the power", () -> startLesson(
                "Two robots share 5 units of power equally. What does 5 / 2 give each robot?",
                "2", "2.5", false,
                "In Python, / keeps the fractional part. Try again.",
                "Division and floats",
                "The / operator gives a float. A float can represent a number with a decimal part.",
                "energy = 5 / 2  # 2.5"));
    }

    private void startLesson(String prompt, String first, String second, boolean firstIsCorrect,
                             String retry,
                             String title, String concept, String example) {
        heading.setText("Mission challenge");
        dialogBox.setText(prompt);
        buttonTable.clearChildren();
        Runnable correct = () -> showConcept(title, concept, example);
        Runnable incorrect = () -> {
            heading.setText("Try again");
            dialogBox.setText(retry + "\n" + prompt);
        };
        addChallengeChoice(first, firstIsCorrect ? correct : incorrect);
        addChallengeChoice(second, firstIsCorrect ? incorrect : correct);
        addChallengeChoice("Back to missions", this::intro);
    }

    private void addChallengeChoice(String label, Runnable select) {
        int number = buttonTable.getChildren().size + 1;
        TextButton choice = AdventureUi.button(number + ". " + label, select);
        buttonTable.add(choice).width(480).minHeight(48).padBottom(8);
        buttonTable.row();
    }

    private void showConcept(String title, String concept, String example) {
        heading.setText("Concept unlocked");
        dialogBox.setText(title + "\n" + concept);
        dialogBox.setExample(example);
        buttonTable.clearChildren();
        addChallengeChoice("Choose another topic", this::intro);
        addChallengeChoice("Main menu", () -> BaseGame.setActiveScreen(new MenuScreen()));
    }

    @Override
    public void update(float dt) {
    }

    @Override
    public boolean keyDown(int keyCode) {
        int index = keyCode - Input.Keys.NUM_1;
        if (index >= 0 && index < buttonTable.getChildren().size) {
            buttonTable.getChildren().get(index).fire(new ChangeListener.ChangeEvent());
            return true;
        }
        return false;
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
