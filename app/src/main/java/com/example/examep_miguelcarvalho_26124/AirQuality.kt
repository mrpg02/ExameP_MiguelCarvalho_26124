package com.example.examep_miguelcarvalho_26124

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.SerialName
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

data class AirQualityResponse(
    val current: CurrentAirQuality?
)
data class CurrentAirQuality(
    @SerialName("european_aqi")
    val europeanAqi: Int?,
    @SerialName("pm10")
    val pm10: Double?,
    @SerialName("pm2_5")
    val pm25: Double?,
    @SerialName("nitrogen_dioxide")
    val nitrogenDioxide: Double?
)
interface AirQualityApi {

    @GET("v1/air-quality")
    suspend fun getAirQuality(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String =
            "european_aqi,pm10,pm2_5,nitrogen_dioxide"
    ): AirQualityResponse
}
object RetrofitInstance {
    val api: AirQualityApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://air-quality-api.open-meteo.com/" )
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AirQualityApi::class.java)
    }
}


