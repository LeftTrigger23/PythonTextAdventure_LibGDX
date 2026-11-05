package com.textadventure.game;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

public class LoginScreen extends BaseScreen {
    @Override
    public void initialize() {
        AdventureUi.fit(this);
        AdventureUi.backdrop(this, "player");

        uiTable.add(AdventureUi.label("Python Text Adventure", 0.85f, true)).padBottom(8);
        uiTable.row();
        if (Gdx.app.getType() == Application.ApplicationType.Android) {
            uiTable.add(AdventureUi.label("Choose how to start", 0.45f, false)).padBottom(24);
            uiTable.row();
            uiTable.add(AdventureUi.button("Play as Explorer", () -> start("Explorer")))
                    .size(390, 56).padBottom(12);
            uiTable.row();
            uiTable.add(AdventureUi.button("Enter a player name", this::askForName)).size(390, 56);
        } else {
            uiTable.add(AdventureUi.label("Enter a player name to begin", 0.45f, false)).padBottom(24);
            uiTable.row();
            ValidLogin login = new ValidLogin(this::start);
            uiTable.add(login).minWidth(390);
            login.focusName();
        }
    }

    private void askForName() {
        Gdx.input.getTextInput(new Input.TextInputListener() {
            @Override
            public void input(String text) {
                String name = text.trim();
                if (!name.isEmpty()) {
                    start(name.substring(0, Math.min(32, name.length())));
                }
            }

            @Override
            public void canceled() {
            }
        }, "Player name", "", "Explorer");
    }

    private void start(String name) {
        PythonTextAdventure.playerName = name;
        BaseGame.setActiveScreen(new MenuScreen());
    }

    @Override
    public void update(float dt) {
    }
}
