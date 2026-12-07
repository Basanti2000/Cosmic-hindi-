package com.cosmichindi.studio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CosmicApp() }
    }
}

@Composable
fun CosmicApp() {
    var page by remember { mutableStateOf("Home") }
    val bg = Color(0xFF080B18)
    val cyan = Color(0xFF55DDF5)

    MaterialTheme(colorScheme = darkColorScheme(
        background = bg,
        surface = Color(0xFF19213A),
        primary = cyan
    )) {
        Column(
            Modifier.fillMaxSize().background(bg).padding(18.dp)
        ) {
            Text("✦ COSMIC HINDI", fontSize = 25.sp,
                fontWeight = FontWeight.Black, color = cyan)
            Text("SPACE VIDEO STUDIO",
                fontSize = 11.sp, color = Color.LightGray)

            Spacer(Modifier.height(28.dp))

            when (page) {
                "Home" -> {
                    Text("नमस्ते Creator! 🚀", fontSize = 25.sp,
                        color = Color.White, fontWeight = FontWeight.Bold)
                    Text("आपका अगला Space Video यहाँ से शुरू होगा।",
                        color = Color.LightGray)
                    Spacer(Modifier.height(20.dp))

                    listOf(
                        "✍️  AI Script Writer",
                        "🖼️  Thumbnail Studio",
                        "🎙️  Voice-over Studio",
                        "🎬  Video Projects",
                        "▶️  YouTube Upload"
                    ).forEach {
                        Card(
                            Modifier.fillMaxWidth().padding(vertical = 6.dp)
                                .clickable { page = it.substringAfter("  ") },
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFF19213A)
                            )
                        ) {
                            Text(it, Modifier.padding(18.dp),
                                fontSize = 17.sp, color = Color.White)
                        }
                    }
                }
                else -> {
                    Text(page, fontSize = 25.sp,
                        color = cyan, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(15.dp))
                    Text("यह सुविधा Cosmic Hindi में जल्द जोड़ी जाएगी।",
                        color = Color.White, fontSize = 16.sp)
                    Spacer(Modifier.height(20.dp))
                    Button(onClick = { page = "Home" }) {
                        Text("← वापस Home")
                    }
                }
            }
            Spacer(Modifier.weight(1f))
            Text("COSMIC HINDI • EXPLORE THE UNIVERSE",
                color = Color.Gray, fontSize = 10.sp)
        }
    }
}
