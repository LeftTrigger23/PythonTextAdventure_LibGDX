package com.textadventure.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.kotcrab.vis.ui.util.TableUtils;
import com.kotcrab.vis.ui.util.dialog.Dialogs;
import com.kotcrab.vis.ui.util.form.SimpleFormValidator;
import com.kotcrab.vis.ui.widget.VisLabel;
import com.kotcrab.vis.ui.widget.VisTable;
import com.kotcrab.vis.ui.widget.VisTextButton;
import com.kotcrab.vis.ui.widget.VisValidatableTextField;
import com.kotcrab.vis.ui.widget.VisWindow;

public class ValidLogin extends VisWindow {
    public ValidLogin() {
        super("Login");

        TableUtils.setSpacingDefaults(this);
        defaults().padRight(1);
        defaults().padLeft(1);
        columnDefaults(0).left();

        VisTextButton confirmButton = new VisTextButton("Confirm");
        VisValidatableTextField user = new VisValidatableTextField();

        VisLabel errLabel = new VisLabel();
        errLabel.setColor(Color.RED);

        VisTable visTable = new VisTable(true);
        visTable.add(errLabel).expand().fill();
        visTable.add(confirmButton);
        add(new VisLabel("Player Name: "));
        add(user).expand().fill();
        row();
        add(visTable).fill().expand().colspan(1).padBottom(3);
        SimpleFormValidator simpleFormValidator = new SimpleFormValidator(confirmButton, errLabel,"smooth");
        simpleFormValidator.notEmpty(user, "Player Name cannot be empty");

        confirmButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Dialogs.showOKDialog(getStage(), "", "Success!");
                if(Gdx.input.isKeyPressed(Input.Keys.M))
                    PythonTextAdventure.setActiveScreen(new MenuScreen());
            }
        });

        pack();
        setSize(getWidth() + 60, getHeight());
        setPosition(548, 85);

    }
}
