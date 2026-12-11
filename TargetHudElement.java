package com.niveavisual.client.hud;

import com.niveavisual.client.render.Render2D;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.EntityHitResult;

public class TargetHudElement extends HudElement {

    public TargetHudElement(float x, float y) {
        super("target_hud", "Target HUD", x, y, 148, 42);
    }

    @Override
    public void renderContent(DrawContext ctx, float tickDelta) {
        if (!isEnabled() || mc.player == null) return;

        LivingEntity target = null;
        if (mc.crosshairTarget instanceof EntityHitResult hit && hit.getEntity() instanceof LivingEntity living) {
            target = living;
        }

        boolean editorPreview = mc.currentScreen instanceof HudEditorScreen;
        if (target == null && !editorPreview) return;

        String name = target != null ? target.getName().getString() : "Practice Dummy";
        float hp = target != null ? Math.max(0f, target.getHealth()) : 16.0f;
        float maxHp = target != null ? Math.max(1f, target.getMaxHealth()) : 20.0f;
        float ratio = Math.min(1.0f, hp / maxHp);
        float dist = target != null ? mc.player.distanceTo(target) : 3.2f;

        Render2D.drawRoundedRect(ctx, 0, 0, getWidth(), getHeight(), getCornerRadius(), getBackgroundColor());
        Render2D.drawRoundedOutline(ctx, 0, 0, getWidth(), getHeight(), getCornerRadius(), 1.0f, getAccentColor());

        ctx.drawTextWithShadow(mc.textRenderer, name, 8, 7, 0xFFF8FAFC);
        String distText = String.format("%.1fm", dist);
        ctx.drawTextWithShadow(mc.textRenderer, distText, (int) (getWidth() - mc.textRenderer.getWidth(distText) - 8), 7, 0xFF7DD3FC);

        float barX = 8;
        float barY = 23;
        float barW = getWidth() - 16;
        float barH = 9;
        Render2D.drawRoundedRect(ctx, barX, barY, barW, barH, 4, 0xCC1E293B);
        Render2D.drawHorizontalGradient(ctx, barX, barY, barW * ratio, barH, 0xFF0284C7, getAccentColor());

        String hpText = String.format("%.1f HP", hp);
        ctx.drawTextWithShadow(mc.textRenderer, hpText, (int) (barX + 4), (int) (barY + 1), 0xFFFFFFFF);
    }
}
