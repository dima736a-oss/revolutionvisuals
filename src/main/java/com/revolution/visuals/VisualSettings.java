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

    // Visuals
    public static boolean targetHud = true;
    public static boolean playerEsp = false;
    public static boolean animations = true;

    // Target HUD
    public static boolean showName = true;
    public static boolean showHealth = true;
    public static boolean showHealthBar = true;

    // Theme
    public static boolean darkTheme = true;
    public static int hudColor = 0xFFAA55FF;

    // HUD Editor
    public static int hudX = 20;
    public static int hudY = 40;
    public static float hudScale = 1.0f;

    // Interface
    public static boolean menuAnimations = true;
    public static boolean showWatermark = true;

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
            SettingsData d = GSON.fromJson(reader, SettingsData.class);
            if (d == null) return;

            targetHud = d.targetHud;
            playerEsp = d.playerEsp;
            animations = d.animations;

            showName = d.showName;
            showHealth = d.showHealth;
            showHealthBar = d.showHealthBar;

            darkTheme = d.darkTheme;
            hudColor = d.hudColor;

            hudX = d.hudX;
            hudY = d.hudY;
            hudScale = d.hudScale;

            menuAnimations = d.menuAnimations;
            showWatermark = d.showWatermark;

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

        int hudX = VisualSettings.hudX;
        int hudY = VisualSettings.hudY;
        float hudScale = VisualSettings.hudScale;

        boolean menuAnimations = VisualSettings.menuAnimations;
        boolean showWatermark = VisualSettings.showWatermark;
    }
}
