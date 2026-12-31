package appometric.meteoros.weather.domain.usecases

import appometric.meteoros.weather.data.models.HourlyForecastDto
import appometric.meteoros.weather.data.source.ForecastRepository
import appometric.meteoros.weather.domain.entities.HourlyForecast
import appometric.meteoros.weather.domain.entities.toHourlyForecastList
import javax.inject.Inject

class FetchHourlyForecastUseCase @Inject constructor(
    private val forecastRepository: ForecastRepository,
) {

    suspend operator fun invoke(
        longitude: Double,
        latitude: Double,
    ): List<HourlyForecast> = forecastRepository.fetchPartedForecastByCoordinates(
        latitude = latitude,
        longitude = longitude,
    ).toHourlyForecastList()
}