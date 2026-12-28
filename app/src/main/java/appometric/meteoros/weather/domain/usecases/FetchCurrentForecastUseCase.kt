package appometric.meteoros.weather.domain.usecases

import appometric.meteoros.weather.data.models.ForecastDto
import appometric.meteoros.weather.data.source.ForecastRepository
import javax.inject.Inject

class FetchCurrentForecastUseCase @Inject constructor(
    private val forecastRepository: ForecastRepository
) {

    suspend operator fun invoke(
        longitude: Double,
        latitude: Double
    ): ForecastDto = forecastRepository.fetchCurrentForecastByCoordinates(
        latitude = latitude,
        longitude = longitude,
    )
}