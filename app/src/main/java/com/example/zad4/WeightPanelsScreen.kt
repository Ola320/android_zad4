package com.example.zad4

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
@Composable
fun WeightPanelsScreen() {
    Row(Modifier.fillMaxSize()) {


        Panel("Lewy (1)", Modifier.weight(1f), Color.Red)
        Panel("Środek (2)", Modifier.weight(2f), Color.Green)
        Panel("Prawy (1)", Modifier.weight(1f), Color.Blue)
    }
}

@Composable
private fun Panel(name: String, modifier: Modifier,color:Color) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .padding(6.dp)
            .background(color),
        contentAlignment = Alignment.Center
    ) {
        Text(name,color=Color.White)
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewWeightPanelsScreen() {
    MaterialTheme { WeightPanelsScreen() }
}