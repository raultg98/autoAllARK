package com;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.json.JSONObject;

public class Config {

    private JSONObject json;
    
    public Config(InputStream is) {
        try {
            try {
                if (is == null) {
                    throw new RuntimeException("InputStream nulo (recurso no encontrado)");
                }

                String text = new String(is.readAllBytes(), StandardCharsets.UTF_8);
                json = new JSONObject(text);

            } catch (Exception e) {
                System.err.println("ERROR cargando configuración desde resources");
                e.printStackTrace();
            }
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

