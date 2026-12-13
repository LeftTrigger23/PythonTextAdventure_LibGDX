package com.textadventure.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class ComputerPrologue extends BaseScreen {

    Scene scene;
    Actor continueKey;
    DialogBox dialogBox;
    Actor background;

    public void initialize() {
        AdventureUi.fit(this);
        background = AdventureUi.backdrop(this, "prologue");
        background.getColor().a = 0;

        dialogBox = new DialogBox(0, 0, uiStage, true);
        dialogBox.setDialogSize(640, 190);
        dialogBox.setFontScale(0.52f);
        dialogBox.reserveBottomSpace(30);
        dialogBox.setVisible(false);
        // The whole panel is the continue button, so it works with a mouse or a touch screen.
        dialogBox.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                advance();
            }
        });

        uiTable.add(AdventureUi.kicker("PROLOGUE", AdventureUi.ACCENT));
        uiTable.row();
        uiTable.add(AdventureUi.label("The adventure begins", 0.78f, true)).padBottom(14);
        uiTable.row();
        uiTable.add(dialogBox).size(640, 190).padBottom(18);
        uiTable.row();
        uiTable.add(AdventureUi.keyHints("C / SPACE / CLICK", "Continue", "ESC", "Main menu")).padTop(4);

        Table chip = new Table();
        chip.setBackground(AdventureUi.panel("continue", 9, 1, Color.valueOf("38BDF826"),
                Color.valueOf("38BDF899"), 10, 4));
        chip.add(AdventureUi.label("Continue", 0.30f, AdventureUi.ACCENT)).padRight(8);
        Table cap = new Table();
        cap.setBackground(AdventureUi.keycap());
        cap.add(AdventureUi.label("C", 0.26f, AdventureUi.TEXT)).pad(0, 2, 0, 2);
        chip.add(cap);
        chip.pack();
        chip.setTouchable(Touchable.disabled);
        chip.setVisible(false);
        continueKey = chip;
        dialogBox.addActor(continueKey);
        continueKey.setPosition(dialogBox.getWidth() - continueKey.getWidth() - 14, 12);

        scene = new Scene();
        mainStage.addActor(scene);

        cPrologue();
    }

    private void cPrologue() {
        scene.addSegment(new SceneSegment(background, Actions.fadeIn(0.6f)));
        scene.addSegment(new SceneSegment(dialogBox, Actions.show()));
        addPage(PythonTextAdventure.playerName + ", the trail station has gone quiet. "
                + "The lights are out, but its terminals still respond to Python.");
        addPage("Start with the beacon. Send the right message to light the trail and find out what happened.");
        scene.addSegment(new SceneSegment(background, Actions.run(
                () -> BaseGame.setActiveScreen(new FirstStage()))));
        scene.start();
    }

    private void addPage(String text) {
        scene.addSegment(new SceneSegment(dialogBox, SceneActions.typeWriter(text)));
        scene.addSegment(new SceneSegment(continueKey, Actions.show()));
        scene.addSegment(new SceneSegment(background, SceneActions.pause()));
        scene.addSegment(new SceneSegment(continueKey, Actions.hide()));
    }

    public void render() {
        Gdx.gl.glClearColor(0, 0, 0, 0);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        uiStage.act();
        uiStage.draw();
    }

    public void update(float dt) {

    }

    public boolean keyDown(int keyCode) {
        if (keyCode == Input.Keys.C || keyCode == Input.Keys.SPACE || keyCode == Input.Keys.ENTER) {
            advance();
            return true;
        }
        if (keyCode == Input.Keys.ESCAPE) {
            BaseGame.setActiveScreen(new MenuScreen());
            return true;
        }
        return false;
    }

    /** Finishes the text being typed, or moves to the next page once the text is complete. */
    private void advance() {
        if (dialogBox.isVisible()) {
            scene.loadNextSegment();
        }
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