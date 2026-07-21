package com.example.examep_miguelcarvalho_26124

class AirQualityRepository(
    private val api: AirQualityApi = RetrofitInstance.api
) {
    suspend fun getAirQuality(city: City): AirQualityResponse {
        return api.getAirQuality(
            latitude = city.latitude,
            longitude = city.longitude
        )
    }
}