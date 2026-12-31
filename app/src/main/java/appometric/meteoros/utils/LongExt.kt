package appometric.meteoros.utils

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

/**
 * Extensions function to convert timestamp to a readable and understandable format
 *
 * @return [String] - a formatted date out of the provided timestamp as a type of [Long]
 */
fun Long.toFormattedDate(): String {
    val formatter = DateTimeFormatter.ofPattern("dd.MM EEEE HH:mm", Locale.getDefault())

    return Instant.ofEpochMilli(this)
        .atZone(ZoneId.systemDefault())
        .format(formatter)
}