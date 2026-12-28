package appometric.meteoros.weather.data.models

import com.google.gson.annotations.SerializedName

data class HourlyForecastDto(
    @SerializedName("list")
    val partedForecastForFiveDays: List<ForecastDto>
)