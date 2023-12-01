package com.textadventure.game.GameDataHandle;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;


public class DataSaver {
    public static void saveGameData(GameData gameData) {

        FileHandle fileHandle = Gdx.files.local("savefile/savedata.json");
        String jsonData = "{\"playerName\":\"" + gameData.playerName + "\",\"sceneDone\":" + gameData.sceneDone + "}";
        fileHandle.writeString(jsonData, false);

    }

    public static void loadGameData(GameData gameData) {
        FileHandle fileHandle = Gdx.files.local("savefile/savedata.json");
        if(fileHandle.exists()) {
            String jsonData = fileHandle.readString();
            JsonReader jsonReader = new JsonReader();
            JsonValue jsonValue =  jsonReader.parse(jsonData);

            gameData.playerName = jsonValue.getString("playerName: ",  "");
            gameData.sceneDone = jsonValue.getBoolean("sceneDone: ", false);

        }
    }
}
