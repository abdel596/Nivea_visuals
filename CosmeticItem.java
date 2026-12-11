package com.niveavisual.client.cosmetics;

public class CosmeticItem {
    public enum Slot { HEAD, BACK, BODY, TRAIL }
    public enum Rarity { COMMON, RARE, EPIC, MYTHIC }

    private final String id;
    private final String displayName;
    private final Slot slot;
    private final Rarity rarity;
    private boolean equipped;
    private int tintColor = 0xFF38BDF8;
    private float scale = 1.0f;
    private float offsetY = 0.0f;
    private float animationSpeed = 1.0f;

    public CosmeticItem(String id, String displayName, Slot slot, Rarity rarity) {
        this.id = id;
        this.displayName = displayName;
        this.slot = slot;
        this.rarity = rarity;
    }

    public String getId() { return id; }
    public String getDisplayName() { return displayName; }
    public Slot getSlot() { return slot; }
    public Rarity getRarity() { return rarity; }
    public boolean isEquipped() { return equipped; }
    public void setEquipped(boolean equipped) { this.equipped = equipped; }
    public int getTintColor() { return tintColor; }
    public void setTintColor(int tintColor) { this.tintColor = tintColor; }
    public float getScale() { return scale; }
    public void setScale(float scale) { this.scale = scale; }
    public float getOffsetY() { return offsetY; }
    public void setOffsetY(float offsetY) { this.offsetY = offsetY; }
    public float getAnimationSpeed() { return animationSpeed; }
    public void setAnimationSpeed(float animationSpeed) { this.animationSpeed = animationSpeed; }
}
