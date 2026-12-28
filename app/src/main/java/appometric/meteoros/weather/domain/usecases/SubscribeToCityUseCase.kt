package appometric.meteoros.weather.domain.usecases

import appometric.meteoros.weather.data.models.ForecastDto
import appometric.meteoros.weather.data.models.LocationDto
import appometric.meteoros.weather.domain.entities.Forecast
import appometric.meteoros.weather.domain.entities.HourlyForecast
import appometric.meteoros.weather.domain.entities.Location
import timber.log.Timber
import javax.inject.Inject
import kotlin.math.roundToInt

class SubscribeToCityUseCase @Inject constructor(
    private val fetchGeoUseCase: FetchGeoUseCase,
    private val fetchCurrentForecastUseCase: FetchCurrentForecastUseCase,
    private val fetchHourlyForecastUseCase: FetchHourlyForecastUseCase,
) {

    suspend operator fun invoke(cityName: String): Forecast {

        // fetch the city's location if it exists
        val cityGeo: Location = fetchGeoUseCase(
            cityName = cityName,
        )

        // fetch current forecast for the city
        val cityForecast: ForecastDto = fetchCurrentForecastUseCase(
            longitude = cityGeo.longitude,
            latitude = cityGeo.latitude,
        )

        val cityHourlyForecastList: List<HourlyForecast> = fetchHourlyForecastUseCase(
            longitude = cityGeo.longitude,
            latitude = cityGeo.latitude,
        )

        // map LocationApiResponse and ForecastApiResponse to CityForecastDto
        return Forecast(
            cityId = cityForecast.cityId,
            name = cityGeo.name,
            fetchTimestamp = cityForecast.timestamp.toString(),
            longitude = cityForecast.coordinates?.longitude ?: 0.0,
            latitude = cityForecast.coordinates?.latitude ?: 0.0,
            countryCode = cityForecast.sysInfo?.country ?: "",
            sunrise = cityForecast.sysInfo?.sunrise.toString(),
            sunset = cityForecast.sysInfo?.sunset.toString(),
            tempCurrent = cityForecast.main?.temp?.roundToInt() ?: 0,
            tempFeelsLike = cityForecast.main?.feelsLike?.roundToInt() ?: 0,
            tempMin = cityForecast.main?.tempMin?.roundToInt() ?: 0,
            tempMax = cityForecast.main?.tempMax?.roundToInt() ?: 0,
            pressure = cityForecast.main?.pressure?.roundToInt() ?: 0,
            humidity = cityForecast.main?.humidity?.roundToInt() ?: 0,
            weatherTitle = cityForecast.weather?.firstOrNull()?.main ?: "",
            weatherDescription = cityForecast.weather?.firstOrNull()?.description ?: "",
            weatherIcon = cityForecast.weather?.firstOrNull()?.icon ?: "",
            windSpeed = cityForecast.wind?.speed?.roundToInt() ?: 0,
            windDegree = cityForecast.wind?.degree?.roundToInt() ?: 0,
            partedForecast = cityHourlyForecastList,
        )
    }
}