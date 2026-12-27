package com.revolution.visuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class VisualsScreen extends Screen {

    private String category = "Visuals";
    private boolean dragging = false;
    private boolean editor = false;
    private double dragX, dragY;

    public VisualsScreen() {
        super(Text.literal("Revolution Visuals"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);

        if (editor) {
            context.drawTextWithShadow(textRenderer,
                "HUD EDITOR - Drag the panel | ESC to exit",
                15, 15, 0xFFFFFFFF);

            int hx = VisualSettings.hudX;
            int hy = VisualSettings.hudY;

            context.fill(hx, hy, hx + 160, hy + 60, 0xDD101018);
            context.fill(hx, hy, hx + 160, hy + 2, VisualSettings.hudColor);

            context.drawTextWithShadow(textRenderer,
                "Target HUD Preview", hx + 8, hy + 8, VisualSettings.hudColor);
            context.drawTextWithShadow(textRenderer,
                "HP: 20.0", hx + 8, hy + 25, 0xFFFFFFFF);

            context.drawTextWithShadow(textRenderer,
                "Scale: " + VisualSettings.hudScale,
                15, 35, 0xFFFFFFFF);

            context.drawTextWithShadow(textRenderer,
                "Click + drag the HUD to move it",
                15, 50, 0xFFBB77FF);

            super.render(context, mouseX, mouseY, delta);
            return;
        }

        int x = width / 2 - 180;
        int y = height / 2 - 120;

        context.fill(x, y, x + 360, y + 240, 0xF010101A);
        context.fill(x, y, x + 360, y + 35, 0xFF202033);

        context.drawTextWithShadow(textRenderer,
            "REVOLUTION VISUALS", x + 12, y + 13, 0xFFBB77FF);

        String[] categories = {"Combat", "Visuals", "HUD", "Settings"};

        for (int i = 0; i < categories.length; i++) {
            context.drawTextWithShadow(textRenderer, categories[i],
                x + 15, y + 55 + i * 28,
                category.equals(categories[i]) ? 0xFFBB77FF : 0xFFFFFFFF);
        }

        context.fill(x + 115, y + 45, x + 116, y + 225, 0xFF444455);
        context.drawTextWithShadow(textRenderer, category,
            x + 135, y + 55, 0xFFFFFFFF);

        if (category.equals("Visuals")) {
            drawToggle(context, "Target HUD", VisualSettings.targetHud, x + 135, y + 85);
            drawToggle(context, "Player ESP", VisualSettings.playerEsp, x + 135, y + 115);
            drawToggle(context, "Animations", VisualSettings.animations, x + 135, y + 145);
        }

        if (category.equals("Combat")) {
            drawToggle(context, "Show Health", VisualSettings.showHealth, x + 135, y + 85);
            drawToggle(context, "Show Name", VisualSettings.showName, x + 135, y + 115);
            drawToggle(context, "Health Bar", VisualSettings.showHealthBar, x + 135, y + 145);
        }

        if (category.equals("HUD")) {
            context.drawTextWithShadow(textRenderer,
                "HUD Color: Purple", x + 135, y + 85, VisualSettings.hudColor);
            context.drawTextWithShadow(textRenderer,
                "Scale: " + VisualSettings.hudScale, x + 135, y + 115, 0xFFFFFFFF);
            context.drawTextWithShadow(textRenderer,
                "[ - ]       [ + ]", x + 135, y + 145, 0xFFBB77FF);
            context.drawTextWithShadow(textRenderer,
                "Open HUD Editor", x + 135, y + 175, 0xFFFFFFFF);
        }

        if (category.equals("Settings")) {
            drawToggle(context, "Dark Theme", VisualSettings.darkTheme, x + 135, y + 85);
        }

        super.render(context, mouseX, mouseY, delta);
    }

    private void drawToggle(DrawContext context, String name,
                            boolean enabled, int x, int y) {
        context.drawTextWithShadow(textRenderer, name, x, y, 0xFFFFFFFF);
        context.fill(x + 145, y - 3, x + 190, y + 13,
            enabled ? 0xFF713DAB : 0xFF444444);
        context.drawCenteredTextWithShadow(textRenderer,
            enabled ? "ON" : "OFF", x + 167, y, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);

        if (editor) {
            int hx = VisualSettings.hudX;
            int hy = VisualSettings.hudY;
            if (mouseX >= hx && mouseX <= hx + 160 &&
                mouseY >= hy && mouseY <= hy + 60) {
                dragging = true;
                dragX = mouseX - hx;
                dragY = mouseY - hy;
            }
            return true;
        }

        int x = width / 2 - 180;
        int y = height / 2 - 120;

        if (mouseX >= x && mouseX <= x + 105) {
            if (mouseY >= y + 45 && mouseY < y + 73) category = "Combat";
            else if (mouseY >= y + 73 && mouseY < y + 101) category = "Visuals";
            else if (mouseY >= y + 101 && mouseY < y + 129) category = "HUD";
            else if (mouseY >= y + 129 && mouseY < y + 157) category = "Settings";
            return true;
        }

        if (category.equals("HUD")) {
            if (mouseY >= y + 170 && mouseY <= y + 195) {
                editor = true;
                return true;
            }
            if (mouseY >= y + 140 && mouseY <= y + 165) {
                if (mouseX < x + 165)
                    VisualSettings.hudScale = Math.max(0.5f, VisualSettings.hudScale - 0.1f);
                else
                    VisualSettings.hudScale = Math.min(2.0f, VisualSettings.hudScale + 0.1f);
                VisualSettings.save();
                return true;
            }
        }

        if (mouseX >= x + 280 && mouseX <= x + 330) {
            int row = (int) ((mouseY - y - 80) / 30);

            if (category.equals("Visuals")) {
                if (row == 0) VisualSettings.targetHud = !VisualSettings.targetHud;
                if (row == 1) VisualSettings.playerEsp = !VisualSettings.playerEsp;
                if (row == 2) VisualSettings.animations = !VisualSettings.animations;
            }

            if (category.equals("Combat")) {
                if (row == 0) VisualSettings.showHealth = !VisualSettings.showHealth;
                if (row == 1) VisualSettings.showName = !VisualSettings.showName;
                if (row == 2) VisualSettings.showHealthBar = !VisualSettings.showHealthBar;
            }

            if (category.equals("Settings") && row == 0)
                VisualSettings.darkTheme = !VisualSettings.darkTheme;

            VisualSettings.save();
        }

        return true;
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY,
                                int button, double deltaX, double deltaY) {
        if (editor && dragging) {
            VisualSettings.hudX = Math.max(0, (int)(mouseX - dragX));
            VisualSettings.hudY = Math.max(0, (int)(mouseY - dragY));
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (dragging) {
            dragging = false;
            VisualSettings.save();
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public void close() {
        VisualSettings.save();
        super.close();
    }
}
