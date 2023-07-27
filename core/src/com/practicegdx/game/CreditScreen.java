package com.practicegdx.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.Align;

public class CreditScreen extends BaseScreen {
    Background background;
    @Override
    public void initialize() {

        background = new Background(0,0, mainStage);
        BaseActor.setWorldBounds(background);

        credits();

    }

    public void credits() {
        background.setAnimation(background.creditsBackground);

        Label.LabelStyle labelStyle = BaseGame.labelStyle;
        labelStyle.fontColor = Color.CORAL;

        Label titleLabel = new Label("Credits", labelStyle);
        titleLabel.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getWidth() / 12f);
        titleLabel.setPosition(0, Gdx.graphics.getHeight() - Gdx.graphics.getWidth() / 12f * 2);
        titleLabel.setAlignment(Align.center);
        uiStage.addActor(titleLabel);

        Label personLabel1 = new Label("Showvik Das", labelStyle);
        personLabel1.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getWidth() / 6f);
        personLabel1.setPosition(0, Gdx.graphics.getHeight() - Gdx.graphics.getWidth() / 6f * 2);
        personLabel1.setAlignment(Align.center);
        uiStage.addActor(personLabel1);

        Label personLabel2 = new Label("Dr. Jeffery Clinton", labelStyle);
        personLabel2.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getWidth() / 4f);
        personLabel2.setPosition(0, Gdx.graphics.getHeight() - Gdx.graphics.getWidth() / 4f * 2);
        personLabel2.setAlignment(Align.center);
        uiStage.addActor(personLabel2);

        TextButton menuButton = new TextButton("Menu", BaseGame.textButtonStyle);

        menuButton.addListener((Event e) ->
        {
            if(!(e instanceof InputEvent) || !((InputEvent)e).getType().equals(InputEvent.Type.touchDown))
                return false;

            StarfishGame.setActiveScreen(new MenuScreen());
            return false;
        });

        TextButton gameButton = new TextButton("Game", BaseGame.textButtonStyle);

        gameButton.addListener((Event e) ->
        {
            if(!(e instanceof InputEvent) || !((InputEvent)e).getType().equals(InputEvent.Type.touchDown))
                return false;

            StarfishGame.setActiveScreen(new LevelScreen());
            return false;
        });

        menuButton.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getWidth() / 2.1f);
        menuButton.setPosition(0, Gdx.graphics.getHeight() - Gdx.graphics.getWidth() / 2f * 2);
        menuButton.align(Align.center);

        gameButton.setPosition(0, Gdx.graphics.getHeight() - Gdx.graphics.getWidth() / 1.5f * 2);
        gameButton.align(Align.center);

        uiStage.addActor(menuButton);
        uiStage.addActor(gameButton);

    }


    @Override
    public void update(float dt) {

    }

    public boolean keyDown(int keyCode) {

        if(keyCode == Input.Keys.G)
            StarfishGame.setActiveScreen(new LevelScreen());
        if(keyCode == Input.Keys.E)
            StarfishGame.setActiveScreen(new MenuScreen());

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
