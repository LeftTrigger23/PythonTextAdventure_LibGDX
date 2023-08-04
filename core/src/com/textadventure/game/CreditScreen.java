package com.textadventure.game;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;

public class CreditScreen extends BaseScreen {

    BaseActor background;
    BaseActor credit_title;
    BaseActor personLabel1;
    BaseActor personLabel2;
    @Override
    public void initialize() {

        background = new BaseActor(0,0, mainStage);
        background.loadTexture("background_images/sky2.jpg");
        background.setSize(800, 600);
        //BaseActor.setWorldBounds(background);

        credit_title = new BaseActor(0,0, mainStage);
        credit_title.loadTexture("titles/credit_title.png");
        credit_title.setSize(400, 200);
        //credit_title.setPosition(0, Gdx.graphics.getHeight() - Gdx.graphics.getWidth() / 12f * 2);
        //BaseActor.setWorldBounds(credit_title);

        personLabel1 = new BaseActor(0, 0, mainStage);
        personLabel1.loadTexture("titles/person1.png");
        personLabel1.setSize(300, 200);

        personLabel2 = new BaseActor(0, 0, mainStage);
        personLabel2.loadTexture("titles/person2.png");
        personLabel2.setSize(300, 200);




        credits();

    }

    public void credits() {

//        Label.LabelStyle labelStyle = BaseGame.labelStyle;
//        labelStyle.fontColor = Color.CORAL;
//
//        Label.LabelStyle customLabelStyle = BaseGame.labelStyle1;
//        customLabelStyle.fontColor = Color.BLACK;

//        Label titleLabel = new Label("Credits", customLabelStyle);
//        titleLabel.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getWidth() / 12f);
//        titleLabel.setPosition(0, Gdx.graphics.getHeight() - Gdx.graphics.getWidth() / 12f * 2);
//        titleLabel.setAlignment(Align.center);
//        titleLabel.setFontScale(2.5f, 2.5f);

//        Label personLabel1 = new Label("Showvik Das", labelStyle);
//        personLabel1.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getWidth() / 5f);
//        personLabel1.setPosition(0, Gdx.graphics.getHeight() - Gdx.graphics.getWidth() / 5f * 2);
//        personLabel1.setAlignment(Align.center);
//        personLabel1.setFontScale(0.65f, 0.65f);
//
//        Label personLabel2 = new Label("Dr. Jeffery Clinton", labelStyle);
//        personLabel2.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getWidth() / 4f);
//        personLabel2.setPosition(0, Gdx.graphics.getHeight() - Gdx.graphics.getWidth() / 4f * 2);
//        personLabel2.setAlignment(Align.center);
//        personLabel2.setFontScale(0.65f, 0.65f);

        TextButton menuButton = new TextButton("Menu", BaseGame.textButtonStyle);

        menuButton.addListener((Event e) ->
        {
            if(!(e instanceof InputEvent) || !((InputEvent)e).getType().equals(InputEvent.Type.touchDown))
                return false;

            PythonTextAdventure.setActiveScreen(new MenuScreen());
            return false;
        });

        TextButton gameButton = new TextButton("Game", BaseGame.textButtonStyle);

        gameButton.addListener((Event e) ->
        {
            if(!(e instanceof InputEvent) || !((InputEvent)e).getType().equals(InputEvent.Type.touchDown))
                return false;

            PythonTextAdventure.setActiveScreen(new FirstStage());
            return false;
        });


        uiTable.add(credit_title).colspan(5);
        uiTable.row();
        uiTable.add(personLabel1);
        uiTable.add(personLabel2);
        uiTable.row();


//        menuButton.setPosition(Gdx.graphics.getWidth() / 5f, Gdx.graphics.getWidth() / 8f);
//        gameButton.setPosition(Gdx.graphics.getWidth() / 1.75f, Gdx.graphics.getWidth() / 8f);

        uiTable.add(menuButton);
        uiTable.add(gameButton);

    }


    @Override
    public void update(float dt) {

    }

    public boolean keyDown(int keyCode) {
        if(keyCode == Input.Keys.M)
            PythonTextAdventure.setActiveScreen(new MenuScreen());
        if(keyCode == Input.Keys.G)
            PythonTextAdventure.setActiveScreen(new FirstStage());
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
