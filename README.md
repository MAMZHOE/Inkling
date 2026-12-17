# Inkling

Art studio, open source. ^_^

## Desktop and Android builds

The GitHub Actions **Build installers** workflow creates a Windows installer
(`.exe`) and an Android APK. Run it from the Actions tab with **Run workflow**;
download each file from the completed run's artifacts.

The Android artifact is a debug APK for installation and testing. A release APK
requires signing credentials and is not produced by this workflow.

To build locally:

- Windows installer: `npm ci && npm run build:windows`
- Android APK: install the Android SDK and Java 21, then run
  `npm ci && npm run build:web && npx cap add android && npm run build:android`
