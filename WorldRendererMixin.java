package com.niveavisual.client.mixin;

import com.niveavisual.client.NiveaVisualClient;
import com.niveavisual.client.module.impl.visuals.EntityVisualsModule;
import com.niveavisual.client.module.impl.visuals.PlayerESPModule;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {

    @Inject(method = "render", at = @At("RETURN"))
    private void onRenderWorld(RenderTickCounter tickCounter, boolean renderBlockOutline, Camera camera,
                               GameRenderer gameRenderer, LightmapTextureManager lightmapTextureManager,
                               Matrix4f matrix4f, Matrix4f projectionMatrix, CallbackInfo ci) {
        var mm = NiveaVisualClient.getInstance().getModuleManager();
        MatrixStack stack = new MatrixStack();
        stack.multiplyPositionMatrix(matrix4f);
        float tickDelta = tickCounter.getTickDelta(true);

        PlayerESPModule playerEsp = mm.get(PlayerESPModule.class);
        if (playerEsp != null) playerEsp.onRenderWorld(stack, tickDelta);

        EntityVisualsModule entityEsp = mm.get(EntityVisualsModule.class);
        if (entityEsp != null) entityEsp.onRenderWorld(stack);
    }
}
