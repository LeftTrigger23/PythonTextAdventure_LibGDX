package com.textadventure.game;

public class PythonTextAdventure extends BaseGame {
    public void create() {
        super.create();
        setActiveScreen(new MenuScreen());
    }

}
