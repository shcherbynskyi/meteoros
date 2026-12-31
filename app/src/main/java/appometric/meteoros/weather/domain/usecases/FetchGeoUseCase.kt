package appometric.meteoros.weather.domain.usecases

import appometric.meteoros.weather.data.source.ForecastRepository
import appometric.meteoros.weather.domain.entities.Location
import appometric.meteoros.weather.domain.entities.mapToLocation
import javax.inject.Inject

class FetchGeoUseCase @Inject constructor(
    private val forecastRepository: ForecastRepository
) {

    suspend operator fun invoke(cityName: String): Location = forecastRepository
        .fetchGeoByCityName(cityName).firstOrNull()?.mapToLocation()
        ?: throw Exception("No geo data for $cityName")
}