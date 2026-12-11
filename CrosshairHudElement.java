package com.niveavisual.client.hud;

import com.niveavisual.client.render.Render2D;
import net.minecraft.client.gui.DrawContext;

public class CrosshairHudElement {
    private boolean enabled = true;
    private float gap = 4.0f;
    private float length = 6.0f;
    private float thickness = 1.5f;
    private boolean outline = true;
    private int color = 0xFF22D3EE;
    private int outlineColor = 0xCC06080D;

    public boolean isEnabled() { return enabled; }
    public void renderCentered(DrawContext ctx, int screenWidth, int screenHeight) {
        if (!enabled) return;
        float cx = screenWidth / 2.0f;
        float cy = screenHeight / 2.0f;
        float halfT = thickness / 2.0f;

        drawSegment(ctx, cx - halfT, cy - gap - length, thickness, length);
        drawSegment(ctx, cx - halfT, cy + gap, thickness, length);
        drawSegment(ctx, cx - gap - length, cy - halfT, length, thickness);
        drawSegment(ctx, cx + gap, cy - halfT, length, thickness);
    }

    private void drawSegment(DrawContext ctx, float x, float y, float w, float h) {
        if (outline) {
            Render2D.drawRoundedRect(ctx, x - 1, y - 1, w + 2, h + 2, 0, outlineColor);
        }
        Render2D.drawRoundedRect(ctx, x, y, w, h, 0, color);
    }
}
