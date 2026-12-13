package com.textadventure.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;

public class MenuScreen extends BaseScreen {
    @Override
    public void initialize() {
        AdventureUi.fit(this);
        AdventureUi.backdrop(this, "menu");

        String player = PythonTextAdventure.playerName == null ? "Explorer" : PythonTextAdventure.playerName;

        uiTable.add(AdventureUi.kicker("PYTHON TEXT ADVENTURE", AdventureUi.ACCENT));
        uiTable.row();
        uiTable.add(AdventureUi.label("Trail Station", 1.15f, true)).padTop(2);
        uiTable.row();
        uiTable.add(AdventureUi.label("Restore the station with Python, one puzzle at a time.", 0.40f,
                AdventureUi.MUTED)).padBottom(30);
        uiTable.row();
        addOption(AdventureUi.button("1", "Start adventure", null, null, AdventureUi.Kind.PRIMARY,
                () -> keyDown(Keys.NUM_1)));
        addOption(AdventureUi.button("2", "Credits", () -> keyDown(Keys.NUM_2)));
        addOption(AdventureUi.button("3", "Quit", null, null, AdventureUi.Kind.QUIET, () -> keyDown(Keys.NUM_3)));
        Label welcome = AdventureUi.label("Playing as " + player, 0.34f, AdventureUi.MUTED);
        welcome.setEllipsis(true);
        uiTable.add(welcome).width(400).padTop(14);
        uiTable.row();
        uiTable.add(AdventureUi.keyHints("1-3", "Choose", "ENTER", "Start")).padTop(26);
    }

    private void addOption(Button button) {
        uiTable.add(button).size(400, 52).padBottom(10);
        uiTable.row();
    }

    @Override
    public boolean keyDown(int keyCode) {
        switch (keyCode) {
            case Keys.NUM_1:
            case Keys.NUMPAD_1:
            case Keys.ENTER:
            case Keys.S:
                BaseGame.setActiveScreen(new ComputerPrologue());
                break;
            case Keys.NUM_2:
            case Keys.NUMPAD_2:
            case Keys.C:
                BaseGame.setActiveScreen(new CreditScreen());
                break;
            case Keys.NUM_3:
            case Keys.NUMPAD_3:
            case Keys.Q:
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
