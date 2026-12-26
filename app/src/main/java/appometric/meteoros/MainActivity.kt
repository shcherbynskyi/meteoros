package appometric.meteoros

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import appometric.meteoros.navigation.AppNavigation
import appometric.meteoros.ui.theme.MeteorosTheme
import appometric.meteoros.weather.presentation.ForecastViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val forecastViewModel: ForecastViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            MeteorosTheme {
                AppNavigation(
                    forecastViewModel = forecastViewModel
                )
            }
        }
    }
}