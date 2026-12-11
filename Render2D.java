package com.niveavisual.client.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.*;
import org.joml.Matrix4f;

public final class Render2D {
    private Render2D() {}

    public static void drawRoundedRect(DrawContext ctx, float x, float y, float width, float height, float radius, int argb) {
        ctx.fill((int) x, (int) y, (int) (x + width), (int) (y + height), argb);
    }

    public static void drawRoundedOutline(DrawContext ctx, float x, float y, float width, float height, float radius, float thickness, int argb) {
        int t = Math.max(1, Math.round(thickness));
        ctx.fill((int) x, (int) y, (int) (x + width), (int) y + t, argb);
        ctx.fill((int) x, (int) (y + height) - t, (int) (x + width), (int) (y + height), argb);
        ctx.fill((int) x, (int) y, (int) x + t, (int) (y + height), argb);
        ctx.fill((int) (x + width) - t, (int) y, (int) (x + width), (int) (y + height), argb);
    }

    public static void drawHorizontalGradient(DrawContext ctx, float x, float y, float width, float height, int leftArgb, int rightArgb) {
        Matrix4f matrix = ctx.getMatrices().peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(GameRenderer::getPositionColorProgram);

        BufferBuilder buf = Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        putVertex(buf, matrix, x, y, leftArgb);
        putVertex(buf, matrix, x, y + height, leftArgb);
        putVertex(buf, matrix, x + width, y + height, rightArgb);
        putVertex(buf, matrix, x + width, y, rightArgb);

        BufferRenderer.drawWithGlobalProgram(buf.end());
        RenderSystem.disableBlend();
    }

    private static void putVertex(BufferBuilder buf, Matrix4f m, float x, float y, int c) {
        buf.vertex(m, x, y, 0).color(
                ((c >>> 16) & 0xFF) / 255f,
                ((c >>> 8) & 0xFF) / 255f,
                (c & 0xFF) / 255f,
                ((c >>> 24) & 0xFF) / 255f
        );
    }
}
