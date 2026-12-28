package appometric.meteoros.weather.data.source

import appometric.meteoros.weather.data.models.ForecastDto
import appometric.meteoros.weather.data.models.LocationDto
import appometric.meteoros.weather.data.models.HourlyForecastDto
import appometric.meteoros.weather.data.source.remote.GeocodingApi
import appometric.meteoros.weather.data.source.remote.WeatherApi
import javax.inject.Inject

class ForecastRepository @Inject constructor(
    private val weatherApi: WeatherApi,
    private val geocodingApi: GeocodingApi,
) {

    suspend fun fetchGeoByCityName(
        cityName: String,
    ): List<LocationDto> = geocodingApi.fetchGeoByCityName(
        cityName = cityName,
    )

    suspend fun fetchCurrentForecastByCoordinates(
        longitude: Double,
        latitude: Double,
    ): ForecastDto = weatherApi.fetchCurrentForecastByCoordinates(
        latitude = latitude,
        longitude = longitude,
    )

    suspend fun fetchPartedForecastByCoordinates(
        longitude: Double,
        latitude: Double,
    ): HourlyForecastDto = weatherApi.fetchPartedForecastByCoordinates(
        latitude = latitude,
        longitude = longitude,
    )
}