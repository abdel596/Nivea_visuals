package com.niveavisual.client.ui;

import com.niveavisual.client.hud.HudEditorScreen;
import com.niveavisual.client.render.Render2D;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class NiveaTitleScreen extends Screen {

    public NiveaTitleScreen() {
        super(Text.literal("NIVEA VISUAL — Main Menu"));
    }

    @Override
    protected void init() {
        int centerX = width / 2;
        int startY = height / 2 - 26;
        int btnW = 210;
        int btnH = 26;
        int gap = 32;

        addDrawableChild(ButtonWidget.builder(Text.literal("Singleplayer"), b -> client.setScreen(new SelectWorldScreen(this)))
                .dimensions(centerX - btnW / 2, startY, btnW, btnH).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Multiplayer"), b -> client.setScreen(new MultiplayerScreen(this)))
                .dimensions(centerX - btnW / 2, startY + gap, btnW, btnH).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("NIVEA ClickGUI"), b -> client.setScreen(new NiveaClickGuiScreen()))
                .dimensions(centerX - btnW / 2, startY + gap * 2, btnW / 2 - 4, btnH).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("HUD Editor"), b -> client.setScreen(new HudEditorScreen()))
                .dimensions(centerX + 4, startY + gap * 2, btnW / 2 - 4, btnH).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Quit Game"), b -> client.scheduleStop())
                .dimensions(centerX - btnW / 2, startY + gap * 3, btnW, btnH).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        Render2D.drawRoundedRect(ctx, 0, 0, width, height, 0, 0xFF06080D);
        Render2D.drawHorizontalGradient(ctx, 0, 0, width, 4, 0xFF0284C7, 0xFF22D3EE);

        int cardW = 250;
        int cardH = 195;
        float cardX = (width - cardW) / 2.0f;
        float cardY = height / 2.0f - 66;

        Render2D.drawRoundedRect(ctx, cardX, cardY, cardW, cardH, 14, 0xCC0B0F19);
        Render2D.drawRoundedOutline(ctx, cardX, cardY, cardW, cardH, 14, 1.2f, 0x5538BDF8);

        ctx.drawCenteredTextWithShadow(textRenderer, "NIVEA VISUAL", width / 2, (int) (cardY + 12), 0xFF38BDF8);
        ctx.drawCenteredTextWithShadow(textRenderer, "MC 1.21.11 • FABRIC EDITION", width / 2, (int) (cardY + 23), 0xFF7DD3FC);

        super.render(ctx, mouseX, mouseY, delta);
    }
}
