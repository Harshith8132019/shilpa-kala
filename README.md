# ಶಿಲ್ಪಕಲಾ — Shilpa-Kala

**Digital Portfolio Assistant for Karnataka Artisans**

A native Android app for wood carvers and Gombe makers from Channapatna and Kinnala, Karnataka. Artisans can capture professional product photos, add branded overlays (name, wood type, price, heritage badges), save to gallery, and share directly to WhatsApp and other platforms.

---

## Features

- **Splash Screen** — Kannada + English branding, auto-advances after 2s
- **Home Screen** — 4-button grid: Capture, Gallery, Brand Settings, Share
- **Camera Screen** — CameraX preview with gold frame guide overlay
- **Image Editor** — Bitmap overlay: "Handmade in Karnataka" badge, artisan info bar, heritage stamp
- **Gallery** — RecyclerView grid of all branded photos; tap to view full screen, long-press to delete
- **Share** — WhatsApp, Facebook, clipboard, Android share sheet

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| Min SDK | 24 (Android 7.0) |
| Target SDK | 34 (Android 14) |
| Camera | CameraX 1.3.1 |
| Image Loading | Glide 4.16 |
| UI | Material Components 1.11, ConstraintLayout 2.1 |
| Build | Gradle 8.2 + esbuild (web assets) |
| Storage | MediaStore API (API 29+), File API (below 29) |

---

## Project Structure

```
app/src/main/
├── AndroidManifest.xml
├── java/com/shilpakala/app/
│   ├── SplashActivity.kt
│   ├── MainActivity.kt
│   ├── BrandSettingsActivity.kt
│   ├── CameraActivity.kt
│   ├── ImageEditorActivity.kt
│   ├── GalleryActivity.kt
│   ├── FullPhotoActivity.kt
│   ├── adapters/
│   │   └── GalleryAdapter.kt
│   ├── helpers/
│   │   ├── BitmapOverlayHelper.kt
│   │   ├── FileStorageHelper.kt
│   │   └── SharedPrefHelper.kt
│   └── views/
│       └── CameraOverlayView.kt
└── res/
    ├── layout/        (7 XML layouts)
    ├── drawable/      (icons + backgrounds)
    ├── values/        (colors, strings, themes, dimens)
    └── xml/           (provider_paths)
assets/webview/
└── preview.js         (bundled via esbuild)
```

---

## Build Requirements

### Prerequisites

1. **Java 11+** — `sudo apt install openjdk-17-jdk`
2. **Android SDK** — Set `ANDROID_HOME=/home/gk/Android/Sdk` (or export in shell)
3. **Gradle Wrapper JAR** — Required once (see below)

### First-Time Setup: Get the Gradle Wrapper JAR

The `gradle-wrapper.jar` cannot be generated without network access. **Choose one option:**

**Option A — Download from GitHub (requires internet):**
```bash
wget -q https://github.com/gradle/gradle/raw/v8.2.0/gradle/wrapper/gradle-wrapper.jar \
     -O gradle/wrapper/gradle-wrapper.jar
```

**Option B — Copy from Android Studio's cache (if installed):**
```bash
cp ~/.gradle/wrapper/dists/gradle-8.2-bin/*/gradle-8.2/lib/gradle-wrapper-8.2.jar \
   gradle/wrapper/gradle-wrapper.jar
# Or find it:
find ~/.gradle -name "gradle-wrapper.jar" 2>/dev/null
```

**Option C — Generate via gradle itself (if gradle is installed system-wide):**
```bash
gradle wrapper --gradle-version 8.2
```

---

## Build & Run

```bash
# Build debug APK
make build

# Install to connected device/emulator
make install

# Build + Install in one step
make build-install

# Launch app on device
make run

# Clean build outputs
make clean

# Run lint checks
make lint

# Bundle JS web assets (requires esbuild)
make bundle-js
```

### Manual build without Make:
```bash
ANDROID_HOME=/home/gk/Android/Sdk ./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

---

## Permissions

| Permission | Reason |
|---|---|
| `CAMERA` | Capture product photos |
| `READ_MEDIA_IMAGES` | Access gallery (API 33+) |
| `READ_EXTERNAL_STORAGE` | Access gallery (API < 33) |
| `WRITE_EXTERNAL_STORAGE` | Save photos (API < 29) |

---

## esbuild Web Assets

If using the optional WebView preview screen:

```bash
# Install esbuild
npm install -g esbuild

# Bundle
make bundle-js
# Equivalent to:
esbuild assets/webview/preview.js \
  --bundle \
  --outfile=app/src/main/assets/preview.bundle.js \
  --minify
```

---

## Color Theme

| Role | Color |
|---|---|
| Primary (Dark Green) | `#1B5E20` |
| Accent / Gold | `#FFD700` |
| Background (Warm White) | `#F5F0E8` |
| Text | `#212121` |
| Badge Background | `#FFD700` on `#1B5E20` text |

---

## Branding Overlay Details

`BitmapOverlayHelper.kt` applies the following to every captured image:

1. **Bottom dark bar** (80dp height) — Artisan Name | Wood Type on line 1; Price in gold on line 2
2. **Top-left badge** — "Handmade in Karnataka" in gold rounded rectangle with dark green text
3. **Bottom-right heritage stamp** — Circular green stamp with "Heritage Craft" in gold (optional)

---

## Photo Storage

Photos are saved to:
- **API 29+**: `MediaStore` → visible in system Gallery under `Pictures/ShilpaKala/`
- **API < 29**: `Environment.DIRECTORY_PICTURES/ShilpaKala/`

---

*Made with ❤️ for Karnataka's craft heritage — Channapatna Toys & Kinnala Crafts*
