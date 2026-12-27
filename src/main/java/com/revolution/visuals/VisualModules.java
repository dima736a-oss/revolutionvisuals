
package com.revolution.visuals;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public class VisualModules {

    private static double previousGamma = 1.0;
    private static boolean wasFullbright = false;

    public static void register() {

        // Custom Crosshair
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();

            if (!VisualSettings.customCrosshair ||
                client.player == null) return;

            int centerX = client.getWindow().getScaledWidth() / 2;
            int centerY = client.getWindow().getScaledHeight() / 2;

            int color = VisualSettings.hudColor;

            // Центральная точка
            context.fill(
                centerX - 1, centerY - 1,
                centerX + 2, centerY + 2,
                color
            );

            // Четыре стороны прицела
            context.fill(centerX - 7, centerY - 1,
                centerX - 3, centerY + 1, color);

            context.fill(centerX + 3, centerY - 1,
                centerX + 7, centerY + 1, color);

            context.fill(centerX - 1, centerY - 7,
                centerX + 1, centerY - 3, color);

            context.fill(centerX - 1, centerY + 3,
                centerX + 1, centerY + 7, color);
        });

        // Fullbright
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.options == null) return;

            boolean enabled = VisualSettings.fullbright;

            if (enabled && !wasFullbright) {
                previousGamma = client.options.getGamma().getValue();
                client.options.getGamma().setValue(1.0);
                wasFullbright = true;
            }

            if (!enabled && wasFullbright) {
                client.options.getGamma().setValue(previousGamma);
                wasFullbright = false;
            }
        });
    }
}
