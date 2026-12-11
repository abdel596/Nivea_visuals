package com.niveavisual.client.hud;

import com.niveavisual.client.render.Render2D;
import net.minecraft.client.gui.DrawContext;

public class KeystrokesHudElement extends HudElement {

    public KeystrokesHudElement(float x, float y) {
        super("keystrokes", "Keystrokes", x, y, 78, 78);
    }

    @Override
    public void renderContent(DrawContext ctx, float tickDelta) {
        if (!isEnabled() || mc.options == null) return;

        drawKey(ctx, "W", mc.options.forwardKey.isPressed(), 27, 0, 24, 24);
        drawKey(ctx, "A", mc.options.leftKey.isPressed(), 0, 27, 24, 24);
        drawKey(ctx, "S", mc.options.backKey.isPressed(), 27, 27, 24, 24);
        drawKey(ctx, "D", mc.options.rightKey.isPressed(), 54, 27, 24, 24);
        drawKey(ctx, "LMB", mc.options.attackKey.isPressed(), 0, 54, 37, 22);
        drawKey(ctx, "RMB", mc.options.useKey.isPressed(), 41, 54, 37, 22);
    }

    private void drawKey(DrawContext ctx, String text, boolean pressed, float kx, float ky, float kw, float kh) {
        int bg = pressed ? 0xCC38BDF8 : getBackgroundColor();
        int fg = pressed ? 0xFF06080D : 0xFFE2E8F0;
        Render2D.drawRoundedRect(ctx, kx, ky, kw, kh, 5, bg);
        Render2D.drawRoundedOutline(ctx, kx, ky, kw, kh, 5, 1.0f, getAccentColor());
        ctx.drawCenteredTextWithShadow(mc.textRenderer, text, (int) (kx + kw / 2f), (int) (ky + (kh - 8) / 2f), fg);
    }
}
