package appometric.meteoros.weather.domain.entities

import appometric.meteoros.weather.data.models.ForecastDto
import appometric.meteoros.weather.data.models.HourlyForecastDto
import kotlin.math.roundToInt

//@Parcelize
data class HourlyForecast(
    val cityId: Int,
    val time: Int,
    val temperature: Int,
    val weatherCondition: String?,
)

fun ForecastDto.toHourlyForecast(): HourlyForecast = HourlyForecast(
    cityId = cityId,
    time = timestamp,
    temperature = this.main?.temp?.roundToInt() ?: 0,
    weatherCondition = this.weather?.get(0)?.description,
)

fun HourlyForecastDto.toHourlyForecastList(): List<HourlyForecast> {
    val forecastList: MutableList<HourlyForecast> = mutableListOf()

    partedForecastForFiveDays.forEach {
        forecastList.add(it.toHourlyForecast())
    }

    return forecastList
}