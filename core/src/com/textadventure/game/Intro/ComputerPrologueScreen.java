package com.textadventure.game.Intro;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.kotcrab.vis.ui.VisUI;
import com.textadventure.game.BackgroundAndDialog.Background;
import com.textadventure.game.BackgroundAndDialog.DialogBox;
import com.textadventure.game.BaseClasses.BaseActor;
import com.textadventure.game.BaseClasses.BaseScreen;
import com.textadventure.game.GameData;
import com.textadventure.game.SceneActions.Scene;
import com.textadventure.game.SceneActions.SceneActions;
import com.textadventure.game.SceneActions.SceneSegment;

public class ComputerPrologueScreen extends BaseScreen implements LoginCallback {

    Scene scene;
    BaseActor continueKey;
    DialogBox dialogBox;
    Background background;

    GameData gameData;
    private ValidLogin validLogin;

    public void initialize() {
        background = new Background(0, 0, mainStage);
        background.setOpacity(0);
        BaseActor.setWorldBounds(background);


        dialogBox = new DialogBox(0, 0, uiStage);
        dialogBox.setDialogSize(600, 350);
        dialogBox.setBackgroundColor(new Color(0.6f, 0.6f, 0.8f, 1));
        dialogBox.setFontScale(0.75f);
        dialogBox.setVisible(false);

        uiTable.add(dialogBox).expandX().expandY().bottom();

        continueKey = new BaseActor(0, 0, uiStage);
        continueKey.loadTexture("buttons/key-C.png");
        continueKey.setSize(32, 32);
        continueKey.setVisible(false);

        dialogBox.addActor(continueKey);
        continueKey.setPosition(dialogBox.getWidth() - continueKey.getWidth(), 0);

        scene = new Scene();
        mainStage.addActor(scene);

        validLogin = new ValidLogin(gameData);
        validLogin.setLoginCallback(this);

        gameData = new GameData();

        Scene1();
    }

    public void textSequence(String s) {
        scene.addSegment( new SceneSegment(dialogBox, SceneActions.typeWriter(s)));
        scene.addSegment( new SceneSegment(continueKey, Actions.show()));
        scene.addSegment( new SceneSegment(background, SceneActions.pause()));
        scene.addSegment( new SceneSegment(continueKey, Actions.hide()));
    }


    public void Scene1() {
        background.setAnimation(background.binaryBackground);
        scene.clearSegment();
        dialogBox.setText("");

        scene.addSegment(new SceneSegment(background, Actions.fadeIn(1)));
        scene.addSegment(new SceneSegment(dialogBox, Actions.show()));



//        textSequence("Hello adventurer! Welcome to Python Text Adventure.");
//        textSequence("An exciting world of computers and programming awaits you!");
//        textSequence("Understanding the fundamentals of computing is essential to unlocking limitless possibilities.");
//
//        textSequence("Whether you are a tech enthusiast or just want to learn about programming, this journey promises to be both informative and invigorating.");
//        textSequence("In this introductory course, we will be learning about the basics of hardware and software.");
//        textSequence("How programming can be used to solve problems and gain an understanding of computers.");
//        textSequence("Through hands-on exercises, you can harness the power of programming to solve practical problems and unleash your creativity.");
//        textSequence("An endless opportunity of discovery and innovation lies in the realm of computers and programming.");
//        textSequence("We cannot wait for you to embark on this journey!");

        scene.addSegment(new SceneSegment(dialogBox, Actions.hide()));
        scene.addSegment(new SceneSegment(background, Actions.fadeOut(1)));

        scene.addSegment( new SceneSegment(background, Actions.run(() -> Scene2()) ));

        //scene.addSegment(new SceneSegment(background, Actions.run(() -> BaseGame.setActiveScreen(new MenuScreen()))));

        scene.start();
    }

    public void Scene2() {
        background.setAnimation(background.binaryBackground);
        scene.clearSegment();
        dialogBox.setText("");

        scene.addSegment(new SceneSegment(background, Actions.fadeIn(1)));
        scene.addSegment(new SceneSegment(dialogBox, Actions.show()));




        scene.start();
    }

//    public void render() {
//        Gdx.gl.glClearColor(0, 0, 0, 0);
//        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
//
//        uiStage.act();
//        uiStage.draw();
//    }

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

    @Override
    public void OnSignIn(String playerName) {
        Gdx.app.log("OnSignIn", "Player signed in with name: " + playerName);

        gameData.setPlayerName(playerName);

        textSequence("Your name is " + gameData.getPlayerName());
    }

    @Override
    public void dispose() {
        VisUI.dispose();
    }
}
