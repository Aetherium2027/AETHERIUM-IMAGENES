package com.aetherium.imagenes;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import java.lang.reflect.Method;

/** Optional bridge to AETHERIUM-PACK. The image module remains usable without it. */
public final class AetheriumPackAdapter {
    private static final Method PANEL = find("panel", GuiGraphics.class,
            int.class, int.class, int.class, int.class);
    private static final Method BUTTON = find("button", GuiGraphics.class, Font.class,
            int.class, int.class, int.class, int.class, Component.class, boolean.class, boolean.class, int.class, int.class);

    private AetheriumPackAdapter() { }

    private static Method find(String name, Class<?>... parameters) {
        if (!FabricLoader.getInstance().isModLoaded("aetherium_pack")) return null;
        try {
            Class<?> renderer = Class.forName("com.aetherium.pack.AetheriumUiRenderer");
            return renderer.getMethod(name, parameters);
        } catch (ReflectiveOperationException exception) {
            return null;
        }
    }

    public static boolean tryPanel(GuiGraphics context, int x, int y, int width, int height) {
        if (PANEL == null) return false;
        try {
            PANEL.invoke(null, context, x, y, width, height);
            return true;
        } catch (ReflectiveOperationException exception) {
            return false;
        }
    }

    public static boolean tryButton(GuiGraphics context, Font textRenderer,
                                    int x, int y, int width, int height, Component label,
                                    boolean selected, boolean enabled, int mouseX, int mouseY) {
        if (BUTTON == null) return false;
        try {
            BUTTON.invoke(null, context, textRenderer, x, y, width, height,
                    label, selected, enabled, mouseX, mouseY);
            // A successful invocation means the shared renderer drew the button;
            // hover state is visual only and must not trigger a second fallback draw.
            return true;
        } catch (ReflectiveOperationException exception) {
            return false;
        }
    }
}
