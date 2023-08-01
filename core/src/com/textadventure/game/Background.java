package com.textadventure.game;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.scenes.scene2d.Stage;

public class Background extends BaseActor {

    public Animation oceanBackground;
    public Animation firstStageBackground;

    public Background(float x, float y, Stage s) {
        super(x, y, s);

        oceanBackground = loadTexture("StarfishGame/oceanside.png");
        firstStageBackground = loadTexture("background_images/FirstStage.png");

        setSize(800, 600);
    }
}
