package com.aetherium.imagenes;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.List;

/**
 * Full-screen AETHERIUM navigation prototype.
 * All controls are drawn as bespoke graphical panels; no vanilla inventory slots/widgets are used.
 */
public final class AetheriumFullScreen extends Screen {
    private static final int GOLD = 0xFFE8C77A;
    private static final int MUTED = 0xFFB8B3C8;
    private static final int PANEL = 0xE9151728;
    private static final int PANEL_ALT = 0xE9212036;
    private static final List<String> SECTIONS = List.of(
            "Inicio", "Razas", "Clases", "Habilidades", "Misiones", "Facciones", "Mundo", "Perfil"
    );
    private static final List<String> RACES = List.of("Elfo", "Humano", "Enano", "Dracónido", "Celestial", "Demonio");
    private static final List<String> CLASSES = List.of("Espadachín", "Guardían", "Arquero", "Mago", "Asesino", "Clérigo");
    private static final List<String> SKILLS = List.of("Corte celestial", "Muro de escudos", "Flecha espectral", "Llama abisal");
    private String section = "Inicio";
    private String selected = "Elfo";
    private String notice = "El mundo decidirá qué hacer contigo.";

    public AetheriumFullScreen() {
        super(Text.literal("AETHERIUM"));
    }

    @Override
    protected void init() {
        // Layout is resolution-independent and recalculated by Minecraft on resize.
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        int w = width;
        int h = height;
        context.fill(0, 0, w, h, 0xFF090B16);
        context.fillGradient(0, 0, w, h, 0xFF17162B, 0xFF090B16);
        // Ambient stars and subtle full-screen frame.
        for (int i = 0; i < 42; i++) {
            int x = (i * 197 + 43) % Math.max(1, w);
            int y = (i * 113 + 29) % Math.max(1, h);
            context.fill(x, y, x + 2, y + 2, 0x557E79B8);
        }
        context.fill(0, 0, w, 58, 0xEE111322);
        context.fill(0, 57, w, 59, 0xFF8E7547);
        context.drawTextWithShadow(textRenderer, Text.literal("✦ AETHERIUM"), 24, 20, GOLD);
        context.drawTextWithShadow(textRenderer, Text.literal("Más allá del cielo, incluso los dioses caen"), 170, 22, MUTED);
        context.drawTextWithShadow(textRenderer, Text.literal("INTERFAZ  0.1.0"), w - 132, 22, GOLD);

        int railW = 172;
        context.fill(0, 59, railW, h - 34, 0xE9101221);
        context.fill(railW - 2, 59, railW, h - 34, 0xFF725E48);
        int navY = 88;
        for (String item : SECTIONS) {
            boolean active = item.equals(section);
            drawButton(context, 18, navY, railW - 36, 38, item, active, mouseX, mouseY);
            navY += 48;
        }

        int contentX = railW + 22;
        int contentW = w - contentX - 270;
        int panelY = 82;
        int panelH = h - 132;
        if (!AetheriumPackAdapter.tryPanel(context, contentX, panelY, contentW, panelH)) {
            context.fill(contentX, panelY, contentX + contentW, panelY + panelH, PANEL);
            context.fill(contentX, panelY, contentX + contentW, panelY + 2, 0xFF9A8051);
        }
        context.drawTextWithShadow(textRenderer, Text.literal(section.toUpperCase()), contentX + 22, panelY + 18, GOLD);
        context.drawTextWithShadow(textRenderer, Text.literal(sectionSubtitle()), contentX + 22, panelY + 38, MUTED);

        if (section.equals("Razas") || section.equals("Clases") || section.equals("Habilidades")) {
            renderCatalog(context, contentX, panelY, contentW, mouseX, mouseY);
        } else {
            renderHome(context, contentX, panelY, contentW, panelH, mouseX, mouseY);
        }

        int sideX = w - 244;
        if (!AetheriumPackAdapter.tryPanel(context, sideX, panelY, w - 18 - sideX, panelH)) {
            context.fill(sideX, panelY, w - 18, panelY + panelH, PANEL_ALT);
            context.fill(sideX, panelY, sideX + 2, panelY + panelH, 0xFF9A8051);
        }
        context.drawTextWithShadow(textRenderer, Text.literal("CRÓNICA DEL VIAJERO"), sideX + 16, panelY + 18, GOLD);
        context.drawTextWithShadow(textRenderer, Text.literal("Nivel  1"), sideX + 16, panelY + 54, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, Text.literal("Raza  —"), sideX + 16, panelY + 76, MUTED);
        context.drawTextWithShadow(textRenderer, Text.literal("Clase  —"), sideX + 16, panelY + 98, MUTED);
        context.drawTextWithShadow(textRenderer, Text.literal("Divinidad  —"), sideX + 16, panelY + 120, MUTED);
        context.fill(sideX + 16, panelY + 154, w - 34, panelY + 155, 0x557E79B8);
        context.drawTextWithShadow(textRenderer, Text.literal("ESTADO"), sideX + 16, panelY + 170, GOLD);
        drawWrapped(context, notice, sideX + 16, panelY + 192, 190, MUTED);
        drawButton(context, sideX + 16, panelY + panelH - 58, 190, 38, "Cerrar interfaz", false, mouseX, mouseY);

        context.fill(0, h - 34, w, h, 0xEE111322);
        context.drawTextWithShadow(textRenderer, Text.literal("AETHERIUM  •  El mundo decidirá qué hacer contigo."), 18, h - 22, MUTED);
        context.drawTextWithShadow(textRenderer, Text.literal("A + E  Abrir  •  ESC  Cerrar"), w - 190, h - 22, GOLD);
        super.render(context, mouseX, mouseY, delta);
    }

    private void renderHome(DrawContext context, int x, int y, int w, int h, int mx, int my) {
        context.drawTextWithShadow(textRenderer, Text.literal("Bienvenido a un mundo que no espera por nadie."), x + 24, y + 86, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, Text.literal("Explora tus posibilidades. Cada emblema abre su propio apartado."), x + 24, y + 108, MUTED);
        String[] cards = {"Razas", "Clases", "Habilidades", "Misiones", "Facciones", "Mundo"};
        String[] sigils = {"◇", "⚔", "✧", "📜", "♜", "◎"};
        int gap = 14;
        int cardW = Math.max(112, (w - 60 - gap * 2) / 3);
        int cardH = 78;
        for (int i = 0; i < cards.length; i++) {
            int col = i % 3;
            int row = i / 3;
            int bx = x + 24 + col * (cardW + gap);
            int by = y + 148 + row * (cardH + 16);
            drawButton(context, bx, by, cardW, cardH, sigils[i] + "   " + cards[i], false, mx, my);
        }
    }

    private void renderCatalog(DrawContext context, int x, int y, int w, int mx, int my) {
        List<String> items = section.equals("Razas") ? RACES : section.equals("Clases") ? CLASSES : SKILLS;
        int cols = 2;
        int gap = 12;
        int cardW = Math.max(120, (w - 58 - gap) / cols);
        int cardH = 52;
        for (int i = 0; i < items.size(); i++) {
            int bx = x + 22 + (i % cols) * (cardW + gap);
            int by = y + 76 + (i / cols) * (cardH + 12);
            drawButton(context, bx, by, cardW, cardH, "✦   " + items.get(i), items.get(i).equals(selected), mx, my);
        }
        int detailY = y + 76 + ((items.size() + 1) / 2) * (cardH + 12) + 4;
        context.fill(x + 22, detailY, x + w - 22, y + 76 + 3 * (cardH + 12) + 78, 0xAA0D1020);
        context.drawTextWithShadow(textRenderer, Text.literal("FICHA: " + selected.toUpperCase()), x + 38, detailY + 14, GOLD);
        context.drawTextWithShadow(textRenderer, Text.literal(detailDescription()), x + 38, detailY + 38, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, Text.literal("Atributos, historia, requisitos y evoluciones se cargarán desde el servidor."), x + 38, detailY + 60, MUTED);
        drawButton(context, x + w - 184, detailY + 84, 146, 34, "Ver ficha completa", false, mx, my);
    }

    private void drawButton(DrawContext c, int x, int y, int w, int h, String label, boolean active, int mx, int my) {
        if (AetheriumPackAdapter.tryButton(c, textRenderer, x, y, w, h,
                Text.literal(label), active, mx, my)) return;
        boolean hover = mx >= x && mx <= x + w && my >= y && my <= y + h;
        int fill = active ? 0xFF40334E : hover ? 0xFF39334A : 0xFF202236;
        int edge = active || hover ? 0xFFE8C77A : 0xFF5B536B;
        c.fill(x, y, x + w, y + h, fill);
        c.fill(x, y, x + w, y + 2, edge);
        c.fill(x, y + h - 2, x + w, y + h, edge);
        c.fill(x, y, x + 2, y + h, edge);
        c.fill(x + w - 2, y, x + w, y + h, edge);
        c.drawTextWithShadow(textRenderer, Text.literal(label), x + 12, y + h / 2 - 4, active || hover ? GOLD : 0xFFE2DEEA);
    }

    private void drawWrapped(DrawContext c, String value, int x, int y, int maxWidth, int color) {
        StringBuilder line = new StringBuilder();
        int lineY = y;
        for (String word : value.split(" ")) {
            String candidate = line.isEmpty() ? word : line + " " + word;
            if (textRenderer.getWidth(candidate) > maxWidth && !line.isEmpty()) {
                c.drawTextWithShadow(textRenderer, Text.literal(line.toString()), x, lineY, color);
                lineY += 13;
                line = new StringBuilder(word);
            } else line = new StringBuilder(candidate);
        }
        if (!line.isEmpty()) c.drawTextWithShadow(textRenderer, Text.literal(line.toString()), x, lineY, color);
    }

    private String sectionSubtitle() {
        return switch (section) {
            case "Razas" -> "Linajes, culturas y orígenes del mundo.";
            case "Clases" -> "Elige un camino y domina sus disciplinas.";
            case "Habilidades" -> "Técnicas, poderes y evoluciones.";
            default -> "Tu camino dentro de AETHERIUM.";
        };
    }

    private String detailDescription() {
        return switch (selected) {
            case "Elfo" -> "Un linaje antiguo, ligado a la magia y a los bosques.";
            case "Espadachín" -> "Un combatiente que convierte técnica y acero en precisión.";
            default -> "Una senda por descubrir. Su información se sincronizará con el servidor.";
        };
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);
        int railW = 172;
        int navY = 88;
        for (String item : SECTIONS) {
            if (inside(mouseX, mouseY, 18, navY, railW - 18, 38)) {
                section = item;
                selected = defaultSelection(item);
                return true;
            }
            navY += 48;
        }
        if (mouseX >= railW + 22 && mouseX < width - 270 && mouseY >= 158) {
            if (section.equals("Razas") || section.equals("Clases") || section.equals("Habilidades")) {
                List<String> items = section.equals("Razas") ? RACES : section.equals("Clases") ? CLASSES : SKILLS;
                int x = railW + 44;
                int y = 158;
                int gap = 12;
                int cardW = Math.max(120, (width - (railW + 22) - 270 - 58 - gap) / 2);
                for (int i = 0; i < items.size(); i++) {
                    int bx = x + (i % 2) * (cardW + gap);
                    int by = y + (i / 2) * 64;
                    if (inside(mouseX, mouseY, bx, by, cardW, 52)) {
                        selected = items.get(i);
                        notice = "Has seleccionado: " + selected;
                        return true;
                    }
                }
            } else {
                String[] cards = {"Razas", "Clases", "Habilidades", "Misiones", "Facciones", "Mundo"};
                int cardW = Math.max(112, (width - (railW + 22) - 270 - 60 - 28) / 3);
                for (int i = 0; i < cards.length; i++) {
                    int bx = railW + 46 + (i % 3) * (cardW + 14);
                    int by = 230 + (i / 3) * 94;
                    if (inside(mouseX, mouseY, bx, by, cardW, 78)) {
                        section = cards[i];
                        selected = defaultSelection(section);
                        return true;
                    }
                }
            }
        }
        if (mouseX > width - 228 && mouseY > height - 104) {
            close();
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private boolean inside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    private String defaultSelection(String target) {
        return switch (target) {
            case "Razas" -> "Elfo";
            case "Clases" -> "Espadachín";
            case "Habilidades" -> "Corte celestial";
            default -> target;
        };
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 256) {
            close();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
