package test.currency.tracker.core.data.network

import test.currency.tracker.core.data.network.dto.LatestRatesResponse

interface MainApi {

    suspend fun getLatestRates(
        base: String,
        symbols: String? = null
    ): LatestRatesResponse


}