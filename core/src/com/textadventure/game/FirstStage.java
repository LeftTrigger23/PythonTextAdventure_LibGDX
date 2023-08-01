package com.textadventure.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;

public class FirstStage extends BaseScreen {

    Scene scene;
    BaseActor continueKey;
    //BaseActor theEnd;
    Background background;
    DialogBox dialogBox;

    Table buttonTable;
    @Override
    public void initialize() {

        background = new Background(0, 0, mainStage);
        BaseActor.setWorldBounds(background);

        continueKey = new BaseActor(0, 0, uiStage);
        continueKey.loadTexture("buttons/key-C.png");
        continueKey.setSize(32, 32);
        continueKey.setVisible(false);


        dialogBox = new DialogBox(0, 0, uiStage);
        dialogBox.setDialogSize(600, 150);
        dialogBox.setFontScale(0.7f);
        dialogBox.alignTopLeft();
        dialogBox.setPosition(Gdx.graphics.getWidth() / 7f, Gdx.graphics.getHeight() - Gdx.graphics.getWidth() / 9f * 2);
        dialogBox.setBackgroundColor(new Color(0.2f, 0.2f, 0.2f,1f));
        dialogBox.setVisible(false);

        dialogBox.addActor(continueKey);
        continueKey.setPosition(dialogBox.getWidth() - continueKey.getWidth(), 0);

        buttonTable = new Table();
        buttonTable.setVisible(false);
        buttonTable.setScale(0.25f);

        uiTable.add().expandY();
        uiTable.row();
        uiTable.add(buttonTable);
        uiTable.row();
        //uiTable.add(dialogBox);

        scene = new Scene();
        mainStage.addActor(scene);

        intro();
    }

    public void addText(String s) {
        scene.addSegment(new SceneSegment(dialogBox, SceneActions.typeWriter(s)));
        scene.addSegment(new SceneSegment(continueKey, Actions.show()));
        scene.addSegment(new SceneSegment(background, SceneActions.pause()));
        scene.addSegment(new SceneSegment(continueKey, Actions.hide()));
    }

    public void intro() {
        scene.clearSegment();
        background.setAnimation(background.firstStageBackground);
        dialogBox.setText("");

        scene.addSegment(new SceneSegment(background, Actions.fadeIn(1)));
        scene.addSegment(new SceneSegment(dialogBox, Actions.show()));

        addText("Hello adventurer! Welcome to Python Text Adventure Game!");
        addText("What would you like to learn right now?");


        scene.addSegment(new SceneSegment(buttonTable, Actions.show()));

        // options for players
        TextButton option1 = new TextButton("Line Syntax", BaseGame.textButtonStyle1);
        option1.addListener(
                (Event e) ->
                {
                    if(!(e instanceof InputEvent) || !((InputEvent)e).getType().equals(InputEvent.Type.touchDown))
                        return false;
                    scene.addSegment(new SceneSegment(buttonTable, Actions.hide()));
                    addText("Great choice!");
                    scene.addSegment(new SceneSegment(dialogBox, Actions.hide()));
                    scene.addSegment( new SceneSegment(background, Actions.fadeOut(1)));
                    scene.addSegment(new SceneSegment(background, Actions.run( () -> { })));
                    return false;
                }
        );

        TextButton option2 = new TextButton("Names and Keywords", BaseGame.textButtonStyle);
        option2.addListener(
                (Event e) ->
                {
                    if(!(e instanceof InputEvent) || !((InputEvent)e).getType().equals(InputEvent.Type.touchDown))
                        return false;
                    scene.addSegment(new SceneSegment(buttonTable, Actions.hide()));
                    addText("Great choice!");
                    scene.addSegment(new SceneSegment(dialogBox, Actions.hide()));
                    scene.addSegment( new SceneSegment(background, Actions.fadeOut(1)));
                    scene.addSegment(new SceneSegment(background, Actions.run( () -> { })));
                    return false;
                }
        );

        TextButton option3 = new TextButton("Basic Types", BaseGame.textButtonStyle);
        option3.addListener(
                (Event e) ->
                {
                    if(!(e instanceof InputEvent) || !((InputEvent)e).getType().equals(InputEvent.Type.touchDown))
                        return false;
                    scene.addSegment(new SceneSegment(buttonTable, Actions.hide()));
                    addText("Great choice!");
                    scene.addSegment(new SceneSegment(dialogBox, Actions.hide()));
                    scene.addSegment( new SceneSegment(background, Actions.fadeOut(1)));
                    scene.addSegment(new SceneSegment(background, Actions.run( () -> { })));
                    return false;
                }
        );

        TextButton option4 = new TextButton("Numeric Types", BaseGame.textButtonStyle);
        option4.addListener(
                (Event e) ->
                {
                    if(!(e instanceof InputEvent) || !((InputEvent)e).getType().equals(InputEvent.Type.touchDown))
                        return false;
                    scene.addSegment(new SceneSegment(buttonTable, Actions.hide()));
                    addText("Great choice!");
                    scene.addSegment(new SceneSegment(dialogBox, Actions.hide()));
                    scene.addSegment( new SceneSegment(background, Actions.fadeOut(1)));
                    scene.addSegment(new SceneSegment(background, Actions.run( () -> { })));
                    return false;
                }
        );

        buttonTable.clearChildren();
        buttonTable.add(option1);
        buttonTable.row();
        buttonTable.add(option2);
        buttonTable.row();
        buttonTable.add(option3);
        buttonTable.row();
        buttonTable.add(option4);

        scene.start();
    }

    @Override
    public void update(float dt) {
//        if(scene.isSceneFinished())
//            BaseGame.setActiveScreen(new MenuScreen());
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
}
