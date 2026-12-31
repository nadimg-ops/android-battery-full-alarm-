package com.example.developertoolkit.device;

import android.os.Build;

/** Read-only summary of device and Android platform properties. */
public final class DeviceInfo {
    private final String manufacturer;
    private final String model;
    private final String androidVersion;
    private final int sdkInt;

    private DeviceInfo(String manufacturer, String model, String androidVersion, int sdkInt) {
        this.manufacturer = manufacturer;
        this.model = model;
        this.androidVersion = androidVersion;
        this.sdkInt = sdkInt;
    }

    public static DeviceInfo read() {
        return new DeviceInfo(clean(Build.MANUFACTURER), clean(Build.MODEL),
                clean(Build.VERSION.RELEASE), Build.VERSION.SDK_INT);
    }

    private static String clean(String value) {
        return value == null || value.trim().isEmpty() ? "Unknown" : value.trim();
    }

    public String getManufacturer() { return manufacturer; }
    public String getModel() { return model; }
    public String getAndroidVersion() { return androidVersion; }
    public int getSdkInt() { return sdkInt; }
}
