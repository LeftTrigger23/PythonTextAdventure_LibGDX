package com.textadventure.game.Intro;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.textadventure.game.BaseClasses.BaseActor;
import com.textadventure.game.BaseClasses.BaseGame;
import com.textadventure.game.BaseClasses.BaseScreen;
import com.textadventure.game.PythonTextAdventure;

public class CreditScreen extends BaseScreen {

    BaseActor background;
    BaseActor credit_title;
    BaseActor personLabel1;
    BaseActor personLabel2;
    @Override
    public void initialize() {

        background = new BaseActor(0,0, mainStage);
        background.loadTexture("background_images/sky2.jpg");
        mainStage.addActor(background);
        background.setSize(800, 600);

        credit_title = new BaseActor(0,0, mainStage);
        credit_title.loadTexture("titles/credit_title.png");
        credit_title.setSize(400, 200);

        personLabel1 = new BaseActor(0, 0, mainStage);
        personLabel1.loadTexture("titles/person1.png");
        personLabel1.setSize(300, 200);

        personLabel2 = new BaseActor(0, 0, mainStage);
        personLabel2.loadTexture("titles/person2.png");
        personLabel2.setSize(300, 200);

        credits();
    }

    public void credits() {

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

            PythonTextAdventure.setActiveScreen(new ComputerPrologueScreen());
            return false;
        });


        uiTable.add(credit_title).colspan(5);
        uiTable.row();
        uiTable.add(personLabel1);
        uiTable.add(personLabel2);
        uiTable.row();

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
            PythonTextAdventure.setActiveScreen(new ComputerPrologueScreen());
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
