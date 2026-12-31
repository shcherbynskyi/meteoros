package appometric.meteoros.weather.presentation.compose

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import appometric.meteoros.weather.domain.entities.Forecast
import appometric.meteoros.weather.presentation.ForecastViewModel
import appometric.meteoros.weather.presentation.models.ForecastUiModel

@Composable
fun ForecastRoute(
    viewModel: ForecastViewModel,
    onForecastClick: (ForecastUiModel) -> Unit
) {
    val forecasts by viewModel.forecasts.observeAsState(emptyList())

    ForecastScreen(
        forecasts = forecasts,
        onForecastClick = onForecastClick,
        onAddForecast = viewModel::fetchForecastByCityName
    )
}