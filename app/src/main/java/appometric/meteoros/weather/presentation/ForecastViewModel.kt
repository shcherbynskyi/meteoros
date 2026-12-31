package appometric.meteoros.weather.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import appometric.meteoros.weather.domain.entities.Forecast
import appometric.meteoros.weather.domain.usecases.SubscribeToCityUseCase
import appometric.meteoros.weather.presentation.models.ForecastUiModel
import appometric.meteoros.weather.presentation.models.toForecastUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ForecastViewModel @Inject constructor(
    private val subscribeToCityUseCase: SubscribeToCityUseCase,
) : ViewModel() {

    private val _forecasts =
        MutableLiveData<List<ForecastUiModel>>(emptyList())

    val forecasts: LiveData<List<ForecastUiModel>> = _forecasts

    fun fetchForecastByCityName(cityName: String) {
        if (cityName.isBlank()) return

        viewModelScope.launch {
            val cityForecast = subscribeToCityUseCase(cityName)
            val currentForecasts = _forecasts.value.orEmpty()
            _forecasts.value = currentForecasts + cityForecast.toForecastUiModel()
        }
    }
}