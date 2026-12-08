package com.cosmichindi.studio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF080B18)
private val Panel = Color(0xFF19213A)
private val Cyan = Color(0xFF55DDF5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CosmicApp() }
    }
}

@Composable
fun CosmicApp() {
    var page by remember { mutableStateOf("Home") }
    var mode by remember { mutableStateOf("Cosmic Hindi") }
    var topic by remember { mutableStateOf("") }
    var videoType by remember { mutableStateOf("Shorts") }
    var language by remember { mutableStateOf("Hindi") }
    var message by remember { mutableStateOf("") }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg,
        surface = Panel,
        primary = Cyan
    )) {
        Column(
            Modifier.fillMaxSize()
                .background(Bg)
                .verticalScroll(rememberScrollState())
                .padding(18.dp)
        ) {
            Text(
                "✦ COSMIC HINDI",
                fontSize = 25.sp,
                fontWeight = FontWeight.Black,
                color = Cyan
            )
            Text(
                "AI POWERED VIDEO STUDIO",
                fontSize = 11.sp,
                color = Color.LightGray
            )

            Spacer(Modifier.height(24.dp))

            if (page == "Home") {
                Text(
                    "नमस्ते Creator! 🚀",
                    fontSize = 25.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "आपका अगला वीडियो यहाँ से शुरू होगा।",
                    color = Color.LightGray
                )

                Spacer(Modifier.height(20.dp))

                listOf(
                    "✍️  AI Script Writer",
                    "🖼️  Thumbnail Studio",
                    "🎙️  Voice-over Studio",
                    "🎬  Video Projects",
                    "▶️  YouTube Upload"
                ).forEach { item ->
                    Card(
                        Modifier.fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clickable {
                                page = item.substringAfter("  ")
                                message = ""
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = Panel
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            item,
                            Modifier.padding(18.dp),
                            fontSize = 17.sp,
                            color = Color.White
                        )
                    }
                }
            } else if (page == "AI Script Writer") {
                Text(
                    "AI SCRIPT WRITER ✍️",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = Cyan
                )
                Text(
                    "अपनी अगली वीडियो स्क्रिप्ट तैयार करें।",
                    color = Color.LightGray
                )

                Spacer(Modifier.height(20.dp))

                Text("1. अपना Mode चुनें", color = Color.White,
                    fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ModeButton("🚀 Cosmic Hindi", mode == "Cosmic Hindi") {
                        mode = "Cosmic Hindi"
                        message = ""
                    }
                    ModeButton("🎬 Creator", mode == "Creator") {
                        mode = "Creator"
                        message = ""
                    }
                }

                Spacer(Modifier.height(18.dp))

                Text("2. वीडियो का Topic लिखें",
                    color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = topic,
                    onValueChange = {
                        topic = it
                        message = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("जैसे: Black Hole कैसे बनता है?")
                    },
                    minLines = 3,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Cyan,
                        unfocusedBorderColor = Color.Gray,
                        cursorColor = Cyan
                    )
                )

                Spacer(Modifier.height(18.dp))

                Text("3. वीडियो का प्रकार",
                    color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ModeButton("Shorts", videoType == "Shorts") {
                        videoType = "Shorts"
                    }
                    ModeButton("Long Video", videoType == "Long Video") {
                        videoType = "Long Video"
                    }
                }

                Spacer(Modifier.height(18.dp))

                Text("4. Script की भाषा",
                    color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ModeButton("Hindi", language == "Hindi") {
                        language = "Hindi"
                    }
                    ModeButton("English", language == "English") {
                        language = "English"
                    }
                }

                Spacer(Modifier.height(24.dp))

                Button(
                    onClick = {
                        message = if (topic.isBlank()) {
                            "पहले वीडियो का Topic लिखिए।"
                        } else {
                            "आपकी Request तैयार है! अगला चरण Gemini AI Backend जोड़ना है।"
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Cyan
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        "✦ Generate Script",
                        color = Bg,
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp
                    )
                }

                if (message.isNotEmpty()) {
                    Spacer(Modifier.height(14.dp))
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Panel
                        )
                    ) {
                        Text(
                            message,
                            Modifier.padding(16.dp),
                            color = Color.White
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))
                TextButton(onClick = { page = "Home" }) {
                    Text("← वापस Home", color = Cyan)
                }
            } else {
                Text(
                    page,
                    fontSize = 24.sp,
                    color = Cyan,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(15.dp))
                Text(
                    "यह सुविधा अगले चरण में जोड़ी जाएगी।",
                    color = Color.White,
                    fontSize = 16.sp
                )
                Spacer(Modifier.height(20.dp))
                Button(onClick = { page = "Home" }) {
                    Text("← वापस Home")
                }
            }

            Spacer(Modifier.height(25.dp))
            Text(
                "COSMIC HINDI • EXPLORE THE UNIVERSE",
                color = Color.Gray,
                fontSize = 10.sp
            )
        }
    }
}

@Composable
fun ModeButton(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (selected) Cyan else Panel
        ),
        shape = RoundedCornerShape(10.dp),
        contentPadding = PaddingValues(
            horizontal = 13.dp,
            vertical = 10.dp
        )
    ) {
        Text(
            label,
            color = if (selected) Bg else Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}
