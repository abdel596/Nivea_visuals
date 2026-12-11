package com.niveavisual.client.hud;

import net.minecraft.client.gui.DrawContext;
import java.util.ArrayList;
import java.util.List;

public class HudManager {
    private final List<HudElement> elements = new ArrayList<>();
    private final CrosshairHudElement crosshair = new CrosshairHudElement();
    private boolean snapToGrid = true;
    private int gridSize = 8;

    public HudManager() {
        elements.add(new StatsHudElement("fps", "FPS Counter", "FPS", 12, 12));
        elements.add(new StatsHudElement("ping", "Ping Counter", "PING", 104, 12));
        elements.add(new StatsHudElement("cps", "CPS Counter", "CPS", 12, 38));
        elements.add(new StatsHudElement("coords", "Coordinates", "COORDS", 12, 64));
        elements.add(new KeystrokesHudElement(12, 100));
        elements.add(new TargetHudElement(12, 184));
    }

    public List<HudElement> getElements() { return elements; }
    public CrosshairHudElement getCrosshair() { return crosshair; }
    public boolean isSnapToGrid() { return snapToGrid; }
    public void setSnapToGrid(boolean snapToGrid) { this.snapToGrid = snapToGrid; }
    public int getGridSize() { return gridSize; }

    public float snap(float value) {
        if (!snapToGrid) return value;
        return Math.round(value / gridSize) * gridSize;
    }

    public void renderAll(DrawContext ctx, float tickDelta, boolean editorMode) {
        for (HudElement el : elements) {
            if (!el.isEnabled() && !editorMode) continue;
            ctx.getMatrices().push();
            ctx.getMatrices().translate(el.getX(), el.getY(), 0);
            ctx.getMatrices().scale(el.getScale(), el.getScale(), 1.0f);
            el.renderContent(ctx, tickDelta);
            if (editorMode) {
                com.niveavisual.client.render.Render2D.drawRoundedOutline(ctx, -2, -2, el.getWidth() + 4, el.getHeight() + 4, el.getCornerRadius(), 1.2f, 0xFF22D3EE);
            }
            ctx.getMatrices().pop();
        }
    }
}
