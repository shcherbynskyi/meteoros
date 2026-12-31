package appometric.meteoros.weather.presentation.compose

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appometric.meteoros.R
import appometric.meteoros.ui.theme.MeteorosTheme
import appometric.meteoros.weather.presentation.compose.preview.previewForecastUiModel
import appometric.meteoros.weather.presentation.models.ForecastUiModel

@Composable
fun ForecastItem(
    forecast: ForecastUiModel,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(1.dp)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // Weather icon
//        Image(
//            painter = painterResource(
//                id = getWeatherIcon(forecast.weatherDescription)
//            ),
//            contentDescription = forecast.weatherDescription,
//            modifier = Modifier
//                .padding(16.dp)
//                .size(48.dp)
//        )

        // City name
        Text(
            text = forecast.cityName,
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 16.sp,
            modifier = Modifier.padding(8.dp)
        )

//        // Country flag
//        Image(
//            painter = painterResource(
//                id = getCountryFlag(forecast.countryCode)
//            ),
//            contentDescription = "${forecast.countryCode} flag",
//            modifier = Modifier
//                .padding(8.dp)
//                .size(24.dp)
//        )

        // Push temperature to the right
        Spacer(modifier = Modifier.weight(1f))

        // Temperature
//        Text(
//            text = stringResource(
//                id = R.string.temperature_in_celsius,
//                formatArgs = arrayOf(forecast.tempCurrent)
//            ),
//            fontSize = 24.sp,
//            modifier = Modifier.padding(16.dp)
//        )
        Text(
            text = "${forecast.temperature}°C",
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 24.sp,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@DrawableRes
fun getWeatherIcon(weatherDescription: String): Int = when (weatherDescription) {
    "clear sky" -> R.drawable.ic_sunny
    "few clouds" -> R.drawable.ic_partly_cloudy
    "scattered clouds" -> R.drawable.ic_clouds
    "broken clouds" -> R.drawable.ic_partly_cloudy
    "shower rain" -> R.drawable.ic_raining
    "rain" -> R.drawable.ic_raining
    "thunderstorm" -> R.drawable.ic_thunder
    "light snow" -> R.drawable.ic_snow
    "snow" -> R.drawable.ic_snow
    "mist" -> R.drawable.ic_raining
    else -> R.drawable.ic_clouds
}

@PreviewLightDark
@Composable
fun ForecastItemPreview() {
    MeteorosTheme {
        ForecastItem(
            forecast = previewForecastUiModel,
            onClick = {},
        )
    }
}