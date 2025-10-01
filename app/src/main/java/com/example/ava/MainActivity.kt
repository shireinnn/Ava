package com.example.ava

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AvatarScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvatarScreen(
    onBackToProfile: () -> Unit = {}
) {
    var showEyes by rememberSaveable { mutableStateOf(true) }
    var showMouth by rememberSaveable { mutableStateOf(true) }
    var showNose by rememberSaveable { mutableStateOf(true) }
    var showEyebrow by rememberSaveable { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Avatar",
                        color = Color(0xFF800080), // ungu
                        fontWeight = FontWeight.Bold,
                        fontSize = 40.sp,
                        modifier = Modifier.clickable { onBackToProfile() }
                    )
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Box(
                modifier = Modifier.size(300.dp), // Diubah dari 650.dp ke 300.dp agar lebih reasonable
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.face_base),
                    contentDescription = "Base face",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )

                if (showEyebrow) {
                    Image(
                        painter = painterResource(id = R.drawable.eyebrow),
                        contentDescription = "Eyebrow",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )
                }

                if (showEyes) {
                    Image(
                        painter = painterResource(id = R.drawable.eyes),
                        contentDescription = "Eyes",
                        modifier = Modifier
                            .fillMaxSize()
                            .offset(y = 12.dp),
                        contentScale = ContentScale.Fit
                    )
                }

                if (showNose) {
                    Image(
                        painter = painterResource(id = R.drawable.nose),
                        contentDescription = "Nose",
                        modifier = Modifier
                            .fillMaxSize()
                            .offset(y = 2.dp),
                        contentScale = ContentScale.Fit
                    )
                }

                if (showMouth) {
                    Image(
                        painter = painterResource(id = R.drawable.mouth),
                        contentDescription = "Mouth",
                        modifier = Modifier
                            .fillMaxSize()
                            .offset(x = 2.dp),
                        contentScale = ContentScale.Fit
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Checkbox controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = showEyebrow, onCheckedChange = { showEyebrow = it })
                    Text("Brow")
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = showEyes, onCheckedChange = { showEyes = it })
                    Text("Eye")
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = showNose, onCheckedChange = { showNose = it })
                    Text("Nose")
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = showMouth, onCheckedChange = { showMouth = it })
                    Text("Mouth")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AvatarScreenPreview() {
    AvatarScreen()
}