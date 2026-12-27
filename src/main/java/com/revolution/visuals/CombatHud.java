
package com.revolution.visuals;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;

public class CombatHud {

    private static int combo = 0;
    private static int comboTimer = 0;

    public static void register() {

        AttackEntityCallback.EVENT.register(
            (player, world, hand, entity, hitResult) -> {
                if (world.isClient && player instanceof ClientPlayerEntity) {
                    if (comboTimer > 0) {
                        combo++;
                    } else {
                        combo = 1;
                    }

                    comboTimer = 30;
                }

                return ActionResult.PASS;
            }
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (comboTimer > 0) {
                comboTimer--;
            } else {
                combo = 0;
            }
        });

        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();

            if (client.player == null) return;

            int y = 75;

            if (VisualSettings.showCPS) {
                context.drawTextWithShadow(
                    client.textRenderer,
                    "COMBO: " + combo,
                    8, y, VisualSettings.hudColor
                );
                y += 12;
            }

            if (VisualSettings.showArmorHUD) {
                int totems = 0;

                for (ItemStack stack : client.player.getInventory().main) {
                    if (stack.isOf(Items.TOTEM_OF_UNDYING)) {
                        totems += stack.getCount();
                    }
                }

                for (ItemStack stack : client.player.getInventory().offHand) {
                    if (stack.isOf(Items.TOTEM_OF_UNDYING)) {
                        totems += stack.getCount();
                    }
                }

                context.drawTextWithShadow(
                    client.textRenderer,
                    "TOTEMS: " + totems,
                    8, y, 0xFFFFD700
                );
            }
        });
    }
}
