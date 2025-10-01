package com.example.avatarapp
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults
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


private val PinkBg     = Color(0xFFFBE3EB)
private val PinkHeader = Color(0xFFE91E63)
private val OrangeChk  = Color(0xFFFF9800)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AvatarApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvatarApp() {
    MaterialTheme {
        Scaffold(
            containerColor = PinkBg, // background scaffold
            topBar = {
                TopAppBar(
                    title = { Text("AvatarApp", fontWeight = FontWeight.SemiBold) },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = PinkHeader,
                        titleContentColor = Color.White
                    )
                )
            }
        ) { inner ->
            AvatarScreen(
                modifier = Modifier
                    .padding(inner)
                    .fillMaxSize()
            )
        }
    }
}

@Composable
fun AvatarScreen(modifier: Modifier = Modifier) {
    var showBrow by rememberSaveable { mutableStateOf(true) }
    var showEyes by rememberSaveable { mutableStateOf(true) }
    var showNose by rememberSaveable { mutableStateOf(true) }
    var showMouth by rememberSaveable { mutableStateOf(true) }

    Column(
        modifier = modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //  AREA WAJAH
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(3f / 4f),
            contentAlignment = Alignment.Center
        ) {
            // base wajah
            Image(
                painter = painterResource(R.drawable.avatar_base),
                contentDescription = "Base",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Fit
            )

            // alis (
            if (showBrow) {
                Image(
                    painter = painterResource(R.drawable.avatar_brow),
                    contentDescription = "Brow",
                    modifier = Modifier
                        .size(240.dp)
                        .align(Alignment.TopCenter)
                        .offset(y = 95.dp),
                    contentScale = ContentScale.Fit
                )
            }

            // mata
            if (showEyes) {
                Image(
                    painter = painterResource(R.drawable.avatar_eyes),
                    contentDescription = "Eyes",
                    modifier = Modifier
                        .size(225.dp)
                        .align(Alignment.Center)
                        .offset(y = 0.dp),
                    contentScale = ContentScale.Fit
                )
            }

            // hidung
            if (showNose) {
                Image(
                    painter = painterResource(R.drawable.avatar_nose),
                    contentDescription = "Nose",
                    modifier = Modifier
                        .size(55.dp)
                        .align(Alignment.Center)
                        .offset(y = 35.dp),
                    contentScale = ContentScale.Fit
                )
            }

            // mulut (naik 5dp: 95 -> 90)
            if (showMouth) {
                Image(
                    painter = painterResource(R.drawable.avatar_mouth),
                    contentDescription = "Mouth",
                    modifier = Modifier
                        .size(100.dp)
                        .align(Alignment.Center)
                        .offset(y = 90.dp),
                    contentScale = ContentScale.Fit
                )
            }
        }

        Spacer(Modifier.height(16.dp))


        Text("Components", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            CheckItem("Brow", showBrow) { showBrow = it }
            CheckItem("Eye",  showEyes) { showEyes = it }
            CheckItem("Nose", showNose) { showNose = it }
            CheckItem("Mouth", showMouth) { showMouth = it }
        }

        Spacer(Modifier.height(12.dp))

    }
}

@Composable
private fun CheckItem(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = checked,
            onCheckedChange = onChange,
            colors = CheckboxDefaults.colors(
                checkedColor   = OrangeChk,             // warna kotak saat checked
                uncheckedColor = OrangeChk.copy(alpha = 0.55f), // outline saat unchecked
                checkmarkColor = Color.White           // centang putih
            )
        )
        Text(label, modifier = Modifier.padding(start = 4.dp))
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 720)
@Composable
private fun PreviewAvatar() {
    AvatarApp()
}
