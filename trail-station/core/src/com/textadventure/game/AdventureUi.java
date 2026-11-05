package com.textadventure.game;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScalingViewport;

final class AdventureUi {
    private static NinePatchDrawable controlPanel;
    private static Skin inputSkin;

    private AdventureUi() {
    }

    static void fit(BaseScreen screen) {
        if (Gdx.app.getType() == Application.ApplicationType.Android) {
            screen.mainStage.setViewport(new ScalingViewport(Scaling.fill, 800, 600));
        } else {
            screen.mainStage.setViewport(new FitViewport(800, 600));
        }
        screen.uiStage.setViewport(new FitViewport(800, 600));
    }

    static BaseActor backdrop(BaseScreen screen, String name) {
        BaseActor actor = new BaseActor(0, 0, screen.mainStage);
        actor.loadTexture("adventure/" + name + ".jpg");
        actor.setSize(800, 600);
        actor.setColor(0.52f, 0.56f, 0.64f, 1);
        return actor;
    }

    private static NinePatchDrawable panel(Color tint) {
        if (controlPanel == null) {
            Texture texture = new Texture(Gdx.files.internal("dialog_boxes/adventure-panel.png"));
            texture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
            controlPanel = new NinePatchDrawable(new NinePatch(texture, 18, 18, 18, 18));
        }
        return controlPanel.tint(tint);
    }

    static TextField playerField() {
        if (inputSkin == null) {
            inputSkin = new Skin(Gdx.files.internal("skin/uiskin.json"));
        }
        TextField.TextFieldStyle style = new TextField.TextFieldStyle(inputSkin.get(TextField.TextFieldStyle.class));
        style.background = panel(Color.WHITE);
        style.focusedBackground = panel(Color.valueOf("B2EEFF"));
        style.messageFontColor = Color.valueOf("BBC9DA");
        TextField field = new TextField("", style);
        field.setMessageText("Type your player name");
        field.setMaxLength(32);
        return field;
    }

    static Label label(String text, float scale, boolean accent) {
        Label label = new Label(text, BaseGame.labelStyle);
        label.setAlignment(Align.center);
        label.setFontScale(scale);
        if (accent) {
            label.setColor(Color.valueOf("FFE3A3"));
        }
        return label;
    }

    static TextButton button(String text, Runnable select) {
        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.font = BaseGame.labelStyle.font;
        style.fontColor = Color.valueOf("F3F7FF");
        style.up = panel(Color.WHITE);
        style.over = panel(Color.valueOf("B2EEFF"));
        style.overFontColor = Color.valueOf("FFE3A3");
        style.down = panel(Color.valueOf("76A7CC"));
        TextButton button = new TextButton(text, style);
        button.getLabel().setFontScale(0.54f);
        button.getLabel().setAlignment(Align.left);
        button.getLabelCell().padLeft(22).padRight(22);
        button.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                select.run();
            }
        });
        return button;
    }
}
