package appometric.meteoros.weather.presentation.models

import appometric.meteoros.weather.data.models.ForecastDto
import appometric.meteoros.weather.domain.entities.HourlyForecast
import kotlin.math.roundToInt

/**
 * UI Model
 */
data class HourlyForecastUiModel(
    val time: Long,
    val temperature: Int,
    val weather: String,
)

fun HourlyForecast.toHourlyForecastUiModel(): HourlyForecastUiModel = HourlyForecastUiModel(
    time = this.time.toLong(),
    temperature = this.temperature,
    weather = this.weatherCondition ?: "",
)