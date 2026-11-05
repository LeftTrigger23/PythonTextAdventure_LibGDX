package com.textadventure.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class ComputerPrologue extends BaseScreen {

    Scene scene;
    BaseActor continueKey;
    DialogBox dialogBox;
    BaseActor background;

    public void initialize() {
        AdventureUi.fit(this);
        background = AdventureUi.backdrop(this, "prologue");
        background.setOpacity(0);
        BaseActor.setWorldBounds(background);

        dialogBox = new DialogBox(0, 0, uiStage, true);
        dialogBox.setDialogSize(640, 190);
        dialogBox.setFontScale(0.55f);
        dialogBox.reserveBottomSpace(20);
        dialogBox.setVisible(false);

        uiTable.add(AdventureUi.label("The adventure begins", 0.82f, true)).padBottom(14);
        uiTable.row();
        uiTable.add(dialogBox).size(640, 190).padBottom(10);
        uiTable.row();
        uiTable.add(AdventureUi.label("CLICK THE C ICON OR PRESS C TO CONTINUE", 0.35f, false));

        continueKey = new BaseActor(0, 0, uiStage);
        continueKey.loadTexture("buttons/key-C.png");
        continueKey.setSize(32, 32);
        continueKey.setVisible(false);

        dialogBox.addActor(continueKey);
        continueKey.setPosition(dialogBox.getWidth() - continueKey.getWidth() - 8, 8);
        continueKey.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                ComputerPrologue.this.keyDown(Input.Keys.C);
            }
        });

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

        if (keyCode == Input.Keys.C && continueKey.isVisible()) {
            scene.loadNextSegment();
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