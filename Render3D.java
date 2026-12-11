package com.niveavisual.client.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class Render3D {
    private Render3D() {}

    public static void drawBoxOutline(MatrixStack matrices, Box box, int argb, float lineWidth) {
        Vec3d cam = MinecraftClient.getInstance().gameRenderer.getCamera().getPos();
        Box shifted = box.offset(-cam.x, -cam.y, -cam.z);

        float a = ((argb >>> 24) & 0xFF) / 255f;
        float r = ((argb >>> 16) & 0xFF) / 255f;
        float g = ((argb >>> 8) & 0xFF) / 255f;
        float b = (argb & 0xFF) / 255f;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.lineWidth(lineWidth);
        RenderSystem.setShader(GameRenderer::getPositionColorProgram);

        Matrix4f m = matrices.peek().getPositionMatrix();
        BufferBuilder buf = Tessellator.getInstance().begin(VertexFormat.DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);

        float x1 = (float) shifted.minX, y1 = (float) shifted.minY, z1 = (float) shifted.minZ;
        float x2 = (float) shifted.maxX, y2 = (float) shifted.maxY, z2 = (float) shifted.maxZ;

        line(buf, m, x1, y1, z1, x2, y1, z1, r, g, b, a);
        line(buf, m, x2, y1, z1, x2, y1, z2, r, g, b, a);
        line(buf, m, x2, y1, z2, x1, y1, z2, r, g, b, a);
        line(buf, m, x1, y1, z2, x1, y1, z1, r, g, b, a);

        line(buf, m, x1, y2, z1, x2, y2, z1, r, g, b, a);
        line(buf, m, x2, y2, z1, x2, y2, z2, r, g, b, a);
        line(buf, m, x2, y2, z2, x1, y2, z2, r, g, b, a);
        line(buf, m, x1, y2, z2, x1, y2, z1, r, g, b, a);

        line(buf, m, x1, y1, z1, x1, y2, z1, r, g, b, a);
        line(buf, m, x2, y1, z1, x2, y2, z1, r, g, b, a);
        line(buf, m, x2, y1, z2, x2, y2, z2, r, g, b, a);
        line(buf, m, x1, y1, z2, x1, y2, z2, r, g, b, a);

        BufferRenderer.drawWithGlobalProgram(buf.end());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private static void line(BufferBuilder b, Matrix4f m, float x1, float y1, float z1, float x2, float y2, float z2, float r, float g, float bl, float a) {
        b.vertex(m, x1, y1, z1).color(r, g, bl, a);
        b.vertex(m, x2, y2, z2).color(r, g, bl, a);
    }
}
