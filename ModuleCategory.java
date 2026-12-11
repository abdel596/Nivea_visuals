package com.niveavisual.client.module;

public enum ModuleCategory {
    VISUALS("Visuals"),
    HUD("HUD"),
    COSMETICS("Cosmetics"),
    ANIMATIONS("Animations"),
    INTERFACE("Interface"),
    PERFORMANCE("Performance"),
    CUSTOMIZATION("Customization");

    private final String label;
    ModuleCategory(String label) { this.label = label; }
    public String getLabel() { return label; }
}
