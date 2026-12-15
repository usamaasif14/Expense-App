# Build and Installation Guide

## Quick Start

This guide will help you build and install the Expense Tracker app on your Android device.

## Prerequisites

### Required Software
1. **Android Studio** (Hedgehog 2023.1.1 or later)
   - Download from: https://developer.android.com/studio
   
2. **JDK 17** (Usually comes with Android Studio)
   - Or download from: https://adoptium.net/

3. **Android SDK** (Android Studio will install this)
   - Minimum SDK: API 24 (Android 7.0)
   - Target SDK: API 34 (Android 14)

## Building the App

### Method 1: Using Android Studio (Recommended)

1. **Open the Project**
   ```
   - Launch Android Studio
   - Click "Open" and select the project folder
   - Wait for Gradle sync to complete (first time takes a few minutes)
   ```

2. **Configure an Android Device**
   
   **Option A: Use Physical Device**
   - Enable Developer Options on your Android phone:
     * Go to Settings → About Phone
     * Tap "Build Number" 7 times
     * Go back to Settings → Developer Options
     * Enable "USB Debugging"
   - Connect your phone via USB
   - Accept the USB debugging prompt on your phone

   **Option B: Use Android Emulator**
   - In Android Studio, click "Device Manager" (phone icon)
   - Click "Create Device"
   - Select a device (e.g., Pixel 6)
   - Download a system image (API 33 or 34 recommended)
   - Click "Finish"

3. **Build and Run**
   - Click the green "Run" button (▶) in the toolbar
   - Or press `Shift + F10`
   - Select your device from the list
   - Wait for the app to build and install
   - The app will launch automatically

### Method 2: Using Command Line

1. **Open Terminal in Project Directory**

2. **Build Debug APK**
   ```bash
   # Windows
   gradlew.bat assembleDebug

   # Mac/Linux
   ./gradlew assembleDebug
   ```

3. **Find the APK**
   - Location: `app/build/outputs/apk/debug/app-debug.apk`

4. **Install on Connected Device**
   ```bash
   # Windows
   gradlew.bat installDebug

   # Mac/Linux
   ./gradlew installDebug
   ```

## Installing the APK Manually

### On Your Computer

1. **Enable USB Debugging** (see above)

2. **Connect Device and Install**
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

### Directly on Android Device

1. **Copy APK to Phone**
   - Transfer `app-debug.apk` to your phone via USB, email, or cloud storage

2. **Install APK**
   - Open file manager on your phone
   - Tap on the APK file
   - If prompted, enable "Install from Unknown Sources"
   - Tap "Install"
   - Tap "Open" to launch the app

## Building Release APK (For Distribution)

### Generate Signed APK

1. **Create Keystore (First Time Only)**
   ```bash
   keytool -genkey -v -keystore expense-tracker.keystore -alias expense-tracker -keyalg RSA -keysize 2048 -validity 10000
   ```
   - Follow the prompts to set password and details
   - **Keep this file safe!** You need it for future updates

2. **Configure Signing in Android Studio**
   - Go to `Build → Generate Signed Bundle / APK`
   - Select `APK`
   - Click `Next`
   - Browse to your keystore file
   - Enter keystore password and key password
   - Select `release` build variant
   - Click `Finish`

3. **Find Release APK**
   - Location: `app/release/app-release.apk`
   - This APK can be distributed

## Troubleshooting

### Gradle Sync Failed
- Check internet connection
- Try: `File → Invalidate Caches → Invalidate and Restart`
- Update Gradle wrapper: Edit `gradle/wrapper/gradle-wrapper.properties`

### SDK Not Found
- In Android Studio: `Tools → SDK Manager`
- Install Android SDK Platform 34
- Install Android SDK Build-Tools 34.0.0

### Device Not Detected
- Check USB cable (use data cable, not charging-only)
- Try different USB port
- Restart ADB: `adb kill-server && adb start-server`
- Check USB debugging is enabled

### App Crashes on Launch
- Check minimum Android version (API 24 / Android 7.0)
- Clear app data: Settings → Apps → Expense Tracker → Clear Data
- Check logcat in Android Studio for error messages

### Build Errors
- Clean project: `Build → Clean Project`
- Rebuild: `Build → Rebuild Project`
- Delete `.gradle` folder and sync again

## Project Configuration

### Update Package Name
If you want to change the package name from `com.expensetracker.app`:

1. Update in `app/build.gradle.kts`:
   ```kotlin
   android {
       namespace = "com.yourname.expenseapp"
       defaultConfig {
           applicationId = "com.yourname.expenseapp"
       }
   }
   ```

2. Refactor package name in Android Studio:
   - Right-click package folder
   - Refactor → Rename
   - Choose "Rename package"

### Update App Name
Edit `app/src/main/res/values/strings.xml`:
```xml
<string name="app_name">Your App Name</string>
```

### Update App Icon
Replace files in `app/src/main/res/mipmap-*/`:
- `ic_launcher.png` - App icon
- `ic_launcher_round.png` - Round icon

Or use Android Studio Image Asset:
- Right-click `res` folder
- New → Image Asset
- Configure icon and generate

## Minimum Requirements

### Development Machine
- Windows 10/11, macOS 10.14+, or Linux
- 8 GB RAM (16 GB recommended)
- 8 GB free disk space
- 1280 x 800 minimum screen resolution

### Target Android Device
- Android 7.0 (API 24) or higher
- 50 MB free storage
- Recommended: Android 10 or higher for best experience

## Additional Resources

- [Android Developer Guide](https://developer.android.com/guide)
- [Jetpack Compose Documentation](https://developer.android.com/jetpack/compose)
- [Material Design 3](https://m3.material.io/)

## Support

For build issues:
1. Check this guide first
2. Review error messages in Build Output
3. Search Android Studio logs
4. Create an issue with error details

---

Happy Building! 🚀
