# Inside Strange Studio

Android-first MVP for the Inside Strange channel.

## What this version actually does
- Native Android app shell (Kotlin + Jetpack Compose).
- Saves a daily topic and English script draft locally on the phone.
- Provides a production status panel.
- GitHub Actions workflow builds a debug APK and uploads it as an artifact.

## Important limitations
This is **not** the promised fully automated production system yet. This MVP does not connect to vidIQ, generate researched scripts, synthesize narration, source licensed footage, create 3D animation, render finished videos, create thumbnails/SEO metadata, upload or schedule YouTube videos, or read analytics. No such integrations are faked in the app. Those capabilities require separately authorized providers and, for some features, cloud compute and provider quotas. Free usage cannot be unlimited or guaranteed.

No API keys, paid services, or billing are enabled by this build. It does not publish videos.

## Build APK
Push to `main` or run the **Android APK** workflow manually in GitHub Actions. Download the artifact named `inside-strange-studio-debug-apk`. This is a debug APK, not a Play Store release.

## Local build
Requires JDK 17 and Gradle 8.9:
```bash
gradle assembleDebug
```
