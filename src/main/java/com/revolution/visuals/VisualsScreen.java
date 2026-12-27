package com.revolution.visuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class VisualsScreen extends Screen {

    public VisualsScreen() {
        super(Text.literal("Revolution Visuals"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);

        int centerX = this.width / 2;
        int centerY = this.height / 2;

        context.fill(centerX - 160, centerY - 110,
                     centerX + 160, centerY + 110, 0xEE101018);

        context.drawCenteredTextWithShadow(
            this.textRenderer,
            "REVOLUTION VISUALS",
            centerX,
            centerY - 90,
            0xFFAA55FF
        );

        context.drawTextWithShadow(
            this.textRenderer,
            "Visuals",
            centerX - 140,
            centerY - 45,
            0xFFFFFFFF
        );

        context.drawTextWithShadow(
            this.textRenderer,
            "HUD",
            centerX - 140,
            centerY - 20,
            0xFFFFFFFF
        );

        context.drawTextWithShadow(
            this.textRenderer,
            "Settings",
            centerX - 140,
            centerY + 5,
            0xFFFFFFFF
        );

        super.render(context, mouseX, mouseY, delta);
    }
}
