.PHONY: build install build-install clean lint run bundle-js

# Default path to the Android SDK
ANDROID_HOME ?= /home/gk/Android/Sdk

# Build the debug APK
build:
	ANDROID_HOME=$(ANDROID_HOME) ./gradlew assembleDebug

# Install the built APK to a connected device
install:
	adb install -r app/build/outputs/apk/debug/app-debug.apk

# Build and then install
build-install: build install

# Clean the build outputs
clean:
	ANDROID_HOME=$(ANDROID_HOME) ./gradlew clean

# Run Android Lint
lint:
	ANDROID_HOME=$(ANDROID_HOME) ./gradlew lint

# Launch the app on the connected device
run:
	adb shell am start -n com.shilpakala.app/.SplashActivity

# Bundle web assets
bundle-js:
	esbuild assets/webview/preview.js --bundle --outfile=app/src/main/assets/preview.bundle.js --minify
