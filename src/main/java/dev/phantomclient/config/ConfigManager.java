package dev.phantomclient.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.phantomclient.PhantomClient;
import dev.phantomclient.module.Module;
import dev.phantomclient.module.ModuleManager;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

public class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path configPath = FabricLoader.getInstance().getConfigDir().resolve("phantomclient.json");

    public void save(ModuleManager manager) {
        try {
            JsonObject root = new JsonObject();
            for (Module m : manager.getAll()) {
                JsonObject entry = new JsonObject();
                entry.addProperty("enabled", m.isEnabled());
                if (m.hasSetting()) {
                    entry.addProperty("value", m.getSettingValue());
                }
                root.add(m.getId(), entry);
            }
            Files.createDirectories(configPath.getParent());
            Files.writeString(configPath, GSON.toJson(root));
        } catch (Exception e) {
            PhantomClient.LOGGER.warn("Could not save PhantomClient config", e);
        }
    }

    public void load(ModuleManager manager) {
        if (!Files.exists(configPath)) return;
        try {
            JsonObject root = JsonParser.parseString(Files.readString(configPath)).getAsJsonObject();
            for (Module m : manager.getAll()) {
                if (root.has(m.getId())) {
                    JsonObject entry = root.getAsJsonObject(m.getId());
                    if (entry.has("value")) {
                        m.setSettingValue(entry.get("value").getAsInt());
                    }
                    if (entry.has("enabled")) {
                        m.setEnabled(entry.get("enabled").getAsBoolean(), null);
                    }
                }
            }
        } catch (Exception e) {
            PhantomClient.LOGGER.warn("Could not load PhantomClient config", e);
        }
    }
}
