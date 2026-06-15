# MI-Alert Architecture

## Overview

MI-Alert follows a **Clean Architecture** pattern with clear separation of concerns:

```
┌─────────────────────────────────────────┐
│      Presentation Layer (UI)            │
│  (Compose Screens, ViewModels)          │
└────────────────┬────────────────────────┘
                 │
┌────────────────▼────────────────────────┐
│   Business Logic Layer (Use Cases)      │
│  (Heart Attack Detection, Analysis)     │
└────────────────┬────────────────────────┘
                 │
┌────────────────▼────────────────────────┐
│      Data Layer (Repositories)          │
│  (Sensors, Database, APIs)              │
└─────────────────────────────────────────┘
```

## Core Components

### 1. Presentation Layer

**Location**: `app/src/main/java/com/heartattackdetector/ui/`

- **MainActivity** - Entry point for the app
- **Screens** - Individual Compose screens
  - HomeScreen - Dashboard
  - DetailsScreen - Health details
  - SettingsScreen - App configuration
- **ViewModels** - State management for screens
- **Navigation** - Screen navigation logic

### 2. Business Logic Layer

**Location**: `app/src/main/java/com/heartattackdetector/detector/`

- **HeartAttackDetector** - Main detection algorithm
  - Real-time signal processing
  - ML model inference
  - Pattern recognition
- **HealthAnalyzer** - Analytics and trend analysis
- **AlertManager** - Alert generation and notification

### 3. Data Layer

**Location**: `app/src/main/java/com/heartattackdetector/data/`

- **Repositories** - Data abstraction
  - HealthDataRepository
  - SensorRepository
- **DataSources**
  - Remote (if needed)
  - Local (Room Database)
  - Sensors (Health Services API)
- **Models** - Data classes

### 4. Service Layer

**Location**: `app/src/main/java/com/heartattackdetector/service/`

- **HealthMonitoringService** - Background health monitoring
  - Continuous sensor reading
  - Periodic detection checks
  - Alert triggering

## Data Flow

```
Sensor Data
    ↓
Health Monitoring Service
    ↓
Health Data Repository
    ↓
Heart Attack Detector (ML Inference)
    ↓
Alert Manager
    ├─→ Local Notification
    ├─→ UI Update
    └─→ Database Storage
```

## Database Schema

### HealthData Table

```sql
CREATE TABLE health_data (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    timestamp LONG NOT NULL,
    heart_rate INTEGER,
    spO2 REAL,
    ecg_values TEXT,
    activity_level REAL,
    risk_score REAL,
    is_anomaly BOOLEAN,
    created_at LONG NOT NULL
);
```

### Alert Table

```sql
CREATE TABLE alerts (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    alert_type TEXT NOT NULL,
    severity INTEGER,
    message TEXT,
    health_data_id INTEGER FOREIGN KEY,
    created_at LONG NOT NULL,
    acknowledged BOOLEAN DEFAULT FALSE
);
```

## Service Integration

### Foreground Service

The `HealthMonitoringService` runs as a foreground service to ensure continuous health monitoring:

1. Requests foreground service permission
2. Shows persistent notification
3. Reads sensor data at configurable intervals
4. Triggers detection algorithm
5. Manages battery optimization

## Machine Learning Pipeline

### Model Input
- Heart rate variability (HRV)
- ECG features (if available)
- Blood oxygen trends
- Activity context
- Temporal patterns

### Model Output
- Risk score (0-100)
- Confidence level
- Anomaly flags
- Recommended actions

### Processing
1. Normalize sensor inputs
2. Extract features
3. Run TensorFlow Lite inference
4. Post-process results
5. Apply confidence thresholds

## State Management

Using **ViewModel** with **LiveData**:

```kotlin
class HealthViewModel : ViewModel() {
    private val _healthState = MutableLiveData<HealthState>()
    val healthState: LiveData<HealthState> = _healthState
    
    // Collect sensor data
    // Update UI state
    // Handle alerts
}
```

## Error Handling

1. **Sensor Unavailable** - Graceful degradation
2. **Network Issues** - Queue for retry
3. **ML Inference Error** - Fallback to rule-based detection
4. **Database Error** - In-memory fallback
5. **Permission Denied** - Request permissions or disable feature

## Thread Safety

- **Main Thread** - UI updates only
- **Background Thread** - Sensor reading and ML inference
- **IO Thread** - Database operations
- **Coroutines** - Async/await pattern

## Dependency Injection

Using constructor injection and factory patterns:

```kotlin
class HealthMonitoringService(
    private val healthDataRepository: HealthDataRepository,
    private val detectionEngine: HeartAttackDetector,
    private val alertManager: AlertManager
) : Service()
```

## Testing Strategy

### Unit Tests
- Algorithm logic
- Data transformation
- Alert triggering

### Integration Tests
- Service-Repository interaction
- Database operations
- ML model inference

### UI Tests
- Screen rendering
- User interactions
- Navigation

## Performance Considerations

1. **Battery Life** - Event-driven processing
2. **Memory** - Efficient data structures
3. **CPU** - Optimized ML inference
4. **Storage** - Periodic cleanup of old data
5. **Network** - Minimal cloud communication

## Security

1. **Data Encryption** - AES-256 for sensitive data
2. **Permission Management** - Runtime permissions
3. **Secure Storage** - EncryptedSharedPreferences
4. **API Security** - HTTPS only
5. **Code Obfuscation** - ProGuard/R8

## Future Enhancements

1. Multi-device synchronization
2. Cloud backup (optional)
3. Integration with health platforms
4. Advanced analytics
5. Wearable device ecosystem integration
