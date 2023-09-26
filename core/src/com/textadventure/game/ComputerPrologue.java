package com.textadventure.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class ComputerPrologue extends BaseScreen {

    Scene scene;
    BaseActor continueKey;
    DialogBox dialogBox;
    Background background;
    TextField playerName;
    TextButton button;

    public void initialize() {
        background = new Background(0, 0, mainStage);
        background.setOpacity(0);
        BaseActor.setWorldBounds(background);

        // skin for text field
        Skin skin = new Skin(Gdx.files.internal("skin/uiskin.json"));

        // get the player's name
        playerName = new TextField("", skin);
        playerName.setPosition(250, 300);
        playerName.setSize(300, 40);

        // button to confirm player's name
        button = new TextButton("Confirm player name", skin);
        button.setPosition(250, 250);
        button.setSize(300, 60);
        button.addListener(new ClickListener() {
            @Override
            public void touchUp(InputEvent e, float x, float y, int point, int btn) {
                buttonLoginClicked();
            }
        });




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
        uiStage.addActor(playerName);
        uiStage.addActor(button);

        cPrologue();
    }

    private void buttonLoginClicked() {
        System.out.println(playerName.getText());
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

        scene.addSegment(new SceneSegment(playerName, Actions.show()));
        scene.addSegment(new SceneSegment(button, Actions.show()));
        scene.addSegment(new SceneSegment(dialogBox, SceneActions.setText("Hello " + playerName.getText())));
        scene.addSegment(new SceneSegment(playerName, Actions.hide()));
        scene.addSegment(new SceneSegment(button, Actions.hide()));

        scene.addSegment(new SceneSegment(continueKey, Actions.show()));
        scene.addSegment(new SceneSegment(background, SceneActions.pause()));
        scene.addSegment(new SceneSegment(continueKey, Actions.hide()));

        scene.addSegment(new SceneSegment(dialogBox, Actions.hide()));
        scene.addSegment(new SceneSegment(background, Actions.fadeOut(1)));

        scene.addSegment(new SceneSegment(background, Actions.run(() -> BaseGame.setActiveScreen(new FirstStage()) )));

        scene.start();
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

        if(keyCode == Input.Keys.C)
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
}
