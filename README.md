# Inkling

Open-source digital art studio. ^_^

Draw with pressure-aware pens, add styled text using the built-in font picker, flip artwork horizontally or vertically, and adjust pen pressure in Settings.

## Android

The Android wrapper loads the studio from the repository HTML file. Build a debug APK with an Android SDK installed:

```sh
cd android
gradle assembleDebug
```

The APK is written to `android/app/build/outputs/apk/debug/app-debug.apk`. GitHub Actions also builds and publishes this APK as the `Inkling-debug-apk` workflow artifact after relevant pushes.
