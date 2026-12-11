package com.niveavisual.client.module.impl.visuals;

import com.niveavisual.client.module.Module;
import com.niveavisual.client.module.ModuleCategory;
import com.niveavisual.client.module.setting.*;
import com.niveavisual.client.render.Render3D;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;

import java.util.HashSet;
import java.util.Set;

public class PlayerESPModule extends Module {
    public final ModeSetting style = register(new ModeSetting("Style", "ESP rendering mode", "3D Box", "3D Box", "2D Corner", "Glow Outline"));
    public final BooleanSetting healthBar = register(new BooleanSetting("Health Bar", "Render vertical HP bar", true));
    public final BooleanSetting armorBar = register(new BooleanSetting("Armor Bar", "Render armor durability bar", true));
    public final BooleanSetting showPing = register(new BooleanSetting("Show Ping", "Show latency in ms", true));
    public final BooleanSetting showDistance = register(new BooleanSetting("Show Distance", "Show distance in blocks", true));
    public final ColorSetting enemyColor = register(new ColorSetting("Player Color", "Main ESP accent color", 0xFF38BDF8));
    public final ColorSetting friendColor = register(new ColorSetting("Friend Color", "Highlight color for friends", 0xFF22C55E));
    public final NumberSetting lineWidth = register(new NumberSetting("Line Width", "Stroke thickness", 1.8, 1.0, 4.0, 0.2));

    private final Set<String> friends = new HashSet<>();

    public PlayerESPModule() {
        super("Player Visuals", "Customizable player boxes, health/armor indicators, and tags", ModuleCategory.VISUALS);
    }

    public boolean isFriend(String name) { return friends.contains(name.toLowerCase()); }

    public void onRenderWorld(MatrixStack matrices, float tickDelta) {
        if (!isEnabled() || mc.world == null || mc.player == null) return;
        if (!"3D Box".equals(style.getValue())) return;

        for (PlayerEntity target : mc.world.getPlayers()) {
            if (target == mc.player) continue;

            double x = MathHelper.lerp(tickDelta, target.lastRenderX, target.getX());
            double y = MathHelper.lerp(tickDelta, target.lastRenderY, target.getY());
            double z = MathHelper.lerp(tickDelta, target.lastRenderZ, target.getZ());

            Box box = target.getBoundingBox().offset(x - target.getX(), y - target.getY(), z - target.getZ());
            int color = isFriend(target.getName().getString()) ? friendColor.getColor() : enemyColor.getColor();
            Render3D.drawBoxOutline(matrices, box, color, lineWidth.getFloat());
        }
    }
}
