package com.niveavisual.client.hud;

import com.niveavisual.client.render.Render2D;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;

import java.util.ArrayDeque;
import java.util.Deque;

public class StatsHudElement extends HudElement {
    private final String mode;
    private static final Deque<Long> leftClicks = new ArrayDeque<>();

    public StatsHudElement(String id, String name, String mode, float x, float y) {
        super(id, name, x, y, 86, 20);
        this.mode = mode;
    }

    public static void recordLeftClick() {
        long now = System.currentTimeMillis();
        leftClicks.addLast(now);
        pruneOldClicks(now);
    }

    public static int getCps() {
        pruneOldClicks(System.currentTimeMillis());
        return leftClicks.size();
    }

    private static void pruneOldClicks(long now) {
        while (!leftClicks.isEmpty() && now - leftClicks.peekFirst() > 1000L) {
            leftClicks.removeFirst();
        }
    }

    @Override
    public void renderContent(DrawContext ctx, float tickDelta) {
        if (!isEnabled() || mc.player == null) return;

        String label = switch (mode) {
            case "FPS" -> mc.getCurrentFps() + " FPS";
            case "PING" -> {
                PlayerListEntry entry = mc.getNetworkHandler() != null ? mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid()) : null;
                yield (entry != null ? entry.getLatency() : 0) + " ms";
            }
            case "CPS" -> getCps() + " CPS";
            case "COORDS" -> String.format("%.0f, %.0f, %.0f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
            default -> mode;
        };

        if ("COORDS".equals(mode)) {
            setWidth(112);
        }

        Render2D.drawRoundedRect(ctx, 0, 0, getWidth(), getHeight(), getCornerRadius(), getBackgroundColor());
        Render2D.drawRoundedOutline(ctx, 0, 0, getWidth(), getHeight(), getCornerRadius(), 1.0f, getAccentColor());
        ctx.drawCenteredTextWithShadow(mc.textRenderer, label, (int) (getWidth() / 2f), 6, 0xFFF1F5F9);
    }
}
