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

            draw(context, client, target);
        });
    }

    private static void draw(
        DrawContext context,
        MinecraftClient client,
        PlayerEntity target
    ) {
        int x = VisualSettings.hudX;
        int y = VisualSettings.hudY;

        float scale = Math.max(0.5f,
            Math.min(2.0f, VisualSettings.hudScale));

        context.getMatrices().push();
        context.getMatrices().translate(x, y, 0);
        context.getMatrices().scale(scale, scale, 1.0f);

        context.fill(0, 0, 160, 60, 0xDD101018);
        context.fill(0, 0, 160, 2, VisualSettings.hudColor);

        if (VisualSettings.showName) {
            context.drawTextWithShadow(
                client.textRenderer,
                target.getName(),
                8, 8,
                VisualSettings.hudColor
            );
        }

        if (VisualSettings.showHealth) {
            context.drawTextWithShadow(
                client.textRenderer,
                Text.literal("HP: " +
                    String.format("%.1f", target.getHealth())),
                8, 25,
                0xFFFFFFFF
            );
        }

        if (VisualSettings.showHealthBar) {
            float progress = Math.max(0,
                Math.min(1, target.getHealth() / target.getMaxHealth()));

            context.fill(8, 44, 152, 51, 0xFF333333);

            context.fill(
                8, 44,
                8 + (int)(144 * progress),
                51,
                VisualSettings.hudColor
            );
        }

        context.getMatrices().pop();
    }
}
