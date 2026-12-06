package com.aetherium.imagenes;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

/**
 * Implements hold-number + left-click casting without permanently changing
 * the selected vanilla hotbar slot. A quick number tap still selects vanilla.
 */
public final class SkillSlotInput {
    private static int lastStableSlot;
    private static boolean initialized;

    private SkillSlotInput() { }

    public static void tick(MinecraftClient client) {
        if (client.player == null || client.currentScreen != null) return;
        long window = client.getWindow().getHandle();
        boolean numberHeld = false;
        for (int key = GLFW.GLFW_KEY_1; key <= GLFW.GLFW_KEY_8; key++) {
            if (GLFW.glfwGetKey(window, key) == GLFW.GLFW_PRESS) {
                numberHeld = true;
                break;
            }
        }

        int selected = client.player.getInventory().getSelectedSlot();
        if (!initialized) {
            lastStableSlot = selected;
            initialized = true;
        }
        if (numberHeld) {
            // Vanilla processes the number-key press before the end-of-tick callback.
            // Restore the previous slot while the key is held; the mixin consumes
            // the left-click and sends the matching AETHERIUM skill-slot request.
            if (selected != lastStableSlot) {
                client.player.getInventory().setSelectedSlot(lastStableSlot);
            }
        } else {
            lastStableSlot = selected;
        }
    }

    /**
     * Called only from MinecraftClient.doAttack (left mouse button).
     * @return true when a number key was held and the vanilla attack must be cancelled.
     */
    public static boolean handleLeftClick(MinecraftClient client) {
        if (client.player == null || client.currentScreen != null) return false;
        long window = client.getWindow().getHandle();
        int slot = -1;
        for (int key = GLFW.GLFW_KEY_1; key <= GLFW.GLFW_KEY_8; key++) {
            if (GLFW.glfwGetKey(window, key) == GLFW.GLFW_PRESS) {
                slot = key - GLFW.GLFW_KEY_1 + 1;
                break;
            }
        }
        if (slot < 1) return false;

        client.player.getInventory().setSelectedSlot(lastStableSlot);
        if (client.getNetworkHandler() != null && ClientPlayNetworking.canSend(AetheriumCatalogPayload.ID)) {
            ClientPlayNetworking.send(new AetheriumCatalogPayload("skillbar.cast:" + slot));
        } else {
            client.player.sendMessage(Text.literal("AETHERIUM: no hay conexión para usar la habilidad."), true);
        }
        return true;
    }
}
