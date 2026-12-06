package com.aetherium.imagenes;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AetheriumImagenesClient implements ClientModInitializer {
    public static final String MOD_ID = "aetherium_imagenes";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static KeyBinding openMenuKey;
    private static final KeyBinding[] skillSlotKeys = new KeyBinding[8];

    @Override
    public void onInitializeClient() {
        AetheriumCatalogClient.registerNetworking();
        for (int i = 0; i < skillSlotKeys.length; i++) {
            skillSlotKeys[i] = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                    "key.aetherium_imagenes.skill_slot_" + (i + 1),
                    InputUtil.Type.KEYSYM,
                    GLFW.GLFW_KEY_UNKNOWN,
                    "category.aetherium"
            ));
        }
        if (!FabricLoader.getInstance().isModLoaded("aetherium_gui_mod")) {
            openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                    "key.aetherium_imagenes.open_menu",
                    InputUtil.Type.KEYSYM,
                    GLFW.GLFW_KEY_E,
                    "category.aetherium"
            ));
        }

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            if (client.currentScreen == null) {
                for (int i = 0; i < skillSlotKeys.length; i++) {
                    while (skillSlotKeys[i].wasPressed()) {
                        if (client.getNetworkHandler() != null && ClientPlayNetworking.canSend(AetheriumCatalogPayload.ID)) {
                            ClientPlayNetworking.send(new AetheriumCatalogPayload("skillbar.cast:" + (i + 1)));
                        } else {
                            client.player.sendMessage(Text.literal("AETHERIUM: no hay conexión para usar la barra de habilidades."), true);
                        }
                    }
                }
            }
            if (openMenuKey == null || client.player == null) return;
            while (openMenuKey.wasPressed()) {
                boolean aHeld = GLFW.glfwGetKey(client.getWindow().getHandle(), GLFW.GLFW_KEY_A) == GLFW.GLFW_PRESS;
                if (aHeld && client.currentScreen == null) {
                    client.setScreen(new AetheriumFullScreen());
                }
            }
        });
        LOGGER.info("AETHERIUM Imagenes 0.3.5 initialized. Eight configurable skill-slot keys registered. Server catalog sync registered.");
    }
}
