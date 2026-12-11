package com.niveavisual.client.module.impl.cosmetics;

import com.niveavisual.client.module.Module;
import com.niveavisual.client.module.ModuleCategory;
import com.niveavisual.client.module.setting.*;

public class PlayerModelModule extends Module {
    public final NumberSetting modelScale = register(new NumberSetting("Model Scale", "Visual scale of player character", 1.0, 0.5, 1.5, 0.05));
    public final BooleanSetting firstPersonBody = register(new BooleanSetting("First Person Model", "Render full body when looking down", false));
    public final NumberSetting armScale = register(new NumberSetting("Arm Scale", "First-person hand scale", 1.0, 0.6, 1.4, 0.05));
    public final BooleanSetting neonHandOutline = register(new BooleanSetting("Hand Glow", "Subtle ice-blue glow on first-person arm", true));
    public final ColorSetting handGlowColor = register(new ColorSetting("Hand Color", "First-person hand tint", 0x6638BDF8));

    public PlayerModelModule() {
        super("Player Model", "Customize 3D character scale, poses, and first-person arms", ModuleCategory.COSMETICS);
    }
}
