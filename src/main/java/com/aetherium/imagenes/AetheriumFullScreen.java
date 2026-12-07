package com.aetherium.imagenes;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.io.DataInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Locale;
import java.text.Normalizer;

public final class AetheriumFullScreen extends Screen {
    private static final int GOLD = 0xFFE8C77A;
    private static final int MUTED = 0xFFB8B3C8;
    private static final int PANEL = 0xF2151728;
        private static final List<String> SECTIONS = List.of(
            "Inicio", "Razas", "Clases", "Habilidades", "Misiones", "Facciones", "Mundo", "Perfil"
    );
    private final Screen parent;
    private String section;
    private String selectedId = "";
    private String notice = "Esperando información del servidor.";
    private int catalogScroll;

    public AetheriumFullScreen() {
        this(null, "Inicio");
    }

    public AetheriumFullScreen(String initialSection) {
        this(null, initialSection);
    }

    public AetheriumFullScreen(Screen parent, String initialSection) {
        super(Text.literal("AETHERIUM"));
        this.parent = parent;
        this.section = initialSection == null ? "Inicio" : initialSection;
    }

    @Override
    protected void init() {
        AetheriumCatalogClient.request();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        int w = width;
        int h = height;
        context.fillGradient(0, 0, w, h, 0xFF17162B, 0xFF090B16);
        for (int i = 0; i < 42; i++) {
            int x = (i * 197 + 43) % Math.max(1, w);
            int y = (i * 113 + 29) % Math.max(1, h);
            context.fill(x, y, x + 2, y + 2, 0x557E79B8);
        }
        context.fill(0, 0, w, 58, 0xFF111322);
        context.fill(0, 57, w, 59, 0xFFE8C77A);
        context.drawTextWithShadow(textRenderer, Text.literal("✦ AETHERIUM"), 24, 20, GOLD);
        context.drawTextWithShadow(textRenderer, Text.literal("Más allá del cielo, incluso los dioses caen"), 170, 22, MUTED);
        context.drawTextWithShadow(textRenderer, Text.literal("INTERFAZ  0.3.18"), w - 252, 22, GOLD);
        drawButton(context, w - 142, 12, 120, 32, "Cerrar", false, mouseX, mouseY);

        int railW = 172;
        context.fill(0, 59, railW, h - 34, 0xF0101221);
        context.fill(railW - 2, 59, railW, h - 34, 0xFF725E48);
        int navY = 88;
        for (String item : SECTIONS) {
            drawNavigationItem(context, 18, navY, railW - 36, 38, item, item.equals(section), mouseX, mouseY);
            navY += 48;
        }

        int contentX = railW + 22;
        int contentW = Math.max(160, w - contentX - 22);
        int panelY = 82;
        int panelH = h - 132;
        if (!AetheriumPackAdapter.tryPanel(context, contentX, panelY, contentW, panelH)) {
            context.fill(contentX, panelY, contentX + contentW, panelY + panelH, PANEL);
            context.fill(contentX, panelY, contentX + contentW, panelY + 2, GOLD);
        }
        context.drawTextWithShadow(textRenderer, Text.literal(section.toUpperCase()), contentX + 22, panelY + 18, GOLD);
        context.drawTextWithShadow(textRenderer, Text.literal(sectionSubtitle()), contentX + 22, panelY + 38, MUTED);
        if (isCatalogSection()) drawSectionArtwork(context, contentX + contentW - 112, panelY + 8, 88, 58);

        if (isCatalogSection()) renderCatalog(context, contentX, panelY, contentW, panelH, mouseX, mouseY);
        else if ("Inicio".equals(section)) renderHome(context, contentX, panelY, contentW, panelH, mouseX, mouseY);
        else renderSectionPlaceholder(context, contentX, panelY, contentW, panelH);

        context.fill(0, h - 34, w, h, 0xFF111322);
        context.drawTextWithShadow(textRenderer, Text.literal("AETHERIUM  •  El mundo decidirá qué hacer contigo."), 18, h - 22, MUTED);
        context.drawTextWithShadow(textRenderer, Text.literal("A + E  Abrir  •  ESC  Cerrar"), w - 190, h - 22, GOLD);
        super.render(context, mouseX, mouseY, delta);
    }

    private void renderHome(DrawContext context, int x, int y, int w, int h, int mx, int my) {
        context.drawTextWithShadow(textRenderer, Text.literal("Bienvenido a un mundo que no espera por nadie."), x + 24, y + 86, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, Text.literal("Explora tus posibilidades. Cada emblema abre su propio apartado."), x + 24, y + 108, MUTED);
        String[] cards = {"Razas", "Clases", "Habilidades", "Misiones", "Facciones", "Mundo"};
        String[] sigils = {"◇", "⚔", "✧", "▤", "♜", "◎"};
        int gap = 14;
        int cardW = Math.max(112, (w - 60 - gap * 2) / 3);
        int cardH = 78;
        for (int i = 0; i < cards.length; i++) {
            int bx = x + 24 + (i % 3) * (cardW + gap);
            int by = y + 148 + (i / 3) * (cardH + 16);
            drawButton(context, bx, by, cardW, cardH, "", false, mx, my);
            String portrait = switch (i) {
                case 0 -> "aetherium:textures/gui/profiles/race_elfo.png";
                case 1 -> "aetherium:textures/gui/profiles/class_guerrero.png";
                default -> "";
            };
            boolean portraitDrawn = !portrait.isBlank()
                    && drawProfileImage(context, portrait, bx + 10, by + 10, 54, 58);
            if (portraitDrawn) context.drawBorder(bx + 10, by + 10, 54, 58, GOLD);
            else drawEmblem(context, bx + 12, by + 17, 42, i, sigils[i], false);
            context.drawTextWithShadow(textRenderer, Text.literal(cards[i].toUpperCase()),
                    bx + (portraitDrawn ? 72 : 66), by + 34, 0xFFF0EAF7);
            context.drawTextWithShadow(textRenderer, Text.literal(homeCardSubtitle(i)),
                    bx + (portraitDrawn ? 72 : 66), by + 49, MUTED);
        }

        context.drawTextWithShadow(textRenderer, Text.literal("ESTILOS GRÁFICOS REUTILIZADOS"), x + 24, y + 344, GOLD);
        context.fill(x + 24, y + 359, x + w - 24, y + 360, 0x887E79B8);
        String[] styleNames = {"Celestial", "Oriental", "Coreano", "Abismal", "Europeo", "Japonés"};
        String[] textureNames = {"celestial_integrado.png", "chino_integrado.png", "coreano_integrado.png",
                "demoniaco_integrado.png", "europeo_integrado.png", "japones_integrado.png"};
        int[] textureWidths = {1747, 1732, 1532, 1646, 1606, 1811};
        int[] textureHeights = {1616, 1625, 1414, 1545, 1472, 1663};
        int previewW = Math.max(76, Math.min(136, (w - 72) / 3));
        int previewH = 76;
        for (int i = 0; i < styleNames.length; i++) {
            int bx = x + 24 + (i % 3) * (previewW + 12);
            int by = y + 366 + (i / 3) * 104;
            Identifier texture = Identifier.of("aetherium", "textures/gui/menus/" + textureNames[i]);
            var resource = client == null ? java.util.Optional.<net.minecraft.resource.Resource>empty()
                    : client.getResourceManager().getResource(texture);
            if (resource.isPresent()) {
                context.drawTexture(RenderLayer::getGuiTextured, texture, bx, by, 0, 0,
                        previewW, previewH, textureWidths[i], textureHeights[i], 0xFFFFFFFF);
                context.drawBorder(bx, by, previewW, previewH, GOLD);
                context.drawTextWithShadow(textRenderer, Text.literal(styleNames[i]), bx, by + previewH + 4, MUTED);
            }
        }
    }

    private void drawNavigationItem(DrawContext context, int x, int y, int w, int h,
                                    String label, boolean active, int mx, int my) {
        drawButton(context, x, y, w, h, "", active, mx, my);
        int index = SECTIONS.indexOf(label);
        String[] glyphs = {"✦", "◇", "⚔", "✧", "▤", "♜", "◎", "◉"};
        drawEmblem(context, x + 7, y + 6, 26, Math.max(0, index),
                glyphs[Math.max(0, index)], active);
        context.drawTextWithShadow(textRenderer, Text.literal(label), x + 42, y + 15,
                active ? GOLD : 0xFFE2DEEA);
    }

    private void drawEmblem(DrawContext context, int x, int y, int size, int index,
                            String glyph, boolean active) {
        int[] accents = {0xFFBFA4F2, 0xFF72C9B5, 0xFFE5B96C, 0xFF91A9E8,
                0xFFC88B9F, 0xFF78B7C9, 0xFFD5A7E8, 0xFFE8C77A};
        int accent = active ? GOLD : accents[Math.floorMod(index, accents.length)];
        context.fill(x, y, x + size, y + size, 0xE91B1A2D);
        context.fill(x, y, x + size, y + 2, accent);
        context.fill(x, y + size - 2, x + size, y + size, accent);
        context.fill(x, y, x + 2, y + size, accent);
        context.fill(x + size - 2, y, x + size, y + size, accent);
        context.drawCenteredTextWithShadow(textRenderer, glyph, x + size / 2, y + size / 2 - 4, accent);
    }

    private String homeCardSubtitle(int index) {
        return switch (index) {
            case 0 -> "Linajes y orígenes";
            case 1 -> "Caminos de combate";
            case 2 -> "Técnicas y poderes";
            case 3 -> "Contratos y aventuras";
            case 4 -> "Órdenes y alianzas";
            default -> "Regiones y dimensiones";
        };
    }

    private void renderSectionPlaceholder(DrawContext context, int x, int y, int w, int h) {
        String heading = switch (section) {
            case "Misiones" -> "CONTRATOS Y AVENTURAS";
            case "Facciones" -> "ÓRDENES Y ALIANZAS";
            case "Mundo" -> "REGIONES Y DIMENSIONES";
            case "Perfil" -> "PERFIL DEL VIAJERO";
            default -> section.toUpperCase(Locale.ROOT);
        };
        int artX = x + w - 250;
        int artY = y + 92;
        int artH = Math.max(150, Math.min(250, h - 150));
        drawSectionArtwork(context, artX, artY, 220, artH);
        int textWidth = Math.max(180, w - 330);
        context.drawTextWithShadow(textRenderer, Text.literal("✦  " + heading), x + 28, y + 104, GOLD);
        context.fill(x + 28, y + 124, x + Math.min(w - 28, 28 + textWidth), y + 126, 0x887E79B8);
        context.drawTextWithShadow(textRenderer,
                Text.literal("Este apartado todavía no está conectado a su módulo de servidor."),
                x + 28, y + 148, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer,
                Text.literal("No se mostrarán datos ficticios ni controles que aparenten estar operativos."),
                x + 28, y + 172, MUTED);
        context.drawTextWithShadow(textRenderer,
                Text.literal("Las fichas interactivas disponibles actualmente son Razas, Clases y Habilidades."),
                x + 28, y + 208, 0xFFE7D7FF);
    }

    private void drawSectionArtwork(DrawContext context, int x, int y, int width, int height) {
        String path = switch (section) {
            case "Razas" -> "textures/gui/profiles/race_elfo.png";
            case "Clases" -> "textures/gui/profiles/class_guerrero.png";
            case "Habilidades" -> "textures/gui/menus/demoniaco_integrado.png";
            case "Misiones" -> "textures/gui/menus/europeo_integrado.png";
            case "Facciones" -> "textures/gui/menus/chino_integrado.png";
            case "Mundo" -> "textures/gui/menus/coreano_integrado.png";
            case "Perfil" -> "textures/gui/profiles/race_humano.png";
            default -> "textures/gui/menus/celestial_integrado.png";
        };
        boolean drawn = drawProfileImage(context, "aetherium:" + path, x, y, width, height);
        if (drawn) {
            context.drawBorder(x - 2, y - 2, width + 4, height + 4, GOLD);
            context.fill(x - 2, y + height + 1, x + width + 2, y + height + 3, 0x887E79B8);
        } else {
            drawEmblem(context, x + (width - 42) / 2, y + (height - 42) / 2, 42,
                    Math.max(0, SECTIONS.indexOf(section)), "✦", false);
        }
    }

    private void drawCatalogCard(DrawContext context, AetheriumCatalogClient.Entry entry,
                                 int x, int y, int width, int height, boolean selected,
                                 int index, int mouseX, int mouseY) {
        drawButton(context, x, y, width, height, "", selected, mouseX, mouseY);
        int iconX = x + 7, iconY = y + 5, iconSize = height - 10;
        boolean hasPortrait = drawProfileImage(context, entry.image(), iconX, iconY, iconSize, iconSize);
        if (hasPortrait) context.drawBorder(iconX, iconY, iconSize, iconSize, selected ? GOLD : 0xFF766A8A);
        else drawEmblem(context, iconX + 2, iconY + 2, iconSize - 4, index, "✦", selected);
        int color = selected ? GOLD : 0xFFF0EAF7;
        context.drawTextWithShadow(textRenderer,
                Text.literal(textRenderer.trimToWidth(entry.name(), width - iconSize - 34)),
                x + iconSize + 18, y + height / 2 - 4, color);
        if (selected) context.fill(x + width - 4, y + 5, x + width - 2, y + height - 5, GOLD);
    }

    private void renderCatalog(DrawContext context, int x, int y, int w, int h, int mx, int my) {
        List<AetheriumCatalogClient.Entry> items = AetheriumCatalogClient.getItems(categoryKey());
        if (selectedId.isBlank() && !items.isEmpty()) selectedId = items.get(0).id();
        int cols = 2, gap = 12, cardH = 46;
        int cardW = Math.max(120, (w - 58 - gap) / cols);
        int start = Math.min(catalogScroll, Math.max(0, items.size() - 8));
        int end = Math.min(items.size(), start + 8);
        if (items.isEmpty()) {
            String message = AetheriumCatalogClient.isLoaded()
                    ? "El servidor no tiene fichas configuradas en catalog.yml."
                    : "Esperando el catálogo del servidor...";
            context.drawTextWithShadow(textRenderer, Text.literal(message), x + 28, y + 104, 0xFFFFFFFF);
            context.drawTextWithShadow(textRenderer, Text.literal("No se mostrarán razas, clases ni habilidades inventadas por el cliente."), x + 28, y + 126, MUTED);
            return;
        }
        for (int i = start; i < end; i++) {
            AetheriumCatalogClient.Entry entry = items.get(i);
            int local = i - start;
            int bx = x + 22 + (local % cols) * (cardW + gap);
            int by = y + 76 + (local / cols) * (cardH + 9);
            drawCatalogCard(context, entry, bx, by, cardW, cardH,
                    entry.id().equals(selectedId), i, mx, my);
        }
        AetheriumCatalogClient.Entry selected = selectedEntry(items);
        int detailY = y + 76 + ((end - start + 1) / 2) * (cardH + 9) + 10;
        int bottom = y + h - 18;
        context.fill(x + 22, detailY, x + w - 22, bottom, 0xF20D1020);
        context.fill(x + 22, detailY, x + w - 22, detailY + 2, GOLD);
        if (selected == null) return;
        context.drawTextWithShadow(textRenderer, Text.literal(selected.name().toUpperCase()), x + 38, detailY + 12, GOLD);
        int imageX = x + 38, imageY = detailY + 34, imageW = Math.min(150, Math.max(96, w / 4));
        boolean imageDrawn = drawProfileImage(context, selected.image(), imageX, imageY, imageW, Math.max(100, bottom - imageY - 16));
        int textX = imageDrawn ? imageX + imageW + 16 : imageX;
        int textW = Math.max(100, x + w - 42 - textX);
        drawWrapped(context, selected.description().isBlank() ? "Sin descripción configurada." : selected.description(),
                textX, detailY + 36, textW, 0xFFFFFFFF);
        int lineY = detailY + 68;
        if (!selected.lore().isBlank()) lineY = drawWrapped(context, selected.lore(), textX, lineY, textW, MUTED) + 3;
        if (!selected.attributes().isEmpty() && lineY < bottom - 48) {
            context.drawTextWithShadow(textRenderer, Text.literal("ATRIBUTOS"), textX, lineY, GOLD);
            lineY += 14;
            for (Map.Entry<String, String> stat : selected.attributes().entrySet()) {
                if (lineY > bottom - 52) break;
                context.drawTextWithShadow(textRenderer, Text.literal(stat.getKey() + ": " + stat.getValue()), textX, lineY, 0xFFE7E1EF);
                lineY += 13;
            }
        }
        if (!selected.advantages().isEmpty() && lineY < bottom - 42)
            lineY = drawWrapped(context, "Ventajas: " + String.join(", ", selected.advantages()), textX, lineY, textW, 0xFFBCE4C7) + 2;
        if (!selected.disadvantages().isEmpty() && lineY < bottom - 42)
            lineY = drawWrapped(context, "Desventajas: " + String.join(", ", selected.disadvantages()), textX, lineY, textW, 0xFFFFB8B8) + 2;
        if (!selected.abilities().isEmpty() && lineY < bottom - 42)
            lineY = drawWrapped(context, "Habilidades: " + String.join(", ", selected.abilities()), textX, lineY, textW, 0xFFE7D7FF) + 2;
        if (!selected.requirements().isEmpty() && lineY < bottom - 42)
            lineY = drawWrapped(context, "Requisitos: " + String.join(", ", selected.requirements()), textX, lineY, textW, MUTED) + 2;
        if (!selected.evolutions().isEmpty() && lineY < bottom - 42)
            drawEvolutionIcons(context, selected.evolutions(), textX, lineY, textW, bottom - 42);
        if (!selectedId.isBlank()) {
            drawButton(context, x + w - 184, bottom - 38, 146, 30,
                    AetheriumCatalogClient.isLoaded() ? "Confirmar selección" : "Sincronizando...",
                    false, AetheriumCatalogClient.isLoaded(), mx, my);
        }
        if (items.size() > 8) {
            context.drawTextWithShadow(textRenderer, Text.literal("Rueda del ratón: recorrer fichas (" + (start + 1) + "-" + end + " / " + items.size() + ")"),
                    x + 26, y + h - 13, MUTED);
        }
    }

    private void drawCatalogCard(DrawContext context, AetheriumCatalogClient.Entry entry,
                                 int x, int y, int width, int height, boolean selected,
                                 int index, int mouseX, int mouseY) {
        drawButton(context, x, y, width, height, "", selected, mouseX, mouseY);
        int iconX = x + 7, iconY = y + 5, iconSize = height - 10;
        boolean hasPortrait = drawProfileImage(context, entry.image(), iconX, iconY, iconSize, iconSize);
        if (hasPortrait) context.drawBorder(iconX, iconY, iconSize, iconSize, selected ? GOLD : 0xFF766A8A);
        else drawEmblem(context, iconX + 2, iconY + 2, iconSize - 4, index, "✦", selected);
        int color = selected ? GOLD : 0xFFF0EAF7;
        context.drawTextWithShadow(textRenderer,
                Text.literal(textRenderer.trimToWidth(entry.name(), width - iconSize - 34)),
                x + iconSize + 18, y + height / 2 - 4, color);
        if (selected) context.fill(x + width - 4, y + 5, x + width - 2, y + height - 5, GOLD);
    }

    private boolean drawProfileImage(DrawContext context, String resource, int x, int y, int width, int height) {
        if (resource == null || resource.isBlank()) return false;
        Identifier id = Identifier.tryParse(resource);
        if (id == null || client == null) return false;
        var optional = client.getResourceManager().getResource(id);
        if (optional.isEmpty()) return false;
        try (DataInputStream in = new DataInputStream(optional.get().getInputStream())) {
            if (in.readLong() != 0x89504e470d0a1a0aL || in.readInt() != 13 || in.readInt() != 0x49484452) return false;
            int textureWidth = in.readInt();
            int textureHeight = in.readInt();
            if (textureWidth <= 0 || textureHeight <= 0) return false;
            float scale = Math.min((float) width / textureWidth, (float) height / textureHeight);
            int drawW = Math.max(1, Math.round(textureWidth * scale));
            int drawH = Math.max(1, Math.round(textureHeight * scale));
            // 0xF2FFFFFF = 95% opacity. Character artwork is never faded.
            context.drawTexture(RenderLayer::getGuiTextured, id, x, y, 0, 0,
                    drawW, drawH, textureWidth, textureHeight, 0xF2FFFFFF);
            return true;
        } catch (IOException | RuntimeException exception) {
            AetheriumImagenesClient.LOGGER.warn("Could not draw profile image '{}'.", resource, exception);
            return false;
        }
    }

    private void drawEvolutionIcons(DrawContext context, List<String> evolutions, int x, int y, int maxWidth, int maxY) {
        context.drawTextWithShadow(textRenderer, Text.literal("EVOLUCIONES DISPONIBLES"), x, y, GOLD);
        int tileY = y + 16;
        int tileX = x;
        int tileWidth = Math.max(112, Math.min(176, maxWidth / 2));
        for (String evolution : evolutions) {
            if (tileY + 24 > maxY) break;
            String displayName = evolution.split(" · ", 2)[0].trim();
            String slug = Normalizer.normalize(displayName, Normalizer.Form.NFD).replaceAll("\\p{M}+", "").toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "_").replaceAll("^_+|_+$", "");
            Identifier icon = Identifier.of("aetherium", "textures/gui/icons/evolutions/" + slug + ".png");
            boolean available = client != null && client.getResourceManager().getResource(icon).isPresent();
            if (tileX + tileWidth > x + maxWidth) { tileX = x; tileY += 27; if (tileY + 24 > maxY) break; }
            if (available) context.drawTexture(RenderLayer::getGuiTextured, icon, tileX, tileY, 0, 0, 20, 20, 64, 64, 0xFFFFFFFF);
            String label = textRenderer.trimToWidth(displayName, tileWidth - (available ? 26 : 6));
            context.drawTextWithShadow(textRenderer, Text.literal(label), tileX + (available ? 25 : 0), tileY + 6, available ? 0xFFE7E1EF : MUTED);
            tileX += tileWidth;
        }
    }
    private AetheriumCatalogClient.Entry selectedEntry(List<AetheriumCatalogClient.Entry> items) {
        for (AetheriumCatalogClient.Entry item : items) if (item.id().equals(selectedId)) return item;
        return items.isEmpty() ? null : items.get(0);
    }

    private void drawButton(DrawContext c, int x, int y, int w, int h, String label, boolean active, int mx, int my) {
        drawButton(c, x, y, w, h, label, active, true, mx, my);
    }

    private void drawButton(DrawContext c, int x, int y, int w, int h, String label,
                            boolean active, boolean enabled, int mx, int my) {
        if (AetheriumPackAdapter.tryButton(c, textRenderer, x, y, w, h,
                Text.literal(label), active, enabled, mx, my)) return;
        boolean hover = enabled && mx >= x && mx <= x + w && my >= y && my <= y + h;
        int fill = !enabled ? 0xFF171827 : active ? 0xFF40334E : hover ? 0xFF39334A : 0xFF202236;
        int edge = !enabled ? 0xFF383344 : active || hover ? GOLD : 0xFF5B536B;
        int text = !enabled ? 0xFF777385 : active || hover ? GOLD : 0xFFE2DEEA;
        c.fill(x, y, x + w, y + h, fill);
        c.fill(x, y, x + w, y + 2, edge);
        c.fill(x, y + h - 2, x + w, y + h, edge);
        c.fill(x, y, x + 2, y + h, edge);
        c.fill(x + w - 2, y, x + w, y + h, edge);
        if (hover || active) {
            c.fill(x + 3, y + 3, x + 5, y + h - 3, GOLD);
            c.fill(x + 5, y + 3, x + w - 5, y + 4, 0x667E79B8);
        }
        c.drawTextWithShadow(textRenderer, Text.literal(label), x + 12, y + h / 2 - 4, text);
    }

    private int drawWrapped(DrawContext c, String value, int x, int y, int maxWidth, int color) {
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
        if (!line.isEmpty()) {
            c.drawTextWithShadow(textRenderer, Text.literal(line.toString()), x, lineY, color);
            lineY += 13;
        }
        return lineY;
    }

    private boolean isCatalogSection() {
        return section.equals("Razas") || section.equals("Clases") || section.equals("Habilidades");
    }

    private String categoryKey() {
        return switch (section) {
            case "Razas" -> "races";
            case "Clases" -> "classes";
            case "Habilidades" -> "skills";
            default -> "";
        };
    }

    private String sectionSubtitle() {
        return switch (section) {
            case "Razas" -> "Linajes, culturas y orígenes del mundo.";
            case "Clases" -> "Caminos de combate, especializaciones y evoluciones.";
            case "Habilidades" -> "Técnicas, poderes, requisitos y progresión.";
            case "Misiones" -> "Contratos y aventuras del viajero.";
            case "Facciones" -> "Órdenes, alianzas y grupos del mundo.";
            case "Mundo" -> "Regiones, dimensiones y lugares descubiertos.";
            case "Perfil" -> "Tu identidad y progreso en AETHERIUM.";
            default -> "Tu camino dentro de AETHERIUM.";
        };
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);
        int railW = 172, navY = 88;
        for (String item : SECTIONS) {
            if (inside(mouseX, mouseY, 18, navY, railW - 36, 38)) {
                section = item;
                selectedId = "";
                catalogScroll = 0;
                if (isCatalogSection()) AetheriumCatalogClient.request();
                return true;
            }
            navY += 48;
        }
        if (inside(mouseX, mouseY, width - 142, 12, 120, 32)) { close(); return true; }
        if (mouseX >= railW + 22 && mouseX < width - 22 && mouseY >= 158) {
            if (isCatalogSection()) {
                List<AetheriumCatalogClient.Entry> items = AetheriumCatalogClient.getItems(categoryKey());
                int contentW = width - (railW + 22) - 22;
                int gap = 12, cardW = Math.max(120, (contentW - 58 - gap) / 2), cardH = 46;
                int start = Math.min(catalogScroll, Math.max(0, items.size() - 8));
                int end = Math.min(items.size(), start + 8);
                for (int i = start; i < end; i++) {
                    int local = i - start;
                    int bx = railW + 44 + (local % 2) * (cardW + gap);
                    int by = 158 + (local / 2) * (cardH + 9);
                    if (inside(mouseX, mouseY, bx, by, cardW, cardH)) {
                        selectedId = items.get(i).id();
                        notice = "Ficha recibida del servidor: " + items.get(i).name();
                        return true;
                    }
                }
                int detailY = 82 + 76 + ((end - start + 1) / 2) * (cardH + 9) + 10;
                int bottom = 82 + (height - 132) - 18;
                if (AetheriumCatalogClient.isLoaded() && !selectedId.isBlank()
                        && inside(mouseX, mouseY, railW + 22 + contentW - 184, bottom - 38, 146, 30)) {
                    AetheriumCatalogClient.requestSelection(categoryKey(), selectedId);
                    notice = "Solicitud enviada: " + selectedId;
                    return true;
                }
            } else if ("Inicio".equals(section)) {
                String[] cards = {"Razas", "Clases", "Habilidades", "Misiones", "Facciones", "Mundo"};
                int cardW = Math.max(112, (width - (railW + 22) - 22 - 60 - 28) / 3);
                for (int i = 0; i < cards.length; i++) {
                    int bx = railW + 46 + (i % 3) * (cardW + 14);
                    int by = 230 + (i / 3) * 94;
                    if (inside(mouseX, mouseY, bx, by, cardW, 78)) {
                        section = cards[i];
                        selectedId = "";
                        if (isCatalogSection()) AetheriumCatalogClient.request();
                        return true;
                    }
                }
            }
        }
                return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (isCatalogSection() && mouseX >= 172 && mouseX < width - 22) {
            int count = AetheriumCatalogClient.getItems(categoryKey()).size();
            int max = Math.max(0, count - 8);
            catalogScroll = Math.max(0, Math.min(max, catalogScroll + (verticalAmount < 0 ? 2 : -2)));
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    private boolean inside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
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
    public void close() {
        if (client != null) client.setScreen(parent);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
