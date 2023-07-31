package com.textadventure.game.StarfishGame;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.textadventure.game.Background;
import com.textadventure.game.BaseActor;
import com.textadventure.game.BaseGame;
import com.textadventure.game.BaseScreen;
import com.textadventure.game.DialogBox;
import com.textadventure.game.Scene;
import com.textadventure.game.SceneActions;
import com.textadventure.game.SceneSegment;

public class StoryScreen extends BaseScreen {

    Scene scene;
    BaseActor continueKey;
    DialogBox dialogBox;
    Background background;
    BaseActor turtle;

    public void initialize() {
        background = new Background(0, 0, mainStage);
        background.setOpacity(0);
        BaseActor.setWorldBounds(background);

        turtle  = new BaseActor(0, 0, mainStage);
        turtle.loadTexture("assets/Starfishgame/turtle-big.png");
        turtle.setPosition(-turtle.getWidth(), 0);

        dialogBox = new DialogBox(0, 0, uiStage);
        dialogBox.setDialogSize(600, 200);
        dialogBox.setBackgroundColor(new Color(0.6f, 0.6f, 0.8f, 1));
        dialogBox.setFontScale(0.75f);
        dialogBox.setVisible(false);

        uiTable.add(dialogBox).expandX().expandY().bottom();

        continueKey = new BaseActor(0, 0, uiStage);
        continueKey.loadTexture("assets/key-C.png");
        continueKey.setSize(32, 32);
        continueKey.setVisible(false);

        dialogBox.addActor(continueKey);
        continueKey.setPosition(dialogBox.getWidth() - continueKey.getWidth(), 0);

        scene = new Scene();
        mainStage.addActor(scene);

        turtleStory();
    }

    public void turtleStory() {
        background.setAnimation(background.oceanBackground);
        scene.clearSegment();
        dialogBox.setText("");

        scene.addSegment(new SceneSegment(background, Actions.fadeIn(1)));
        scene.addSegment(new SceneSegment(turtle, SceneActions.moveToScreenCenter(2)));
        scene.addSegment(new SceneSegment(dialogBox, Actions.show()));

        scene.addSegment(new SceneSegment(dialogBox, SceneActions.setText("I want to be the very best...Starfish Collector!")));

        scene.addSegment(new SceneSegment(continueKey, Actions.show()));
        scene.addSegment(new SceneSegment(background, SceneActions.pause()));
        scene.addSegment(new SceneSegment(continueKey, Actions.hide()));

        scene.addSegment(new SceneSegment(dialogBox, SceneActions.setText("I've to collect them all!")));

        scene.addSegment(new SceneSegment(continueKey, Actions.show()));
        scene.addSegment(new SceneSegment(background, SceneActions.pause()));
        scene.addSegment(new SceneSegment(continueKey, Actions.hide()));

        scene.addSegment(new SceneSegment(dialogBox, Actions.hide()));
        scene.addSegment(new SceneSegment(turtle, SceneActions.moveToOutsideRight(1)));
        scene.addSegment(new SceneSegment(background, Actions.fadeOut(1)));

        scene.start();
    }

    public void update(float dt) {
        if(scene.isSceneFinished())
            BaseGame.setActiveScreen(new LevelScreen());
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
