package com.niveavisual.client.ui;

import com.niveavisual.client.NiveaVisualClient;
import com.niveavisual.client.config.ConfigManager;
import com.niveavisual.client.hud.HudEditorScreen;
import com.niveavisual.client.module.Module;
import com.niveavisual.client.module.ModuleCategory;
import com.niveavisual.client.module.setting.*;
import com.niveavisual.client.render.Render2D;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

import java.util.List;

public class NiveaClickGuiScreen extends Screen {
    private static final int[] COLOR_PRESETS = {
            0xFF22D3EE,
            0xFF38BDF8,
            0xFF22C55E,
            0xFFA855F7,
            0xFFEF4444
    };

    private ModuleCategory selectedCategory = ModuleCategory.VISUALS;
    private Module selectedModule = null;
    private TextFieldWidget searchBox;

    private NumberSetting draggingSlider = null;
    private float sliderTrackX;
    private float sliderTrackW;

    private float previewYaw = 25.0f;
    private boolean draggingPreview = false;
    private double lastMouseX;

    private float panelX;
    private float panelY;
    private float panelW = 760;
    private float panelH = 440;

    public NiveaClickGuiScreen() {
        super(Text.literal("NIVEA VISUAL"));
    }

    @Override
    protected void init() {
        panelX = (width - panelW) / 2.0f;
        panelY = (height - panelH) / 2.0f;

        searchBox = new TextFieldWidget(textRenderer, (int) (panelX + 160), (int) (panelY + 12), 165, 18, Text.literal("Search..."));
        searchBox.setPlaceholder(Text.literal("Search modules..."));
        addSelectableChild(searchBox);

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Preset: " + NiveaVisualClient.getInstance().getConfigManager().getActiveProfileName()),
                b -> {
                    var inst = NiveaVisualClient.getInstance();
                    var names = ConfigManager.PRESET_NAMES;
                    int nextIdx = (names.indexOf(inst.getConfigManager().getActiveProfileName()) + 1) % names.size();
                    String nextPreset = names.get(nextIdx);
                    inst.getConfigManager().applyBuiltInPreset(nextPreset, inst.getModuleManager());
                    b.setMessage(Text.literal("Preset: " + nextPreset));
                }
        ).dimensions((int) (panelX + panelW - 292), (int) (panelY + 10), 102, 22).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("HUD Editor"), b -> client.setScreen(new HudEditorScreen()))
                .dimensions((int) (panelX + panelW - 186), (int) (panelY + 10), 90, 22)
                .build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Save Config"), b -> {
            var inst = NiveaVisualClient.getInstance();
            inst.getConfigManager().saveConfig(inst.getConfigManager().getActiveProfileName(), inst.getModuleManager());
        }).dimensions((int) (panelX + panelW - 92), (int) (panelY + 10), 82, 22).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        Render2D.drawRoundedRect(ctx, 0, 0, width, height, 0, 0x88040609);

        Render2D.drawRoundedRect(ctx, panelX, panelY, panelW, panelH, 14, 0xF20B0F19);
        Render2D.drawRoundedOutline(ctx, panelX, panelY, panelW, panelH, 14, 1.5f, 0x6638BDF8);
        Render2D.drawHorizontalGradient(ctx, panelX + 14, panelY + 38, panelW - 28, 2, 0xFF0284C7, 0xFF22D3EE);
        ctx.drawTextWithShadow(textRenderer, "NIVEA VISUAL", (int) (panelX + 18), (int) (panelY + 16), 0xFF38BDF8);

        searchBox.render(ctx, mouseX, mouseY, delta);

        float catY = panelY + 52;
        for (ModuleCategory cat : ModuleCategory.values()) {
            boolean active = cat == selectedCategory;
            int bg = active ? 0x3338BDF8 : 0x14FFFFFF;
            int fg = active ? 0xFF22D3EE : 0xFF94A3B8;
            Render2D.drawRoundedRect(ctx, panelX + 14, catY, 134, 26, 7, bg);
            ctx.drawTextWithShadow(textRenderer, cat.getLabel(), (int) (panelX + 24), (int) (catY + 9), fg);
            catY += 32;
        }

        List<Module> mods = searchBox.getText().isBlank()
                ? NiveaVisualClient.getInstance().getModuleManager().getByCategory(selectedCategory)
                : NiveaVisualClient.getInstance().getModuleManager().search(searchBox.getText());

        float modX = panelX + 160;
        float modY = panelY + 52;
        for (Module m : mods) {
            boolean isSel = m == selectedModule;
            int bg = m.isEnabled() ? 0x380EA5E9 : 0x181E293B;
            Render2D.drawRoundedRect(ctx, modX, modY, 210, 28, 8, bg);
            if (isSel) {
                Render2D.drawRoundedOutline(ctx, modX, modY, 210, 28, 8, 1.2f, 0xFF22D3EE);
            }
            ctx.drawTextWithShadow(textRenderer, m.getName(), (int) (modX + 10), (int) (modY + 10), m.isEnabled() ? 0xFFF8FAFC : 0xFF94A3B8);
            modY += 34;
        }

        float setX = panelX + 384;
        float setY = panelY + 52;
        float setW = panelW - 398;
        float setH = 218;

        Render2D.drawRoundedRect(ctx, setX, setY, setW, setH, 10, 0xCC0F172A);
        if (selectedModule != null) {
            ctx.drawTextWithShadow(textRenderer, selectedModule.getName(), (int) (setX + 12), (int) (setY + 10), 0xFF38BDF8);
            float cy = setY + 28;
            for (Setting<?> s : selectedModule.getSettings()) {
                if (!s.isVisible() || cy + 24 > setY + setH - 6) continue;
                renderSettingRow(ctx, s, setX + 10, cy, setW - 20);
                cy += 28;
            }
        } else {
            ctx.drawCenteredTextWithShadow(textRenderer, "Click module to toggle • Select for settings", (int) (setX + setW / 2f), (int) (setY + 100), 0xFF64748B);
        }

        float prevY = setY + setH + 10;
        float prevH = panelY + panelH - prevY - 14;
        Render2D.drawRoundedRect(ctx, setX, prevY, setW, prevH, 10, 0xCC090D16);
        Render2D.drawRoundedOutline(ctx, setX, prevY, setW, prevH, 10, 1.0f, 0x3338BDF8);
        ctx.drawTextWithShadow(textRenderer, "3D MODEL & COSMETICS PREVIEW (Drag to rotate)", (int) (setX + 10), (int) (prevY + 8), 0xFF7DD3FC);

        if (client != null && client.player != null) {
            int boxLeft = (int) (setX + 8);
            int boxTop = (int) (prevY + 20);
            int boxRight = (int) (setX + setW - 8);
            int boxBottom = (int) (prevY + prevH - 6);
            int modelSize = (int) Math.min(46, prevH * 0.34f);

            float lookX = (float) Math.cos(Math.toRadians(previewYaw)) * 30f;
            float lookY = 8f;
            InventoryScreen.drawEntity(
                    ctx,
                    boxLeft,
                    boxTop,
                    boxRight,
                    boxBottom,
                    modelSize,
                    0.0625f,
                    lookX,
                    lookY,
                    client.player
            );
        }

        super.render(ctx, mouseX, mouseY, delta);
    }

    private void renderSettingRow(DrawContext ctx, Setting<?> s, float x, float y, float w) {
        Render2D.drawRoundedRect(ctx, x, y, w, 22, 6, 0x331E293B);

        if (s instanceof NumberSetting ns) {
            double frac = (ns.getValue() - ns.getMin()) / Math.max(0.0001, ns.getMax() - ns.getMin());
            float barX = x + w * 0.52f;
            float barW = w * 0.44f;
            Render2D.drawRoundedRect(ctx, barX, y + 8, barW, 6, 3, 0xFF0F172A);
            Render2D.drawHorizontalGradient(ctx, barX, y + 8, (float) (barW * frac), 6, 0xFF0284C7, 0xFF22D3EE);
            ctx.drawTextWithShadow(textRenderer, s.getName() + ": " + ns.getValue(), (int) (x + 8), (int) (y + 7), 0xFFE2E8F0);
        } else if (s instanceof ColorSetting cs) {
            ctx.drawTextWithShadow(textRenderer, s.getName(), (int) (x + 8), (int) (y + 7), 0xFFE2E8F0);
            float swX = x + w - 86;
            for (int c : COLOR_PRESETS) {
                Render2D.drawRoundedRect(ctx, swX, y + 5, 12, 12, 3, c);
                if ((cs.getValue() & 0x00FFFFFF) == (c & 0x00FFFFFF)) {
                    Render2D.drawRoundedOutline(ctx, swX - 1, y + 4, 14, 14, 4, 1.0f, 0xFFFFFFFF);
                }
                swX += 16;
            }
        } else {
            ctx.drawTextWithShadow(textRenderer, s.getName() + ": " + s.getValue(), (int) (x + 8), (int) (y + 7), 0xFFE2E8F0);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (searchBox.mouseClicked(mouseX, mouseY, button)) return true;

        float catY = panelY + 52;
        for (ModuleCategory cat : ModuleCategory.values()) {
            if (mouseX >= panelX + 14 && mouseX <= panelX + 148 && mouseY >= catY && mouseY <= catY + 26) {
                selectedCategory = cat;
                selectedModule = null;
                return true;
            }
            catY += 32;
        }

        List<Module> mods = searchBox.getText().isBlank()
                ? NiveaVisualClient.getInstance().getModuleManager().getByCategory(selectedCategory)
                : NiveaVisualClient.getInstance().getModuleManager().search(searchBox.getText());

        float modX = panelX + 160;
        float modY = panelY + 52;
        for (Module m : mods) {
            if (mouseX >= modX && mouseX <= modX + 210 && mouseY >= modY && mouseY <= modY + 28) {
                if (button == 0) m.toggle();
                selectedModule = m;
                return true;
            }
            modY += 34;
        }

        float setX = panelX + 384;
        float setY = panelY + 52;
        float setW = panelW - 398;
        float setH = 218;

        if (selectedModule != null && mouseX >= setX + 10 && mouseX <= setX + setW - 10) {
            float cy = setY + 28;
            float rowW = setW - 20;
            for (Setting<?> s : selectedModule.getSettings()) {
                if (!s.isVisible() || cy + 24 > setY + setH - 6) continue;
                if (mouseY >= cy && mouseY <= cy + 22) {
                    if (s instanceof NumberSetting ns && mouseX >= setX + 10 + rowW * 0.52f) {
                        draggingSlider = ns;
                        sliderTrackX = setX + 10 + rowW * 0.52f;
                        sliderTrackW = rowW * 0.44f;
                        updateSliderFromMouse(mouseX);
                        return true;
                    } else if (s instanceof ColorSetting cs) {
                        float swX = setX + 10 + rowW - 86;
                        for (int c : COLOR_PRESETS) {
                            if (mouseX >= swX && mouseX <= swX + 12) {
                                cs.setValue(c);
                                return true;
                            }
                            swX += 16;
                        }
                    } else if (s instanceof BooleanSetting bs) {
                        bs.toggle();
                        return true;
                    } else if (s instanceof ModeSetting ms) {
                        ms.cycle();
                        return true;
                    }
                }
                cy += 28;
            }
        }

        float prevY = setY + setH + 10;
        if (mouseX >= setX && mouseX <= setX + setW && mouseY >= prevY) {
            draggingPreview = true;
            lastMouseX = mouseX;
            return true;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (draggingSlider != null) {
            updateSliderFromMouse(mouseX);
            return true;
        }
        if (draggingPreview) {
            previewYaw += (float) ((mouseX - lastMouseX) * 1.4f);
            lastMouseX = mouseX;
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        draggingSlider = null;
        draggingPreview = false;
        return super.mouseReleased(mouseX, mouseY, button);
    }

    private void updateSliderFromMouse(double mouseX) {
        if (draggingSlider == null) return;
        double ratio = Math.max(0.0, Math.min(1.0, (mouseX - sliderTrackX) / Math.max(1.0, sliderTrackW)));
        double val = draggingSlider.getMin() + ratio * (draggingSlider.getMax() - draggingSlider.getMin());
        draggingSlider.setValue(val);
    }
}
