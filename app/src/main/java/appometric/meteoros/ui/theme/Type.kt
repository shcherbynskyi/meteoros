package appometric.meteoros.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import appometric.meteoros.R

val MeteorosRoboto = FontFamily(
    Font(
        resId = R.font.roboto_light,
        weight = FontWeight.Normal
    ),
    Font(
        resId = R.font.roboto_thin,
        weight = FontWeight.Normal,
        style = FontStyle.Italic
    ),
    Font(
        resId = R.font.roboto_medium,
        weight = FontWeight.Bold
    ),
    Font(
        resId = R.font.roboto_font_family,
        weight = FontWeight.Bold,
        style = FontStyle.Italic
    ),
)

val Typography = Typography(
    bodySmall = TextStyle(
        fontFamily = MeteorosRoboto,
        fontWeight = FontWeight.Light,
        fontSize = 12.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = MeteorosRoboto,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = MeteorosRoboto,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),
    labelMedium = TextStyle(
        fontFamily = MeteorosRoboto,
        fontWeight = FontWeight.Normal,
    ),
    headlineMedium = TextStyle(
        fontFamily = MeteorosRoboto,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp
    ),
)