package com.niveavisual.client.hud;

import com.niveavisual.client.NiveaVisualClient;
import com.niveavisual.client.render.Render2D;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class HudEditorScreen extends Screen {
    private final HudManager hudManager = NiveaVisualClient.getInstance().getHudManager();
    private HudElement dragging = null;
    private double offsetX;
    private double offsetY;

    public HudEditorScreen() {
        super(Text.literal("NIVEA VISUAL — HUD Editor"));
    }

    @Override
    protected void init() {
        addDrawableChild(ButtonWidget.builder(
                Text.literal("Grid Snap: " + (hudManager.isSnapToGrid() ? "ON (8px)" : "OFF")),
                btn -> {
                    hudManager.setSnapToGrid(!hudManager.isSnapToGrid());
                    btn.setMessage(Text.literal("Grid Snap: " + (hudManager.isSnapToGrid() ? "ON (8px)" : "OFF")));
                }
        ).dimensions(width / 2 - 70, 14, 140, 22).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        Render2D.drawRoundedRect(ctx, 0, 0, width, height, 0, 0x6606080D);

        if (hudManager.isSnapToGrid()) {
            int step = hudManager.getGridSize() * 2;
            for (int gx = 0; gx < width; gx += step) {
                Render2D.drawRoundedRect(ctx, gx, 0, 1, height, 0, 0x1A38BDF8);
            }
            for (int gy = 0; gy < height; gy += step) {
                Render2D.drawRoundedRect(ctx, 0, gy, width, 1, 0, 0x1A38BDF8);
            }
        }

        hudManager.renderAll(ctx, delta, true);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            for (int i = hudManager.getElements().size() - 1; i >= 0; i--) {
                HudElement el = hudManager.getElements().get(i);
                if (el.isHovered(mouseX, mouseY)) {
                    dragging = el;
                    offsetX = mouseX - el.getX();
                    offsetY = mouseY - el.getY();
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (dragging != null && button == 0) {
            float rawX = (float) (mouseX - offsetX);
            float rawY = (float) (mouseY - offsetY);
            dragging.setX(hudManager.snap(rawX));
            dragging.setY(hudManager.snap(rawY));
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        dragging = null;
        return super.mouseReleased(mouseX, mouseY, button);
    }
}
