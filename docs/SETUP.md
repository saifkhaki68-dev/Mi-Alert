# MI-Alert Setup Guide

## Prerequisites

### System Requirements
- **OS**: Windows 10+, macOS 11+, or Linux (Ubuntu 20.04+)
- **RAM**: 8GB minimum (16GB recommended)
- **Disk Space**: 10GB for Android SDK and project
- **CPU**: Quad-core processor or better

### Software Requirements
- **Android Studio**: 2023.1 or later
- **Java Development Kit (JDK)**: 11 or later
- **Gradle**: 8.0 or later (bundled with Android Studio)
- **Git**: Latest version
- **Kotlin**: 1.9.20+

### Hardware Requirements (for testing)
- **Samsung Galaxy Watch**: 4 or newer
- **OR Wear OS Emulator**: Android Studio emulator
- **Android Phone**: For companion app (optional)

## Step 1: Install Android Studio

1. Download Android Studio from [developer.android.com/studio](https://developer.android.com/studio)
2. Follow the installation wizard for your OS
3. Launch Android Studio
4. Choose "Standard Installation" on first run
5. Complete the setup assistant

## Step 2: Install Android SDKs

1. Open Android Studio
2. Go to **Tools** → **SDK Manager**
3. Install the following:
   - **SDK Platforms**:
     - Android 14 (API level 34)
     - Android 13 (API level 33) - minimum for Wear OS
   - **SDK Tools**:
     - Android SDK Build-Tools 34.x.x
     - Android Emulator
     - Android SDK Platform-Tools
     - Google Play services
     - Wear OS System Image (for emulator)

## Step 3: Clone the Repository

```bash
# Navigate to your desired directory
cd ~/projects

# Clone the repository
git clone https://github.com/saifkhaki68-dev/Mi-Alert.git

# Enter the project directory
cd Mi-Alert
```

## Step 4: Configure Local Environment

### Create local.properties

1. In the project root directory, create `local.properties`
2. Add your Android SDK path:

```properties
# local.properties
sdk.dir=/path/to/Android/sdk
```

**Finding your SDK path:**

- **Windows**: `C:\Users\YourUsername\AppData\Local\Android\sdk`
- **macOS**: `~/Library/Android/sdk`
- **Linux**: `~/Android/sdk`

Alternatively, Android Studio shows the SDK path in:
**Settings/Preferences** → **Appearance & Behavior** → **System Settings** → **Android SDK**

## Step 5: Open Project in Android Studio

1. Open Android Studio
2. Click **File** → **Open**
3. Navigate to the cloned `Mi-Alert` directory
4. Click **Open**
5. Wait for Gradle sync to complete
6. If prompted, install recommended plugins

## Step 6: Set Up Emulator or Device

### Option A: Wear OS Emulator

1. In Android Studio, go to **Tools** → **Device Manager**
2. Click **Create Device**
3. Select **Wear OS** from the device list
4. Choose a recent device (e.g., "Pixel Watch")
5. Select **Android 13** or **Android 14** (API 33-34)
6. Configure RAM and storage as needed
7. Click **Finish**
8. Start the emulator by clicking the play icon

### Option B: Physical Samsung Galaxy Watch

1. **Enable Developer Mode** on the watch:
   - Settings → About → Tap "Build number" 7 times
2. **Enable ADB** (Android Debug Bridge):
   - Settings → Developer Options → Debug over Bluetooth
3. **Connect to computer**:
   - Via USB (if USB debugging is available on your model)
   - Via Bluetooth (requires Galaxy Wearable app on paired phone)
4. **Verify connection**:
   ```bash
   adb devices
   ```
   Your watch should appear in the list

## Step 7: Sync Gradle and Build

1. Android Studio should automatically sync Gradle
2. If not, click **File** → **Sync Now**
3. Wait for sync to complete
4. Check the **Build** console for errors

To manually build:

```bash
./gradlew clean build
```

## Step 8: Run the App

### From Android Studio

1. Select the target device:
   - Click the device selector dropdown (top toolbar)
   - Choose your emulator or connected watch
2. Click **Run** (green play button) or press **Shift + F10**
3. Wait for the app to build and deploy
4. The app should launch on your device

### From Command Line

```bash
# Install debug build
./gradlew installDebug

# Install and run
./gradlew runDebug
```

## Step 9: Verify Installation

1. The app icon should appear on your watch/emulator
2. App name: "MI-Alert"
3. Launch the app
4. Grant necessary permissions when prompted:
   - Body Sensors
   - Location (if used)
   - Notifications
5. You should see the main dashboard

## Step 10: Enable Development Features

### For Testing and Debugging

1. Enable **Logcat** to view app logs:
   - **View** → **Tool Windows** → **Logcat**
2. Set up **Debug Mode**:
   - Run the app with **Debug** (Shift + F9)
   - Set breakpoints in code
3. Use **Profiler** for performance analysis:
   - **View** → **Tool Windows** → **Profiler**

## Troubleshooting

### Common Issues

#### 1. Gradle Sync Fails

**Error**: `Failed to sync Gradle project`

**Solution**:
```bash
# Clear Gradle cache
rm -rf ~/.gradle

# Rebuild
./gradlew clean build --refresh-dependencies
```

#### 2. SDK Not Found

**Error**: `Android SDK location not found`

**Solution**:
- Check `local.properties` path is correct
- Use `echo $ANDROID_HOME` (macOS/Linux) to verify SDK path
- Re-run SDK Manager to install SDKs

#### 3. Device Not Detected

**Error**: `No devices found`

**Solution**:
```bash
# List devices
adb devices

# If device shows "offline", reconnect:
adb disconnect
adb connect <device-ip>:5555  # For network ADB

# Restart ADB daemon
adb kill-server
adb start-server
```

#### 4. Build Fails with Permission Error

**Error**: `Permission denied on AndroidManifest.xml`

**Solution**:
```bash
chmod -R 755 .gradle
./gradlew clean build
```

#### 5. Emulator Won't Start

**Error**: `HAXM/Hypervisor not installed`

**Solution**:
- **Windows**: Install Intel HAXM or use Android Emulator with different processor
- **macOS**: Install Hypervisor Framework dependencies
- **Linux**: Enable KVM support

#### 6. Out of Memory Error

**Error**: `java.lang.OutOfMemoryError: Java heap space`

**Solution**:
- Increase Gradle heap size in `gradle.properties`:
  ```properties
  org.gradle.jvmargs=-Xmx4096m
  ```
- Close other applications
- Increase RAM allocation to emulator

## Next Steps

1. Read [ARCHITECTURE.md](ARCHITECTURE.md) for system design
2. Check [API.md](API.md) for available APIs
3. Review [TESTING.md](TESTING.md) for testing procedures
4. Start with the example screens in `app/src/main/java/ui/screens/`
5. Explore the health monitoring service implementation

## Getting Help

- Check the project [Issues](https://github.com/saifkhaki68-dev/Mi-Alert/issues)
- Review [Android Developer Documentation](https://developer.android.com)
- Check [Wear OS Documentation](https://developer.android.com/wear)
- Consult [TensorFlow Lite Documentation](https://www.tensorflow.org/lite)

## Development Commands

```bash
# Clean build
./gradlew clean

# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Run tests
./gradlew test

# Generate coverage report
./gradlew testDebugUnitTestCoverage

# Format code
./gradlew ktlintFormat

# Check for issues
./gradlew lint
```

---

**Setup Complete!** You're ready to start developing MI-Alert. 🎉
