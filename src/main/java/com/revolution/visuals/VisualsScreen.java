package com.revolution.visuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class VisualsScreen extends Screen {

    private String category = "Visuals";

    public VisualsScreen() {
        super(Text.literal("Revolution Visuals"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);

        int x = width / 2 - 180;
        int y = height / 2 - 120;

        context.fill(x, y, x + 360, y + 240, 0xF010101A);
        context.fill(x, y, x + 360, y + 35, 0xFF202033);

        context.drawTextWithShadow(textRenderer,
                "REVOLUTION VISUALS", x + 12, y + 13, 0xFFBB77FF);

        String[] categories = {
                "Combat", "Visuals", "HUD", "Settings"
        };

        for (int i = 0; i < categories.length; i++) {
            int color = category.equals(categories[i])
                    ? 0xFFBB77FF : 0xFFFFFFFF;

            context.drawTextWithShadow(
                    textRenderer,
                    categories[i],
                    x + 15,
                    y + 55 + i * 28,
                    color
            );
        }

        context.fill(x + 115, y + 45, x + 116, y + 225, 0xFF444455);

        context.drawTextWithShadow(
                textRenderer,
                category,
                x + 135,
                y + 55,
                0xFFFFFFFF
        );

        context.drawTextWithShadow(
                textRenderer,
                "Welcome to Revolution Visuals",
                x + 135,
                y + 85,
                0xFFAAAAAA
        );

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int x = width / 2 - 180;
        int y = height / 2 - 120;

        if (mouseX >= x && mouseX <= x + 105) {
            if (mouseY >= y + 45 && mouseY <= y + 75) category = "Combat";
            if (mouseY >= y + 73 && mouseY <= y + 103) category = "Visuals";
            if (mouseY >= y + 101 && mouseY <= y + 131) category = "HUD";
            if (mouseY >= y + 129 && mouseY <= y + 159) category = "Settings";
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }
}
