# Preserve TensorFlow Lite classes
-keep class org.tensorflow.** { *; }
-dontwarn org.tensorflow.**

# Preserve Room Database classes
-keep class androidx.room.** { *; }
-dontwarn androidx.room.**

# Preserve Health Services API
-keep class androidx.health.** { *; }
-dontwarn androidx.health.**

# Preserve Coroutines
-keep class kotlinx.coroutines.** { *; }
-dontwarn kotlinx.coroutines.**

# Preserve Work Manager
-keep class androidx.work.** { *; }
-dontwarn androidx.work.**

# Keep our app code
-keep class com.heartattackdetector.** { *; }
-keep class com.heartattackdetector.common.** { *; }

# Keep enums
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}
