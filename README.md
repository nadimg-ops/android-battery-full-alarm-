# Android Battery Full Alarm

A minimal Android app written in Java and XML that monitors charging and alerts when the battery reaches 95%.

## Features
- Start and stop monitoring from the app.
- Trigger once per charging session when the battery reaches 95% while charging.
- Notification with sound and vibration.
- Foreground monitoring service and boot receiver.

## Requirements
- Android Studio
- JDK 17
- Android API 26 or newer

## Build
1. Open this project folder in Android Studio.
2. Allow Gradle to sync.
3. Connect an Android device or start an emulator.
4. Run the `app` configuration.

## Note
This project has not been device-tested. Android background-service and battery behavior can vary by device and OS version. Enable notifications and allow background activity where required by your device.
