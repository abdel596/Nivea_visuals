package com.niveavisual.client.module.impl.visuals;

import com.niveavisual.client.module.Module;
import com.niveavisual.client.module.ModuleCategory;
import com.niveavisual.client.module.setting.*;
import com.niveavisual.client.render.Render3D;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.passive.PassiveEntity;

public class EntityVisualsModule extends Module {
    public final BooleanSetting showItems = register(new BooleanSetting("Item ESP", "Highlight dropped items with count", true));
    public final ColorSetting itemColor = register(new ColorSetting("Item Color", "Color for dropped items", 0xFF38BDF8));
    public final BooleanSetting showHostiles = register(new BooleanSetting("Hostile Mobs", "Highlight hostile mobs", false));
    public final ColorSetting hostileColor = register(new ColorSetting("Hostile Color", "Color for hostile mobs", 0xFFEF4444));
    public final BooleanSetting showPassives = register(new BooleanSetting("Passive Mobs", "Highlight passive animals", false));
    public final ColorSetting passiveColor = register(new ColorSetting("Passive Color", "Color for passive animals", 0xFF4ADE80));

    public EntityVisualsModule() {
        super("Entity Visuals", "Visual boxes and labels for dropped items and mobs", ModuleCategory.VISUALS);
    }

    public void onRenderWorld(MatrixStack matrices) {
        if (!isEnabled() || mc.world == null) return;
        for (Entity e : mc.world.getEntities()) {
            if (e instanceof ItemEntity && showItems.getValue()) {
                Render3D.drawBoxOutline(matrices, e.getBoundingBox(), itemColor.getColor(), 1.4f);
            } else if (e instanceof HostileEntity && showHostiles.getValue()) {
                Render3D.drawBoxOutline(matrices, e.getBoundingBox(), hostileColor.getColor(), 1.5f);
            } else if (e instanceof PassiveEntity && showPassives.getValue()) {
                Render3D.drawBoxOutline(matrices, e.getBoundingBox(), passiveColor.getColor(), 1.5f);
            }
        }
    }
}
