package com.textadventure.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;

public class MenuScreen extends BaseScreen {
    @Override
    public void initialize() {
        AdventureUi.fit(this);
        AdventureUi.backdrop(this, "menu");

        uiTable.add(AdventureUi.label("Python Text Adventure", 0.85f, true)).padBottom(8);
        uiTable.row();
        uiTable.add(AdventureUi.label("A story where Python helps you solve puzzles.", 0.43f, false)).padBottom(26);
        uiTable.row();
        addOption("1. Start adventure", () -> keyDown(Keys.NUM_1));
        addOption("2. Credits", () -> keyDown(Keys.NUM_2));
        addOption("3. Quit", () -> keyDown(Keys.NUM_3));
        uiTable.add(AdventureUi.label("CLICK OR PRESS A NUMBER", 0.35f, false)).padTop(12);
    }

    private void addOption(String text, Runnable select) {
        uiTable.add(AdventureUi.button(text, select)).size(440, 48).padBottom(8);
        uiTable.row();
    }

    @Override
    public boolean keyDown(int keyCode) {
        switch (keyCode) {
            case Keys.NUM_1:
            case Keys.ENTER:
            case Keys.S:
                BaseGame.setActiveScreen(new ComputerPrologue());
                break;
            case Keys.NUM_2:
            case Keys.C:
                BaseGame.setActiveScreen(new CreditScreen());
                break;
            case Keys.NUM_3:
            case Keys.Q:
            case Keys.ESCAPE:
                Gdx.app.exit();
                break;
            default:
                return false;
        }
        return true;
    }

    @Override
    public void update(float dt) {
    }
}
