package appometric.meteoros.weather.presentation.compose.preview

import android.text.format.DateUtils
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import appometric.meteoros.R
import appometric.meteoros.ui.theme.MeteorosTheme
import appometric.meteoros.weather.presentation.compose.getWeatherIcon
import appometric.meteoros.weather.presentation.models.HourlyForecastUiModel

@Composable
fun HourlyForecastItem(
    hourlyForecast: HourlyForecastUiModel,
) {
    Column(
        modifier = Modifier.padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = hourlyForecast.time.toString(),
//            text = DateUtils.formatDateTime(LocalContext.current, hourlyForecast.time, DateUtils.FORMAT_SHOW_DATE),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )

        // Weather icon
        Image(
            painter = painterResource(
                id = getWeatherIcon(
                    weatherDescription = hourlyForecast.weather
                )
            ),
            contentDescription = null,
            modifier = Modifier.size(48.dp)
        )

        // Temperature
        Text(
            text = stringResource(
                id = R.string.temperature_in_celsius,
                formatArgs = arrayOf(hourlyForecast.temperature)
            ),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
@PreviewLightDark
fun HourlyForecastItemPreview() {
    MeteorosTheme {
        HourlyForecastItem(
            hourlyForecast = previewHourlyForecastUiModel
        )
    }
}

internal val previewHourlyForecastUiModel = HourlyForecastUiModel(
    time = 123456789,
    temperature = 18,
    weather = "QWE",
)