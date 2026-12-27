package com.revolution.visuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class VisualsScreen extends Screen {

    private String category = "Visuals";
    private boolean targetHud = false;
    private boolean playerEsp = false;
    private boolean animations = true;

    private boolean showHealth = true;
    private boolean showName = true;
    private boolean showHealthBar = true;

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

        String[] categories = {"Combat", "Visuals", "HUD", "Settings"};

        for (int i = 0; i < categories.length; i++) {
            context.drawTextWithShadow(
                    textRenderer,
                    categories[i],
                    x + 15,
                    y + 55 + i * 28,
                    category.equals(categories[i]) ? 0xFFBB77FF : 0xFFFFFFFF
            );
        }

        context.fill(x + 115, y + 45, x + 116, y + 225, 0xFF444455);

        context.drawTextWithShadow(textRenderer,
                category, x + 135, y + 55, 0xFFFFFFFF);

        if (category.equals("Visuals")) {
            drawToggle(context, "Target HUD", targetHud, x + 135, y + 85);
            drawToggle(context, "Player ESP", playerEsp, x + 135, y + 115);
            drawToggle(context, "Animations", animations, x + 135, y + 145);
        }

        if (category.equals("Combat")) {
            drawToggle(context, "Show Health", showHealth, x + 135, y + 85);
            drawToggle(context, "Show Name", showName, x + 135, y + 115);
            drawToggle(context, "Health Bar", showHealthBar, x + 135, y + 145);
        }

        super.render(context, mouseX, mouseY, delta);
    }

    private void drawToggle(DrawContext context, String name,
                            boolean enabled, int x, int y) {
        context.drawTextWithShadow(textRenderer, name, x, y, 0xFFFFFFFF);

        context.fill(x + 145, y - 3, x + 190, y + 13,
                enabled ? 0xFF713DAB : 0xFF444444);

        context.drawCenteredTextWithShadow(textRenderer,
                enabled ? "ON" : "OFF",
                x + 167, y, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int x = width / 2 - 180;
        int y = height / 2 - 120;

        if (mouseX >= x && mouseX <= x + 105) {
            if (mouseY >= y + 45 && mouseY < y + 73) category = "Combat";
            else if (mouseY >= y + 73 && mouseY < y + 101) category = "Visuals";
            else if (mouseY >= y + 101 && mouseY < y + 129) category = "HUD";
            else if (mouseY >= y + 129 && mouseY < y + 157) category = "Settings";
        }

        if (mouseX >= x + 280 && mouseX <= x + 330) {
            int row = (int) ((mouseY - y - 80) / 30);

            if (category.equals("Visuals")) {
                if (row == 0) targetHud = !targetHud;
                if (row == 1) playerEsp = !playerEsp;
                if (row == 2) animations = !animations;
            }

            if (category.equals("Combat")) {
                if (row == 0) showHealth = !showHealth;
                if (row == 1) showName = !showName;
                if (row == 2) showHealthBar = !showHealthBar;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }
}
