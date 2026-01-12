package com.example.zad4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppTabs()
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppTabs() {
    val tabs = listOf("1", "2", "3", "4", "5")
    var selected by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            Column {
                CenterAlignedTopAppBar(title = { Text("Pracownia 4 – Compose") })
                TabRow(selectedTabIndex = selected) {
                    tabs.forEachIndexed { i, t ->
                        Tab(
                            selected = selected == i,
                            onClick = { selected = i },
                            text = { Text(t) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when (selected) {
                0 -> ProfileFollowScreen()
                1 -> LayoutScreen()
                2 -> WeightPanelsScreen()
                3 -> AttendanceScreen()
                4 -> SensorsScreen()
            }
        }
    }
}