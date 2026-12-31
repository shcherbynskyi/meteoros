package appometric.meteoros.weather.presentation.compose.preview

import appometric.meteoros.weather.domain.entities.Forecast
import appometric.meteoros.weather.presentation.models.ForecastUiModel
import kotlin.random.Random

internal val previewForecastUiModel = ForecastUiModel(
    cityId = 696050,
    cityName = "Kyiv",
    sunriseTime = "08:21",
    sunsetTime = "16:07",
    temperature = "5",
    temperatureMin = "0",
    temperatureMax = "7",
    temperatureFeelsLike = "3",
    weatherCondition = "overcast clouds",
)

internal val testRandForecast = Forecast(
    cityId = Random.nextInt(),
    name = "Kyiv",
    fetchTimestamp = "1798018701",
    longitude = 30.5241361,
    latitude = 50.4500336,
    countryCode = "UA",
    sunrise = 1798005409,
    sunset = 1798034206,
    tempCurrent = 5,
    tempFeelsLike = 1,
    tempMin = 5,
    tempMax = 5,
    pressure = 1020,
    humidity = 83,
    weatherTitle = "Clouds",
    weatherDescription = "overcast clouds",
    weatherIcon = "04 d",
    windSpeed = 4,
    windDegree = 155,
    partedForecast = listOf(),
)

internal val previewForecastUiModelList = listOf(
    ForecastUiModel(
        cityId = Random.nextInt(),
        cityName = "Kyiv",
        sunriseTime = "07:11",
        sunsetTime = "19:15",
        temperature = "17",
        temperatureMin = "11",
        temperatureMax = "17",
        temperatureFeelsLike = "15",
        weatherCondition = "overcast clouds",
    ),
    ForecastUiModel(
        cityId = Random.nextInt(),
        cityName = "Lviv",
        sunriseTime = "07:13",
        sunsetTime = "19:17",
        temperature = "16",
        temperatureMin = "13",
        temperatureMax = "19",
        temperatureFeelsLike = "20",
        weatherCondition = "overcast clouds",
    ),
    ForecastUiModel(
        cityId = Random.nextInt(),
        cityName = "Mykolaiv",
        sunriseTime = "07:12",
        sunsetTime = "19:16",
        temperature = "19",
        temperatureMin = "15",
        temperatureMax = "20",
        temperatureFeelsLike = "21",
        weatherCondition = "overcast clouds",
    ),

)