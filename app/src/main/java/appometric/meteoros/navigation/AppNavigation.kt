package appometric.meteoros.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import appometric.meteoros.weather.presentation.ForecastViewModel
import appometric.meteoros.weather.presentation.compose.ForecastDetailRoute
import appometric.meteoros.weather.presentation.compose.ForecastRoute

@Composable
fun AppNavigation(
    forecastViewModel: ForecastViewModel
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
                viewModel = forecastViewModel,
                onForecastClick = { forecast ->
                    navController.navigate(
                        AppRoutes.forecastDetail(forecast.cityId)
                    )
                },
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
            ForecastDetailRoute(
                viewModel = forecastViewModel,
                cityId = backStackEntry.arguments?.getInt("cityId"),
            )
        }
    }
}