package com.heartattackdetector.detector

import timber.log.Timber

/**
 * Main detector class for identifying potential silent heart attacks
 * using ML inference and pattern analysis.
 */
class HeartAttackDetector {

    companion object {
        private const val RISK_THRESHOLD = 0.7f
        private const val CONFIDENCE_THRESHOLD = 0.8f
    }

    /**
     * Analyze heart rate and ECG data to detect anomalies.
     * 
     * @param heartRateData Array of heart rate readings
     * @param ecgData ECG signal data (if available)
     * @param bloodOxygenLevel SpO2 percentage
     * @return DetectionResult containing risk score and anomalies
     */
    fun analyzeHeartData(
        heartRateData: List<Int>,
        ecgData: List<Float>? = null,
        bloodOxygenLevel: Float? = null
    ): DetectionResult {
        try {
            // Validate input
            if (heartRateData.isEmpty()) {
                Timber.w("No heart rate data available")
                return DetectionResult.empty()
            }
            
            // Extract features from data
            val features = extractFeatures(heartRateData, ecgData, bloodOxygenLevel)
            
            // Run ML inference
            val riskScore = inferRiskScore(features)
            
            // Perform pattern analysis
            val anomalies = detectAnomalies(heartRateData, ecgData)
            
            // Generate result
            return DetectionResult(
                riskScore = riskScore,
                confidence = calculateConfidence(features),
                anomalies = anomalies,
                isAnomalousPattern = riskScore > RISK_THRESHOLD,
                recommendation = generateRecommendation(riskScore, anomalies)
            )
            
        } catch (e: Exception) {
            Timber.e(e, "Error during heart attack detection")
            return DetectionResult.error(e.message ?: "Unknown error")
        }
    }

    private fun extractFeatures(
        heartRateData: List<Int>,
        ecgData: List<Float>?,
        bloodOxygenLevel: Float?
    ): FeatureVector {
        // Calculate heart rate variability
        val hrv = calculateHRV(heartRateData)
        
        // Calculate mean heart rate
        val meanHR = heartRateData.average().toFloat()
        
        // Calculate heart rate trend
        val hrTrend = calculateTrend(heartRateData)
        
        // Extract ECG features
        val ecgFeatures = if (ecgData != null) {
            extractECGFeatures(ecgData)
        } else {
            ECGFeatures.default()
        }
        
        return FeatureVector(
            heartRateVariability = hrv,
            meanHeartRate = meanHR,
            heartRateTrend = hrTrend,
            bloodOxygenLevel = bloodOxygenLevel ?: 95f,
            ecgFeatures = ecgFeatures
        )
    }

    private fun calculateHRV(heartRateData: List<Int>): Float {
        if (heartRateData.size < 2) return 0f
        
        // Calculate differences between consecutive readings
        val differences = heartRateData.zipWithNext { a, b -> kotlin.math.abs(a - b) }
        
        // Return standard deviation as HRV
        val mean = differences.average()
        val variance = differences.map { (it - mean) * (it - mean) }.average()
        return kotlin.math.sqrt(variance).toFloat()
    }

    private fun calculateTrend(heartRateData: List<Int>): Float {
        if (heartRateData.size < 2) return 0f
        return (heartRateData.last() - heartRateData.first()).toFloat() / heartRateData.size
    }

    private fun extractECGFeatures(ecgData: List<Float>): ECGFeatures {
        // TODO: Implement QRS detection, PR interval, ST segment analysis
        return ECGFeatures.default()
    }

    private fun inferRiskScore(features: FeatureVector): Float {
        // TODO: Load TensorFlow Lite model and run inference
        // Placeholder implementation:
        return when {
            features.heartRateVariability < 20 && features.meanHeartRate > 100 -> 0.8f
            features.bloodOxygenLevel < 90 -> 0.7f
            features.heartRateTrend > 5f -> 0.6f
            else -> 0.3f
        }
    }

    private fun detectAnomalies(
        heartRateData: List<Int>,
        ecgData: List<Float>?
    ): List<Anomaly> {
        val anomalies = mutableListOf<Anomaly>()
        
        // Detect sustained high heart rate
        if (heartRateData.average() > 100) {
            anomalies.add(Anomaly("Tachycardia", "Heart rate consistently above 100 BPM"))
        }
        
        // Detect abnormal heart rate variability
        val hrv = calculateHRV(heartRateData)
        if (hrv < 20) {
            anomalies.add(Anomaly("Low HRV", "Reduced heart rate variability detected"))
        }
        
        // TODO: Add more anomaly detection patterns
        
        return anomalies
    }

    private fun calculateConfidence(features: FeatureVector): Float {
        // Confidence based on data completeness and quality
        var confidence = 0.7f
        if (features.ecgFeatures.isValid()) confidence += 0.2f
        if (features.bloodOxygenLevel > 0) confidence += 0.1f
        return minOf(confidence, 1.0f)
    }

    private fun generateRecommendation(riskScore: Float, anomalies: List<Anomaly>): String {
        return when {
            riskScore > 0.8f -> "⚠️ High risk detected. Seek immediate medical attention."
            riskScore > 0.6f -> "⚠️ Moderate risk detected. Consider consulting a healthcare professional."
            anomalies.isNotEmpty() -> "ℹ️ Some anomalies detected. Monitor closely."
            else -> "✓ Heart rate appears normal."
        }
    }
}

data class FeatureVector(
    val heartRateVariability: Float,
    val meanHeartRate: Float,
    val heartRateTrend: Float,
    val bloodOxygenLevel: Float,
    val ecgFeatures: ECGFeatures
)

data class ECGFeatures(
    val qrsWidth: Float = 0f,
    val prInterval: Float = 0f,
    val stSegmentLevel: Float = 0f,
    val tWaveAmplitude: Float = 0f
) {
    fun isValid(): Boolean = qrsWidth > 0 && prInterval > 0
    
    companion object {
        fun default() = ECGFeatures()
    }
}

data class Anomaly(
    val type: String,
    val description: String
)

data class DetectionResult(
    val riskScore: Float = 0f,
    val confidence: Float = 0f,
    val anomalies: List<Anomaly> = emptyList(),
    val isAnomalousPattern: Boolean = false,
    val recommendation: String = "",
    val error: String? = null,
    val isError: Boolean = false
) {
    companion object {
        fun empty() = DetectionResult()
        fun error(message: String) = DetectionResult(
            error = message,
            isError = true
        )
    }
}
