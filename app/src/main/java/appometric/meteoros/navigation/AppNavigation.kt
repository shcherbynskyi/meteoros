package appometric.meteoros.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import appometric.meteoros.weather.presentation.ForecastViewModel
import appometric.meteoros.weather.presentation.compose.ForecastDetailScreen
import appometric.meteoros.weather.presentation.compose.ForecastRoute

@Composable
fun AppNavigation(
    viewModel: ForecastViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.FORECAST
    ) {
        /**
         * Forecast Screen
         */
        composable(
            route = AppRoutes.FORECAST
        ) {
            ForecastRoute(
                viewModel = viewModel,
                onForecastClick = { forecast ->
                    navController.navigate(
                        AppRoutes.forecastDetail(forecast.cityId)
                    )
                }
            )
        }

        /**
         * Forecast Detail Screen
         */
        composable(
            route = AppRoutes.FORECAST_DETAIL,
            arguments = listOf(
                navArgument("cityId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val cityId = backStackEntry.arguments?.getInt("cityId")

            val forecasts by viewModel.forecasts.observeAsState(emptyList())

            val forecast = forecasts.firstOrNull {
                it.cityId == cityId
            }

            if (forecast != null) {
                ForecastDetailScreen(forecast = forecast)
            } else {
                // Handle a missing forecast.
                // For example, show a message and a Back button.
            }
        }
    }
}