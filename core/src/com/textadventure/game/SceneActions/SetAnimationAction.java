package com.textadventure.game.SceneActions;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.textadventure.game.BaseClasses.BaseActor;

public class SetAnimationAction extends Action {
    protected  Animation animationToDisplay;

    protected SetAnimationAction(Animation a) {
        animationToDisplay = a;
    }

    public boolean act(float dt) {
        BaseActor ba = (BaseActor) target;
        ba.setAnimation(animationToDisplay);
        return true; // action has been completed
    }
}
