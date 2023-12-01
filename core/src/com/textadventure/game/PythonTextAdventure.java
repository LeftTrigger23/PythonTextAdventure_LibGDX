package com.textadventure.game;

import com.kotcrab.vis.ui.VisUI;
import com.textadventure.game.BaseClasses.BaseGame;
import com.textadventure.game.GameDataHandle.DataSaver;
import com.textadventure.game.GameDataHandle.GameData;
import com.textadventure.game.Intro.LoginScreen;


public class PythonTextAdventure extends BaseGame {
    public GameData gameData;
    public void create() {
        super.create();

        gameData = new GameData();
        DataSaver.loadGameData(gameData);

        BaseGame.setActiveScreen(new LoginScreen());
    }

    public void dispose() {
        super.dispose();
        VisUI.dispose();
    }

    public void render() {
        super.render();
    }

    public void resize(int width, int height) {
        super.resize(width, height);
    }

}
