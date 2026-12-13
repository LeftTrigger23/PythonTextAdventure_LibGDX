package com.textadventure.game;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import java.util.function.Consumer;

public class ValidLogin extends Table {
    public ValidLogin(Consumer<String> onStart) {
        TextField name = AdventureUi.playerField();
        Label hint = AdventureUi.label("Press Enter or choose Continue", 0.32f, AdventureUi.MUTED);
        Runnable start = () -> {
            String player = name.getText().trim();
            if (player.isEmpty()) {
                hint.setText("Type a player name first.");
                hint.setColor(AdventureUi.ERROR);
                name.getStage().setKeyboardFocus(name);
                return;
            }
            onStart.accept(player);
        };
        name.addListener(new InputListener() {
            @Override
            public boolean keyDown(InputEvent event, int keycode) {
                if (keycode != Input.Keys.ENTER) {
                    return false;
                }
                start.run();
                return true;
            }
        });

        add(name).width(390).height(52).padBottom(12);
        row();
        add(AdventureUi.button(null, "Continue", null, null, AdventureUi.Kind.PRIMARY, start))
                .width(390).height(52).padBottom(12);
        row();
        add(hint);
    }

    void focusName() {
        getStage().setKeyboardFocus(getChildren().first());
    }
}
