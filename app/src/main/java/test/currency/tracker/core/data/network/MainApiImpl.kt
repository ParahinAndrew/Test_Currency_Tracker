package test.currency.tracker.core.data.network

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import test.currency.tracker.core.data.network.dto.LatestRatesResponse
import javax.inject.Inject

class MainApiImpl @Inject constructor(
    private val client: HttpClient
): MainApi {

    companion object {
        private const val BASE_URL =
            "https://api.apilayer.com/exchangerates_data"

    }


    override suspend fun getLatestRates(
        base: String,
        symbols: String?
    ): LatestRatesResponse =
        client.get("$BASE_URL/latest") {


            parameter("base", base)
            symbols?.let {
                parameter("symbols", it)
            }

        }.body()



}