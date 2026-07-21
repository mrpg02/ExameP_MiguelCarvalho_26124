package com.example.examep_miguelcarvalho_26124


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
class AirQualityViewModel : ViewModel() {
    private val repository = AirQualityRepository()
    var selectedCity by mutableStateOf<City?>(null)
        private set
    var State by mutableStateOf<AirQualityState>(AirQualityState.Idle)
        private set
    fun onCityClick(city: City
    {
        if (selectedCity == city) {
            selectedCity = null
            State = AirQualityState.Idle
            return
        }
        selectedCity = city
        loadAirQuality(city)
    }
    private fun loadAirQuality(city: City) {
        viewModelScope.launch {
            State = AirQualityState.Loading
            State = try {
                val current = repository.getAirQuality(city).current
                if (current == null) {
                    AirQualityState.Error("Sem dados atuais para esta cidade.
                } else {
                    AirQualityState.Success(city, current)
                }
            } catch (exception: Exception) {
                AirQualityState.Error(
                    exception.message ?: "Não foi possível obter a qualidade do ar
                )
            }
        }
    }
}