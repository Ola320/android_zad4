package com.example.zad4

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileFollowScreen() {
    var followed by remember { mutableStateOf(false) }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // placeholder: użyj dowolnej ikonki z mipmap/drawable, np. ic_launcher_foreground
        Image(
            painter = painterResource(id = R.drawable.quebec_baby_seals),
            contentDescription = "Profile",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = "Sydney",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(Modifier.height(6.dp))

        Text(
            text = "Bio: Sydney Bernice Sweeney was born on September 12, 1997,[1][4] in Spokane, Washington.[5][6] Her mother is a former criminal defense lawyer and her father works in the hospitality industry.[7] She has a brother,[8] Trent, who joined the Air Force in 2020.[9] Sweeney was raised in the Idaho panhandle[10] along the Washington border at a rural lakeside home that her family has inhabited for five generations",
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = if (followed) "Obserwowany" else "Nieobserwowany",
            fontWeight = FontWeight.SemiBold,
            color = if (followed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
        )

        Spacer(Modifier.height(12.dp))

        Button(onClick = { followed = !followed }) {
            Text(if (followed) "Przestań obserwować" else "Obserwuj")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewProfileFollowScreen() {
    MaterialTheme { ProfileFollowScreen() }
}