package com.textadventure.game.SceneActions;

import com.textadventure.game.BackgroundAndDialog.DialogBox;

public class TypeWriterAction extends SetTextAction {
    private float elapsedTime;
    private float charactersPerSecond;

    public TypeWriterAction(String t) {
        super(t);
        elapsedTime = 0;
        charactersPerSecond = 30;
    }

    public boolean act (float dt) {
        elapsedTime += dt;
        int numberOfCharacters = (int)(elapsedTime * charactersPerSecond);
        if(numberOfCharacters > textToDisplay.length())
            numberOfCharacters = textToDisplay.length();
        String partialText = textToDisplay.substring(0, numberOfCharacters);
        DialogBox db = (DialogBox) target;
        db.setText(partialText);

        // action is completed when all characters have been displayed
        return (numberOfCharacters >= textToDisplay.length());
    }
}
