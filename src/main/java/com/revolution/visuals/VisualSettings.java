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

    // Main
    public static boolean targetHud = true;
    public static boolean playerEsp = false;
    public static boolean animations = true;

    // Combat
    public static boolean showName = true;
    public static boolean showHealth = true;
    public static boolean showHealthBar = true;
    public static boolean hitColor = true;
    public static boolean lowHealthWarning = true;
    public static boolean showCPS = true;
    public static boolean showArmorHUD = true;

    // HUD
    public static boolean showKeystrokes = true;
    public static boolean showFPS = true;
    public static boolean showPing = true;
    public static boolean showCoordinates = true;
    public static boolean showPotionHUD = true;
    public static boolean showWatermark = true;

    // Visuals
    public static boolean customCrosshair = false;
    public static boolean targetIndicator = true;
    public static boolean damageTint = true;
    public static boolean fullbright = false;

    // Interface
    public static boolean darkTheme = true;
    public static boolean menuAnimations = true;
    public static boolean arrayList = true;
    public static boolean searchEnabled = true;

    // Colors
    public static int hudColor = 0xFFAA55FF;
    public static int backgroundColor = 0xFF101018;

    // HUD Editor
    public static int hudX = 20;
    public static int hudY = 40;
    public static float hudScale = 1.0f;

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
            hitColor = d.hitColor;
            lowHealthWarning = d.lowHealthWarning;
            showCPS = d.showCPS;
            showArmorHUD = d.showArmorHUD;

            showKeystrokes = d.showKeystrokes;
            showFPS = d.showFPS;
            showPing = d.showPing;
            showCoordinates = d.showCoordinates;
            showPotionHUD = d.showPotionHUD;
            showWatermark = d.showWatermark;

            customCrosshair = d.customCrosshair;
            targetIndicator = d.targetIndicator;
            damageTint = d.damageTint;
            fullbright = d.fullbright;

            darkTheme = d.darkTheme;
            menuAnimations = d.menuAnimations;
            arrayList = d.arrayList;
            searchEnabled = d.searchEnabled;

            hudColor = d.hudColor;
            backgroundColor = d.backgroundColor;

            hudX = d.hudX;
            hudY = d.hudY;
            hudScale = d.hudScale;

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
        boolean hitColor = VisualSettings.hitColor;
        boolean lowHealthWarning = VisualSettings.lowHealthWarning;
        boolean showCPS = VisualSettings.showCPS;
        boolean showArmorHUD = VisualSettings.showArmorHUD;

        boolean showKeystrokes = VisualSettings.showKeystrokes;
        boolean showFPS = VisualSettings.showFPS;
        boolean showPing = VisualSettings.showPing;
        boolean showCoordinates = VisualSettings.showCoordinates;
        boolean showPotionHUD = VisualSettings.showPotionHUD;
        boolean showWatermark = VisualSettings.showWatermark;

        boolean customCrosshair = VisualSettings.customCrosshair;
        boolean targetIndicator = VisualSettings.targetIndicator;
        boolean damageTint = VisualSettings.damageTint;
        boolean fullbright = VisualSettings.fullbright;

        boolean darkTheme = VisualSettings.darkTheme;
        boolean menuAnimations = VisualSettings.menuAnimations;
        boolean arrayList = VisualSettings.arrayList;
        boolean searchEnabled = VisualSettings.searchEnabled;

        int hudColor = VisualSettings.hudColor;
        int backgroundColor = VisualSettings.backgroundColor;

        int hudX = VisualSettings.hudX;
        int hudY = VisualSettings.hudY;
        float hudScale = VisualSettings.hudScale;
    }
}
