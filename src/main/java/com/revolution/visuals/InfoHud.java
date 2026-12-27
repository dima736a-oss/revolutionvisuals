package com.revolution.visuals;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.item.Items;

public class InfoHud {

    public static void register() {
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();

            if (client.player == null || client.world == null) return;

            int y = 10;
            int color = VisualSettings.hudColor;

            if (VisualSettings.showWatermark) {
                context.drawTextWithShadow(
                    client.textRenderer,
                    Text.literal("REVOLUTION"),
                    8, y, color
                );
                y += 12;
            }

            if (VisualSettings.showFPS) {
                context.drawTextWithShadow(
                    client.textRenderer,
                    Text.literal("FPS: " + client.getCurrentFps()),
                    8, y, 0xFFFFFFFF
                );
                y += 12;
            }

            if (VisualSettings.showPing) {
                int ping = 0;

                if (client.getNetworkHandler() != null) {
                    var entry = client.getNetworkHandler()
                        .getPlayerListEntry(client.player.getUuid());

                    if (entry != null) {
                        ping = entry.getLatency();
                    }
                }

                context.drawTextWithShadow(
                    client.textRenderer,
                    Text.literal("PING: " + ping + " ms"),
                    8, y, 0xFFFFFFFF
                );
                y += 12;
            }

            if (VisualSettings.showCoordinates) {
                var pos = client.player.getBlockPos();

                context.drawTextWithShadow(
                    client.textRenderer,
                    Text.literal(
                        "XYZ: " + pos.getX() + " "
                        + pos.getY() + " " + pos.getZ()
                    ),
                    8, y, 0xFFFFFFFF
                );
            }
        });
    }
}
