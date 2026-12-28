package com.aetherium.imagenes;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AetheriumImagenesClient implements ClientModInitializer {
    public static final String MOD_ID = "aetherium_imagenes";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static KeyMapping openMenuKey;

    @Override
    public void onInitializeClient() {
        AetheriumCatalogClient.registerNetworking();
        if (!FabricLoader.getInstance().isModLoaded("aetherium_gui_mod")) {
            openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                    "key.aetherium_imagenes.open_menu",
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_E,
                    "category.aetherium"
            ));
        }

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            SkillSlotInput.tick(client);
            if (client.player == null || openMenuKey == null) return;
            while (openMenuKey.consumeClick()) {
                if (client.currentScreen == null) {
                    client.setScreen(new AetheriumInventoryScreen(null));
                } else if (client.currentScreen instanceof AetheriumInventoryScreen
                        || client.currentScreen instanceof AetheriumFullScreen) {
                    client.setScreen(null);
                }
            }
        });
        LOGGER.info("AETHERIUM Imagenes 0.3.19 initialized. E opens the custom player inventory; skill gesture: hold left mouse, then press 1-8.");
    }
}
