package com.cosmichindi.studio

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.ContentValues
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.util.Base64
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import kotlin.concurrent.thread

private val Bg = Color(0xFF080B18)
private val Panel = Color(0xFF141B30)
private val PanelLight = Color(0xFF1C2742)
private val Cyan = Color(0xFF55DDF5)
private val Purple = Color(0xFF9B75FF)
private val White = Color(0xFFF4F7FF)
private val Muted = Color(0xFF9AA8C4)

private const val API_URL =
    "https://cosmichindiapi.sony2000enterprises.workers.dev/"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(8, 11, 24)
        window.navigationBarColor = android.graphics.Color.rgb(8, 11, 24)
        setContent {
            CosmicTheme {
                CosmicApp()
            }
        }
    }
}

@Composable
fun CosmicTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Cyan,
            secondary = Purple,
            background = Bg,
            surface = Panel,
            onPrimary = Bg,
            onBackground = White,
            onSurface = White
        ),
        content = content
    )
}

@Composable
fun CosmicApp() {
    var page by rememberSaveable { mutableStateOf("Home") }
    var mode by rememberSaveable { mutableStateOf("cosmic") }
    var topic by rememberSaveable { mutableStateOf("") }
    var videoType by rememberSaveable { mutableStateOf("Shorts") }
    var language by rememberSaveable { mutableStateOf("Hindi") }
    var message by rememberSaveable { mutableStateOf("") }
    var script by rememberSaveable { mutableStateOf("") }
    var isGenerating by rememberSaveable { mutableStateOf(false) }

    // Thumbnail Studio settings
    var thumbMode by rememberSaveable { mutableStateOf("Cosmic Hindi") }
    var thumbPrompt by rememberSaveable { mutableStateOf("") }
    var thumbText by rememberSaveable { mutableStateOf("") }
    var thumbChannelName by rememberSaveable { mutableStateOf("") }
    var thumbRatio by rememberSaveable { mutableStateOf("16:9") }
    var thumbStyle by rememberSaveable { mutableStateOf("Cinematic") }
    var thumbMessage by rememberSaveable { mutableStateOf("") }
    var thumbBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var isThumbGenerating by rememberSaveable { mutableStateOf(false) }

    val context = androidx.compose.ui.platform.LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF0B1022),
                        Bg,
                        Color(0xFF10152B)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        "✦ COSMIC HINDI STUDIO",
                        color = Cyan,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.2.sp
                    )
                    Text(
                        "AI CREATOR WORKSPACE",
                        color = Muted,
                        fontSize = 10.sp,
                        letterSpacing = 2.sp
                    )
                }
                Surface(
                    color = Color(0xFF183044),
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, Cyan.copy(alpha = 0.45f))
                ) {
                    Text(
                        "● AI POWERED",
                        color = Cyan,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }

            Spacer(Modifier.height(26.dp))

            if (page == "Home") {
                Text(
                    "Create something",
                    color = White,
                    fontSize = 29.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "extraordinary.",
                    color = Cyan,
                    fontSize = 29.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    "Your ideas. Your creativity. Powered by AI.",
                    color = Muted,
                    fontSize = 14.sp
                )

                Spacer(Modifier.height(24.dp))

                FeatureCard(
                    icon = "✍️",
                    title = "AI Script Writer",
                    description = "Create engaging scripts for Shorts and long videos",
                    accent = Cyan,
                    onClick = { page = "AI Script Writer" }
                )
                FeatureCard(
                    icon = "🖼️",
                    title = "Thumbnail Studio",
                    description = "Design eye-catching video thumbnails",
                    accent = Purple,
                    onClick = { page = "Thumbnail Studio" }
                )
                FeatureCard(
                    icon = "🎙️",
                    title = "Voice-over Studio",
                    description = "Create voice-overs for your videos",
                    accent = Cyan,
                    onClick = { page = "Voice-over Studio" }
                )
                FeatureCard(
                    icon = "🎬",
                    title = "Video Projects",
                    description = "Manage and create video projects",
                    accent = Purple,
                    onClick = { page = "Video Projects" }
                )
                FeatureCard(
                    icon = "▶️",
                    title = "YouTube Upload",
                    description = "Prepare your videos for publishing",
                    accent = Cyan,
                    onClick = { page = "YouTube Upload" }
                )
            } else if (page == "AI Script Writer") {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = { page = "Home" }) {
                        Text("‹  HOME", color = Cyan, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "AI SCRIPT WRITER",
                        color = White,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }

                Spacer(Modifier.height(12.dp))

                Text(
                    "What are we creating today?",
                    color = White,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Choose your creative mode and enter a topic.",
                    color = Muted,
                    fontSize = 13.sp
                )

                Spacer(Modifier.height(20.dp))

                Text("SELECT MODE", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(9.dp))

                Row(Modifier.fillMaxWidth()) {
                    ModeCard(
                        title = "🌌 Cosmic Hindi",
                        subtitle = "Space, science & universe",
                        selected = mode == "cosmic",
                        modifier = Modifier.weight(1f),
                        onClick = {
                            mode = "cosmic"
                            message = ""
                        }
                    )
                    Spacer(Modifier.width(10.dp))
                    ModeCard(
                        title = "🎥 Creator Mode",
                        subtitle = "Any topic or niche",
                        selected = mode == "creator",
                        modifier = Modifier.weight(1f),
                        onClick = {
                            mode = "creator"
                            message = ""
                        }
                    )
                }

                Spacer(Modifier.height(20.dp))

                Text("YOUR VIDEO TOPIC", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = topic,
                    onValueChange = { topic = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("e.g. How are black holes formed?", color = Muted)
                    },
                    minLines = 2,
                    maxLines = 4,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Cyan,
                        unfocusedBorderColor = Color(0xFF34415F),
                        focusedTextColor = White,
                        unfocusedTextColor = White,
                        cursorColor = Cyan
                    )
                )

                Spacer(Modifier.height(18.dp))

                Text("VIDEO FORMAT", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Row(Modifier.fillMaxWidth()) {
                    ChoiceButton(
                        text = "Shorts",
                        selected = videoType == "Shorts",
                        modifier = Modifier.weight(1f),
                        onClick = { videoType = "Shorts" }
                    )
                    Spacer(Modifier.width(10.dp))
                    ChoiceButton(
                        text = "Long Video",
                        selected = videoType == "Long Video",
                        modifier = Modifier.weight(1f),
                        onClick = { videoType = "Long Video" }
                    )
                }

                Spacer(Modifier.height(18.dp))

                Text("SCRIPT LANGUAGE", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Row(Modifier.fillMaxWidth()) {
                    ChoiceButton(
                        text = "Hindi",
                        selected = language == "Hindi",
                        modifier = Modifier.weight(1f),
                        onClick = { language = "Hindi" }
                    )
                    Spacer(Modifier.width(10.dp))
                    ChoiceButton(
                        text = "English",
                        selected = language == "English",
                        modifier = Modifier.weight(1f),
                        onClick = { language = "English" }
                    )
                }

                Spacer(Modifier.height(22.dp))

                Button(
                    onClick = {
                        if (topic.isBlank()) {
                            message = "Please enter a video topic first."
                        } else if (!isGenerating) {
                            isGenerating = true
                            message = "Creating your script..."
                            script = ""

                            val requestBody = JSONObject().apply {
                                put("mode", mode)
                                put("topic", topic)
                                put("videoType", videoType)
                                put("language", language)
                            }

                            thread {
                                var connection: HttpURLConnection? = null
                                try {
                                    connection = (URL(API_URL).openConnection() as HttpURLConnection).apply {
                                        requestMethod = "POST"
                                        connectTimeout = 20000
                                        readTimeout = 120000
                                        doOutput = true
                                        setRequestProperty("Content-Type", "application/json")
                                    }

                                    connection.outputStream.use {
                                        it.write(requestBody.toString().toByteArray(Charsets.UTF_8))
                                    }

                                    val code = connection.responseCode
                                    val stream = if (code in 200..299) {
                                        connection.inputStream
                                    } else {
                                        connection.errorStream
                                    }

                                    val responseText = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
                                    val json = JSONObject(responseText)

                                    if (code in 200..299) {
                                        val generated = json.optString(
                                            "script",
                                            json.optString("text", "")
                                        )
                                        if (generated.isNotBlank()) {
                                            Handler(Looper.getMainLooper()).post {
                                                script = generated

thumbText = topic.trim().uppercase()

thumbPrompt = """
    Create a cinematic, professional YouTube thumbnail
    about ${topic.trim()}.
    Main script content:
    ${generated.take(700)}
    Show the most exciting and visually interesting
    idea from this script. Use dramatic lighting,
    detailed visuals and a clean composition.
    Do not generate any text, letters or logos
    inside the image.
""".trimIndent()

thumbMode = if (mode == "cosmic") "Cosmic Hindi" else "Creator Mode"
thumbRatio = if (videoType == "Shorts") "9:16" else "16:9"

message = "Your script and thumbnail details are ready!"
isGenerating = false
                                        }
                                        } else {
                                            throw Exception("The AI returned an empty script.")
                                        }
                                    } else {
                                        val error = json.optString(
                                            "details",
                                            json.optString("error", "Request failed. Please try again.")
                                        )
                                        throw Exception(error)
                                    }
                                } catch (e: Exception) {
                                    Handler(Looper.getMainLooper()).post {
                                        message = e.message ?: "Something went wrong. Please try again."
                                        isGenerating = false
                                    }
                                } finally {
                                    connection?.disconnect()
                                }
                            }
                        }
                    },
                    enabled = !isGenerating,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Cyan,
                        contentColor = Bg,
                        disabledContainerColor = Cyan.copy(alpha = 0.4f)
                    )
                ) {
                    if (isGenerating) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = Bg,
                            strokeWidth = 2.dp
                        )
                        Spacer(Modifier.width(10.dp))
                        Text("GENERATING...")
                    } else {
                        Text("✦  GENERATE SCRIPT", fontWeight = FontWeight.ExtraBold)
                    }
                }

                if (message.isNotBlank()) {
                    Spacer(Modifier.height(14.dp))
                    Text(message, color = if (script.isNotBlank()) Cyan else Muted, fontSize = 13.sp)
                }

                if (script.isNotBlank()) {
                    Spacer(Modifier.height(18.dp))
                    Surface(
                        color = Panel,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, Purple.copy(alpha = 0.5f))
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    "GENERATED SCRIPT",
                                    color = Cyan,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                TextButton(
                                    onClick = {
                                        val clipboard = context.getSystemService(
                                            Context.CLIPBOARD_SERVICE
                                        ) as ClipboardManager
                                        clipboard.setPrimaryClip(
                                            ClipData.newPlainText("Generated Script", script)
                                        )
                                        message = "Script copied to clipboard!"
                                    }
                                ) {
                                    Text("COPY SCRIPT", color = Cyan, fontWeight = FontWeight.Bold)
                                }
                            }
                            HorizontalDivider(color = Color(0xFF34415F))
                            Spacer(Modifier.height(12.dp))
                            Text(
                                script,
                                color = White,
                                fontSize = 14.sp,
                                lineHeight = 23.sp
                            )
                        }
                    }
                }
            } else if (page == "Thumbnail Studio") {
                TextButton(onClick = { page = "Home" }) {
                    Text("‹  BACK TO HOME", color = Cyan, fontWeight = FontWeight.Bold)
                }

                Spacer(Modifier.height(12.dp))
                Text("✦ THUMBNAIL STUDIO", color = White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                Text("Create eye-catching YouTube thumbnails with AI.", color = Muted, fontSize = 13.sp)

                Spacer(Modifier.height(20.dp))
                Text("SELECT CREATION MODE", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(9.dp))
                Row(Modifier.fillMaxWidth()) {
                    ModeCard(
                        title = "🌌 Cosmic Hindi",
                        subtitle = "Our channel branding",
                        selected = thumbMode == "Cosmic Hindi",
                        modifier = Modifier.weight(1f),
                        onClick = { thumbMode = "Cosmic Hindi"; thumbMessage = "" }
                    )
                    Spacer(Modifier.width(10.dp))
                    ModeCard(
                        title = "🎥 Creator Mode",
                        subtitle = "Your own channel",
                        selected = thumbMode == "Creator Mode",
                        modifier = Modifier.weight(1f),
                        onClick = { thumbMode = "Creator Mode"; thumbMessage = "" }
                    )
                }

                Spacer(Modifier.height(20.dp))
                Text("THUMBNAIL SIZE", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Row(Modifier.fillMaxWidth()) {
                    ChoiceButton(
                        text = "16:9  •  1280 × 720",
                        selected = thumbRatio == "16:9",
                        modifier = Modifier.weight(1f),
                        onClick = { thumbRatio = "16:9" }
                    )
                    Spacer(Modifier.width(8.dp))
                    ChoiceButton(
                        text = "9:16  •  1080 × 1920",
                        selected = thumbRatio == "9:16",
                        modifier = Modifier.weight(1f),
                        onClick = { thumbRatio = "9:16" }
                    )
                }

                Spacer(Modifier.height(20.dp))
                Text("DESCRIBE YOUR THUMBNAIL", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = thumbPrompt,
                    onValueChange = { thumbPrompt = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Describe the image you want...", color = Muted) },
                    minLines = 3,
                    maxLines = 5,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Cyan,
                        unfocusedBorderColor = Color(0xFF34415F),
                        focusedTextColor = White,
                        unfocusedTextColor = White,
                        cursorColor = Cyan
                    )
                )

                Spacer(Modifier.height(18.dp))
                Text("THUMBNAIL TEXT", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = thumbText,
                    onValueChange = { thumbText = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Enter the main title on image...", color = Muted) },
                    minLines = 1,
                    maxLines = 2,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Cyan,
                        unfocusedBorderColor = Color(0xFF34415F),
                        focusedTextColor = White,
                        unfocusedTextColor = White,
                        cursorColor = Cyan
                    )
                )

                Spacer(Modifier.height(18.dp))
                if (thumbMode == "Cosmic Hindi") {
                    Text("CHANNEL BRANDING", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Surface(
                        color = Panel,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, Cyan.copy(alpha = 0.5f))
                    ) {
                        Text(
                            "✦  COSMIC HINDI  •  Automatically included",
                            color = Cyan,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(15.dp)
                        )
                    }
                } else {
                    Text("YOUR CHANNEL NAME (OPTIONAL)", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = thumbChannelName,
                        onValueChange = { thumbChannelName = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Enter your channel name...", color = Muted) },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Cyan,
                            unfocusedBorderColor = Color(0xFF34415F),
                            focusedTextColor = White,
                            unfocusedTextColor = White,
                            cursorColor = Cyan
                        )
                    )
                    Text("Leave empty if you don't want channel branding.", color = Muted, fontSize = 11.sp)
                }

                Spacer(Modifier.height(20.dp))
                Text("VISUAL STYLE", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Row(Modifier.fillMaxWidth()) {
                    listOf("Cinematic", "Futuristic", "Minimal").forEach { style ->
                        ChoiceButton(
                            text = style,
                            selected = thumbStyle == style,
                            modifier = Modifier.weight(1f),
                            onClick = { thumbStyle = style }
                        )
                        if (style != "Minimal") Spacer(Modifier.width(6.dp))
                    }
                }

                Spacer(Modifier.height(22.dp))

                Button(
                    onClick = {
                        if (thumbPrompt.isBlank()) {
                            thumbMessage = "Please describe your thumbnail first."
                        } else if (!isThumbGenerating) {
                            isThumbGenerating = true
                            thumbMessage = "AI is creating your thumbnail..."

                            val imagePrompt = buildString {
                                append(thumbPrompt)
                                append(". Style: ")
                                append(thumbStyle)
                                append(". YouTube thumbnail, high quality, professional composition.")
                                if (thumbText.isNotBlank()) {
                                    append(" Main title concept: ")
                                    append(thumbText)
                                }
                                if (thumbMode == "Cosmic Hindi") {
                                    append(". Include COSMIC HINDI channel branding.")
                                } else if (thumbChannelName.isNotBlank()) {
                                    append(". Channel branding: ")
                                    append(thumbChannelName)
                                }
                            }

                            thread {
                                var connection: HttpURLConnection? = null
                                try {
                                    connection = (URL(API_URL).openConnection() as HttpURLConnection).apply {
                                        requestMethod = "POST"
                                        connectTimeout = 20000
                                        readTimeout = 120000
                                        doOutput = true
                                        setRequestProperty("Content-Type", "application/json")
                                    }

                                    val request = JSONObject()
                                        .put("action", "generateThumbnail")
                                        .put("prompt", imagePrompt)
                                        .put("imagePrompt", imagePrompt)
                                        .put("mode", if (thumbMode == "Cosmic Hindi") "cosmic" else "creator")
                                        .put("channelName", thumbChannelName)
                                        .put("aspectRatio", thumbRatio)
                                        .put("title", thumbText)

                                    connection.outputStream.use {
                                        it.write(request.toString().toByteArray(Charsets.UTF_8))
                                    }

                                    val code = connection.responseCode
                                    val stream = if (code in 200..299) {
                                        connection.inputStream
                                    } else {
                                        connection.errorStream
                                    }

                                    val responseText = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
                                    val json = JSONObject(responseText)

                                    if (code !in 200..299 || !json.optBoolean("success", false)) {
                                        throw Exception(json.optString("error", "Thumbnail generation failed."))
                                    }

                                    val encoded = json.optString("image", "")
                                        .substringAfter("base64,", json.optString("image", ""))

                                    if (encoded.isBlank()) {
                                        throw Exception("AI returned an empty image.")
                                    }

                                    val bytes = Base64.decode(encoded, Base64.DEFAULT)
                                    val bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
                                        ?: throw Exception("Could not read the generated image.")

                                    Handler(Looper.getMainLooper()).post {
                                        thumbBitmap = bitmap
                                        thumbMessage = "Your thumbnail is ready!"
                                        isThumbGenerating = false
                                    }
                                } catch (e: Exception) {
                                    Handler(Looper.getMainLooper()).post {
                                        thumbMessage = e.message ?: "Thumbnail generation failed."
                                        isThumbGenerating = false
                                    }
                                } finally {
                                    connection?.disconnect()
                                }
                            }
                        }
                    },
                    enabled = !isThumbGenerating,
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Cyan,
                        contentColor = Bg
                    )
                ) {
                    if (isThumbGenerating) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = Bg,
                            strokeWidth = 2.dp
                        )
                        Spacer(Modifier.width(10.dp))
                        Text("GENERATING...")
                    } else {
                        Text("✦  GENERATE THUMBNAIL", fontWeight = FontWeight.ExtraBold)
                    }
                }

                if (thumbBitmap != null) {
                    Spacer(Modifier.height(18.dp))
                    Text("THUMBNAIL PREVIEW", color = Cyan, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Image(
                        bitmap = thumbBitmap!!.asImageBitmap(),
                        contentDescription = "Generated Thumbnail",
                        modifier = Modifier.fillMaxWidth().heightIn(max = 520.dp),
                        contentScale = ContentScale.Fit
                    )

                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = {
                            val bitmap = thumbBitmap
                            if (bitmap != null) {
                                thread {
                                    try {
                                        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
                                            throw Exception("Gallery saving currently supports Android 10 and above.")
                                        }

                                        val values = ContentValues().apply {
                                            put(MediaStore.Images.Media.DISPLAY_NAME,
                                                "CosmicHindi_${System.currentTimeMillis()}.jpg")
                                            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
                                            put(MediaStore.Images.Media.RELATIVE_PATH,
                                                Environment.DIRECTORY_PICTURES + "/Cosmic Hindi Studio")
                                            put(MediaStore.Images.Media.IS_PENDING, 1)
                                        }

                                        val uri = context.contentResolver.insert(
                                            MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values
                                        ) ?: throw Exception("Could not create image file.")

                                        context.contentResolver.openOutputStream(uri)?.use {
                                            if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 95, it)) {
                                                throw Exception("Could not save thumbnail.")
                                            }
                                        } ?: throw Exception("Could not open image file.")

                                        val done = ContentValues().apply {
                                            put(MediaStore.Images.Media.IS_PENDING, 0)
                                        }
                                        context.contentResolver.update(uri, done, null, null)

                                        Handler(Looper.getMainLooper()).post {
                                            thumbMessage = "Thumbnail saved in Pictures/Cosmic Hindi Studio!"
                                        }
                                    } catch (e: Exception) {
                                        Handler(Looper.getMainLooper()).post {
                                            thumbMessage = e.message ?: "Could not save thumbnail."
                                        }
                                    }
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Purple)
                    ) {
                        Text("SAVE THUMBNAIL", color = White, fontWeight = FontWeight.Bold)
                    }
                }

                if (thumbMessage.isNotBlank()) {
                    Spacer(Modifier.height(12.dp))
                    Text(thumbMessage, color = Cyan, fontSize = 13.sp)
                }
            } else {
                TextButton(onClick = { page = "Home" }) {
                    Text("‹  BACK TO HOME", color = Cyan, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(18.dp))
                Text(page, color = White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))
                Surface(
                    color = Panel,
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, Purple.copy(alpha = 0.4f))
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text("Coming Soon", color = Cyan, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "This studio feature will be added in a future update.",
                            color = Muted,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            Spacer(Modifier.height(30.dp))
            HorizontalDivider(color = Color(0xFF26314A))
            Spacer(Modifier.height(12.dp))
            Text(
                "COSMIC HINDI STUDIO  •  CREATE BEYOND LIMITS",
                color = Muted,
                fontSize = 9.sp,
                letterSpacing = 1.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
fun FeatureCard(
    icon: String,
    title: String,
    description: String,
    accent: Color,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
            .clickable { onClick() },
        color = Panel,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.28f))
    ) {
        Row(
            modifier = Modifier.padding(17.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = accent.copy(alpha = 0.12f),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(icon, fontSize = 25.sp, modifier = Modifier.padding(12.dp))
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, color = White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(description, color = Muted, fontSize = 12.sp)
            }
            Text("›", color = accent, fontSize = 28.sp)
        }
    }
}

@Composable
fun ModeCard(
    title: String,
    subtitle: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .heightIn(min = 104.dp)
            .clickable { onClick() },
        color = if (selected) Color(0xFF173347) else Panel,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(
            1.dp,
            if (selected) Cyan else Color(0xFF34415F)
        )
    ) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.Center) {
            Text(title, color = if (selected) Cyan else White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(7.dp))
            Text(subtitle, color = Muted, fontSize = 10.sp, lineHeight = 14.sp)
        }
    }
}

@Composable
fun ChoiceButton(
    text: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .height(46.dp)
            .clickable { onClick() },
        color = if (selected) Color(0xFF173347) else Panel,
        shape = RoundedCornerShape(13.dp),
        border = BorderStroke(
            1.dp,
            if (selected) Cyan else Color(0xFF34415F)
        )
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text,
                color = if (selected) Cyan else White,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )
        }
    }
}
