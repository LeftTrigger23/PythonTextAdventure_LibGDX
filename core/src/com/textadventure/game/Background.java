package com.textadventure.game;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.scenes.scene2d.Stage;

public class Background extends BaseActor {

    public Animation oceanBackground;
    public Animation firstStageBackground;

    public Background(float x, float y, Stage s) {
        super(x, y, s);

        oceanBackground = loadTexture("assets/StarfishGame/oceanside.png");
        firstStageBackground = loadTexture("assets/FirstStage.png");

        setSize(800, 600);
    }
}
