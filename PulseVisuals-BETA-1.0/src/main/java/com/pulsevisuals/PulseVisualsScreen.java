package com.pulsevisuals;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Initial ClickGUI shell. Buttons toggle beta feature states.
 */
public final class PulseVisualsScreen extends Screen {
    private static boolean fullBrightEnabled = false;
    private static boolean hudEnabled = true;
    private static boolean visualsEnabled = true;

    public PulseVisualsScreen() {
        super(Component.literal("PulseVisuals"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int top = this.height / 2 - 65;
        int buttonWidth = 190;
        int left = centerX - buttonWidth / 2;

        addRenderableWidget(Button.builder(fullBrightLabel(), button -> {
            fullBrightEnabled = !fullBrightEnabled;
            button.setMessage(fullBrightLabel());
        }).bounds(left, top, buttonWidth, 20).build());

        addRenderableWidget(Button.builder(hudLabel(), button -> {
            hudEnabled = !hudEnabled;
            button.setMessage(hudLabel());
        }).bounds(left, top + 25, buttonWidth, 20).build());

        addRenderableWidget(Button.builder(visualsLabel(), button -> {
            visualsEnabled = !visualsEnabled;
            button.setMessage(visualsLabel());
        }).bounds(left, top + 50, buttonWidth, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
                .bounds(left, top + 80, buttonWidth, 20).build());
    }

    private static Component fullBrightLabel() {
        return Component.literal("FullBright: " + (fullBrightEnabled ? "ON" : "OFF"));
    }

    private static Component hudLabel() {
        return Component.literal("Custom HUD: " + (hudEnabled ? "ON" : "OFF"));
    }

    private static Component visualsLabel() {
        return Component.literal("Visuals: " + (visualsEnabled ? "ON" : "OFF"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        int centerX = this.width / 2;
        graphics.drawCenteredString(this.font, Component.literal("PULSEVISUALS BETA 1.0"),
                centerX, this.height / 2 - 95, 0xFFD16BFF);
        graphics.drawCenteredString(this.font, Component.literal("Right Shift  •  Client menu"),
                centerX, this.height / 2 + 100, 0xFFBBBBBB);
        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
