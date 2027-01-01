# TSoURDt3rd Android port

This directory is the Android Studio / Gradle application shell for TSoURDt3rd 5.0.1. The port is being adapted from SRB2-Mobile, but the native target must compile this repository's own engine sources and TSoURDt3rd integrations.

## Current status

- Gradle application module, Gradle 8.9 wrapper, and Android manifest are in place.
- The app entry point is an SDL2 activity, with the SDL2 Java runtime ported from SRB2-Mobile.
- SDL2 native runtime libraries are staged for ARM64 and ARMv7.
- The engine is configured as the Android `libmain.so` CMake shared-library target.
- Android currently selects the SDL software renderer; the hardware renderer still needs a GLES-specific port.
- Native compilation and APK packaging have not yet been verified.
- Game data should use app-private storage or packaged assets; broad external-storage permissions are intentionally not requested.

## Build prerequisites

Install Android Studio, Android SDK Platform 35, Android NDK, and CMake. This scaffold is not a runnable APK yet: the SDL2 runtime and native main library are not present until native integration is complete.
