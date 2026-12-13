package com.textadventure.game;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

public class LoginScreen extends BaseScreen {
    @Override
    public void initialize() {
        AdventureUi.fit(this);
        AdventureUi.backdrop(this, "player");

        Table card = AdventureUi.cardTable();
        card.pad(28, 32, 26, 32);
        card.defaults().center();
        card.add(AdventureUi.kicker("PYTHON TEXT ADVENTURE", AdventureUi.ACCENT));
        card.row();
        card.add(AdventureUi.label("Trail Station", 0.95f, true)).padTop(2);
        card.row();
        if (Gdx.app.getType() == Application.ApplicationType.Android) {
            card.add(AdventureUi.label("Choose how to start", 0.40f, AdventureUi.MUTED)).padBottom(22);
            card.row();
            card.add(AdventureUi.button(null, "Play as Explorer", null, null, AdventureUi.Kind.PRIMARY,
                    () -> start("Explorer"))).size(390, 56).padBottom(12);
            card.row();
            card.add(AdventureUi.button(null, "Enter a player name", this::askForName)).size(390, 56);
        } else {
            card.add(AdventureUi.label("Enter a player name to begin", 0.40f, AdventureUi.MUTED)).padBottom(22);
            card.row();
            ValidLogin login = new ValidLogin(this::start);
            card.add(login).width(390);
            uiTable.add(card);
            login.focusName();
            return;
        }
        uiTable.add(card);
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
        FirstStage.resetProgress();
        BaseGame.setActiveScreen(new MenuScreen());
    }

    @Override
    public void update(float dt) {
    }
}
