package com.niveavisual.client.module.impl.animations;

import com.niveavisual.client.module.Module;
import com.niveavisual.client.module.ModuleCategory;
import com.niveavisual.client.module.setting.*;

public class AnimationsModule extends Module {
    public final ModeSetting blockStyle = register(new ModeSetting("Block Animation", "Sword / shield block style", "1.7 Classic", "1.7 Classic", "Smooth Glide", "Spin"));
    public final NumberSetting swingSpeed = register(new NumberSetting("Swing Speed", "Hand swing speed multiplier", 1.0, 0.4, 2.5, 0.1));
    public final NumberSetting posX = register(new NumberSetting("Item X", "Held item horizontal offset", 0.0, -0.5, 0.5, 0.02));
    public final NumberSetting posY = register(new NumberSetting("Item Y", "Held item vertical offset", 0.0, -0.5, 0.5, 0.02));
    public final NumberSetting posZ = register(new NumberSetting("Item Z", "Held item depth offset", 0.0, -0.5, 0.5, 0.02));
    public final NumberSetting itemScale = register(new NumberSetting("Item Scale", "Held item scale", 1.0, 0.5, 1.6, 0.05));
    public final BooleanSetting customEnchantGlint = register(new BooleanSetting("Custom Glint", "Override enchantment glint color", true));
    public final ColorSetting glintColor = register(new ColorSetting("Glint Color", "Enchantment shine tint", 0xFF22D3EE)
            .visibleWhen(customEnchantGlint::getValue));

    public AnimationsModule() {
        super("Item & Animations", "1.7 animations, custom held item offsets, and glint color", ModuleCategory.ANIMATIONS);
    }
}
