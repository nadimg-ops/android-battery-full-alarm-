package com.example.developertoolkit.battery;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;

/** Utilities for reading the current Android battery state. */
public final class BatteryInfo {
    private BatteryInfo() {}

    /** Reads the latest sticky ACTION_BATTERY_CHANGED broadcast. */
    public static BatterySnapshot read(Context context) {
        if (context == null) throw new IllegalArgumentException("context must not be null");
        Intent intent = context.getApplicationContext().registerReceiver(
                null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        return fromIntent(intent);
    }

    static BatterySnapshot fromIntent(Intent intent) {
        if (intent == null) return new BatterySnapshot(-1, false, Float.NaN, 0, "Unknown");
        int level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
        int scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1);
        int percentage = calculatePercentage(level, scale);
        int status = intent.getIntExtra(BatteryManager.EXTRA_STATUS, -1);
        boolean charging = status == BatteryManager.BATTERY_STATUS_CHARGING
                || status == BatteryManager.BATTERY_STATUS_FULL;
        int rawTemperature = intent.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, Integer.MIN_VALUE);
        float temperature = rawTemperature == Integer.MIN_VALUE
                ? Float.NaN : rawTemperature / 10.0f;
        int voltage = intent.getIntExtra(BatteryManager.EXTRA_VOLTAGE, 0);
        int healthCode = intent.getIntExtra(BatteryManager.EXTRA_HEALTH, BatteryManager.BATTERY_HEALTH_UNKNOWN);
        return new BatterySnapshot(percentage, charging, temperature, Math.max(0, voltage), healthName(healthCode));
    }

    /** Converts Android's level/scale pair to a percentage; returns -1 if unavailable. */
    public static int calculatePercentage(int level, int scale) {
        if (level < 0 || scale <= 0) return -1;
        return Math.max(0, Math.min(100, Math.round(level * 100.0f / scale)));
    }

    static String healthName(int health) {
        switch (health) {
            case BatteryManager.BATTERY_HEALTH_GOOD: return "Good";
            case BatteryManager.BATTERY_HEALTH_OVERHEAT: return "Overheat";
            case BatteryManager.BATTERY_HEALTH_DEAD: return "Dead";
            case BatteryManager.BATTERY_HEALTH_OVER_VOLTAGE: return "Over voltage";
            case BatteryManager.BATTERY_HEALTH_UNSPECIFIED_FAILURE: return "Failure";
            case BatteryManager.BATTERY_HEALTH_COLD: return "Cold";
            default: return "Unknown";
        }
    }
}
