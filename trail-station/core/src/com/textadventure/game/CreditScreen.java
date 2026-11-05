package com.textadventure.game;

import com.badlogic.gdx.Input.Keys;

public class CreditScreen extends BaseScreen {
    @Override
    public void initialize() {
        AdventureUi.fit(this);
        AdventureUi.backdrop(this, "credits");

        DialogBox names = new DialogBox(0, 0, uiStage, true);
        names.setDialogSize(440, 132);
        names.setFontScale(0.62f);
        names.alignCenter();
        names.setText("Showvik Das\nDr. Clinton Jeffery");

        uiTable.add(AdventureUi.label("Credits", 0.85f, true)).padBottom(16);
        uiTable.row();
        uiTable.add(names).size(440, 132).padBottom(20);
        uiTable.row();
        uiTable.add(AdventureUi.button("1. Main menu", () -> keyDown(Keys.NUM_1)))
                .size(440, 52).padBottom(8);
        uiTable.row();
        uiTable.add(AdventureUi.button("2. Start adventure", () -> keyDown(Keys.NUM_2)))
                .size(440, 52);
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
