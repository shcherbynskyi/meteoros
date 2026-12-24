package appometric.meteoros.weather.presentation.compose

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import appometric.meteoros.weather.domain.entities.CityForecastDto
import appometric.meteoros.weather.presentation.ForecastViewModel

@Composable
fun ForecastRoute(
    viewModel: ForecastViewModel,
    onForecastClick: (CityForecastDto) -> Unit
) {
    val forecasts by viewModel.forecasts.observeAsState(emptyList())

    ForecastScreen(
        forecasts = forecasts,
        onForecastClick = onForecastClick,
        onAddForecast = viewModel::fetchForecastByCityName
    )
}