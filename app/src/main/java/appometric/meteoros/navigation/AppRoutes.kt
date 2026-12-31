package appometric.meteoros.navigation

object AppRoutes {
    const val FORECAST = "forecast"
    const val FORECAST_DETAIL = "forecast_detail/{cityId}"

    fun forecastDetail(cityId: Int) = "forecast_detail/$cityId"
}