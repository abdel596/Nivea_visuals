package com.niveavisual.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.niveavisual.client.module.Module;
import com.niveavisual.client.module.ModuleManager;
import com.niveavisual.client.module.impl.animations.AnimationsModule;
import com.niveavisual.client.module.impl.cosmetics.PlayerModelModule;
import com.niveavisual.client.module.impl.performance.OptimizationModule;
import com.niveavisual.client.module.impl.visuals.EntityVisualsModule;
import com.niveavisual.client.module.impl.visuals.PlayerESPModule;
import com.niveavisual.client.module.impl.visuals.WorldVisualsModule;
import com.niveavisual.client.module.setting.*;
import net.minecraft.client.MinecraftClient;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;

public class ConfigManager {
    public static final List<String> PRESET_NAMES = List.of("PVP", "LEGIT", "VISUALS");

    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final Path configDir;
    private String activeProfileName = "VISUALS";

    public ConfigManager() {
        this.configDir = MinecraftClient.getInstance().runDirectory.toPath().resolve("niveavisual").resolve("configs");
    }

    public String getActiveProfileName() {
        return activeProfileName;
    }

    public void applyBuiltInPreset(String presetName, ModuleManager mm) {
        String normalized = presetName == null ? "VISUALS" : presetName.toUpperCase();
        this.activeProfileName = normalized;

        PlayerESPModule playerEsp = mm.get(PlayerESPModule.class);
        WorldVisualsModule worldVis = mm.get(WorldVisualsModule.class);
        EntityVisualsModule entityVis = mm.get(EntityVisualsModule.class);
        PlayerModelModule modelMod = mm.get(PlayerModelModule.class);
        AnimationsModule animMod = mm.get(AnimationsModule.class);
        OptimizationModule optMod = mm.get(OptimizationModule.class);

        switch (normalized) {
            case "PVP" -> {
                if (playerEsp != null) {
                    playerEsp.setEnabled(true);
                    playerEsp.style.setValue("2D Corner");
                    playerEsp.enemyColor.setValue(0xFF22D3EE);
                }
                if (worldVis != null) {
                    worldVis.setEnabled(true);
                    worldVis.fullbright.setValue(true);
                    worldVis.customFog.setValue(false);
                }
                if (entityVis != null) {
                    entityVis.setEnabled(true);
                    entityVis.showItems.setValue(true);
                    entityVis.showHostiles.setValue(false);
                }
                if (animMod != null) {
                    animMod.setEnabled(true);
                    animMod.blockStyle.setValue("1.7 Classic");
                    animMod.swingSpeed.setValue(1.2);
                }
                if (optMod != null) {
                    optMod.setEnabled(true);
                    optMod.preset.setValue("High FPS");
                    optMod.applyPreset();
                }
                if (modelMod != null) modelMod.setEnabled(true);
            }
            case "LEGIT" -> {
                if (playerEsp != null) playerEsp.setEnabled(false);
                if (entityVis != null) entityVis.setEnabled(false);
                if (worldVis != null) {
                    worldVis.setEnabled(true);
                    worldVis.fullbright.setValue(true);
                    worldVis.customBlockOutline.setValue(true);
                    worldVis.customFog.setValue(false);
                }
                if (animMod != null) {
                    animMod.setEnabled(true);
                    animMod.blockStyle.setValue("Smooth Glide");
                    animMod.swingSpeed.setValue(1.0);
                }
                if (optMod != null) {
                    optMod.setEnabled(true);
                    optMod.preset.setValue("Balanced");
                    optMod.applyPreset();
                }
                if (modelMod != null) modelMod.setEnabled(true);
            }
            default -> {
                if (playerEsp != null) {
                    playerEsp.setEnabled(true);
                    playerEsp.style.setValue("3D Box");
                    playerEsp.enemyColor.setValue(0xFF38BDF8);
                }
                if (worldVis != null) {
                    worldVis.setEnabled(true);
                    worldVis.fullbright.setValue(true);
                    worldVis.customFog.setValue(true);
                    worldVis.fogColor.setValue(0xFF0EA5E9);
                    worldVis.customBlockOutline.setValue(true);
                }
                if (entityVis != null) {
                    entityVis.setEnabled(true);
                    entityVis.showItems.setValue(true);
                    entityVis.showHostiles.setValue(true);
                }
                if (animMod != null) {
                    animMod.setEnabled(true);
                    animMod.customEnchantGlint.setValue(true);
                    animMod.glintColor.setValue(0xFF22D3EE);
                }
                if (optMod != null) {
                    optMod.setEnabled(true);
                    optMod.preset.setValue("Balanced");
                    optMod.applyPreset();
                }
                if (modelMod != null) modelMod.setEnabled(true);
            }
        }

        saveConfig(normalized, mm);
    }

    public void saveConfig(String profileName, ModuleManager moduleManager) {
        try {
            Files.createDirectories(configDir);
            String cleanName = profileName.toUpperCase();
            this.activeProfileName = cleanName;
            Path file = configDir.resolve(cleanName + ".json");
            Path backup = configDir.resolve(cleanName + ".bak.json");

            if (Files.exists(file)) {
                Files.copy(file, backup, StandardCopyOption.REPLACE_EXISTING);
            }

            JsonObject root = new JsonObject();
            for (Module m : moduleManager.getAll()) {
                JsonObject modObj = new JsonObject();
                modObj.addProperty("enabled", m.isEnabled());
                modObj.addProperty("favorite", m.isFavorite());
                modObj.addProperty("keybind", m.getKeybind());

                JsonObject settingsObj = new JsonObject();
                for (Setting<?> s : m.getSettings()) {
                    if (s instanceof BooleanSetting bs) settingsObj.addProperty(s.getName(), bs.getValue());
                    else if (s instanceof NumberSetting ns) settingsObj.addProperty(s.getName(), ns.getValue());
                    else if (s instanceof ModeSetting ms) settingsObj.addProperty(s.getName(), ms.getValue());
                    else if (s instanceof ColorSetting cs) settingsObj.addProperty(s.getName(), cs.getValue());
                }
                modObj.add("settings", settingsObj);
                root.add(m.getName(), modObj);
            }

            Files.writeString(file, gson.toJson(root));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public void loadConfig(String profileName, ModuleManager moduleManager) {
        try {
            Files.createDirectories(configDir);
            String cleanName = profileName.toUpperCase();
            this.activeProfileName = cleanName;
            Path file = configDir.resolve(cleanName + ".json");

            if (!Files.exists(file)) {
                applyBuiltInPreset(cleanName, moduleManager);
                return;
            }

            JsonObject root = gson.fromJson(Files.readString(file), JsonObject.class);
            for (Module m : moduleManager.getAll()) {
                if (!root.has(m.getName())) continue;
                JsonObject modObj = root.getAsJsonObject(m.getName());
                if (modObj.has("enabled")) m.setEnabled(modObj.get("enabled").getAsBoolean());
                if (modObj.has("favorite")) m.setFavorite(modObj.get("favorite").getAsBoolean());
                if (modObj.has("keybind")) m.setKeybind(modObj.get("keybind").getAsInt());

                if (modObj.has("settings")) {
                    JsonObject settingsObj = modObj.getAsJsonObject("settings");
                    for (Setting<?> s : m.getSettings()) {
                        if (!settingsObj.has(s.getName())) continue;
                        if (s instanceof BooleanSetting bs) bs.setValue(settingsObj.get(s.getName()).getAsBoolean());
                        else if (s instanceof NumberSetting ns) ns.setValue(settingsObj.get(s.getName()).getAsDouble());
                        else if (s instanceof ModeSetting ms) ms.setValue(settingsObj.get(s.getName()).getAsString());
                        else if (s instanceof ColorSetting cs) ((Setting<Integer>) cs).setValue(settingsObj.get(s.getName()).getAsInt());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
