package com.textadventure.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.PixmapIO;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;

/** Test-only driver (not part of the game): plays the game by sending keys and saving a PNG after each step.
 *  Real keyboard/mouse input is ignored so the person at the Mac cannot disturb it. */
public class PlayTest extends PythonTextAdventure {
    static String out;
    static int failures = 0;

    static void fail(String message) {
        failures++;
        System.out.println("FAIL " + message);
    }

    /** Multiplexer that drops real input; the driver sends events with drive = true. */
    static class Gate extends InputMultiplexer {
        boolean drive;
        @Override public boolean keyDown(int k) { return drive && super.keyDown(k); }
        @Override public boolean keyUp(int k) { return drive && super.keyUp(k); }
        @Override public boolean keyTyped(char c) { return drive && super.keyTyped(c); }
        @Override public boolean touchDown(int x, int y, int p, int b) { return drive && super.touchDown(x, y, p, b); }
        @Override public boolean touchUp(int x, int y, int p, int b) { return drive && super.touchUp(x, y, p, b); }
        @Override public boolean touchDragged(int x, int y, int p) { return drive && super.touchDragged(x, y, p); }
        @Override public boolean touchCancelled(int x, int y, int p, int b) { return drive && super.touchCancelled(x, y, p, b); }
        @Override public boolean mouseMoved(int x, int y) { return drive && super.mouseMoved(x, y); }
        @Override public boolean scrolled(float a, float b) { return drive && super.scrolled(a, b); }
    }

    final List<BooleanSupplier> steps = new ArrayList<>();
    int frame = 0, next = 0, shotNo = 0, tries = 0;
    Gate gate;

    void send(Runnable r) { gate.drive = true; try { r.run(); } finally { gate.drive = false; } }
    void key(int k) { steps.add(() -> { send(() -> { gate.keyDown(k); gate.keyUp(k); }); return true; }); }
    void type(String s) { steps.add(() -> { send(() -> { for (char c : s.toCharArray()) gate.keyTyped(c); }); return true; }); }
    void shot(String name) { steps.add(() -> { save(name); return true; }); }
    void size(int w, int h) { steps.add(() -> { Gdx.graphics.setWindowedMode(w, h); return true; }); }
    void wait(int frames) { int[] n = {0}; steps.add(() -> ++n[0] >= frames / 20); }
    /** Press a key repeatedly until the active screen is of the given class. */
    void pressUntil(int k, Class<?> screen) {
        steps.add(() -> {
            if (screen.isInstance(getScreen())) return true;
            send(() -> { gate.keyDown(k); gate.keyUp(k); });
            return false;
        });
    }
    void expect(Class<?> screen) {
        steps.add(() -> {
            if (!screen.isInstance(getScreen())) fail("expected " + screen.getSimpleName() + " got " + getScreen().getClass().getSimpleName());
            return true;
        });
    }

    void save(String name) {
        int w = Gdx.graphics.getBackBufferWidth(), h = Gdx.graphics.getBackBufferHeight();
        byte[] px = ScreenUtils.getFrameBufferPixels(0, 0, w, h, true);
        for (int i = 4; i <= px.length; i += 4) px[i - 1] = (byte) 255;
        Pixmap p = new Pixmap(w, h, Pixmap.Format.RGBA8888);
        BufferUtils.copy(px, 0, p.getPixels(), px.length);
        PixmapIO.writePNG(Gdx.files.absolute(String.format("%s/%02d-%s.png", out, ++shotNo, name)), p);
        p.dispose();
        System.out.println("SHOT " + name + " " + w + "x" + h + " screen=" + getScreen().getClass().getSimpleName());
    }

    @Override public void create() {
        super.create();
        InputMultiplexer game = (InputMultiplexer) Gdx.input.getInputProcessor();
        gate = new Gate();
        gate.setProcessors(game.getProcessors());
        Gdx.input.setInputProcessor(gate);
        wait(40); shot("login");
        key(Keys.ENTER); wait(20); shot("login-empty-name"); expect(LoginScreen.class);
        type("Alexandria Montgomery-Fitzgerald"); shot("login-long-name");
        key(Keys.ENTER); wait(40); shot("menu"); expect(MenuScreen.class);
        key(Keys.ESCAPE); wait(20); expect(MenuScreen.class);
        key(Keys.NUM_2); wait(40); shot("credits"); expect(CreditScreen.class);
        key(Keys.ESCAPE); wait(20); expect(MenuScreen.class);
        key(Keys.NUM_1); wait(60); shot("prologue-typing"); expect(ComputerPrologue.class);
        key(Keys.C); wait(20); shot("prologue-skipped-typing");
        key(Keys.SPACE); wait(40); shot("prologue-page-2-typing");
        wait(200); shot("prologue-page-2-done");
        pressUntil(Keys.C, FirstStage.class); wait(40);
        shot("missions");
        key(Keys.NUM_1); wait(20); shot("m1-question");
        key(Keys.NUM_2); wait(20); shot("m1-wrong");
        key(Keys.NUM_2); wait(20); expect(FirstStage.class); shot("m1-wrong-pressed-again");
        key(Keys.NUM_1); wait(20); shot("m1-recap");
        key(Keys.NUM_1); wait(20); shot("m2-question-via-next");
        key(Keys.NUM_1); wait(20); shot("m2-wrong");
        key(Keys.NUM_2); wait(20); shot("m2-recap");
        key(Keys.NUM_2); wait(20); shot("missions-two-done");
        key(Keys.NUM_3); wait(20); key(Keys.NUM_2); wait(20); shot("m3-wrong");
        key(Keys.NUM_1); wait(20); shot("m3-recap");
        key(Keys.NUM_1); wait(20); shot("m4-question-via-next");
        key(Keys.NUM_1); wait(20); shot("m4-wrong");
        key(Keys.NUM_2); wait(20); shot("m4-recap-all-done");
        size(1280, 720); wait(40); shot("m4-recap-1280x720");
        size(1000, 800); wait(40); shot("m4-recap-1000x800");
        size(640, 480); wait(40); shot("m4-recap-640x480");
        size(800, 600); wait(40);
        key(Keys.NUM_1); wait(20); shot("missions-all-done");
        key(Keys.ESCAPE); wait(40); expect(MenuScreen.class); shot("menu-after-missions");
        // Mouse pass: the same flows by clicking.
        click("Credits"); wait(40); expect(CreditScreen.class);
        click("Main menu"); wait(40); expect(MenuScreen.class);
        hover("Credits"); wait(20); shot("mouse-hover-credits");
        click("Start adventure"); wait(40); expect(ComputerPrologue.class);
        steps.add(() -> {
            if (getScreen() instanceof FirstStage) return true;
            clickActor(a -> a instanceof DialogBox);
            return false;
        });
        wait(40); shot("mouse-missions");
        click("Unlock the vault"); wait(20);
        click("42"); wait(20); shot("mouse-wrong");
        click("42"); wait(20); expect(FirstStage.class);
        click("'42'"); wait(20); shot("mouse-recap");
        hover("All missions"); wait(20); shot("mouse-hover-all-missions");
        click("Main menu"); wait(40); expect(MenuScreen.class);
        click("Quit");
    }

    /** Finds an actor on the current screen's UI stage. */
    Actor find(Predicate<Actor> test) {
        Stage stage = ((BaseScreen) getScreen()).uiStage;
        ArrayList<Actor> queue = new ArrayList<>();
        queue.add(stage.getRoot());
        while (!queue.isEmpty()) {
            Actor actor = queue.remove(0);
            if (test.test(actor) && actor.isVisible()) return actor;
            if (actor instanceof Group) for (Actor child : ((Group) actor).getChildren()) queue.add(child);
        }
        return null;
    }

    Actor buttonWithText(String text) {
        Actor label = find(a -> a instanceof Label && ((Label) a).getText().toString().equals(text));
        Actor actor = label;
        while (actor != null && !(actor instanceof Button)) actor = actor.getParent();
        return actor != null ? actor : label;
    }

    Vector2 screenCenter(Actor actor) {
        Vector2 point = actor.localToStageCoordinates(new Vector2(actor.getWidth() / 2, actor.getHeight() / 2));
        return actor.getStage().stageToScreenCoordinates(point);
    }

    void clickActor(Predicate<Actor> test) {
        Actor actor = find(test);
        if (actor == null) { fail("nothing to click on " + getScreen().getClass().getSimpleName()); return; }
        Vector2 at = screenCenter(actor);
        send(() -> { gate.mouseMoved((int) at.x, (int) at.y); gate.touchDown((int) at.x, (int) at.y, 0, 0); gate.touchUp((int) at.x, (int) at.y, 0, 0); });
    }

    void click(String text) {
        steps.add(() -> {
            Actor actor = buttonWithText(text);
            if (actor == null) { fail("no button '" + text + "' on " + getScreen().getClass().getSimpleName()); return true; }
            Vector2 at = screenCenter(actor);
            send(() -> { gate.mouseMoved((int) at.x, (int) at.y); gate.touchDown((int) at.x, (int) at.y, 0, 0); gate.touchUp((int) at.x, (int) at.y, 0, 0); });
            return true;
        });
    }

    void hover(String text) {
        steps.add(() -> {
            Actor actor = buttonWithText(text);
            if (actor == null) { fail("no button '" + text + "'"); return true; }
            Vector2 at = screenCenter(actor);
            send(() -> gate.mouseMoved((int) at.x, (int) at.y));
            return true;
        });
    }

    @Override public void render() {
        super.render();
        if (++frame % 20 == 0 && next < steps.size()) {
            if (steps.get(next).getAsBoolean()) { next++; tries = 0; }
            else if (++tries > 60) { fail("step " + next + " timed out on " + getScreen().getClass().getSimpleName()); next++; tries = 0; }
        }
    }

    public static void main(String[] args) {
        out = args[0];
        Lwjgl3ApplicationConfiguration c = new Lwjgl3ApplicationConfiguration();
        c.setTitle("Trail Station playtest (automated - input ignored)");
        c.setWindowedMode(800, 600);
        c.setForegroundFPS(60);
        new Lwjgl3Application(new PlayTest(), c);
        System.out.println(failures == 0 ? "PLAYTEST PASSED" : "PLAYTEST FAILED: " + failures + " problem(s)");
        if (failures > 0) System.exit(1);
    }
}
