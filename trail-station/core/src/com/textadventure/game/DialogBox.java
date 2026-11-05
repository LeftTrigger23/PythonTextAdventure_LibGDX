package com.textadventure.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.utils.Align;

public class DialogBox extends BaseActor {

    private static final float PADDING = 24;
    private static NinePatchDrawable adventurePanel;
    private final Label dialogLabel;
    private Image panel;
    private Label exampleLabel;
    private float preferredFontScale = 1f;
    private float bottomInset;

    public DialogBox(float x, float y, Stage stage) {
        this(x, y, stage, false);
    }

    public DialogBox(float x, float y, Stage stage, boolean adventureStyle) {
        super(x, y, stage);
        if (adventureStyle) {
            if (adventurePanel == null) {
                Texture texture = new Texture(Gdx.files.internal("dialog_boxes/adventure-panel.png"));
                texture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
                adventurePanel = new NinePatchDrawable(new NinePatch(texture, 18, 18, 18, 18));
            }
            panel = new Image(adventurePanel);
            panel.setTouchable(Touchable.disabled);
            addActor(panel);
            setSize(640, 150);

            exampleLabel = AdventureUi.label("", 0.43f, true);
            exampleLabel.setAlignment(Align.left);
            exampleLabel.setTouchable(Touchable.disabled);
            exampleLabel.setVisible(false);
            addActor(exampleLabel);
        } else {
            loadTexture("dialog_boxes/dialog-translucent.png");
        }

        dialogLabel = new Label("", BaseGame.labelStyle);
        dialogLabel.setWrap(true);
        dialogLabel.setAlignment(Align.topLeft);
        dialogLabel.setTouchable(Touchable.disabled);
        addActor(dialogLabel);
        setDialogSize(getWidth(), getHeight());
    }

    public void setDialogSize(float width, float height) {
        setSize(width, height);
        if (panel != null) {
            panel.setSize(width, height);
            exampleLabel.setBounds(PADDING, 12, width - 2 * PADDING, 30);
        }
        layoutText();
    }

    private void layoutText() {
        float padding = panel == null ? 16 : PADDING;
        float bottom = padding + bottomInset;
        if (exampleLabel != null && exampleLabel.isVisible()) {
            bottom = Math.max(bottom, 54);
        }
        dialogLabel.setBounds(padding, bottom, getWidth() - 2 * padding, getHeight() - padding - bottom);
        if (panel != null) {
            fitBodyText();
        }
    }

    private void fitBodyText() {
        dialogLabel.setFontScale(preferredFontScale);
        float availableHeight = dialogLabel.getHeight() - 4;
        for (float scale = preferredFontScale; dialogLabel.getPrefHeight() > availableHeight && scale > 0.30f;) {
            scale = Math.max(0.30f, scale - 0.025f);
            dialogLabel.setFontScale(scale);
        }
    }

    public void setText(String text) {
        dialogLabel.setText(text);
        if (exampleLabel != null) {
            exampleLabel.setVisible(false);
            layoutText();
        }
    }

    public void setExample(String example) {
        exampleLabel.setText("TRY IT   " + example);
        exampleLabel.setFontScale(0.43f);
        float preferredWidth = exampleLabel.getPrefWidth();
        if (preferredWidth > exampleLabel.getWidth()) {
            exampleLabel.setFontScale(0.43f * exampleLabel.getWidth() / preferredWidth);
        }
        exampleLabel.setVisible(true);
        layoutText();
    }

    public void setFontScale(float scale) {
        preferredFontScale = scale;
        dialogLabel.setFontScale(scale);
        layoutText();
    }

    public void reserveBottomSpace(float height) {
        bottomInset = height;
        layoutText();
    }

    public void setFontColor(Color color) {
        dialogLabel.setColor(color);
    }

    public void setBackgroundColor(Color color) {
        this.setColor(color);
    }

    public void alignTopLeft() {
        dialogLabel.setAlignment(Align.topLeft);
    }

    public void alignCenter() {
        dialogLabel.setAlignment(Align.center);
    }
}
