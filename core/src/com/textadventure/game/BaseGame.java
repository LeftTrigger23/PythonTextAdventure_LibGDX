package com.textadventure.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;


public abstract class BaseGame extends Game {

    private static BaseGame game;
    public static Label.LabelStyle labelStyle;
    public static Label.LabelStyle labelStyle1;
    public static TextButton.TextButtonStyle textButtonStyle;

    public static TextButton.TextButtonStyle textButtonStyle1;

    public BaseGame() {
        game = this;
    }

    public static void setActiveScreen(BaseScreen s) {
        game.setScreen(s);
    }

    public void create() {
        // prepare for multiple classes/stages to receive discrete input
        InputMultiplexer im = new InputMultiplexer();
        Gdx.input.setInputProcessor(im);

        FreeTypeFontGenerator fontGenerator = new FreeTypeFontGenerator(Gdx.files.internal("fonts/OpenSans.ttf"));

        FreeTypeFontParameter fontParameters = new FreeTypeFontParameter();
        fontParameters.size = 48;
        fontParameters.color = Color.WHITE;
        fontParameters.borderWidth = 2;
        fontParameters.borderColor = Color.BLACK;
        fontParameters.borderStraight = true;
        fontParameters.minFilter = TextureFilter.Linear;
        fontParameters.magFilter = TextureFilter.Linear;

        BitmapFont customFont = fontGenerator.generateFont(fontParameters);
        labelStyle = new Label.LabelStyle();
        labelStyle.font = customFont;

        FreeTypeFontGenerator fontGenerator1 = new FreeTypeFontGenerator(Gdx.files.internal("fonts/ChrustyRock.ttf"));

        FreeTypeFontParameter fontParameters1 = new FreeTypeFontParameter();
        fontParameters1.size = 50;
        fontParameters1.color = Color.WHITE;
        fontParameters1.borderStraight = true;
        fontParameters1.minFilter = TextureFilter.Linear;
        fontParameters1.magFilter = TextureFilter.Linear;

        BitmapFont customFont1 = fontGenerator1.generateFont(fontParameters1);
        labelStyle1 = new Label.LabelStyle();
        labelStyle1.font = customFont1;

        textButtonStyle = new TextButton.TextButtonStyle();
        Texture buttonTex = new Texture(Gdx.files.internal("buttons/tan.png"));
        NinePatch buttonPatch = new NinePatch(buttonTex, 15, 15, 15, 15);
        textButtonStyle.up = new NinePatchDrawable(buttonPatch);
        textButtonStyle.font = customFont1;
        textButtonStyle.fontColor = Color.GRAY;

        textButtonStyle1 = new TextButton.TextButtonStyle();
        Texture buttonTex1 = new Texture(Gdx.files.internal("buttons/green.png"));
        NinePatch buttonPatch1 = new NinePatch(buttonTex1, 15, 15, 15, 15);
        textButtonStyle1.up = new NinePatchDrawable(buttonPatch1);
        textButtonStyle1.font = customFont1;
        textButtonStyle1.fontColor = Color.GRAY;

    }
}
