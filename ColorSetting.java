package com.niveavisual.client.module.setting;

import java.awt.Color;

public class ColorSetting extends Setting<Integer> {
    private boolean rainbow;

    public ColorSetting(String name, String description, int argbHex) {
        super(name, description, argbHex);
    }

    public int getColor() {
        if (rainbow) {
            float hue = (System.currentTimeMillis() % 4000L) / 4000.0f;
            int rgb = Color.HSBtoRGB(hue, 0.75f, 1.0f);
            int alpha = (value >>> 24) & 0xFF;
            return (alpha << 24) | (rgb & 0x00FFFFFF);
        }
        return value;
    }

    public boolean isRainbow() { return rainbow; }
    public void setRainbow(boolean rainbow) { this.rainbow = rainbow; }
}
