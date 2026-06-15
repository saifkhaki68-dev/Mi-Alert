# MI-Alert 🫀

**A Wear OS Samsung Watch Application for Silent Heart Attack Detection**

MI-Alert is a cutting-edge health monitoring application designed to detect silent heart attacks (myocardial infarctions) using advanced sensor analysis and machine learning. The app continuously monitors heart rate patterns and other vital signs on your Samsung Galaxy Watch to provide early warnings of potential cardiac events.

## Features

- 🫀 **Real-time Heart Rate Monitoring** - Continuous health data tracking using Wear OS sensors
- 🚨 **Silent Heart Attack Detection** - AI-powered algorithm to identify abnormal cardiac patterns
- 📊 **Health Analytics** - Detailed health metrics and trends
- 🔔 **Emergency Alerts** - Immediate notifications when anomalies are detected
- 📱 **Companion App** - Sync data with Android phone for detailed insights
- 🔒 **Privacy First** - On-device processing, minimal cloud dependency
- ⚡ **Battery Optimized** - Efficient background monitoring

## Project Structure

```
Mi-Alert/
├── app/                          # Main Wear OS application
│   ├── src/
│   │   ├── main/
│   │   │   ├── AndroidManifest.xml
│   │   │   ├── java/
│   │   │   │   └── com/heartattackdetector/
│   │   │   │       ├── MainActivity.kt
│   │   │   │       ├── service/
│   │   │   │       │   └── HealthMonitoringService.kt
│   │   │   │       ├── detector/
│   │   │   │       │   └── HeartAttackDetector.kt
│   │   │   │       ├── model/
│   │   │   │       │   └── HealthData.kt
│   │   │   │       └── ui/
│   │   │   │           └── screens/
│   │   │   └── res/
│   │   │       ├── layout/
│   │   │       ├── values/
│   │   │       └── drawable/
│   │   └── test/
│   └── build.gradle.kts
├── common/                       # Shared utilities
│   ├── src/
│   │   ├── main/
│   │   │   └── java/
│   │   │       └── com/heartattackdetector/common/
│   │   │           ├── utils/
│   │   │           │   ├── Constants.kt
│   │   │           │   └── Logger.kt
│   │   │           └── models/
│   │   │               └── SharedModels.kt
│   │   └── test/
│   └── build.gradle.kts
├── ml/                           # Machine Learning models
│   ├── models/
│   │   └── heart_attack_detector.tflite
│   └── README.md
├── docs/                         # Documentation
│   ├── ARCHITECTURE.md
│   ├── SETUP.md
│   ├── API.md
│   └── TESTING.md
├── build.gradle.kts              # Root build configuration
├── settings.gradle.kts
├── local.properties              # Local SDK path (not committed)
└── README.md                     # This file
```

## Tech Stack

- **Language**: Kotlin
- **Platform**: Wear OS 3.0+
- **UI Framework**: Jetpack Compose for Wear
- **Health API**: Wear OS Health Services API
- **Machine Learning**: TensorFlow Lite
- **Background Processing**: Kotlin Coroutines + WorkManager
- **Data Storage**: Room Database
- **Build System**: Gradle with Kotlin DSL

## Requirements

- Android Studio 2023.1 or later
- Wear OS SDK 33 (Android 13) or later
- Samsung Galaxy Watch 4 or newer (recommended)
- Kotlin 1.9+
- Java 11+

## Getting Started

### Prerequisites

1. **Android Studio** - Download from [developer.android.com](https://developer.android.com/studio)
2. **Wear OS Emulator or Device** - Set up a testing environment
3. **Git** - Version control

### Setup Instructions

1. **Clone the repository**
   ```bash
   git clone https://github.com/saifkhaki68-dev/Mi-Alert.git
   cd Mi-Alert
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned Mi-Alert directory

3. **Configure SDK Path**
   - Create/update `local.properties` with your Android SDK path:
     ```
     sdk.dir=/path/to/android/sdk
     ```

4. **Build the Project**
   ```bash
   ./gradlew clean build
   ```

5. **Run on Device/Emulator**
   ```bash
   ./gradlew installDebug
   ```

## Usage

### Basic Workflow

1. **Install the App** - Deploy MI-Alert to your Samsung Galaxy Watch
2. **Start Monitoring** - Launch the app and begin health monitoring
3. **Receive Alerts** - Get notified of any cardiac anomalies detected
4. **View Analytics** - Check historical health data in the app

## Architecture

The application follows a clean architecture pattern:

- **Presentation Layer** - Compose UI for Wear OS
- **Business Logic Layer** - Health detection and analysis
- **Data Layer** - Sensor data collection and storage

See [ARCHITECTURE.md](docs/ARCHITECTURE.md) for detailed information.

## Health Monitoring

### Sensors Used
- Heart Rate Sensor
- ECG (Electrocardiogram) - if available
- Blood Oxygen Level (SpO2)
- Accelerometer (for activity context)

### Detection Algorithm
- Real-time signal processing
- TensorFlow Lite ML model
- Pattern recognition for abnormalities
- Contextual analysis (activity, stress, etc.)

## Privacy & Security

- ✅ All health data processed on-device
- ✅ No personal data sent without consent
- ✅ HIPAA compliance considerations
- ✅ Encryption for stored health records
- ✅ User control over data sharing

## Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

### Code Style
- Follow Kotlin conventions
- Use meaningful variable names
- Add comments for complex logic
- Write unit tests for new features

## Testing

```bash
# Run all tests
./gradlew test

# Run Android tests
./gradlew connectedAndroidTest

# Generate coverage report
./gradlew testDebugUnitTestCoverage
```

## Roadmap

- [x] Initial project setup
- [ ] Heart rate sensor integration
- [ ] ML model implementation
- [ ] Basic alert system
- [ ] Companion Android app
- [ ] Cloud sync (optional)
- [ ] Advanced analytics dashboard
- [ ] Integration with emergency services

## Known Limitations

- Requires continuous Wear OS app permission
- Battery consumption varies with monitoring frequency
- Accuracy depends on proper watch fit
- Not a medical device - for informational purposes only

## Disclaimer

⚠️ **Important**: MI-Alert is a research/educational application and should **NOT** be used as a substitute for professional medical advice, diagnosis, or treatment. Always consult with qualified healthcare professionals.

## Support

For issues, questions, or suggestions:
- Open an [Issue](https://github.com/saifkhaki68-dev/Mi-Alert/issues)
- Check existing discussions
- Review documentation in `/docs`

## License

This project is open source and available under the [MIT License](LICENSE).

## Authors

- **Saif Khaki** - Initial development - [GitHub Profile](https://github.com/saifkhaki68-dev)

## Acknowledgments

- Google Wear OS & Health Services documentation
- TensorFlow Lite for on-device ML
- Android Development Community
- Medical research on cardiac monitoring

---

**Last Updated**: June 2026

**Stay Healthy! ❤️**
