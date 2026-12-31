package appometric.meteoros.weather.presentation.compose

import androidx.annotation.DrawableRes
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.squareup.picasso.Picasso

@Composable
fun AddForecastDialog(
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var cityName by remember {
        mutableStateOf("")
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("Add forecast")
        },
        text = {
            OutlinedTextField(
                value = cityName,
                onValueChange = { cityName = it },
                label = {
                    Text("City name")
                },
                singleLine = true
            )
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirm(cityName.trim())
                },
                enabled = cityName.isNotBlank()
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}