package com.textadventure.game;

public class PythonTextAdventure extends BaseGame {

    static String playerName;

    public void create() {
        super.create();
        setActiveScreen(new LoginScreen());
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
