package appometric.meteoros.weather.presentation.compose

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import appometric.meteoros.weather.presentation.ForecastViewModel

@Composable
fun ForecastDetailRoute(
    viewModel: ForecastViewModel,
    cityId: Int?,
) {
    val forecasts by viewModel.forecasts.observeAsState(emptyList())
    val forecast = forecasts.firstOrNull {
        it.cityId == cityId
    }

    if (forecast != null) {
        ForecastDetailScreen(forecast = forecast)
    } else {
        // Just a sanity check, although I assume it is impossible to click on non-existing item
        TODO("Handle missing forecast for Forecast Detail Screen")
    }
}