# MusicTutor Setup Guide

## Prerequisites

Before you begin, ensure you have the following installed:
- Android Studio (latest stable version recommended)
- JDK 11 or higher
- Android SDK with API level 33 or higher
- Git (for version control)

## Project Setup

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/MusicTutor.git
cd MusicTutor
```

### 2. Open in Android Studio

1. Launch Android Studio
2. Select "Open an existing Android Studio project"
3. Navigate to the MusicTutor directory and select it
4. Wait for Gradle sync to complete

### 3. Install Dependencies

Android Studio should automatically download and install the required dependencies. If not:
1. Go to File > Sync Project with Gradle Files
2. Wait for the sync to complete

### 4. Configure SDK

1. Go to File > Project Structure
2. Under SDK Location, ensure the Android SDK path is correct
3. In the SDK Platforms tab, ensure API level 33 or higher is installed
4. In the SDK Tools tab, ensure the following are installed:
   - Android SDK Build-Tools
   - Android SDK Platform-Tools
   - Android SDK Tools
   - Android Support Repository

## Building the Project

### Debug Build

To build a debug APK:
```bash
./gradlew assembleDebug
```

The APK will be located at `app/build/outputs/apk/debug/app-debug.apk`

### Release Build

To build a release APK:
```bash
./gradlew assembleRelease
```

Note: You'll need to configure signing for release builds.

## Running the App

### On an Emulator

1. Create an Android Virtual Device (AVD) with API level 33 or higher
2. Start the emulator
3. Click the Run button in Android Studio or use `Shift + F10`

### On a Physical Device

1. Enable Developer Options and USB Debugging on your Android device
2. Connect your device via USB
3. Select your device from the device dropdown in Android Studio
4. Click the Run button or use `Shift + F10`

## Project Configuration

### Gradle Properties

The project uses the following key Gradle properties in `gradle.properties`:
- `org.gradle.jvmargs`: JVM arguments for Gradle
- `kotlin.code.style`: Set to official for Kotlin code style

### Build Configuration

Key build configurations can be found in:
- `build.gradle.kts` (Project level)
- `app/build.gradle.kts` (App module level)

### Dependencies

Major dependencies include:
- Kotlin
- AndroidX libraries
- Jetpack Compose
- Room database
- Navigation component
- Material Design components

## Development Workflow

### Code Structure

The project follows a standard Android project structure:
- `app/src/main/java`: Kotlin source files
- `app/src/main/res`: Resources (layouts, drawables, values)
- `app/src/main/assets`: Asset files (images, audio)
- `app/src/test`: Unit tests
- `app/src/androidTest`: Instrumented tests

### Adding New Features

1. Create a new branch for your feature
2. Implement the feature following the existing code patterns
3. Write tests if applicable
4. Update documentation
5. Create a pull request

### Testing

#### Running Unit Tests

```bash
./gradlew test
```

#### Running Instrumented Tests

```bash
./gradlew connectedAndroidTest
```

## Troubleshooting

### Common Issues

1. **Gradle sync failed**: 
   - Check internet connection
   - Verify Android SDK path
   - Try File > Invalidate Caches and Restart

2. **Missing SDK components**:
   - Open SDK Manager and install required components
   - Check that API level 33 or higher is installed

3. **Build errors**:
   - Clean and rebuild the project (Build > Clean Project, then Build > Rebuild Project)
   - Check for syntax errors in code
   - Verify all dependencies are correctly specified

4. **Emulator issues**:
   - Ensure HAXM is installed for Intel processors
   - Try creating a new AVD
   - Check system requirements for emulator

### Getting Help

If you encounter issues not covered in this guide:
1. Check the Android Studio logs
2. Search for error messages online
3. Consult the Android Developer documentation
4. Reach out to the development team