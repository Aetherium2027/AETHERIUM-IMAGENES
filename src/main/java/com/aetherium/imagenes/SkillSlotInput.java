package com.aetherium.imagenes;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

/**
 * Gesture: hold left mouse first, then tap a number (1-8).
 * The number event is intercepted before vanilla can select a hotbar slot.
 */
public final class SkillSlotInput {
    private static volatile int pendingSlot;
    private static volatile boolean skillGestureActive;

    private SkillSlotInput() { }

    /** Called from Keyboard.onKey before vanilla key bindings process the event. */
    public static boolean captureNumberKey(long window, int key, int action) {
        if (action != GLFW.GLFW_PRESS || key < GLFW.GLFW_KEY_1 || key > GLFW.GLFW_KEY_8) {
            return false;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        // Do not consume number keys in menus, title screens, or without the AETHERIUM server channel.
        if (client.player == null || client.currentScreen != null
                || !ClientPlayNetworking.canSend(AetheriumCatalogPayload.ID)) {
            return false;
        }

        if (GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) != GLFW.GLFW_PRESS) {
            return false;
        }

        pendingSlot = key - GLFW.GLFW_KEY_1 + 1;
        skillGestureActive = true;
        return true;
    }

    public static void tick(MinecraftClient client) {
        if (client.player == null) {
            pendingSlot = 0;
            skillGestureActive = false;
            return;
        }

        long window = client.getWindow().getHandle();
        if (GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) != GLFW.GLFW_PRESS) {
            skillGestureActive = false;
        }

        int slot = pendingSlot;
        if (slot == 0) return;
        pendingSlot = 0;

        if (client.currentScreen != null) {
            skillGestureActive = false;
            return;
        }

        if (client.getNetworkHandler() != null && ClientPlayNetworking.canSend(AetheriumCatalogPayload.ID)) {
            ClientPlayNetworking.send(new AetheriumCatalogPayload("skillbar.cast:" + slot));
        } else {
            client.player.sendMessage(Text.literal("AETHERIUM: no hay conexión para usar la habilidad."), true);
        }
    }

    /** Cancels repeated vanilla attacks after the combo key has been captured. */
    public static boolean shouldCancelVanillaAttack() {
        return skillGestureActive;
    }
}
