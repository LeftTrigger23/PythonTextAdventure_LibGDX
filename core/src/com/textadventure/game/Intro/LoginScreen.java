package com.textadventure.game.Intro;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.kotcrab.vis.ui.VisUI;
import com.textadventure.game.BaseClasses.BaseScreen;
import com.textadventure.game.GameDataHandle.GameData;

public class LoginScreen extends BaseScreen {

    private ValidLogin validLogin;
    private Stage stage;
    private ScreenViewport screenViewport;
    Texture img;
    SpriteBatch batch;
    GameData gameData;



    public LoginScreen() {
        stage = new Stage();
        screenViewport = new ScreenViewport();
        stage.setViewport(screenViewport);
        gameData = new GameData();

        batch = new SpriteBatch();
        img = new Texture("background_images/login.jpg");

        VisUI.load();
        validLogin = new ValidLogin(gameData);
        stage.addActor(validLogin);

        InputMultiplexer inputMultiplexer = new InputMultiplexer();
        inputMultiplexer.addProcessor(stage);
        Gdx.input.setInputProcessor(inputMultiplexer);

    }

    @Override
    public void initialize() {

    }

    @Override
    public void create() {

    }

    @Override
    public void update(float dt) {

    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.begin();
        batch.draw(img, 0, 0, 800, 600);
        batch.end();

        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();

    }

    @Override
    public void resize(int width, int height) {
        screenViewport.update(width, height, false);
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        VisUI.dispose();
        stage.dispose();
    }

    @Override
    public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean scrolled(float amountX, float amountY) {
        return false;
    }
}
