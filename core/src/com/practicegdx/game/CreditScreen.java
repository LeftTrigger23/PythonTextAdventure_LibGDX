package com.practicegdx.game;

import com.badlogic.gdx.graphics.Color;

public class CreditScreen extends BaseScreen {

    Scene scene;
    @Override
    public void initialize() {

        DialogBox dialogBox = new DialogBox(0, 0, uiStage);
        dialogBox.setDialogSize(600, 200);
        dialogBox.setBackgroundColor(new Color(0.6f, 0.6f, 0.8f, 1));
        dialogBox.setFontScale(0.75f);
        dialogBox.setVisible(false);

        uiTable.add(dialogBox).expandX().expandY().bottom();

        scene = new Scene();
        mainStage.addActor(scene);

        scene.addSegment(new SceneSegment(dialogBox, SceneActions.setText("Showvik Das")));
        scene.addSegment(new SceneSegment(dialogBox, SceneActions.setText("Dr. Jeffery Clinton")));
    }

    @Override
    public void update(float dt) {
        if(scene.isSceneFinished())
            BaseGame.setActiveScreen(new LevelScreen());
    }

    @Override
    public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean scrolled(float amountX, float amountY) {
        return false;
    }
}
