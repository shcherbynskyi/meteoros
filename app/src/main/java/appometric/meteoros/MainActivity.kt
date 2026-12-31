package appometric.meteoros

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle.Companion.auto
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import appometric.meteoros.navigation.AppNavigation
import appometric.meteoros.ui.theme.MeteorosTheme
import appometric.meteoros.weather.presentation.ForecastViewModel
import dagger.hilt.android.AndroidEntryPoint
import timber.log.Timber

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val forecastViewModel: ForecastViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Timber.plant(tree = Timber.DebugTree())

        enableEdgeToEdge(
            statusBarStyle = auto(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = auto(Color.TRANSPARENT, Color.TRANSPARENT),
        )

        setContent {
            MeteorosTheme {
                AppNavigation(
                    forecastViewModel = forecastViewModel
                )
            }
        }
    }
}