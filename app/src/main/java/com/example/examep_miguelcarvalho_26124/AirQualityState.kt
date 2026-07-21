package com.example.examep_miguelcarvalho_26124

sealed interface AirQualityState {
    data object Idle : AirQualityState
    data object Loading : AirQualityState
    data class Success(
        val city: City,
        val data: CurrentAirQuality
    ) : AirQualityState
    data class Error(val message: String) : AirQualityState
}