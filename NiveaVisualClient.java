package com.niveavisual.client;

import com.niveavisual.client.config.ConfigManager;
import com.niveavisual.client.cosmetics.CosmeticsManager;
import com.niveavisual.client.hud.HudManager;
import com.niveavisual.client.module.ModuleManager;
import com.niveavisual.client.module.impl.animations.AnimationsModule;
import com.niveavisual.client.module.impl.cosmetics.PlayerModelModule;
import com.niveavisual.client.module.impl.performance.OptimizationModule;
import com.niveavisual.client.module.impl.visuals.*;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NiveaVisualClient implements ClientModInitializer {
    public static final String MOD_ID = "niveavisual";
    public static final Logger LOGGER = LoggerFactory.getLogger("NiveaVisual");

    private static NiveaVisualClient instance;

    private final ModuleManager moduleManager = new ModuleManager();
    private final HudManager hudManager = new HudManager();
    private final CosmeticsManager cosmeticsManager = new CosmeticsManager();
    private final ConfigManager configManager = new ConfigManager();

    @Override
    public void onInitializeClient() {
        instance = this;
        LOGGER.info("Initializing NIVEA VISUAL Client for Minecraft 1.21.11 (Fabric)...");

        moduleManager.register(new PlayerESPModule());
        moduleManager.register(new WorldVisualsModule());
        moduleManager.register(new EntityVisualsModule());
        moduleManager.register(new PlayerModelModule());
        moduleManager.register(new AnimationsModule());
        moduleManager.register(new OptimizationModule());

        configManager.loadConfig("VISUALS", moduleManager);
        LOGGER.info("NIVEA VISUAL loaded {} modules.", moduleManager.getAll().size());
    }

    public static NiveaVisualClient getInstance() { return instance; }
    public ModuleManager getModuleManager() { return moduleManager; }
    public HudManager getHudManager() { return hudManager; }
    public CosmeticsManager getCosmeticsManager() { return cosmeticsManager; }
    public ConfigManager getConfigManager() { return configManager; }
}
