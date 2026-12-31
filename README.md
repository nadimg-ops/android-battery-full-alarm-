# Android Developer Toolkit

A Java-first open-source Android library with practical device and battery utilities, plus a sample app that demonstrates battery monitoring and a 95% charging alert.

> Status: initial public development release. The project has not yet been built or device-tested in this repository's release workflow. Contributions and issue reports are welcome.

## Modules

- **toolkit/** — reusable Android library APIs.
- **app/** — sample application demonstrating the toolkit and the battery-full alarm.

## Toolkit features

- Read current battery percentage, charging state, temperature, voltage and health.
- Observe battery changes through a lifecycle-managed listener.
- Read device manufacturer, model, Android release and SDK level.
- No third-party runtime dependencies.

## Quick start

The project currently uses a local Gradle module. Add the module to your Android project, then add:

```gradle
dependencies {
    implementation project(':toolkit')
}
```

Read a battery snapshot:

```java
BatterySnapshot battery = BatteryInfo.read(context);
int percent = battery.getPercentage();
boolean charging = battery.isCharging();
float temperatureC = battery.getTemperatureCelsius();
int voltageMv = battery.getVoltageMillivolts();
String health = battery.getHealth();
```

Observe changes:

```java
BatteryMonitor monitor = new BatteryMonitor(context, snapshot -> {
    // Update your UI on the main thread.
    textView.setText(snapshot.getPercentage() + "%");
});
monitor.start();

// Call when the observing component is no longer active.
monitor.stop();
```

Read device details:

```java
DeviceInfo device = DeviceInfo.read();
String model = device.getModel();
String androidVersion = device.getAndroidVersion();
```

## Requirements

- Android Studio
- JDK 17
- Android Gradle Plugin 8.7.3
- Android API 26 or newer

## Build and test

1. Clone this repository.
2. Open the repository root in Android Studio.
3. Allow Gradle to sync.
4. Run the `app` configuration on an emulator or Android device.
5. Run unit tests with `./gradlew :toolkit:testDebugUnitTest`.

## API notes

- Battery temperature is reported in degrees Celsius when Android provides a valid temperature value; otherwise it is `Float.NaN`.
- Voltage is reported in millivolts; zero means unavailable.
- Health is returned as a readable value such as `Good`, `Overheat`, `Dead`, or `Unknown`.
- BatteryMonitor must be stopped by the owner to unregister its receiver.
- Device model and manufacturer values come from Android's Build properties and may be customized by device makers.

## Contributing

Please read [CONTRIBUTING.md](CONTRIBUTING.md). Bug reports should include Android version, device model, reproduction steps and relevant logs. Do not include personal or sensitive information in issue reports.

## Roadmap

- Publish a versioned AAR to a public Maven repository.
- Add more tested utilities based on community feedback.
- Expand automated device/API-level coverage.

## License

MIT. See [LICENSE](LICENSE).
