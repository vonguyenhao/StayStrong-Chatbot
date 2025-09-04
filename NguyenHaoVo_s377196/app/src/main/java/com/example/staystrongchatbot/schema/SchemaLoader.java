package com.example.staystrongchatbot.schema;

import android.content.Context;

import com.google.gson.Gson;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public final class SchemaLoader {
    private SchemaLoader() {}

    public static Schema load(Context ctx) {
        try (InputStream is = ctx.getAssets().open("staystrongintent.json");
             InputStreamReader r = new InputStreamReader(is, StandardCharsets.UTF_8)) {
            return new Gson().fromJson(r, Schema.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load schema from assets/staystrongintent.json", e);
        }
    }
}
