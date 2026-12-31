package appometric.meteoros.weather.presentation.models

import appometric.meteoros.utils.toFormattedDate
import appometric.meteoros.weather.domain.entities.Forecast

data class ForecastUiModel(
    val cityId: Int,
    val cityName: String,
    val sunriseTime: String,
    val sunsetTime: String,
    val temperature: String,
    val temperatureMin: String,
    val temperatureMax: String,
    val temperatureFeelsLike: String,
    val weatherCondition: String,
)

fun Forecast.toForecastUiModel(): ForecastUiModel = ForecastUiModel(
    cityId = this.cityId,
    cityName = this.name ?: "",
    sunriseTime = this.sunrise?.toFormattedDate() ?: "N/A",
    sunsetTime = this.sunset?.toFormattedDate() ?: "N/A",
    temperature = "${this.tempCurrent}°",
    temperatureMin = "${this.tempMin}°",
    temperatureMax = "${this.tempMax}°",
    temperatureFeelsLike = "${this.tempFeelsLike}°",
    weatherCondition = this.weatherDescription,
)