#!/bin/bash
# Downloads the Gradle wrapper JAR needed to bootstrap the build.
# Run this script once before first build: bash download-gradle-wrapper.sh

set -e
GRADLE_VERSION="8.2"
WRAPPER_JAR="gradle/wrapper/gradle-wrapper.jar"
DOWNLOAD_URL="https://raw.githubusercontent.com/gradle/gradle/v${GRADLE_VERSION}.0/gradle/wrapper/gradle-wrapper.jar"

mkdir -p gradle/wrapper
if [ ! -f "$WRAPPER_JAR" ]; then
    echo "Downloading gradle-wrapper.jar ..."
    curl -fL "$DOWNLOAD_URL" -o "$WRAPPER_JAR"
    echo "Done."
else
    echo "gradle-wrapper.jar already exists."
fi
