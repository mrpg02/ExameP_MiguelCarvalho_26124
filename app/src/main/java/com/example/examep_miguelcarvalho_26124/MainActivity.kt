package com.example.examep_miguelcarvalho_26124

import com.example.examep_miguelcarvalho_26124.ui.theme.ExameP_MiguelCarvalho_26124Theme

Kotlin
package com.example.examep_nome_numero
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.examep_miguelcarvalho_26124..ui.theme.ExamePNomeNumeroTheme
class MainActivity : androidx.activity.ComponentActivity() {
    private val viewModel: AirQualityViewModel by viewModels()
    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExameP_MiguelCarvalho_26124Theme() {
                AirQualityApp(viewModel)
            }
        }
    }
}
@Composable
fun AirQualityApp(viewModel: AirQualityViewModel) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize().padding(top = 24.dp)) {
            Text(
                text = "Qualidade do ar",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp
                )
                        Text(
                        text = "ODS 11 — Cidades e Comunidades Sustentáveis",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                _root_ide_package_.androidx.compose.foundation.lazy.LazyListScope.items(
                    cities,
                    key = { it.name }) { city ->
                    CityCard(
                        city = city,
                        isExpanded = viewModel.selectedCity == city,
                        uiState = viewModel.State,
                        onClick = { viewModel.onCityClick(city) }
                    )
                }
            }
        }
    }
}
@Composable
fun CityCard(
    city: City,
    isExpanded: Boolean,
    uiState: AirQualityState,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = city.name,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Latitude: ${city.latitude} | Longitude: ${city.longitude
                        style = MaterialTheme.typography.bodySmall
                    )
                    if (isExpanded) {
                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider()
                        Spacer(modifier = Modifier.height(12.dp))
                        when (uiState) {
                            AirQualityState.Idle -> {
                                Text("Seleciona uma cidade para consultar os dados.")
                            }
                            AirQualityState.Loading -> {
                                CircularProgressIndicator()
                            }
                            is AirQualityState.Success -> {
                                if (State.city == city) {
                                    AirQualityDetails(State.data)
                                }
                            }
                            is AirQualityState.Error -> {
                                Text(
                                    text = "Erro: ${State.message}",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }
        }
    }
    @Composable
    fun AirQualityDetails(data: CurrentAirQuality) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("Índice Europeu de Qualidade do Ar: ${data.europeanAqi ?: "—"}")
            Text("PM10: ${data.pm10 ?: "—"} μg/m³")
            Text("PM2.5: ${data.pm25 ?: "—"} μg/m³")
            Text("Dióxido de azoto (NO₂): ${data.nitrogenDioxide ?: "—"} μg/m³")
        }
    }
