package com.example.zad4

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun LayoutScreen() {
    Column(Modifier.fillMaxSize().padding(16.dp)) {

        Text("Nagłówek", style = MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(16.dp))

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {}) { Text("Lewy") }
            Button(onClick = {}) { Text("Prawy") }
        }

        Spacer(Modifier.weight(1f))

        Box(
            Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text("Tekst informacyjny na dole", style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewLayoutScreen() {
    MaterialTheme { LayoutScreen() }
}
