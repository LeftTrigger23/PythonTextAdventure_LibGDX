package com.textadventure.game.Intro;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.textadventure.game.BaseClasses.BaseActor;
import com.textadventure.game.BaseClasses.BaseGame;
import com.textadventure.game.BaseClasses.BaseScreen;
import com.textadventure.game.PythonTextAdventure;

public class MenuScreen extends BaseScreen {
    ValidLogin validLogin;
    @Override
    public void initialize() {


        BaseActor background = new BaseActor(0, 0, mainStage);
        background.loadTexture("background_images/background.png");
        mainStage.addActor(background);
        background.setSize(800, 600);

        BaseActor title = new BaseActor(0, 0, mainStage);
        title.loadTexture("titles/game_title.png");
        title.centerAtPosition(400, 300);
        background.addActor(title);



        Gdx.app.log("MenuScreen", "playerName: " + validLogin.getPlayerName());

        TextButton startButton = new TextButton("Start", BaseGame.textButtonStyle);

        startButton.addListener(new ClickListener() {
           @Override
           public void clicked(InputEvent event, float x, float y) {

               PythonTextAdventure.setActiveScreen(new ComputerPrologueScreen());
           }
        });

        TextButton quitButton = new TextButton("Quit", BaseGame.textButtonStyle);

        quitButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                Gdx.app.exit();
            }

        });

        TextButton creditButton = new TextButton("Credits", BaseGame.textButtonStyle);

        creditButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {

                PythonTextAdventure.setActiveScreen(new CreditScreen());
            }
        });

        uiTable.add(title).colspan(3);
        uiTable.row();
        uiTable.add(startButton);
        uiTable.add(quitButton);
        uiTable.add(creditButton);
    }

    public void update(float dt) {

    }

    @Override
    public void show() {
        InputMultiplexer inputMultiplexer = new InputMultiplexer();
        inputMultiplexer.addProcessor(uiStage);
        inputMultiplexer.addProcessor(this);
        Gdx.input.setInputProcessor(inputMultiplexer);
    }

    public boolean keyDown(int keyCode) {
        if(Gdx.input.isKeyPressed(Keys.ENTER) || Gdx.input.isKeyPressed(Keys.S))
            PythonTextAdventure.setActiveScreen(new ComputerPrologueScreen());
        if(Gdx.input.isKeyPressed(Keys.ESCAPE) || Gdx.input.isKeyPressed(Keys.Q))
            Gdx.app.exit();
        if(Gdx.input.isKeyPressed(Keys.C))
            PythonTextAdventure.setActiveScreen(new CreditScreen());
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
