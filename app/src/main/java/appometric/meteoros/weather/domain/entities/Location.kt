package appometric.meteoros.weather.domain.entities

import appometric.meteoros.weather.data.models.LocationDto

data class Location(
    val name: String,
    val country: String,
    val latitude: Double,
    val longitude: Double,
)

fun LocationDto.mapToLocation(): Location = Location(
    name = this.name,
    country = this.country,
    latitude = this.latitude,
    longitude = this.longitude,
)