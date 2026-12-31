package com.example.developertoolkit.battery;

/** Immutable snapshot of battery information reported by Android. */
public final class BatterySnapshot {
    private final int percentage;
    private final boolean charging;
    private final float temperatureCelsius;
    private final int voltageMillivolts;
    private final String health;

    BatterySnapshot(int percentage, boolean charging, float temperatureCelsius,
                    int voltageMillivolts, String health) {
        this.percentage = percentage;
        this.charging = charging;
        this.temperatureCelsius = temperatureCelsius;
        this.voltageMillivolts = voltageMillivolts;
        this.health = health;
    }

    /** Battery percentage in the inclusive range 0-100, or -1 when unavailable. */
    public int getPercentage() { return percentage; }
    /** True when Android reports charging or fully charged. */
    public boolean isCharging() { return charging; }
    /** Temperature in degrees Celsius, or Float.NaN when unavailable. */
    public float getTemperatureCelsius() { return temperatureCelsius; }
    /** Voltage in millivolts, or 0 when unavailable. */
    public int getVoltageMillivolts() { return voltageMillivolts; }
    /** Human-readable battery health value. */
    public String getHealth() { return health; }
}
