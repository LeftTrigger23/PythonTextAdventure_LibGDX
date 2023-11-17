package com.textadventure.game.Intro;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.kotcrab.vis.ui.util.TableUtils;
import com.kotcrab.vis.ui.util.dialog.Dialogs;
import com.kotcrab.vis.ui.util.form.SimpleFormValidator;
import com.kotcrab.vis.ui.widget.VisLabel;
import com.kotcrab.vis.ui.widget.VisTable;
import com.kotcrab.vis.ui.widget.VisTextButton;
import com.kotcrab.vis.ui.widget.VisValidatableTextField;
import com.kotcrab.vis.ui.widget.VisWindow;
import com.textadventure.game.DataSaver;
import com.textadventure.game.GameData;
import com.textadventure.game.PythonTextAdventure;

public class ValidLogin extends VisWindow {


    static GameData gameData;
    VisValidatableTextField user;

    private LoginCallback loginCallback;

    public ValidLogin(GameData gameData) {
        super("Login");

        this.gameData = gameData;


        TableUtils.setSpacingDefaults(this);
        defaults().padRight(1);
        defaults().padLeft(1);
        columnDefaults(0).left();

        VisTextButton signInButton = new VisTextButton("Sign-in");
        VisTextButton registerButton = new VisTextButton("Register");
        user = new VisValidatableTextField();

        VisLabel errLabel = new VisLabel();
        errLabel.setColor(Color.RED);

        VisTable visTable = new VisTable(true);
        visTable.add(errLabel).expand().fill();
        visTable.add(signInButton);
        visTable.add(registerButton);

        add(new VisLabel("Player Name: "));
        add(user).expand().fill();
        row();
        add(visTable).fill().expand().colspan(3).padBottom(3);


        SimpleFormValidator simpleFormValidator = new SimpleFormValidator(signInButton, errLabel,"smooth");
        simpleFormValidator.notEmpty(user, "Player Name cannot be empty");

        SimpleFormValidator simpleFormValidator1 = new SimpleFormValidator(registerButton, errLabel, "smooth");
        simpleFormValidator1.notEmpty(user, "");

        signInButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Dialogs.showOKDialog(getStage(), "", "Success!");

                gameData.setPlayerName(user.getText());
                gameData.setSceneDone(true);

                PythonTextAdventure.setActiveScreen(new MenuScreen());

                Gdx.app.log("Login","Logged in as: " + gameData.getPlayerName());
                Gdx.app.log("Login","Scene status: " + gameData.getSceneDone());

                Gdx.app.log("Login","playerName: " + getPlayerName());

                DataSaver.saveGameData(gameData);
            }

        });

        registerButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Dialogs.showOKDialog(getStage(), "", "You have registered successfully!");
                gameData.setPlayerName(user.getText());
                gameData.setSceneDone(true);

                Gdx.app.log("Register","Registered as: " + gameData.getPlayerName());
                Gdx.app.log("Register","Scene status: " + gameData.getSceneDone());

                DataSaver.saveGameData(gameData);

            }
        });


        pack();
        setSize(getWidth() + 60, getHeight());
        setPosition(-250, -30);


    }

    public void setLoginCallback(LoginCallback callback) {
        this.loginCallback = callback;
    }

    private void signIn() {
        if(loginCallback != null) {
            loginCallback.OnSignIn();
        }
    }

    public static String getPlayerName() {
        return gameData.getPlayerName();
    }
}
