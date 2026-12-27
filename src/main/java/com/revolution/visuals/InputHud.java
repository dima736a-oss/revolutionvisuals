
package com.revolution.visuals;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;

public class InputHud {

    private static int leftCps = 0;
    private static int rightCps = 0;

    private static int leftTimer = 0;
    private static int rightTimer = 0;

    private static boolean wasLeftDown = false;
    private static boolean wasRightDown = false;

    public static void register() {

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            boolean leftDown = client.options.attackKey.isPressed();
            boolean rightDown = client.options.useKey.isPressed();

            if (leftDown && !wasLeftDown) {
                leftCps++;
                leftTimer = 20;
            }

            if (rightDown && !wasRightDown) {
                rightCps++;
                rightTimer = 20;
            }

            wasLeftDown = leftDown;
            wasRightDown = rightDown;

            if (leftTimer > 0) {
                leftTimer--;
            } else {
                leftCps = 0;
            }

            if (rightTimer > 0) {
                rightTimer--;
            } else {
                rightCps = 0;
            }
        });

        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();

            if (client.player == null) return;

            int color = VisualSettings.hudColor;

            // KEYSTROKES
            if (VisualSettings.showKeystrokes) {
                int x = 10;
                int y = 110;
                int size = 22;
                int gap = 3;

                drawKey(context, client, "W",
                    x + size + gap, y, client.options.forwardKey.isPressed());

                drawKey(context, client, "A",
                    x, y + size + gap,
                    client.options.leftKey.isPressed());

                drawKey(context, client, "S",
                    x + size + gap, y + size + gap,
                    client.options.backKey.isPressed());

                drawKey(context, client, "D",
                    x + (size + gap) * 2, y + size + gap,
                    client.options.rightKey.isPressed());

                drawKey(context, client, "SPC",
                    x, y + (size + gap) * 2,
                    client.options.jumpKey.isPressed(), size * 3 + gap * 2);
            }

            // CPS
            if (VisualSettings.showCPS) {
                int x = 10;
                int y = 205;

                context.fill(x, y, x + 100, y + 34, 0xCC101018);

                context.drawTextWithShadow(
                    client.textRenderer,
                    "LMB: " + leftCps,
                    x + 6, y + 5, color
                );

                context.drawTextWithShadow(
                    client.textRenderer,
                    "RMB: " + rightCps,
                    x + 6, y + 18, 0xFFFFFFFF
                );
            }

            // ARMOR HUD
            if (VisualSettings.showArmorHUD) {
                int x = client.getWindow().getScaledWidth() - 24;
                int y = client.getWindow().getScaledHeight() / 2 - 40;

                int index = 0;

                for (ItemStack stack : client.player.getArmorItems()) {
                    if (!stack.isEmpty()) {
                        context.drawItem(stack, x, y + index * 20);
                        context.drawItemInSlot(
                            client.textRenderer, stack,
                            x, y + index * 20
                        );
                    }
                    index++;
                }
            }
        });
    }

    private static void drawKey(
        net.minecraft.client.gui.DrawContext context,
        MinecraftClient client,
        String name,
        int x,
        int y,
        boolean pressed
    ) {
        drawKey(context, client, name, x, y, pressed, 22);
    }

    private static void drawKey(
        net.minecraft.client.gui.DrawContext context,
        MinecraftClient client,
        String name,
        int x,
        int y,
        boolean pressed,
        int width
    ) {
        int background = pressed ? 0xFF713DAB : 0xCC101018;

        context.fill(x, y, x + width, y + 22, background);

        context.drawCenteredTextWithShadow(
            client.textRenderer,
            name,
            x + width / 2,
            y + 7,
            0xFFFFFFFF
        );
    }
}
