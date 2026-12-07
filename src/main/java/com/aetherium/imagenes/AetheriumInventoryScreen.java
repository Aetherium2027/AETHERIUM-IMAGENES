package com.aetherium.imagenes;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.screen.slot.Slot;

/**
 * AETHERIUM player inventory skin. It deliberately extends the real vanilla
 * InventoryScreen so the PlayerScreenHandler, item stacks, drag/drop, armor,
 * offhand, crafting slots and player model remain authoritative and interactive.
 */
public final class AetheriumInventoryScreen extends InventoryScreen {
    private static final int GOLD = 0xFFE8C77A;
    private static final int MUTED = 0xFFC7C0D8;
    private static final String[] NAV = {"RAZAS", "CLASES", "HABILIDADES", "MISIONES", "FACCIONES", "MUNDO", "PERFIL"};
    private static final String[] SECTIONS = {"Razas", "Clases", "Habilidades", "Misiones", "Facciones", "Mundo", "Perfil"};
    private final net.minecraft.client.gui.screen.Screen parent;

    public AetheriumInventoryScreen(net.minecraft.client.gui.screen.Screen parent) {
        super(requirePlayer());
        this.parent = parent;
    }

    private static PlayerEntity requirePlayer() {
        PlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) throw new IllegalStateException("AETHERIUM inventory requires an active player");
        return player;
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fillGradient(0, 0, width, height, 0xFF19172D, 0xFF080A14);
        for (int i = 0; i < 56; i++) {
            int px = Math.floorMod(i * 197 + 43, Math.max(1, width));
            int py = Math.floorMod(i * 113 + 29, Math.max(1, height));
            context.fill(px, py, px + 2, py + 2, 0x557E79B8);
        }
        context.fill(0, 0, width, 58, 0xF20E1020);
        context.fill(0, 57, width, 59, GOLD);
        context.drawTextWithShadow(textRenderer, Text.literal("✦ AETHERIUM"), 22, 18, GOLD);
        context.drawTextWithShadow(textRenderer, Text.literal("NEXUS DEL JUGADOR  •  INVENTARIO"), 22, 36, MUTED);

        // Decorative side panels stay outside the real inventory slot area.
        int sideW = Math.max(110, Math.min(190, (width - 260) / 2));
        if (width > 520) {
            drawPanel(context, 20, 112, sideW, Math.max(150, height - 150));
            drawPanel(context, width - sideW - 20, 112, sideW, Math.max(150, height - 150));
            context.drawTextWithShadow(textRenderer, Text.literal("EQUIPAMIENTO"), 34, 128, GOLD);
            context.drawTextWithShadow(textRenderer, Text.literal("Armadura y objetos"), 34, 146, MUTED);
            context.drawTextWithShadow(textRenderer, Text.literal("PERSONAJE"), width - sideW + 2, 128, GOLD);
            context.drawTextWithShadow(textRenderer, Text.literal("Vista del viajero"), width - sideW + 2, 146, MUTED);
            if (client != null && client.player != null) {
                String playerName = client.player.getName().getString();
                context.drawTextWithShadow(textRenderer,
                        Text.literal(textRenderer.trimToWidth(playerName, sideW - 26)),
                        width - sideW + 2, 170, 0xFFF0EAF7);
            }
            context.drawTextWithShadow(textRenderer, Text.literal("Los espacios centrales"), 34, 176, MUTED);
            context.drawTextWithShadow(textRenderer, Text.literal("son tu inventario real."), 34, 189, MUTED);
        }
        context.fill(0, height - 28, width, height, 0xF20E1020);
        context.drawTextWithShadow(textRenderer, Text.literal("Arrastra los objetos para moverlos · E o ESC para cerrar"), 20, height - 18, MUTED);
    }

    private void drawPanel(DrawContext context, int x, int y, int w, int h) {
        context.fill(x, y, x + w, y + h, 0xD9151728);
        context.fill(x, y, x + w, y + 2, 0xFF806C55);
        context.fill(x, y + h - 2, x + w, y + h, 0xFF806C55);
        context.fill(x, y, x + 2, y + h, 0xFF806C55);
        context.fill(x + w - 2, y, x + w, y + h, 0xFF806C55);
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        super.drawBackground(context, delta, mouseX, mouseY);
        // Replace the vanilla slot wells with opaque AETHERIUM wells before
        // HandledScreen renders the actual item stacks and drag previews.
        for (Slot slot : handler.slots) {
            if (!slot.isEnabled()) continue;
            int sx = x + slot.x;
            int sy = y + slot.y;
            context.fill(sx, sy, sx + 16, sy + 16, 0xF018192B);
            context.fill(sx, sy, sx + 16, sy + 1, 0xFF8E795D);
            context.fill(sx, sy + 15, sx + 16, sy + 16, 0xFF8E795D);
            context.fill(sx, sy, sx + 1, sy + 16, 0xFF8E795D);
            context.fill(sx + 15, sy, sx + 16, sy + 16, 0xFF8E795D);
        }
        // Ornamental frame around the native player/inventory workspace.
        context.drawBorder(x - 10, y - 10, backgroundWidth + 20, backgroundHeight + 20, GOLD);
        context.fill(x - 8, y - 8, x + backgroundWidth + 8, y - 7, 0x887E79B8);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        int count = NAV.length;
        int gap = 7;
        int available = Math.max(0, width - 44);
        int buttonW = Math.min(112, (available - gap * (count - 1)) / count);
        if (buttonW >= 62) {
            int total = count * buttonW + (count - 1) * gap;
            int startX = (width - total) / 2;
            int by = 68;
            for (int i = 0; i < count; i++) {
                drawNavButton(context, startX + i * (buttonW + gap), by, buttonW, 25, NAV[i], mouseX, mouseY);
            }
        } else {
            int buttonWSmall = Math.max(68, (width - 44 - gap * 3) / 4);
            int startX = (width - (buttonWSmall * 4 + gap * 3)) / 2;
            for (int i = 0; i < count; i++) {
                int row = i / 4;
                int col = i % 4;
                drawNavButton(context, startX + col * (buttonWSmall + gap), 66 + row * 28,
                        buttonWSmall, 23, NAV[i], mouseX, mouseY);
            }
        }
    }

    private void drawNavButton(DrawContext context, int x, int y, int w, int h,
                               String label, int mouseX, int mouseY) {
        boolean hover = mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;
        context.fill(x, y, x + w, y + h, hover ? 0xFF40334E : 0xE91C1B30);
        int edge = hover ? GOLD : 0xFF77664F;
        context.fill(x, y, x + w, y + 1, edge);
        context.fill(x, y + h - 1, x + w, y + h, edge);
        context.fill(x, y, x + 1, y + h, edge);
        context.fill(x + w - 1, y, x + w, y + h, edge);
        context.drawCenteredTextWithShadow(textRenderer, label, x + w / 2, y + h / 2 - 4,
                hover ? GOLD : 0xFFF0EAF7);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int count = NAV.length;
            int gap = 7;
            int available = Math.max(0, width - 44);
            int buttonW = Math.min(112, (available - gap * (count - 1)) / count);
            if (buttonW >= 62) {
                int total = count * buttonW + (count - 1) * gap;
                int startX = (width - total) / 2;
                for (int i = 0; i < count; i++) {
                    int bx = startX + i * (buttonW + gap);
                    if (inside(mouseX, mouseY, bx, 68, buttonW, 25)) {
                        openSection(i);
                        return true;
                    }
                }
            } else {
                int buttonWSmall = Math.max(68, (width - 44 - gap * 3) / 4);
                int startX = (width - (buttonWSmall * 4 + gap * 3)) / 2;
                for (int i = 0; i < count; i++) {
                    int bx = startX + (i % 4) * (buttonWSmall + gap);
                    int by = 66 + (i / 4) * 28;
                    if (inside(mouseX, mouseY, bx, by, buttonWSmall, 23)) {
                        openSection(i);
                        return true;
                    }
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private void openSection(int index) {
        if (client != null) client.setScreen(new AetheriumFullScreen(this, SECTIONS[index]));
    }

    private boolean inside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    @Override
    public void close() {
        if (client != null) client.setScreen(parent);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
