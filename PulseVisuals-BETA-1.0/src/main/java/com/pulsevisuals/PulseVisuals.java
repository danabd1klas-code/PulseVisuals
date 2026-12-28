package com.pulsevisuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

/**
 * PulseVisuals BETA 1.0
 * Press RIGHT SHIFT to open the client menu.
 */
public final class PulseVisuals implements ClientModInitializer {
    private static boolean wasRightShiftDown = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            long window = client.getWindow().getWindow();
            boolean down = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;

            if (down && !wasRightShiftDown) {
                if (client.screen instanceof PulseVisualsScreen) {
                    client.setScreen(null);
                } else if (client.screen == null) {
                    client.setScreen(new PulseVisualsScreen());
                }
            }
            wasRightShiftDown = down;
        });
    }
}
