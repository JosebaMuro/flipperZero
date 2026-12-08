#!/usr/bin/env bash
# Compila el APK de depuración en Linux/macOS. Necesita JDK 17+ y ANDROID_HOME (o lo crea en ./tools).
set -euo pipefail
cd "$(dirname "$0")"
SDK="${ANDROID_HOME:-${ANDROID_SDK_ROOT:-$PWD/tools/android-sdk}}"
mkdir -p "$SDK/licenses"
printf '\n8933bad161af4178b1185d1a37fbf41ea5269c55\nd56f5187479451eabf01fb78af6dfcb131a6481e\n24333f8a63b6825ea9c5514f83c2829b004d1fee' > "$SDK/licenses/android-sdk-license"
echo "sdk.dir=$SDK" > local.properties
./gradlew --no-daemon assembleDebug
cp app/build/outputs/apk/debug/app-debug.apk FlipperRemote-debug.apk
echo "APK listo: $PWD/FlipperRemote-debug.apk"
