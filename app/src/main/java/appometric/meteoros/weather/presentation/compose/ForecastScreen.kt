package appometric.meteoros.weather.presentation.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import appometric.meteoros.ui.theme.MeteorosTheme
import appometric.meteoros.weather.domain.entities.Forecast
import appometric.meteoros.weather.presentation.compose.preview.previewForecastUiModelList
import appometric.meteoros.weather.presentation.models.ForecastUiModel

@Composable
fun ForecastScreen(
    forecasts: List<ForecastUiModel>,
    onForecastClick: (ForecastUiModel) -> Unit,
    onAddForecast: (String) -> Unit
) {

    var showAddDialog by remember {
        mutableStateOf(false)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(8.dp)
        ) {
            items(
                items = forecasts,
                key = { it.cityId }
            ) { forecast ->
                ForecastItem(
                    forecast = forecast,
                    onClick = {
                        onForecastClick(forecast)
                    }
                )
            }
        }

        FloatingActionButton(
            onClick = {
                showAddDialog = true
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(28.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add forecast"
            )
        }
    }

    if (showAddDialog) {
        AddForecastDialog(
            onDismiss = {
                showAddDialog = false
            },
            onConfirm = { cityName ->
                onAddForecast(cityName)
                showAddDialog = false
            }
        )
    }
}

@PreviewLightDark
@Composable
fun ForecastScreenPreview() {
    MeteorosTheme {
        ForecastScreen(
            forecasts = previewForecastUiModelList,
            onForecastClick = {},
            onAddForecast = {}
        )
    }
}