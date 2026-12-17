# Inkling

Art studio, open source. ^_^

## App builds

The GitHub Actions **Build installers** workflow creates a Windows installer
(`.exe`), an Android APK, and an unsigned iOS IPA. Run it from the Actions tab
with **Run workflow**; download each file from the completed run's artifacts.

The Android artifact is a debug APK for installation and testing. A release APK
requires signing credentials and is not produced by this workflow.

The iOS artifact is an unsigned IPA. It needs to be signed with an Apple
Developer certificate and provisioning profile before it can be installed on
an iPhone.

The PNG export button saves to the device: Android 10 and newer use
`Pictures/Inkling`, older Android versions use the app's Pictures folder, and
desktop opens a Save dialog. The lasso tool selects and moves artwork on the
active layer; press Escape to clear a selection or Delete to erase it.
Left-handed mode and the Discord invite are in Settings.
Brush input now uses the browser's coalesced pen samples and avoids forcing
layer canvases into a readback-optimized mode during drawing.

To build locally:

- Windows installer: `npm ci && npm run build:windows`
- Android APK: install Node.js 24, the Android SDK, and Java 21, then run
  `npm ci && npm run build:web && npx cap add android && npm run build:android`
- iOS app: on a Mac with Xcode, run `npm ci && npm run build:web && npx cap add ios && npm run build:ios`
