package com.niveavisual.client.module.setting;

public class NumberSetting extends Setting<Double> {
    private final double min;
    private final double max;
    private final double step;

    public NumberSetting(String name, String description, double defaultValue, double min, double max, double step) {
        super(name, description, defaultValue);
        this.min = min;
        this.max = max;
        this.step = step;
    }

    @Override
    public void setValue(Double val) {
        double clamped = Math.max(min, Math.min(max, val));
        double snapped = Math.round(clamped / step) * step;
        super.setValue(snapped);
    }

    public double getMin() { return min; }
    public double getMax() { return max; }
    public double getStep() { return step; }
    public float getFloat() { return getValue().floatValue(); }
    public int getInt() { return getValue().intValue(); }
}
