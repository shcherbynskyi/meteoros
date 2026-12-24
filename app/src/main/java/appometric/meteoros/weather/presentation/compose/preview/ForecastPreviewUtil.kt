package appometric.meteoros.weather.presentation.compose.preview

import appometric.meteoros.weather.data.models.ForecastApiResponse
import appometric.meteoros.weather.data.models.Main
import appometric.meteoros.weather.data.models.SysInfo
import appometric.meteoros.weather.data.models.Weather
import appometric.meteoros.weather.data.models.Wind
import appometric.meteoros.weather.domain.entities.CityForecastDto
import kotlin.random.Random

internal val previewForecast = CityForecastDto(
    cityId = 696050,
    name = "Kyiv",
    fetchTimestamp = "1798018701",
    longitude = 30.5241361,
    latitude = 50.4500336,
    countryCode = "UA",
    sunrise = "1798005409",
    sunset = "1798034206",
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
    partedForecast = listOf(ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798027200,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 4.6,
            feelsLike = 1.4,
            pressure = 1020.0,
            humidity = 83.0,
            tempMin = 4.6,
            tempMax = 6.54
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 d")),
        wind = Wind(speed = 3.95, degree = 164.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798038000,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 5.22,
            feelsLike = 2.48,
            pressure = 1021.0,
            humidity = 85.0,
            tempMin = 5.22,
            tempMax = 6.02
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 3.43, degree = 167.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798048800,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 5.56,
            feelsLike = 3.16,
            pressure = 1022.0,
            humidity = 89.0,
            tempMin = 5.56,
            tempMax = 5.56
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 3.03, degree = 164.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798059600,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 5.31,
            feelsLike = 3.54,
            pressure = 1022.0,
            humidity = 90.0,
            tempMin = 5.31,
            tempMax = 5.31
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 2.19, degree = 164.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798070400,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 5.1,
            feelsLike = 3.38,
            pressure = 1023.0,
            humidity = 93.0,
            tempMin = 5.1,
            tempMax = 5.1
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 2.1, degree = 154.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798081200,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 4.89,
            feelsLike = 3.22,
            pressure = 1022.0,
            humidity = 95.0,
            tempMin = 4.89,
            tempMax = 4.89
        ),
        weather = listOf(Weather(main = "Rain", description = "light rain", icon = "10 n")),
        wind = Wind(speed = 2.02, degree = 167.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798092000,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 4.69,
            feelsLike = 3.08,
            pressure = 1022.0,
            humidity = 97.0,
            tempMin = 4.69,
            tempMax = 4.69
        ),
        weather = listOf(Weather(main = "Rain", description = "light rain", icon = "10 d")),
        wind = Wind(speed = 1.93, degree = 163.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798102800,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 5.2,
            feelsLike = 3.63,
            pressure = 1022.0,
            humidity = 97.0,
            tempMin = 5.2,
            tempMax = 5.2
        ),
        weather = listOf(Weather(main = "Rain", description = "light rain", icon = "10 d")),
        wind = Wind(speed = 1.97, degree = 156.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798113600,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 5.53,
            feelsLike = 4.33,
            pressure = 1021.0,
            humidity = 96.0,
            tempMin = 5.53,
            tempMax = 5.53
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 d")),
        wind = Wind(speed = 1.68, degree = 144.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798124400,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 4.69,
            feelsLike = 3.14,
            pressure = 1020.0,
            humidity = 98.0,
            tempMin = 4.69,
            tempMax = 4.69
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 1.88, degree = 122.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798135200,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 3.96,
            feelsLike = 2.46,
            pressure = 1020.0,
            humidity = 99.0,
            tempMin = 3.96,
            tempMax = 3.96
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 1.73, degree = 121.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798146000,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 3.71,
            feelsLike = 1.84,
            pressure = 1019.0,
            humidity = 99.0,
            tempMin = 3.71,
            tempMax = 3.71
        ),
        weather = listOf(Weather(main = "Rain", description = "light rain", icon = "10 n")),
        wind = Wind(speed = 2.02, degree = 122.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798156800,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 3.42,
            feelsLike = 1.69,
            pressure = 1019.0,
            humidity = 99.0,
            tempMin = 3.42,
            tempMax = 3.42
        ),
        weather = listOf(Weather(main = "Rain", description = "light rain", icon = "10 n")),
        wind = Wind(speed = 1.86, degree = 113.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798167600,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 2.98,
            feelsLike = 0.84,
            pressure = 1018.0,
            humidity = 99.0,
            tempMin = 2.98,
            tempMax = 2.98
        ),
        weather = listOf(Weather(main = "Rain", description = "light rain", icon = "10 n")),
        wind = Wind(speed = 2.16, degree = 106.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798178400,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 2.62,
            feelsLike = 0.63,
            pressure = 1019.0,
            humidity = 99.0,
            tempMin = 2.62,
            tempMax = 2.62
        ),
        weather = listOf(Weather(main = "Rain", description = "light rain", icon = "10 d")),
        wind = Wind(speed = 1.97, degree = 94.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798189200,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 2.81,
            feelsLike = 0.72,
            pressure = 1020.0,
            humidity = 97.0,
            tempMin = 2.81,
            tempMax = 2.81
        ),
        weather = listOf(Weather(main = "Rain", description = "light rain", icon = "10 d")),
        wind = Wind(speed = 2.09, degree = 74.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798200000,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 3.18,
            feelsLike = 0.66,
            pressure = 1019.0,
            humidity = 90.0,
            tempMin = 3.18,
            tempMax = 3.18
        ),
        weather = listOf(Weather(main = "Rain", description = "light rain", icon = "10 d")),
        wind = Wind(speed = 2.59, degree = 46.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798210800,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 2.34,
            feelsLike = -0.54,
            pressure = 1021.0,
            humidity = 96.0,
            tempMin = 2.34,
            tempMax = 2.34
        ),
        weather = listOf(Weather(main = "Rain", description = "light rain", icon = "10 n")),
        wind = Wind(speed = 2.82, degree = 24.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798221600,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 1.84,
            feelsLike = -1.31,
            pressure = 1022.0,
            humidity = 98.0,
            tempMin = 1.84,
            tempMax = 1.84
        ),
        weather = listOf(Weather(main = "Rain", description = "light rain", icon = "10 n")),
        wind = Wind(speed = 3.02, degree = 28.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798232400,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 1.56,
            feelsLike = -1.74,
            pressure = 1022.0,
            humidity = 98.0,
            tempMin = 1.56,
            tempMax = 1.56
        ),
        weather = listOf(Weather(main = "Rain", description = "light rain", icon = "10 n")),
        wind = Wind(speed = 3.14, degree = 13.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798243200,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 1.33,
            feelsLike = -1.83,
            pressure = 1024.0,
            humidity = 98.0,
            tempMin = 1.33,
            tempMax = 1.33
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 2.92, degree = 9.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798254000,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 1.05,
            feelsLike = -2.58,
            pressure = 1025.0,
            humidity = 98.0,
            tempMin = 1.05,
            tempMax = 1.05
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 3.42, degree = 353.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798264800,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 0.95,
            feelsLike = -2.54,
            pressure = 1026.0,
            humidity = 98.0,
            tempMin = 0.95,
            tempMax = 0.95
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 d")),
        wind = Wind(speed = 3.22, degree = 358.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798275600,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 1.36,
            feelsLike = -2.39,
            pressure = 1027.0,
            humidity = 92.0,
            tempMin = 1.36,
            tempMax = 1.36
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 d")),
        wind = Wind(speed = 3.67, degree = 360.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798286400,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 1.98,
            feelsLike = -1.79,
            pressure = 1026.0,
            humidity = 86.0,
            tempMin = 1.98,
            tempMax = 1.98
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 d")),
        wind = Wind(speed = 3.9, degree = 352.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798297200,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 1.89,
            feelsLike = -1.12,
            pressure = 1027.0,
            humidity = 87.0,
            tempMin = 1.89,
            tempMax = 1.89
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 2.87, degree = 356.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798308000,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 1.6,
            feelsLike = -1.62,
            pressure = 1027.0,
            humidity = 88.0,
            tempMin = 1.6,
            tempMax = 1.6
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 3.05, degree = 7.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798318800,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 1.14,
            feelsLike = -1.57,
            pressure = 1026.0,
            humidity = 91.0,
            tempMin = 1.14,
            tempMax = 1.14
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 2.4, degree = 10.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798329600,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 0.76,
            feelsLike = -1.87,
            pressure = 1025.0,
            humidity = 93.0,
            tempMin = 0.76,
            tempMax = 0.76
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 2.26, degree = 15.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798340400,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 0.47,
            feelsLike = -1.69,
            pressure = 1024.0,
            humidity = 94.0,
            tempMin = 0.47,
            tempMax = 0.47
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 1.83, degree = 3.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798351200,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 0.4,
            feelsLike = -1.27,
            pressure = 1023.0,
            humidity = 95.0,
            tempMin = 0.4,
            tempMax = 0.4
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 d")),
        wind = Wind(speed = 1.48, degree = 359.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798362000,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 0.79,
            feelsLike = -0.99,
            pressure = 1023.0,
            humidity = 92.0,
            tempMin = 0.79,
            tempMax = 0.79
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 d")),
        wind = Wind(speed = 1.59, degree = 21.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798372800,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 0.94,
            feelsLike = 0.94,
            pressure = 1022.0,
            humidity = 91.0,
            tempMin = 0.94,
            tempMax = 0.94
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 d")),
        wind = Wind(speed = 1.2, degree = 4.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798383600,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 0.58,
            feelsLike = 0.58,
            pressure = 1021.0,
            humidity = 94.0,
            tempMin = 0.58,
            tempMax = 0.58
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 0.3, degree = 354.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798394400,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 0.4,
            feelsLike = 0.4,
            pressure = 1020.0,
            humidity = 95.0,
            tempMin = 0.4,
            tempMax = 0.4
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 0.59, degree = 161.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798405200,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 0.41,
            feelsLike = -1.73,
            pressure = 1018.0,
            humidity = 95.0,
            tempMin = 0.41,
            tempMax = 0.41
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 1.81, degree = 199.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798416000,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 0.91,
            feelsLike = -2.09,
            pressure = 1017.0,
            humidity = 91.0,
            tempMin = 0.91,
            tempMax = 0.91
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 2.65, degree = 244.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798426800,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 0.62,
            feelsLike = -2.65,
            pressure = 1013.0,
            humidity = 93.0,
            tempMin = 0.62,
            tempMax = 0.62
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 n")),
        wind = Wind(speed = 2.88, degree = 207.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798437600,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 1.38,
            feelsLike = -2.32,
            pressure = 1010.0,
            humidity = 89.0,
            tempMin = 1.38,
            tempMax = 1.38
        ),
        weather = listOf(Weather(main = "Clouds", description = "overcast clouds", icon = "04 d")),
        wind = Wind(speed = 3.61, degree = 220.0)
    ), ForecastApiResponse(
        cityId = 0,
        name = null,
        timezone = 0,
        timestamp = 1798448400,
        coordinates = null,
        sysInfo = SysInfo(country = null, sunrise = null, sunset = null),
        main = Main(
            temp = 2.37,
            feelsLike = -1.58,
            pressure = 1008.0,
            humidity = 96.0,
            tempMin = 2.37,
            tempMax = 2.37
        ),
        weather = listOf(Weather(main = "Rain", description = "light rain", icon = "10 d")),
        wind = Wind(speed = 4.34, degree = 241.0)
    ))
)

internal val testRandForecast = CityForecastDto(
    cityId = Random.nextInt(),
    name = "Kyiv",
    fetchTimestamp = "1798018701",
    longitude = 30.5241361,
    latitude = 50.4500336,
    countryCode = "UA",
    sunrise = "1798005409",
    sunset = "1798034206",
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

internal val previewForecastsList = listOf(
    CityForecastDto(
        cityId = Random.nextInt(),
        name = "Kyiv",
        fetchTimestamp = "1798018701",
        longitude = 30.5241361,
        latitude = 50.4500336,
        countryCode = "UA",
        sunrise = "1798005409",
        sunset = "1798034206",
        tempCurrent = Random.nextInt(-20, 20),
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
    ),
    CityForecastDto(
        cityId = Random.nextInt(),
        name = "Lviv",
        fetchTimestamp = "1798018701",
        longitude = 30.5241361,
        latitude = 50.4500336,
        countryCode = "UA",
        sunrise = "1798005409",
        sunset = "1798034206",
        tempCurrent = Random.nextInt(-20, 20),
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
    ),
    CityForecastDto(
        cityId = Random.nextInt(),
        name = "Odessa",
        fetchTimestamp = "1798018701",
        longitude = 30.5241361,
        latitude = 50.4500336,
        countryCode = "UA",
        sunrise = "1798005409",
        sunset = "1798034206",
        tempCurrent = Random.nextInt(-20, 20),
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
    ),
)