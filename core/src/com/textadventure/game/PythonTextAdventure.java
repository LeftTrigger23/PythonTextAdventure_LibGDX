package com.textadventure.game;

import com.textadventure.game.BaseClasses.BaseGame;
import com.textadventure.game.InitialScenes.LoginScreen;
import com.textadventure.game.InitialScenes.MenuScreen;

public class PythonTextAdventure extends BaseGame {
    public void create() {
        super.create();
        BaseGame.setActiveScreen(new MenuScreen());
    }

    public void dispose() {
        super.dispose();
    }

    public void render() {
        super.render();
    }

    public void resize(int width, int height) {
        super.resize(width, height);
    }

}
