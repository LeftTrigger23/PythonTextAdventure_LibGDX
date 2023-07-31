package com.textadventure.game.StarfishGame;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.textadventure.game.BaseActor;

public class Rock extends BaseActor {
    public Rock(float x, float y, Stage s) {
        super(x, y, s);
        loadTexture("assets/StarfishGame/rock.png");
        setBoundaryPolygon(8);
    }
}
