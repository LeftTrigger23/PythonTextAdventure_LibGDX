package com.textadventure.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;

public class ComputerPrologue extends BaseScreen implements Input.TextInputListener {

    Scene scene;
    BaseActor continueKey;
    DialogBox dialogBox;
    Background background;
    TextField playerName;

    public void initialize() {
        background = new Background(0, 0, mainStage);
        background.setOpacity(0);
        BaseActor.setWorldBounds(background);

        Skin skin = new Skin(Gdx.files.internal("skin/uiskin.json"));

        playerName = new TextField("", skin);

        dialogBox = new DialogBox(0, 0, uiStage);
        dialogBox.setDialogSize(600, 200);
        dialogBox.setBackgroundColor(new Color(0.6f, 0.6f, 0.8f, 1));
        dialogBox.setFontScale(0.75f);
        dialogBox.setVisible(false);

        uiTable.add(dialogBox).expandX().expandY().bottom();
        uiTable.add(playerName);

        continueKey = new BaseActor(0, 0, uiStage);
        continueKey.loadTexture("buttons/key-C.png");
        continueKey.setSize(32, 32);
        continueKey.setVisible(false);

        dialogBox.addActor(continueKey);
        continueKey.setPosition(dialogBox.getWidth() - continueKey.getWidth(), 0);

        scene = new Scene();
        mainStage.addActor(scene);
        Gdx.input.setInputProcessor(mainStage);

        cPrologue();
    }

    public void cPrologue() {
        background.setAnimation(background.binaryBackground);
        scene.clearSegment();
        dialogBox.setText("");

        scene.addSegment(new SceneSegment(background, Actions.fadeIn(1)));
        scene.addSegment(new SceneSegment(dialogBox, Actions.show()));

        scene.addSegment(new SceneSegment(dialogBox, SceneActions.setText("Hello adventurer! Welcome to Python Text Adventure.")));
        scene.addSegment(new SceneSegment(continueKey, Actions.show()));
        scene.addSegment(new SceneSegment(background, SceneActions.pause()));
        scene.addSegment(new SceneSegment(continueKey, Actions.hide()));
        scene.addSegment(new SceneSegment(dialogBox, SceneActions.setText("What is your name?")));

        scene.addSegment(new SceneSegment(continueKey, Actions.show()));
        scene.addSegment(new SceneSegment(background, SceneActions.pause()));
        scene.addSegment(new SceneSegment(continueKey, Actions.hide()));

        scene.addSegment(new SceneSegment(dialogBox, SceneActions.setText("Hello" + playerName)));

        scene.addSegment(new SceneSegment(continueKey, Actions.show()));
        scene.addSegment(new SceneSegment(background, SceneActions.pause()));
        scene.addSegment(new SceneSegment(continueKey, Actions.hide()));

        scene.addSegment(new SceneSegment(dialogBox, Actions.hide()));
        scene.addSegment(new SceneSegment(background, Actions.fadeOut(1)));

        scene.start();
    }

    public void update(float dt) {

    }

    public boolean keyDown(int keyCode) {

        if(keyCode == Input.Keys.C && continueKey.isVisible())
            scene.loadNextSegment();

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

    @Override
    public void input(String text) {

    }

    @Override
    public void canceled() {

    }
}
