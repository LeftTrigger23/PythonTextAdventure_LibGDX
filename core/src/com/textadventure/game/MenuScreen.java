package com.textadventure.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;

public class MenuScreen extends BaseScreen {

    @Override
    public void initialize() {
        BaseActor background = new BaseActor(0, 0, mainStage);
        background.loadTexture("background_images/title_background.png");
        background.setSize(800, 600);

        BaseActor title = new BaseActor(0, 0, mainStage);
        title.loadTexture("titles/game_title.png");
        title.setSize(700, 174);

        TextButton startButton = new TextButton("Start", BaseGame.textButtonStyle);

        startButton.addListener((Event e) ->
        {
           if(!(e instanceof InputEvent) || !((InputEvent)e).getType().equals(InputEvent.Type.touchDown))
               return false;

           PythonTextAdventure.setActiveScreen(new FirstStage());
           return false;
        });

        TextButton quitButton = new TextButton("Quit", BaseGame.textButtonStyle);

        quitButton.addListener((Event e) ->
        {
            if(!(e instanceof InputEvent) || !((InputEvent)e).getType().equals(InputEvent.Type.touchDown))
                return false;

            Gdx.app.exit();
            return false;
        });

        TextButton creditButton = new TextButton("Credits", BaseGame.textButtonStyle);

        creditButton.addListener((Event e) ->
        {
            if(!(e instanceof InputEvent) || !((InputEvent)e).getType().equals(InputEvent.Type.touchDown))
                return false;

            PythonTextAdventure.setActiveScreen(new CreditScreen());
            return false;
        });

        uiTable.add(title).colspan(3);
        uiTable.row();
        uiTable.add(startButton);
        uiTable.add(quitButton);
        uiTable.add(creditButton);
    }

    public void update(float dt) {

    }

    public boolean keyDown(int keyCode) {
        if(Gdx.input.isKeyPressed(Keys.ENTER) || Gdx.input.isKeyPressed(Keys.S))
            PythonTextAdventure.setActiveScreen(new FirstStage());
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
