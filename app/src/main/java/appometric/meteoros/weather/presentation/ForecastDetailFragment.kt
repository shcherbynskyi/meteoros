package appometric.meteoros.weather.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.navArgs
import appometric.meteoros.R
import appometric.meteoros.databinding.FragmentForecastDetailBinding
import appometric.meteoros.ui.theme.MeteorosTheme
import appometric.meteoros.util.extensions.dataBinding
import appometric.meteoros.weather.presentation.compose.ForecastDetailScreen
import appometric.meteoros.weather.presentation.compose.ForecastRoute
import kotlin.getValue

class ForecastDetailFragment : Fragment() {

    private val viewModel: ForecastViewModel by activityViewModels()
    private val args: ForecastDetailFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        group: ViewGroup?,
        state: Bundle?,
    ): View = ComposeView(requireContext()).apply {

        setViewCompositionStrategy(
            ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
        )

        setContent {
            MeteorosTheme {
                ForecastDetailScreen(
                    forecast = args.forecast
                )
            }
        }
    }
}