package com.revolution.visuals;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.hit.EntityHitResult;

public class TargetHud {
    public static void register() {
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();

            if (!VisualSettings.targetHud || client.player == null) return;
            if (!(client.crosshairTarget instanceof EntityHitResult hit)) return;
            if (!(hit.getEntity() instanceof PlayerEntity target)) return;

            int x = 20;
            int y = 40;

            context.fill(x, y, x + 150, y + 55, 0xDD101018);

            if (VisualSettings.showName) {
                context.drawTextWithShadow(
                    client.textRenderer, target.getName(),
                    x + 8, y + 8, VisualSettings.hudColor
                );
            }

            if (VisualSettings.showHealth) {
                context.drawTextWithShadow(
                    client.textRenderer,
                    Text.literal("HP: " + (int) target.getHealth()),
                    x + 8, y + 25, 0xFFFFFFFF
                );
            }

            if (VisualSettings.showHealthBar) {
                float progress = Math.max(0,
                    Math.min(1, target.getHealth() / target.getMaxHealth()));

                context.fill(x + 8, y + 43, x + 138, y + 49, 0xFF333333);
                context.fill(x + 8, y + 43,
                    x + 8 + (int) (130 * progress), y + 49,
                    VisualSettings.hudColor);
            }
        });
    }
}
