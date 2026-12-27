package com.revolution.visuals;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class VisualSettings {

    private static final Gson GSON =
        new GsonBuilder().setPrettyPrinting().create();

    private static final File CONFIG =
        new File("config/revolution-visuals.json");

    public static boolean targetHud = true;
    public static boolean playerEsp = false;
    public static boolean animations = true;

    public static boolean showName = true;
    public static boolean showHealth = true;
    public static boolean showHealthBar = true;

    public static boolean darkTheme = true;
    public static int hudColor = 0xFFAA55FF;

    public static void save() {
        try {
            CONFIG.getParentFile().mkdirs();
            try (FileWriter writer = new FileWriter(CONFIG)) {
                GSON.toJson(new SettingsData(), writer);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void load() {
        if (!CONFIG.exists()) return;

        try (FileReader reader = new FileReader(CONFIG)) {
            SettingsData data =
                GSON.fromJson(reader, SettingsData.class);

            if (data == null) return;

            targetHud = data.targetHud;
            playerEsp = data.playerEsp;
            animations = data.animations;
            showName = data.showName;
            showHealth = data.showHealth;
            showHealthBar = data.showHealthBar;
            darkTheme = data.darkTheme;
            hudColor = data.hudColor;

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static class SettingsData {
        boolean targetHud = VisualSettings.targetHud;
        boolean playerEsp = VisualSettings.playerEsp;
        boolean animations = VisualSettings.animations;
        boolean showName = VisualSettings.showName;
        boolean showHealth = VisualSettings.showHealth;
        boolean showHealthBar = VisualSettings.showHealthBar;
        boolean darkTheme = VisualSettings.darkTheme;
        int hudColor = VisualSettings.hudColor;
    }
}
