package appometric.meteoros.weather.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import appometric.meteoros.ui.theme.MeteorosTheme
import appometric.meteoros.weather.domain.entities.CityForecastDto
import appometric.meteoros.weather.presentation.compose.ForecastRoute
import appometric.meteoros.weather.presentation.compose.ForecastScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ForecastFragment : Fragment() {

    private val viewModel: ForecastViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View = ComposeView(requireContext()).apply {

        setViewCompositionStrategy(
            ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
        )

        setContent {
            MeteorosTheme {
                ForecastRoute(
                    viewModel = viewModel,
                    onForecastClick = ::openForecastDetail
                )
            }
        }
    }

    private fun openForecastDetail(forecast: CityForecastDto) {
        val action =
            ForecastFragmentDirections.actionForecastFragmentToForecastDetailFragment(forecast)

        findNavController().navigate(action)
    }
}