package com.revolution.visuals;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;

public class TargetHud {

    public static void register() {
        HudRenderCallback.EVENT.register((drawContext, tickDelta) -> {
            MinecraftClient client = MinecraftClient.getInstance();

            if (!VisualSettings.targetHud || client.player == null) return;

            PlayerEntity target = client.player.getAttacking() instanceof PlayerEntity
                    ? (PlayerEntity) client.player.getAttacking()
                    : null;

            if (target == null) return;

            draw(drawContext, target);
        });
    }

    private static void draw(DrawContext context, PlayerEntity target) {
        MinecraftClient client = MinecraftClient.getInstance();

        int x = 20;
        int y = 40;

        context.fill(x, y, x + 150, y + 55, 0xDD101018);

        if (VisualSettings.showName) {
            context.drawTextWithShadow(
                    client.textRenderer,
                    target.getName(),
                    x + 8, y + 8,
                    VisualSettings.hudColor
            );
        }

        if (VisualSettings.showHealth) {
            String health = "HP: " + (int) target.getHealth();
            context.drawTextWithShadow(
                    client.textRenderer,
                    Text.literal(health),
                    x + 8, y + 25,
                    0xFFFFFFFF
            );
        }

        if (VisualSettings.showHealthBar) {
            float progress = target.getHealth() / target.getMaxHealth();
            int barWidth = (int) (130 * progress);

            context.fill(x + 8, y + 43, x + 138, y + 49, 0xFF333333);
            context.fill(x + 8, y + 43, x + 8 + barWidth, y + 49,
                    VisualSettings.hudColor);
        }
    }
}
