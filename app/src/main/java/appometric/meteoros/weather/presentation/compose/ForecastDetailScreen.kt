package appometric.meteoros.weather.presentation.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appometric.meteoros.R
import appometric.meteoros.ui.theme.MeteorosTheme
import appometric.meteoros.weather.presentation.compose.preview.previewForecastUiModel
import appometric.meteoros.weather.presentation.models.ForecastUiModel

@Composable
fun ForecastDetailScreen(
    forecast: ForecastUiModel
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 16.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = forecast.temperature,
                fontSize = 64.sp,
                color = MaterialTheme.colorScheme.onBackground
            )

//            Image(
//                painter = painterResource(R.drawable.ic_clouds),
//                contentDescription = forecast.weatherCondition,
//                modifier = Modifier.size(80.dp),
//                contentScale = ContentScale.Crop
//            )
        }

        // Location
//        Text(
//            text = forecast.countryCode,
//            fontSize = 24.sp,
//            color = MaterialTheme.colorScheme.onBackground,
//            modifier = Modifier.padding(
//                start = 32.dp,
//                top = 8.dp
//            )
//        )

        // Feels like temperature
        Text(
//            text = stringResource(
//                R.string.forecast_detail_feels_like_description_text,
//                forecast.temperatureMax,
//                forecast.temperatureMin,
//                forecast.temperatureFeelsLike,
//            ),
            text = "${forecast.temperatureMax}° / ${forecast.temperatureMin}° Feels like ${forecast.temperatureFeelsLike}°",
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(
                start = 32.dp,
                top = 32.dp
            )
        )

        // Sunrise and sunset card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 16.dp,
                    vertical = 32.dp
                ),
            shape = MaterialTheme.shapes.medium,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(
                            R.string.forecast_detail_sunrise_text
                        )
                    )

                    Text(
                        text = forecast.sunriseTime,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(
                            R.string.forecast_detail_sunset_text
                        )
                    )

                    Text(
                        text = forecast.sunsetTime,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }

        // Hourly forecast card
//        Card(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(horizontal = 16.dp),
//            shape = MaterialTheme.shapes.medium,
//            colors = CardDefaults.cardColors(
//                containerColor = MaterialTheme.colorScheme.surface
//            )
//        ) {
//            Column(
//                modifier = Modifier.fillMaxWidth()
//            ) {
//
//                Text(
//                    text = "Hourly forecast",
//                    style = MaterialTheme.typography.titleMedium,
//                    color = MaterialTheme.colorScheme.onSurface,
//                    modifier = Modifier.padding(16.dp)
//                )
//
//                LazyRow(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(top = 16.dp),
//                    contentPadding = PaddingValues(
//                        horizontal = 16.dp
//                    ),
//                    horizontalArrangement = Arrangement.spacedBy(16.dp)
//                ) {
//                    items(
//                        items = forecast.partedForecast.orEmpty(),
//                        key = { it.time }
//                    ) { hourlyForecast ->
//                        HourlyForecastItem(hourlyForecast.toHourlyForecastUiModel())
//                    }
//                }
//            }
//        }
    }
}

@PreviewLightDark
@Composable
fun ForecastDetailScreenPreview() {
    MeteorosTheme {
        ForecastDetailScreen(
            forecast = previewForecastUiModel
        )
    }
}