# Android Build Rules

## Required Environment

- **[env]** Use OpenJDK 17 for vFlow builds and tests: `JAVA_HOME=/opt/homebrew/opt/openjdk@17`.
- **[env]** Use the local Android SDK path: `ANDROID_HOME=$HOME/Library/Android/sdk`.
- **[env]** Gradle build, test, package, and install commands should explicitly include both environment variables.

## Command Pattern

Use this prefix for Gradle work:

```bash
JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew <task>
```

Common tasks:

- **[gradle]** Debug APK: `:app:assembleDebug`
- **[gradle]** App unit tests: `:app:testDebugUnitTest`
- **[gradle]** Core module checks: inspect task availability before assuming a specific test task
- **[gradle]** Install debug build only after confirming the intended source branch

## Packaging Guard

- **[package]** If the user asks for a final install package from "主分支", first ensure the source is local `ai/master` or the current merged upstream sync/integration branch as appropriate to the task.
- **[package]** Do not package from a feature branch as the final validation artifact unless the user explicitly asks for that branch's artifact.
