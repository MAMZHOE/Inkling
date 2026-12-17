# Inkling

Art studio, open source. ^_^

## Desktop and Android builds

The GitHub Actions **Build installers** workflow creates a Windows installer
(`.exe`) and an Android APK. Run it from the Actions tab with **Run workflow**;
download each file from the completed run's artifacts.

The Android artifact is a debug APK for installation and testing. A release APK
requires signing credentials and is not produced by this workflow.

The PNG export button saves to the device: Android 10 and newer use
`Pictures/Inkling`, older Android versions use the app's Pictures folder, and
desktop opens a Save dialog. The lasso tool selects and moves artwork on the
active layer; press Escape to clear a selection or Delete to erase it.
Left-handed mode and the Discord invite are in Settings.

To build locally:

- Windows installer: `npm ci && npm run build:windows`
- Android APK: install Node.js 24, the Android SDK, and Java 21, then run
  `npm ci && npm run build:web && npx cap add android && npm run build:android`
