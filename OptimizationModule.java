package com.niveavisual.client.module.impl.performance;

import com.niveavisual.client.module.Module;
import com.niveavisual.client.module.ModuleCategory;
import com.niveavisual.client.module.setting.*;

public class OptimizationModule extends Module {
    public final ModeSetting preset = register(new ModeSetting("Profile Preset", "Quick optimization profile", "Balanced", "Low-End PC", "Balanced", "High FPS"));
    public final BooleanSetting cullDistantEntities = register(new BooleanSetting("Cull Distant Entities", "Skip rendering entities far outside view", true));
    public final NumberSetting entityMaxDistance = register(new NumberSetting("Entity Distance", "Max distance in blocks for entity render", 64, 16, 128, 8)
            .visibleWhen(cullDistantEntities::getValue));
    public final BooleanSetting limitParticles = register(new BooleanSetting("Particle Limiter", "Throttle excessive particle bursts", true));
    public final NumberSetting maxParticlePerTick = register(new NumberSetting("Max Particles/Tick", "Cap spawned particles per tick", 120, 20, 500, 20)
            .visibleWhen(limitParticles::getValue));
    public final BooleanSetting smoothFramePacing = register(new BooleanSetting("Frame Pacing", "Stabilize frametimes and reduce micro-stutter", true));

    public OptimizationModule() {
        super("Optimization Engine", "Entity culling, particle throttling, and frame-time stability", ModuleCategory.PERFORMANCE);
    }

    public void applyPreset() {
        switch (preset.getValue()) {
            case "Low-End PC" -> {
                cullDistantEntities.setValue(true);
                entityMaxDistance.setValue(32.0);
                limitParticles.setValue(true);
                maxParticlePerTick.setValue(40.0);
                smoothFramePacing.setValue(true);
            }
            case "High FPS" -> {
                cullDistantEntities.setValue(true);
                entityMaxDistance.setValue(64.0);
                limitParticles.setValue(true);
                maxParticlePerTick.setValue(120.0);
                smoothFramePacing.setValue(true);
            }
            default -> {
                cullDistantEntities.setValue(true);
                entityMaxDistance.setValue(80.0);
                limitParticles.setValue(true);
                maxParticlePerTick.setValue(220.0);
                smoothFramePacing.setValue(true);
            }
        }
    }
}
