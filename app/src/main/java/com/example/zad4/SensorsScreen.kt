package com.example.zad4

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Card
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun SensorsScreen() {
    val context = LocalContext.current
    val sensorManager = remember {
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }

    val sensors = remember { sensorManager.getSensorList(Sensor.TYPE_ALL) }
    var selected by remember { mutableStateOf<Sensor?>(null) }

    // Live values (X/Y/Z) – tylko gdy sensor je wysyła
    var values by remember { mutableStateOf(listOf(0f, 0f, 0f)) }

    // Czy dla wybranego sensora włączamy live?
    val isLiveSupported = selected?.type == Sensor.TYPE_ACCELEROMETER ||
            selected?.type == Sensor.TYPE_GYROSCOPE

    // Rejestracja listenera tylko, gdy wybrany sensor jest "live"
    DisposableEffect(selected) {
        val sensor = selected

        // reset wartości po zmianie sensora
        values = listOf(0f, 0f, 0f)

        if (sensor == null || !(sensor.type == Sensor.TYPE_ACCELEROMETER || sensor.type == Sensor.TYPE_GYROSCOPE)) {
            onDispose { }
        } else {
            val listener = object : SensorEventListener {
                override fun onSensorChanged(event: SensorEvent) {
                    // bierzemy max 3 wartości jeśli są
                    val v = event.values
                    values = listOf(
                        v.getOrNull(0) ?: 0f,
                        v.getOrNull(1) ?: 0f,
                        v.getOrNull(2) ?: 0f
                    )
                }

                override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
            }

            sensorManager.registerListener(listener, sensor, SensorManager.SENSOR_DELAY_NORMAL)

            onDispose {
                sensorManager.unregisterListener(listener)
            }
        }
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Sensory w urządzeniu", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f) // lista zajmuje miejsce, a dół zostaje na szczegóły
        ) {
            items(sensors, key = { it.name }) { s ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selected = s }
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text(s.name, style = MaterialTheme.typography.titleMedium)
                        Text("Vendor: ${s.vendor}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        selected?.let { s ->
            Divider()
            Spacer(Modifier.height(12.dp))

            Text("Wybrany sensor:", style = MaterialTheme.typography.titleMedium)
            Text("Nazwa: ${s.name}")
            Text("Typ: ${s.type}")
            Text("Vendor: ${s.vendor}")
            Text("Max range: ${s.maximumRange}")
            Text("Resolution: ${s.resolution}")

            Spacer(Modifier.height(12.dp))

            if (isLiveSupported) {
                Text("Wartości (live):", style = MaterialTheme.typography.titleMedium)
                Text("X: ${values[0]}")
                Text("Y: ${values[1]}")
                Text("Z: ${values[2]}")
            } else {
                Text(
                    "Live wartości: dostępne tylko dla akcelerometru i żyroskopu.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

/**
 * Preview: w podglądzie nie ma sensorów (sprzętu), więc preview może nie działać idealnie.
 * Możesz zostawić samo UI innych ekranów w preview, a tu testować przez Run.
 */
@Preview(showBackground = true)
@Composable
private fun PreviewSensorsScreen() {
    MaterialTheme {
        // W preview najlepiej nie odpalać prawdziwego SensorManagera.
        Text("Preview: Sensory działają po uruchomieniu aplikacji (Run), nie w @Preview.")
    }
}