package appometric.meteoros.weather.presentation.models

import appometric.meteoros.weather.data.models.ForecastApiResponse
import kotlin.math.roundToInt

/**
 * UI Model
 */
data class HourlyForecastUiModel(
    val time: Long,
    val temperature: Int,
    val weather: String,
)

fun ForecastApiResponse.toHourlyForecastUiModel(): HourlyForecastUiModel = HourlyForecastUiModel(
    time = this.timestamp.toLong(),
    temperature = this.main?.temp?.roundToInt() ?: 0,
    weather = this.weather?.firstOrNull()?.description ?: "",
)