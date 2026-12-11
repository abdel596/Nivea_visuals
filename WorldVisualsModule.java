package com.niveavisual.client.module.impl.visuals;

import com.niveavisual.client.module.Module;
import com.niveavisual.client.module.ModuleCategory;
import com.niveavisual.client.module.setting.*;

public class WorldVisualsModule extends Module {
    public final BooleanSetting fullbright = register(new BooleanSetting("Fullbright", "Maximum ambient light without torches", true));
    public final BooleanSetting timeChanger = register(new BooleanSetting("Time Changer", "Override client-side world time", false));
    public final NumberSetting customTime = register(new NumberSetting("World Time", "0 = Sunrise, 6000 = Noon, 18000 = Midnight", 18000, 0, 24000, 500)
            .visibleWhen(timeChanger::getValue));
    public final BooleanSetting customFog = register(new BooleanSetting("Custom Fog", "Tint atmospheric fog", true));
    public final ColorSetting fogColor = register(new ColorSetting("Fog Color", "Ice-blue atmospheric fog tint", 0xFF0EA5E9)
            .visibleWhen(customFog::getValue));
    public final BooleanSetting customBlockOutline = register(new BooleanSetting("Block Highlight", "Custom glowing block selection box", true));
    public final ColorSetting blockOutlineColor = register(new ColorSetting("Outline Color", "Selected block outline color", 0xCC22D3EE)
            .visibleWhen(customBlockOutline::getValue));
    public final ModeSetting weatherOverride = register(new ModeSetting("Weather", "Client-side weather override", "Default", "Default", "Clear", "Rain", "Thunder"));

    public WorldVisualsModule() {
        super("World Visuals", "Fullbright, time changer, custom sky/fog, and block outlines", ModuleCategory.VISUALS);
    }
}
