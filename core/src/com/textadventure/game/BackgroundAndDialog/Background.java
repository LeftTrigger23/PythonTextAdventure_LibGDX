package com.textadventure.game.BackgroundAndDialog;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.textadventure.game.BaseClasses.BaseActor;

public class Background extends BaseActor {

    public Animation oceanBackground;
    public Animation binaryBackground;

    public Background(float x, float y, Stage s) {
        super(x, y, s);

        oceanBackground = loadTexture("StarfishGame/oceanside.png");
        binaryBackground = loadTexture("background_images/ComputerPrologue.png");

        setSize(800, 600);
    }
}
