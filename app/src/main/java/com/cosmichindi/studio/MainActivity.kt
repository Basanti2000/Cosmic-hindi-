package com.cosmichindi.studio

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import kotlin.concurrent.thread

private val Bg = Color(0xFF080B18)
private val Panel = Color(0xFF19213A)
private val Cyan = Color(0xFF55DDF5)

private const val API_URL =
    "https://cosmichindiapi.sony2000enterprises.workers.dev/"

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
    var script by remember { mutableStateOf("") }
    var isGenerating by remember { mutableStateOf(false) }

    val context = androidx.compose.ui.platform.LocalContext.current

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

                Text(
                    "1. अपना Mode चुनें",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ModeButton("🚀 Cosmic Hindi", mode == "Cosmic Hindi") {
                        mode = "Cosmic Hindi"
                        message = ""
                        script = ""
                    }
                    ModeButton("🎬 Creator", mode == "Creator") {
                        mode = "Creator"
                        message = ""
                        script = ""
                    }
                }

                Spacer(Modifier.height(18.dp))

                Text(
                    "2. वीडियो का Topic लिखें",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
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

                Text(
                    "3. वीडियो का प्रकार",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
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

                Text(
                    "4. Script की भाषा",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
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
                        if (topic.isBlank()) {
                            message = "पहले वीडियो का Topic लिखिए।"
                        } else if (!isGenerating) {
                            isGenerating = true
                            script = ""
                            message = "AI Script तैयार कर रहा है... कृपया इंतजार करें।"

                            val selectedMode =
                                if (mode == "Cosmic Hindi") "cosmic" else "creator"

                            val requestBody = JSONObject().apply {
                                put("mode", selectedMode)
                                put("topic", topic)
                                put("videoType", videoType)
                                put("language", language)
                            }

                            thread {
                                var resultScript = ""
                                var errorMessage = ""

                                try {
                                    val connection =
                                        URL(API_URL).openConnection()
                                            as HttpURLConnection

                                    connection.requestMethod = "POST"
                                    connection.connectTimeout = 20000
                                    connection.readTimeout = 120000
                                    connection.doOutput = true
                                    connection.setRequestProperty(
                                        "Content-Type",
                                        "application/json"
                                    )

                                    connection.outputStream.use {
                                        it.write(
                                            requestBody.toString().toByteArray(
                                                Charsets.UTF_8
                                            )
                                        )
                                    }

                                    val status = connection.responseCode
                                    val response = (
                                        if (status in 200..299)
                                            connection.inputStream
                                        else
                                            connection.errorStream
                                    ).bufferedReader().use { it.readText() }

                                    val json = JSONObject(response)

                                    if (status in 200..299 &&
                                        json.optBoolean("success", false)
                                    ) {
                                        resultScript = json.optString(
                                            "script",
                                            json.optString("text", "")
                                        )
                                    } else {
                                        errorMessage = json.optString(
                                            "details",
                                            json.optString(
                                                "error",
                                                "Script Generate नहीं हुई।"
                                            )
                                        )
                                    }

                                    connection.disconnect()

                                } catch (e: Exception) {
                                    errorMessage =
                                        "Connection Error: ${e.message}"
                                }

                                Handler(Looper.getMainLooper()).post {
                                    isGenerating = false

                                    if (resultScript.isNotBlank()) {
                                        script = resultScript
                                        message = "आपकी Script तैयार है! 🚀"
                                    } else {
                                        message = errorMessage
                                    }
                                }
                            }
                        }
                    },
                    enabled = !isGenerating,
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Cyan
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        if (isGenerating) "Generating..." else "✦ Generate Script",
                        color = Bg,
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp
                    )
                }

                if (message.isNotEmpty()) {
                    Spacer(Modifier.height(14.dp))
                    Text(message, color = Cyan)
                }

                if (script.isNotEmpty()) {
                    Spacer(Modifier.height(14.dp))

                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Panel
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                "आपकी AI Script",
                                color = Cyan,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )

                            Spacer(Modifier.height(12.dp))

                            Text(
                                script,
                                color = Color.White,
                                fontSize = 15.sp
                            )

                            Spacer(Modifier.height(16.dp))

                            Button(
                                onClick = {
                                    val clipboard =
                                        context.getSystemService(
                                            Context.CLIPBOARD_SERVICE
                                        ) as ClipboardManager

                                    clipboard.setPrimaryClip(
                                        ClipData.newPlainText(
                                            "Cosmic Hindi Script",
                                            script
                                        )
                                    )
                                    message = "Script Copy हो गई! ✅"
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Cyan
                                )
                            ) {
                                Text(
                                    "📋 Copy Script",
                                    color = Bg,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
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
