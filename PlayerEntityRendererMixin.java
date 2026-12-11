package com.niveavisual.client.mixin;

import com.niveavisual.client.NiveaVisualClient;
import com.niveavisual.client.cosmetics.CosmeticFeatureRenderer;
import com.niveavisual.client.module.impl.cosmetics.PlayerModelModule;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin {

    @Inject(method = "<init>", at = @At("TAIL"))
    private void onInit(EntityRendererFactory.Context ctx, boolean slim, CallbackInfo ci) {
        PlayerEntityRenderer self = (PlayerEntityRenderer) (Object) this;
        self.addFeature(new CosmeticFeatureRenderer(self, NiveaVisualClient.getInstance().getCosmeticsManager()));
    }

    @Inject(method = "render(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V", at = @At("HEAD"))
    private void onRenderHead(AbstractClientPlayerEntity player, float yaw, float tickDelta, MatrixStack matrices,
                              VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
        PlayerModelModule modelMod = NiveaVisualClient.getInstance().getModuleManager().get(PlayerModelModule.class);
        if (modelMod != null && modelMod.isEnabled()) {
            float s = modelMod.modelScale.getFloat();
            matrices.scale(s, s, s);
        }
    }
}
