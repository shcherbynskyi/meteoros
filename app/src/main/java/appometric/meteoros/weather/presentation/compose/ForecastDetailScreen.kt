package appometric.meteoros.weather.presentation.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appometric.meteoros.R
import appometric.meteoros.weather.data.models.ForecastApiResponse
import appometric.meteoros.weather.data.models.PartedForecastApiResponse
import appometric.meteoros.weather.domain.entities.CityForecastDto
import appometric.meteoros.weather.presentation.compose.preview.HourlyForecastItem
import appometric.meteoros.weather.presentation.models.toHourlyForecastUiModel
import kotlin.collections.listOf

@Composable
fun ForecastDetailScreen(
    forecast: CityForecastDto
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
                text = stringResource(
                    R.string.temperature_without_unit,
                    forecast.tempCurrent
                ),
                fontSize = 64.sp,
                color = MaterialTheme.colorScheme.onBackground
            )

            Image(
                painter = painterResource(
                    getWeatherIcon(forecast.weatherDescription)
                ),
                contentDescription = forecast.weatherDescription,
                modifier = Modifier.size(80.dp),
                contentScale = ContentScale.Crop
            )
        }

        // Location
        Text(
            text = forecast.countryCode,
            fontSize = 24.sp,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(
                start = 32.dp,
                top = 8.dp
            )
        )

        // Feels like temperature
        Text(
            text = stringResource(
                R.string.forecast_detail_feels_like_description_text,
                forecast.tempMax,
                forecast.tempMin,
                forecast.tempFeelsLike
            ),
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
                        text = forecast.sunrise,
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
                        text = forecast.sunset,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }

        // Hourly forecast card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = MaterialTheme.shapes.medium,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "Hourly forecast",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(16.dp)
                )

                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    contentPadding = PaddingValues(
                        horizontal = 16.dp
                    ),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(
                        items = forecast.partedForecast.orEmpty(),
                        key = { it.timestamp }
                    ) { hourlyForecast ->
                        HourlyForecastItem(hourlyForecast.toHourlyForecastUiModel())
                    }
                }
            }
        }
    }
}