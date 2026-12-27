
package com.revolution.visuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class RevolutionVisuals implements ClientModInitializer {

    public static KeyBinding OPEN_MENU;

    @Override
    public void onInitializeClient() {

        VisualSettings.load();

        TargetHud.register();
        InfoHud.register();
        CombatHud.register();
        VisualModules.register();
        InputHud.register();

        OPEN_MENU = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.revolutionvisuals.menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.revolutionvisuals"
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_MENU.wasPressed()) {
                client.setScreen(new VisualsScreen());
            }
        });
    }
}
