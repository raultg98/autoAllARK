package com;

import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Config {

    private JSONObject json;

    public Config(String path) {
        try {
            String text = new String(Files.readAllBytes(Paths.get(path)));
            json = new JSONObject(text);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getX(String key) {
        return json.getJSONObject(key).getInt("x");
    }

    public int getY(String key) {
        return json.getJSONObject(key).getInt("y");
    }
}

