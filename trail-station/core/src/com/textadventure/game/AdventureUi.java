package com.textadventure.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.ExtendViewport;

/** Shared look for every screen: colors, rounded panels drawn in code, buttons and backgrounds. */
final class AdventureUi {
    static final float WORLD_WIDTH = 800;
    static final float WORLD_HEIGHT = 600;

    static final Color TEXT = Color.valueOf("F1F5F9");
    static final Color MUTED = Color.valueOf("94A3B8");
    static final Color ACCENT = Color.valueOf("38BDF8");
    static final Color GOLD = Color.valueOf("FCD34D");
    static final Color SUCCESS = Color.valueOf("34D399");
    static final Color ERROR = Color.valueOf("F87171");
    static final Color CODE = Color.valueOf("A7F3D0");
    static final Color INK = Color.valueOf("0B1220");

    /** Panels are drawn at twice their world size so corners stay sharp on Retina screens. */
    private static final int DETAIL = 2;
    private static final ObjectMap<String, Texture> textures = new ObjectMap<>();
    private static BitmapFont inputFont;

    private AdventureUi() {
    }

    // ---- screen setup ----------------------------------------------------------------

    /** Fills any window shape with no black bars and fades the screen in. */
    static void fit(BaseScreen screen) {
        screen.mainStage.setViewport(new ExtendViewport(WORLD_WIDTH, WORLD_HEIGHT));
        screen.uiStage.setViewport(new ExtendViewport(WORLD_WIDTH, WORLD_HEIGHT));
        screen.uiStage.getRoot().getColor().a = 0;
        screen.uiStage.getRoot().addAction(Actions.fadeIn(0.3f));
    }

    /** A photo that covers the whole window, under a dark gradient that keeps text readable. */
    static Actor backdrop(BaseScreen screen, String name) {
        Texture photo = textures.get("photo-" + name);
        if (photo == null) {
            photo = new Texture(Gdx.files.internal("adventure/" + name + ".jpg"));
            photo.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
            textures.put("photo-" + name, photo);
        }
        CoverImage image = new CoverImage(new TextureRegionDrawable(new TextureRegion(photo)), Scaling.fill);
        screen.mainStage.addActor(image);
        CoverImage shade = new CoverImage(new TextureRegionDrawable(new TextureRegion(gradient())), Scaling.stretch);
        screen.mainStage.addActor(shade);
        return image;
    }

    private static final class CoverImage extends Image {
        CoverImage(Drawable drawable, Scaling scaling) {
            super(drawable, scaling, Align.center);
        }

        @Override
        public void act(float delta) {
            super.act(delta);
            Stage stage = getStage();
            if (stage != null) {
                setBounds(0, 0, stage.getViewport().getWorldWidth(), stage.getViewport().getWorldHeight());
            }
        }
    }

    // ---- text ------------------------------------------------------------------------

    static Label label(String text, float scale, Color color) {
        Label label = new Label(text, BaseGame.labelStyle);
        label.setFontScale(scale);
        label.setColor(color);
        label.setAlignment(Align.center);
        return label;
    }

    static Label label(String text, float scale, boolean accent) {
        return label(text, scale, accent ? GOLD : TEXT);
    }

    /** Wrapped body text; give its cell a width. */
    static Label body(String text, float scale) {
        Label label = label(text, scale, TEXT);
        label.setAlignment(Align.topLeft);
        label.setWrap(true);
        return label;
    }

    /** Small uppercase line above a heading, such as "MISSION 2 OF 4". */
    static Label kicker(String text, Color color) {
        return label(text, 0.30f, color);
    }

    // ---- panels ----------------------------------------------------------------------

    static NinePatchDrawable card() {
        return panel("card", 16, 1, Color.valueOf("0F172AD9"), Color.valueOf("FFFFFF24"), 24, 18);
    }

    static NinePatchDrawable codePanel() {
        return panel("code", 10, 1, Color.valueOf("020617E6"), Color.valueOf("34D39955"), 14, 9);
    }

    static NinePatchDrawable hintPanel() {
        return panel("hint", 10, 1, Color.valueOf("7F1D1D8C"), Color.valueOf("F87171A6"), 14, 10);
    }

    static NinePatchDrawable keycap() {
        return panel("keycap", 6, 1, Color.valueOf("1E293BFF"), Color.valueOf("FFFFFF33"), 7, 3);
    }

    static NinePatchDrawable pip(boolean filled) {
        return filled
                ? panel("pip-on", 4, 0, SUCCESS, SUCCESS, 0, 0)
                : panel("pip-off", 4, 1, Color.valueOf("FFFFFF14"), Color.valueOf("FFFFFF4D"), 0, 0);
    }

    /** A card with padding, for grouping text. */
    static Table cardTable() {
        Table table = new Table();
        table.setBackground(card());
        table.pad(20, 26, 22, 26);
        table.defaults().left();
        return table;
    }

    /** ">>> code" on a dark panel, shrunk to fit the given width if needed. */
    static Table codeBlock(String code, float width) {
        Table block = new Table();
        block.setBackground(codePanel());
        Label prompt = label(">>>", 0.40f, SUCCESS);
        Label text = label(code, 0.40f, CODE);
        text.setAlignment(Align.left);
        block.add(prompt).padRight(12);
        block.add(text).expandX().fillX();
        block.pack();
        if (block.getPrefWidth() > width) {
            float shrink = width / block.getPrefWidth();
            prompt.setFontScale(0.40f * shrink);
            text.setFontScale(0.40f * shrink);
        }
        return block;
    }

    /** A key cap followed by what the key does, for the hint line at the bottom of a screen. */
    static Table keyHint(String key, String action) {
        Table hint = new Table();
        Table cap = new Table();
        cap.setBackground(keycap());
        cap.add(label(key, 0.27f, TEXT)).pad(1, 3, 1, 3);
        hint.add(cap).padRight(6);
        hint.add(label(action, 0.29f, MUTED));
        return hint;
    }

    static Table keyHints(String... keyThenAction) {
        Table row = new Table();
        for (int i = 0; i + 1 < keyThenAction.length; i += 2) {
            row.add(keyHint(keyThenAction[i], keyThenAction[i + 1])).padLeft(i == 0 ? 0 : 18);
        }
        return row;
    }

    // ---- buttons ---------------------------------------------------------------------

    enum Kind { NORMAL, PRIMARY, QUIET }

    /** A list button: a number badge, the text and an optional tag on the right. */
    static Button button(String number, String text, String tag, Color tagColor, Kind kind, Runnable select) {
        Button button = new Button(buttonStyle(kind));
        Color textColor = kind == Kind.PRIMARY ? INK : TEXT;
        if (number != null) {
            Table badge = new Table();
            badge.setBackground(kind == Kind.PRIMARY
                    ? panel("badge-primary", 7, 0, Color.valueOf("0B122033"), Color.valueOf("0B122033"), 0, 0)
                    : panel("badge", 7, 1, Color.valueOf("38BDF826"), Color.valueOf("38BDF866"), 0, 0));
            Label digit = label(number, 0.36f, kind == Kind.PRIMARY ? INK : ACCENT);
            if (kind == Kind.PRIMARY) {
                digit.setStyle(BaseGame.plainLabelStyle);
            }
            badge.add(digit);
            button.add(badge).size(30, 30).padLeft(10).padRight(14);
        } else {
            button.add().width(18);
        }
        Label caption = label(text, 0.44f, textColor);
        if (kind == Kind.PRIMARY) {
            caption.setStyle(BaseGame.plainLabelStyle);
        }
        caption.setAlignment(kind == Kind.PRIMARY && number == null ? Align.center : Align.left);
        caption.setEllipsis(true);
        button.add(caption).expandX().fillX().minWidth(0);
        if (tag != null) {
            button.add(label(tag, 0.28f, tagColor)).padLeft(10).padRight(16);
        } else {
            button.add().width(18);
        }
        button.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                select.run();
            }
        });
        return button;
    }

    static Button button(String number, String text, Runnable select) {
        return button(number, text, null, null, Kind.NORMAL, select);
    }

    /** Greys out a choice the player already got wrong. */
    static void markWrong(Button button) {
        button.setDisabled(true);
        button.setStyle(buttonStyle(Kind.QUIET));
        button.clearActions();
        button.getColor().a = 0.5f;
    }

    private static Button.ButtonStyle buttonStyle(Kind kind) {
        Button.ButtonStyle style = new Button.ButtonStyle();
        if (kind == Kind.PRIMARY) {
            style.up = panel("primary", 12, 0, ACCENT, ACCENT, 0, 0);
            style.over = panel("primary-over", 12, 0, Color.valueOf("7DD3FC"), Color.valueOf("7DD3FC"), 0, 0);
            style.down = panel("primary-down", 12, 0, Color.valueOf("0EA5E9"), Color.valueOf("0EA5E9"), 0, 0);
        } else if (kind == Kind.QUIET) {
            style.up = panel("quiet", 12, 1, Color.valueOf("0F172A80"), Color.valueOf("FFFFFF1F"), 0, 0);
            style.over = panel("quiet-over", 12, 1, Color.valueOf("1E293BB3"), Color.valueOf("FFFFFF40"), 0, 0);
            style.down = style.over;
            style.disabled = style.up;
        } else {
            style.up = panel("button", 12, 1, Color.valueOf("0F172AE0"), Color.valueOf("FFFFFF26"), 0, 0);
            style.over = panel("button-over", 12, 1, Color.valueOf("172554F2"), ACCENT, 0, 0);
            style.down = panel("button-down", 12, 1, Color.valueOf("0C4A6EF2"), ACCENT, 0, 0);
        }
        return style;
    }

    // ---- name field ------------------------------------------------------------------

    static TextField playerField() {
        if (inputFont == null) {
            FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("fonts/OpenSans.ttf"));
            FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
            parameter.size = 22 * DETAIL;
            parameter.minFilter = Texture.TextureFilter.Linear;
            parameter.magFilter = Texture.TextureFilter.Linear;
            inputFont = generator.generateFont(parameter);
            inputFont.getData().setScale(1f / DETAIL);
            generator.dispose();
        }
        TextField.TextFieldStyle style = new TextField.TextFieldStyle();
        style.font = inputFont;
        style.fontColor = TEXT;
        style.messageFont = inputFont;
        style.messageFontColor = MUTED;
        style.background = panel("input", 12, 1, Color.valueOf("020617CC"), Color.valueOf("FFFFFF33"), 16, 10);
        style.focusedBackground = panel("input-focus", 12, 2, Color.valueOf("020617E6"), ACCENT, 16, 10);
        TextureRegionDrawable cursor = new TextureRegionDrawable(new TextureRegion(solid()));
        cursor.setMinWidth(2);
        style.cursor = cursor.tint(ACCENT);
        style.selection = new TextureRegionDrawable(new TextureRegion(solid())).tint(Color.valueOf("38BDF859"));
        TextField field = new TextField("", style);
        field.setMessageText("Your player name");
        field.setMaxLength(32);
        return field;
    }

    // ---- textures drawn in code --------------------------------------------------------

    /**
     * A rounded rectangle with an optional border, as a nine-patch.
     * padX and padY set the content inset when the panel is a widget background.
     */
    static NinePatchDrawable panel(String key, int radius, int border, Color fill, Color edge, float padX, float padY) {
        Texture texture = textures.get(key);
        if (texture == null) {
            texture = roundedRect(radius * DETAIL, border * DETAIL, fill, edge);
            textures.put(key, texture);
        }
        int corner = radius * DETAIL + 1;
        NinePatch patch = new NinePatch(texture, corner, corner, corner, corner);
        patch.scale(1f / DETAIL, 1f / DETAIL);
        NinePatchDrawable drawable = new NinePatchDrawable(patch);
        drawable.setLeftWidth(padX);
        drawable.setRightWidth(padX);
        drawable.setTopHeight(padY);
        drawable.setBottomHeight(padY);
        drawable.setMinWidth(2f * radius + 2);
        drawable.setMinHeight(2f * radius + 2);
        return drawable;
    }

    /** Anti-aliased rounded rectangle, drawn pixel by pixel from its distance field. */
    private static Texture roundedRect(int radius, int border, Color fill, Color edge) {
        int size = 2 * radius + 4;
        Pixmap pixmap = new Pixmap(size, size, Pixmap.Format.RGBA8888);
        pixmap.setBlending(Pixmap.Blending.None);
        float half = size / 2f;
        Color out = new Color();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                float qx = Math.abs(x + 0.5f - half) - (half - radius);
                float qy = Math.abs(y + 0.5f - half) - (half - radius);
                float outside = (float) Math.hypot(Math.max(qx, 0), Math.max(qy, 0));
                float distance = outside + Math.min(Math.max(qx, qy), 0) - radius;
                float shape = clamp(0.5f - distance);
                float inner = border == 0 ? 1 : clamp(0.5f - (distance + border));
                out.set(edge).lerp(fill, inner);
                out.a *= shape;
                pixmap.drawPixel(x, y, Color.rgba8888(out));
            }
        }
        Texture texture = new Texture(pixmap);
        texture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        pixmap.dispose();
        return texture;
    }

    /** Darker toward the bottom, so text over photos stays readable. */
    private static Texture gradient() {
        Texture texture = textures.get("gradient");
        if (texture == null) {
            Pixmap pixmap = new Pixmap(1, 256, Pixmap.Format.RGBA8888);
            pixmap.setBlending(Pixmap.Blending.None);
            for (int y = 0; y < 256; y++) {
                float t = y / 255f;
                pixmap.drawPixel(0, y, Color.rgba8888(0.02f, 0.04f, 0.09f, 0.55f + 0.35f * t));
            }
            texture = new Texture(pixmap);
            texture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
            pixmap.dispose();
            textures.put("gradient", texture);
        }
        return texture;
    }

    private static Texture solid() {
        Texture texture = textures.get("solid");
        if (texture == null) {
            Pixmap pixmap = new Pixmap(2, 2, Pixmap.Format.RGBA8888);
            pixmap.setColor(Color.WHITE);
            pixmap.fill();
            texture = new Texture(pixmap);
            pixmap.dispose();
            textures.put("solid", texture);
        }
        return texture;
    }

    private static float clamp(float value) {
        return Math.max(0, Math.min(1, value));
    }
}
