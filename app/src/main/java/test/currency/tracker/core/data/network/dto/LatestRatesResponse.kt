package test.currency.tracker.core.data.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class LatestRatesResponse(
    val success: Boolean,
    val base: String,
    val date: String,
    val rates: Map<String, Double>
)
