package com.niveavisual.client.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public abstract class HudElement {
    protected static final MinecraftClient mc = MinecraftClient.getInstance();

    private final String id;
    private final String name;
    private float x;
    private float y;
    private float width;
    private float height;
    private float scale = 1.0f;
    private boolean enabled = true;
    private int backgroundColor = 0x99090D16;
    private int accentColor = 0xFF38BDF8;
    private float cornerRadius = 6.0f;

    protected HudElement(String id, String name, float x, float y, float width, float height) {
        this.id = id;
        this.name = name;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public abstract void renderContent(DrawContext ctx, float tickDelta);

    public String getId() { return id; }
    public String getName() { return name; }
    public float getX() { return x; }
    public void setX(float x) { this.x = x; }
    public float getY() { return y; }
    public void setY(float y) { this.y = y; }
    public float getWidth() { return width; }
    public void setWidth(float width) { this.width = width; }
    public float getHeight() { return height; }
    public void setHeight(float height) { this.height = height; }
    public float getScale() { return scale; }
    public void setScale(float scale) { this.scale = scale; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public int getBackgroundColor() { return backgroundColor; }
    public int getAccentColor() { return accentColor; }
    public float getCornerRadius() { return cornerRadius; }

    public boolean isHovered(double mouseX, double mouseY) {
        float w = width * scale;
        float h = height * scale;
        return mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;
    }
}
