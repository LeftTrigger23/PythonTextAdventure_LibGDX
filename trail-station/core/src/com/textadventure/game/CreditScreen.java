package com.textadventure.game;

import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

public class CreditScreen extends BaseScreen {
    @Override
    public void initialize() {
        AdventureUi.fit(this);
        AdventureUi.backdrop(this, "credits");

        Table names = AdventureUi.cardTable();
        names.defaults().center();
        names.add(AdventureUi.label("Showvik Das", 0.56f, AdventureUi.TEXT));
        names.row();
        names.add(AdventureUi.label("Dr. Clinton Jeffery", 0.56f, AdventureUi.TEXT)).padTop(6);
        names.row();
        names.add(AdventureUi.label("Photography from Pexels", 0.32f, AdventureUi.MUTED)).padTop(14);

        uiTable.add(AdventureUi.kicker("TRAIL STATION", AdventureUi.ACCENT));
        uiTable.row();
        uiTable.add(AdventureUi.label("Credits", 0.85f, true)).padBottom(16);
        uiTable.row();
        uiTable.add(names).width(440).padBottom(22);
        uiTable.row();
        uiTable.add(AdventureUi.button("1", "Main menu", () -> keyDown(Keys.NUM_1)))
                .size(400, 52).padBottom(10);
        uiTable.row();
        uiTable.add(AdventureUi.button("2", "Start adventure", null, null, AdventureUi.Kind.PRIMARY,
                () -> keyDown(Keys.NUM_2))).size(400, 52);
        uiTable.row();
        uiTable.add(AdventureUi.keyHints("1-2", "Choose", "ESC", "Main menu")).padTop(26);
    }

    @Override
    public boolean keyDown(int keyCode) {
        switch (keyCode) {
            case Keys.NUM_1:
            case Keys.M:
            case Keys.ESCAPE:
                BaseGame.setActiveScreen(new MenuScreen());
                break;
            case Keys.NUM_2:
            case Keys.G:
                BaseGame.setActiveScreen(new ComputerPrologue());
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
