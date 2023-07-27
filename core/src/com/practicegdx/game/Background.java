package com.practicegdx.game;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.scenes.scene2d.Stage;

public class Background extends BaseActor {

    public Animation oceanBackground;
    public Animation creditsBackground;

    public Background(float x, float y, Stage s) {
        super(x, y, s);

        oceanBackground = loadTexture("assets/oceanside.png");
        creditsBackground = loadTexture("assets/credits.png");

        setSize(800, 600);
    }
}
