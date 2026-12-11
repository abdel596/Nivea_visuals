package com.niveavisual.client.mixin;

import com.niveavisual.client.NiveaVisualClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {

    @Inject(method = "render", at = @At("TAIL"))
    private void onRenderHud(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;

        var hud = NiveaVisualClient.getInstance().getHudManager();
        float tickDelta = tickCounter.getTickDelta(true);
        hud.renderAll(context, tickDelta, false);
        hud.getCrosshair().renderCentered(context, context.getScaledWindowWidth(), context.getScaledWindowHeight());
    }
}
