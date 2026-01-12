package com.example.zad4

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class Student(val firstName: String, val lastName: String, var present: Boolean)

@Composable
fun AttendanceScreen() {
    var students by remember {
        mutableStateOf(
            listOf(
                Student("Anna", "Nowak", false),
                Student("Jan", "Kowalski", false),
                Student("Ola", "Wiśniewska", true),
                Student("Piotr", "Zieliński", false)
            )
        )
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Obecność", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(students, key = { it.firstName + it.lastName }) { s ->
                val bg = if (!s.present) MaterialTheme.colorScheme.errorContainer
                else MaterialTheme.colorScheme.surfaceVariant

                Card {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .background(bg)
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("${s.firstName} ${s.lastName}", modifier = Modifier.weight(1f))
                        Checkbox(
                            checked = s.present,
                            onCheckedChange = { checked ->
                                students = students.map {
                                    if (it.firstName == s.firstName && it.lastName == s.lastName)
                                        it.copy(present = checked)
                                    else it
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewAttendanceScreen() {
    MaterialTheme { AttendanceScreen() }
}