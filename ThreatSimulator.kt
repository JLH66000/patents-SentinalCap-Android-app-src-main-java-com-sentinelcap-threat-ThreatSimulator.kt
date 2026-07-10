package com.sentinelcap.threat

import com.sentinelcap.regional.RegionalThreatLoader
import kotlin.random.Random

class ThreatSimulator(
    private val threatClassifier: ThreatClassifier,
    private val regionalLoader: RegionalThreatLoader
) {

    fun simulateThreat(region: String): ThreatEvent? {
        val possibleThreats = regionalLoader.getThreatsForRegion(region)
        if (possibleThreats.isEmpty()) return null

        val detectedObject = possibleThreats.random()
        val direction = listOf("Front", "Left", "Right", "Behind", "Above").random()
        val isOverhead = direction == "Above"

        val category = threatClassifier.classifyThreat(
            detectedObject = detectedObject,
            direction = direction,
            isOverhead = isOverhead,
            region = region
        )

        return ThreatEvent(
            category = category,
            direction = direction,
            distance = Random.nextInt(5, 120),
            objectName = detectedObject
        )
    }
}

data class ThreatEvent(
    val category: ThreatCategory,
    val direction: String,
    val distance: Int,
    val objectName: String
)
