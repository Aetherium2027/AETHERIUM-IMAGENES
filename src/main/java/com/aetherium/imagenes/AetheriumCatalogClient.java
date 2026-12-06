package com.aetherium.imagenes;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/** Client-side cache for server-owned race, class and skill profiles. */
public final class AetheriumCatalogClient {
    private static final Map<String, List<Entry>> CATALOG = new LinkedHashMap<>();
    private static final AtomicBoolean LOADED = new AtomicBoolean(false);
    private static volatile String LAST_RESULT = "Esperando información del servidor.";

    private AetheriumCatalogClient() { }

    public static void registerNetworking() {
        PayloadTypeRegistry.playC2S().register(AetheriumCatalogPayload.ID, AetheriumCatalogPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(AetheriumCatalogPayload.ID, AetheriumCatalogPayload.CODEC);
        ClientPlayNetworking.registerGlobalReceiver(AetheriumCatalogPayload.ID, (payload, context) ->
                context.client().execute(() -> accept(payload.json())));
    }

    public static void request() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getNetworkHandler() == null) { LAST_RESULT = "No estás conectado a un servidor."; return; }
        if (!ClientPlayNetworking.canSend(AetheriumCatalogPayload.ID)) { LAST_RESULT = "El servidor no tiene el canal de datos AETHERIUM activo."; return; }
        LAST_RESULT = "Sincronizando fichas con el servidor...";
        ClientPlayNetworking.send(new AetheriumCatalogPayload("catalog.request"));
    }

    public static void requestSelection(String category, String id) {
        if (!List.of("races", "classes", "skills").contains(category) || id == null || id.isBlank()) return;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getNetworkHandler() == null || !ClientPlayNetworking.canSend(AetheriumCatalogPayload.ID)) {
            LAST_RESULT = "No hay conexión con el servidor para solicitar la selección.";
            return;
        }
        LAST_RESULT = "Solicitud enviada; esperando validación del servidor...";
        ClientPlayNetworking.send(new AetheriumCatalogPayload("catalog.select:" + category + ":" + id));
    }

    public static String lastResult() {
        return LAST_RESULT;
    }

    private static void accept(String json) {
        try {
            JsonObject root = JsonParser.parseString(json).getAsJsonObject();
            String type = string(root, "type");
            if ("catalog.result".equals(type)) {
                LAST_RESULT = string(root, "message");
                return;
            }
            if (!"catalog.data".equals(type)) return;
            JsonObject categories = root.getAsJsonObject("categories");
            if (categories == null) return;
            synchronized (CATALOG) {
                CATALOG.clear();
                for (String category : List.of("races", "classes", "skills")) {
                    List<Entry> entries = new ArrayList<>();
                    JsonArray array = categories.getAsJsonArray(category);
                    if (array != null) {
                        for (JsonElement element : array) {
                            if (!element.isJsonObject()) continue;
                            JsonObject item = element.getAsJsonObject();
                            entries.add(new Entry(
                                    string(item, "id"), string(item, "name"),
                                    string(item, "description"), string(item, "lore"),
                                    string(item, "image"), stringMap(item.getAsJsonObject("attributes")),
                                    stringList(item.getAsJsonArray("advantages")),
                                    stringList(item.getAsJsonArray("disadvantages")),
                                    stringList(item.getAsJsonArray("abilities")),
                                    stringList(item.getAsJsonArray("requirements")),
                                    stringList(item.getAsJsonArray("evolutions"))));
                        }
                    }
                    CATALOG.put(category, List.copyOf(entries));
                }
            }
            LOADED.set(true);
            LAST_RESULT = "Catálogos sincronizados desde el servidor.";
            AetheriumImagenesClient.LOGGER.info("Received server catalog: races={}, classes={}, skills={}",
                    getItems("races").size(), getItems("classes").size(), getItems("skills").size());
        } catch (RuntimeException exception) {
            LAST_RESULT = "El servidor envió un catálogo no válido.";
            AetheriumImagenesClient.LOGGER.error("Invalid AETHERIUM catalog response; client cache was not updated.", exception);
        }
    }

    private static String string(JsonObject object, String key) {
        return object.has(key) && !object.get(key).isJsonNull() ? object.get(key).getAsString() : "";
    }

    private static Map<String, String> stringMap(JsonObject object) {
        Map<String, String> values = new LinkedHashMap<>();
        if (object == null) return Map.of();
        for (Map.Entry<String, JsonElement> entry : object.entrySet()) {
            if (entry.getValue() != null && !entry.getValue().isJsonNull()) {
                values.put(entry.getKey(), entry.getValue().getAsString());
            }
        }
        return Map.copyOf(values);
    }

    private static List<String> stringList(JsonArray array) {
        if (array == null) return List.of();
        List<String> values = new ArrayList<>();
        for (JsonElement element : array) if (element != null && !element.isJsonNull()) values.add(element.getAsString());
        return List.copyOf(values);
    }

    public static List<Entry> getItems(String category) {
        synchronized (CATALOG) {
            return CATALOG.getOrDefault(category.toLowerCase(), List.of());
        }
    }

    public static boolean isLoaded() {
        return LOADED.get();
    }

    public record Entry(String id, String name, String description, String lore, String image,
                        Map<String, String> attributes, List<String> advantages,
                        List<String> disadvantages, List<String> abilities,
                        List<String> requirements, List<String> evolutions) { }
}
