package com.niveavisual.client.cosmetics;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;

public class CosmeticFeatureRenderer extends FeatureRenderer<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> {
    private final CosmeticsManager manager;

    public CosmeticFeatureRenderer(FeatureRendererContext<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> context, CosmeticsManager manager) {
        super(context);
        this.manager = manager;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light,
                       AbstractClientPlayerEntity player, float limbAngle, float limbDistance,
                       float tickDelta, float animationProgress, float headYaw, float headPitch) {

        for (CosmeticItem item : manager.getEquipped()) {
            matrices.push();
            matrices.scale(item.getScale(), item.getScale(), item.getScale());
            matrices.translate(0.0f, item.getOffsetY(), 0.0f);

            switch (item.getId()) {
                case "cyber_halo" -> renderCyberHalo(matrices, item, animationProgress);
                case "cryo_wings" -> renderCryoWings(matrices, item, animationProgress, player.isSneaking());
                default -> {}
            }
            matrices.pop();
        }
    }

    private void renderCyberHalo(MatrixStack matrices, CosmeticItem item, float time) {
        this.getContextModel().head.rotate(matrices);
        matrices.translate(0.0f, -0.62f + (float) Math.sin(time * 0.08f * item.getAnimationSpeed()) * 0.03f, 0.0f);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(time * 2.5f * item.getAnimationSpeed()));

        int c = item.getTintColor();
        float r = ((c >>> 16) & 0xFF) / 255f, g = ((c >>> 8) & 0xFF) / 255f, b = (c & 0xFF) / 255f;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(GameRenderer::getPositionColorProgram);

        Matrix4f m = matrices.peek().getPositionMatrix();
        BufferBuilder buf = Tessellator.getInstance().begin(VertexFormat.DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
        int segments = 32;
        float radius = 0.32f;
        for (int i = 0; i <= segments; i++) {
            double ang = (Math.PI * 2.0 * i) / segments;
            buf.vertex(m, (float) (Math.cos(ang) * radius), 0.0f, (float) (Math.sin(ang) * radius)).color(r, g, b, 0.95f);
        }
        BufferRenderer.drawWithGlobalProgram(buf.end());
        RenderSystem.disableBlend();
    }

    private void renderCryoWings(MatrixStack matrices, CosmeticItem item, float time, boolean sneaking) {
        if (sneaking) {
            matrices.translate(0.0f, 0.2f, 0.0f);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(28.0f));
        }
        float flap = (float) Math.sin(time * 0.14f * item.getAnimationSpeed()) * 24.0f;
        int c = item.getTintColor();
        float r = ((c >>> 16) & 0xFF) / 255f, g = ((c >>> 8) & 0xFF) / 255f, b = (c & 0xFF) / 255f;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShader(GameRenderer::getPositionColorProgram);

        for (int side = -1; side <= 1; side += 2) {
            matrices.push();
            matrices.translate(side * 0.12f, 0.15f, 0.16f);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(side * (25.0f + flap)));

            Matrix4f m = matrices.peek().getPositionMatrix();
            BufferBuilder buf = Tessellator.getInstance().begin(VertexFormat.DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR);
            buf.vertex(m, 0.0f, 0.0f, 0.0f).color(r, g, b, 0.85f);
            buf.vertex(m, side * 0.95f, -0.35f, 0.25f).color(r * 0.6f, g * 0.9f, 1.0f, 0.65f);
            buf.vertex(m, side * 0.75f, 0.55f, 0.15f).color(0.05f, 0.15f, 0.35f, 0.75f);
            BufferRenderer.drawWithGlobalProgram(buf.end());
            matrices.pop();
        }
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }
}
