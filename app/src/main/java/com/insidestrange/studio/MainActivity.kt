package com.insidestrange.studio

import android.os.Bundle
import android.content.Intent
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import java.time.LocalDate

private val Ink = Color(0xFF0B1020)
private val Panel = Color(0xFF151E31)
private val Panel2 = Color(0xFF1D2940)
private val Accent = Color(0xFF8FB4FF)
private val Muted = Color(0xFFAAB7CC)
private val Good = Color(0xFF73D6B0)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { InsideStrangeApp() }
    }
}

@Composable
private fun InsideStrangeApp() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("inside_strange", 0) }
    var page by remember { mutableStateOf("Home") }
    var topic by remember { mutableStateOf(prefs.getString("topic", "") ?: "") }
    var script by remember { mutableStateOf(prefs.getString("script", "") ?: "") }
    var chatInput by remember { mutableStateOf("") }
    var messages by remember {
        mutableStateOf(listOf("Studio Assistant" to "Assalam-o-alaikum! I can guide your documentary workflow. AI provider connection is not active in this build."))
    }
    var narrator by remember { mutableStateOf(prefs.getString("narrator", "Documentary Voice 01") ?: "Documentary Voice 01") }
    var musicMood by remember { mutableStateOf(prefs.getString("music", "Cinematic / restrained") ?: "Cinematic / restrained") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent, secondary = Good, background = Ink, surface = Panel,
            onPrimary = Ink, onBackground = Color.White, onSurface = Color.White,
            surfaceVariant = Panel2, onSurfaceVariant = Muted
        )
    ) {
        Scaffold(
            containerColor = Ink,
            bottomBar = {
                NavigationBar(containerColor = Panel, contentColor = Color.White) {
                    val tabs = listOf(
                        Triple("Home", Icons.Filled.Dashboard, "Home"),
                        Triple("Research", Icons.Filled.Search, "Research"),
                        Triple("Create", Icons.Filled.AutoAwesome, "Create"),
                        Triple("Studio", Icons.Filled.Movie, "Studio"),
                        Triple("Chat", Icons.Filled.Chat, "Chat"),
                        Triple("Connect", Icons.Filled.Cloud, "Connections")
                    )
                    tabs.forEach { (label, icon, route) ->
                        NavigationBarItem(
                            selected = page == route,
                            onClick = { page = route },
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label, fontSize = 10.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Accent,
                                selectedTextColor = Accent,
                                indicatorColor = Panel2,
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(shape = RoundedCornerShape(13.dp), color = Panel2) {
                        Icon(Icons.Filled.MovieFilter, null, tint = Accent, modifier = Modifier.padding(10.dp).size(23.dp))
                    }
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text("INSIDE STRANGE", fontWeight = FontWeight.ExtraBold, letterSpacing = 1.2.sp)
                        Text("DOCUMENTARY STUDIO", color = Muted, fontSize = 9.sp, letterSpacing = 1.5.sp)
                    }
                    Surface(color = Color(0xFF17352F), shape = RoundedCornerShape(30.dp)) {
                        Text("FREE-FIRST", color = Good, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp))
                    }
                }
                when (page) {
                    "Home" -> HomePage(
                        topic = topic, onTopic = { topic = it; prefs.edit().putString("topic", it).apply() },
                        onNavigate = { page = it }
                    )
                    "Research" -> ResearchPage(topic, { topic = it; prefs.edit().putString("topic", it).apply() })
                    "Create" -> CreatePage(script, { script = it; prefs.edit().putString("script", it).apply() })
                    "Studio" -> StudioPage(
                        narrator, { narrator = it; prefs.edit().putString("narrator", it).apply() },
                        musicMood, { musicMood = it; prefs.edit().putString("music", it).apply() },
                        onNavigate = { page = it }
                    )
                    "Chat" -> ChatPage(messages, { messages = it }, chatInput, { chatInput = it })
                    "Connections" -> ConnectionsPage()
                }
            }
        }
    }
}

@Composable
private fun HomePage(topic: String, onTopic: (String) -> Unit, onNavigate: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, bottom = 22.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("Your story. Your standard.", fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Text("A daily original documentary workflow — not a mass-production tool.", color = Muted, fontSize = 13.sp)
        }
        item {
            Surface(color = Panel, shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.fillMaxWidth().padding(17.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("TODAY'S PRODUCTION", color = Accent, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
                        Spacer(Modifier.weight(1f))
                        Text(LocalDate.now().toString(), color = Muted, fontSize = 10.sp)
                    }
                    Text("One original film", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("Daily target: 1 • Format: 9:16 • Language: US/UK English", color = Muted, fontSize = 12.sp)
                    LinearProgressIndicator(progress = { 0f }, modifier = Modifier.fillMaxWidth(), color = Accent, trackColor = Panel2)
                    Text("Production status: Draft workspace", color = Good, fontSize = 12.sp)
                }
            }
        }
        item {
            Text("Start with today's story", fontWeight = FontWeight.Bold, fontSize = 17.sp)
            OutlinedTextField(
                value = topic, onValueChange = onTopic, modifier = Modifier.fillMaxWidth(),
                label = { Text("Paste a topic from vidIQ") },
                placeholder = { Text("What unusual story should we investigate?") },
                minLines = 2, shape = RoundedCornerShape(14.dp)
            )
            Text("vidIQ is not connected yet. You can paste its topic here.", color = Muted, fontSize = 11.sp)
        }
        item { SectionTitle("YOUR WORKSPACE") }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                FeatureRow(Icons.Filled.Search, "Research & Fact-check", "Sources, evidence and original angle", "Research", onNavigate)
                FeatureRow(Icons.Filled.Description, "Script Writer", "Unique documentary narration", "Create", onNavigate)
                FeatureRow(Icons.Filled.Movie, "AI Animation & Footage", "Real footage + custom 3D scenes", "Studio", onNavigate)
                FeatureRow(Icons.Filled.Chat, "Studio Chatbot", "Ask for help with your production", "Chat", onNavigate)
                FeatureRow(Icons.Filled.Cloud, "Connections", "Manage official service accounts", "Connections", onNavigate)
            }
        }
        item {
            Surface(color = Color(0xFF33291B), shape = RoundedCornerShape(14.dp)) {
                Column(Modifier.padding(14.dp)) {
                    Text("Originality protection", color = Color(0xFFFFD28A), fontWeight = FontWeight.Bold)
                    Text("No copy-paste scripts, recycled scene sequences or auto-publishing of unchecked videos. A failed quality check blocks publishing.", color = Color(0xFFE7D5B5), fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
private fun ResearchPage(topic: String, onTopic: (String) -> Unit) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        item { PageHeading("Research desk", "Build a story from evidence, not copied summaries.") }
        item {
            OutlinedTextField(value = topic, onValueChange = onTopic, modifier = Modifier.fillMaxWidth(), label = { Text("Documentary topic") }, minLines = 3)
        }
        item { InfoCard("Topic source", "vidIQ daily topic input is planned. No vidIQ account is connected in this build.") }
        item { InfoCard("Research checklist", "Find primary sources • verify dates and names • cross-check important claims • record source links • identify what is unknown.") }
        item { InfoCard("Originality check", "The final script must add its own explanation, context and storytelling. Do not rewrite another creator's video.") }
        item { StatusLine("Integration", "Not connected", false) }
    }
}

@Composable
private fun CreatePage(script: String, onScript: (String) -> Unit) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        item { PageHeading("Script workshop", "Original English documentary writing.") }
        item {
            OutlinedTextField(
                value = script, onValueChange = onScript, modifier = Modifier.fillMaxWidth().heightIn(min = 220.dp),
                label = { Text("Documentary script") }, placeholder = { Text("Write or paste your original script here...") },
                minLines = 10
            )
        }
        item { InfoCard("Story structure", "Hook → context → evidence → surprising insight → conclusion. Avoid unsupported claims and copied wording.") }
        item { StatusLine("AI script generation", "Provider not connected", false) }
        item { Text("Your draft is saved locally on this phone as you type.", color = Muted, fontSize = 11.sp) }
    }
}

@Composable
private fun StudioPage(narrator: String, onNarrator: (String) -> Unit, music: String, onMusic: (String) -> Unit, onNavigate: (String) -> Unit) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        item { PageHeading("Production studio", "Real footage blended with story-specific realistic 3D animation.") }
        item { SectionTitle("VISUAL DIRECTION") }
        item { InfoCard("AI animation", "Custom scenes, consistent characters, cinematic lighting and camera movement. Generation provider is not connected yet.") }
        item { InfoCard("Real footage & photos", "Use licensed footage and images only. Each scene must support the narration; no random stock slideshow.") }
        item { SectionTitle("VOICE & SOUND") }
        item {
            OutlinedTextField(value = narrator, onValueChange = onNarrator, modifier = Modifier.fillMaxWidth(), label = { Text("Preferred narrator profile") })
            Text("Preference saved locally. No voice service is connected yet.", color = Muted, fontSize = 11.sp)
        }
        item {
            OutlinedTextField(value = music, onValueChange = onMusic, modifier = Modifier.fillMaxWidth(), label = { Text("Music direction") })
            Text("Use YouTube Audio Library or properly licensed music. No track is downloaded automatically.", color = Muted, fontSize = 11.sp)
        }
        item { SectionTitle("EDIT & DELIVERY") }
        item { InfoCard("Automated edit plan", "Narration-led timeline • custom scene pacing • captions • restrained music • sound effects • final audio/video checks.") }
        item { InfoCard("Publishing gate", "Preview and quality approval required. Scheduling and YouTube upload are not connected yet.") }
        item { Button(onClick = { onNavigate("Chat") }, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Filled.Chat, null); Spacer(Modifier.width(8.dp)); Text("Ask Studio Assistant") } }
    }
}

@Composable
private fun ConnectionsPage() {
    val context = LocalContext.current
    fun open(url: String) {
        runCatching {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
    }
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { PageHeading("Connections", "Open official account pages. This build does not store passwords or claim a service is connected.") }
        item { ConnectionCard("vidIQ", "Topics, keyword research, titles, descriptions and channel insights. Sign in to your vidIQ account; app-level API/OAuth access is not verified.", "Open vidIQ sign-in", "https://app.vidiq.com/login") { open("https://app.vidiq.com/login") } }
        item { ConnectionCard("YouTube Studio", "Channel management, analytics and scheduling. A secure Google OAuth flow and YouTube API project are still required before in-app publishing.", "Open YouTube Studio", "https://studio.youtube.com") { open("https://studio.youtube.com") } }
        item { ConnectionCard("AI research / chatbot", "A live assistant needs an authorized provider connection. No API key is requested or saved in this demo build.", "Explore Google AI Studio", "https://aistudio.google.com") { open("https://aistudio.google.com") } }
        item { ConnectionCard("AI voice", "Narration generation needs a supported text-to-speech provider and its own authorization. A narrator preference alone does not generate audio.", "Explore ElevenLabs", "https://elevenlabs.io") { open("https://elevenlabs.io") } }
        item { ConnectionCard("AI video & 3D", "Video generation services have account limits and may not offer a public app API. No generation provider is connected yet.", "Explore Hugging Face", "https://huggingface.co") { open("https://huggingface.co") } }
        item { ConnectionCard("Licensed footage & images", "Use assets only when their licence permits your intended YouTube use. Check each asset's terms before downloading.", "Explore Pexels", "https://www.pexels.com") { open("https://www.pexels.com") } }
        item { ConnectionCard("Music & sound effects", "Use YouTube Audio Library or properly licensed tracks. This page does not download or attach music automatically.", "Open YouTube Audio Library", "https://www.youtube.com/audiolibrary") { open("https://www.youtube.com/audiolibrary") } }
        item {
            Surface(color = Color(0xFF33291B), shape = RoundedCornerShape(14.dp)) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text("Connection status: not verified", color = Color(0xFFFFD28A), fontWeight = FontWeight.Bold)
                    Text("Opening a website is not the same as connecting it to this app. Real in-app linking requires each provider's supported OAuth/API method, app credentials and secure token storage. No hidden billing or automatic paid calls are enabled.", color = Color(0xFFE7D5B5), fontSize = 12.sp, lineHeight = 18.sp)
                }
            }
        }
    }
}

@Composable
private fun ConnectionCard(title: String, description: String, action: String, url: String, onOpen: () -> Unit) {
    Surface(color = Panel, shape = RoundedCornerShape(15.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(title, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                Text("NOT LINKED", color = Color(0xFFFFC477), fontSize = 9.sp, fontWeight = FontWeight.Bold)
            }
            Text(description, color = Muted, fontSize = 12.sp, lineHeight = 17.sp)
            TextButton(onClick = onOpen) { Text(action); Spacer(Modifier.width(5.dp)); Icon(Icons.Filled.OpenInNew, null, modifier = Modifier.size(15.dp)) }
        }
    }
}

@Composable
private fun ChatPage(messages: List<Pair<String, String>>, onMessages: (List<Pair<String, String>>) -> Unit, input: String, onInput: (String) -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        PageHeading("Studio chatbot", "Offline guidance mode — AI connection is not active.")
        Surface(color = Panel, shape = RoundedCornerShape(16.dp), modifier = Modifier.weight(1f).fillMaxWidth()) {
            LazyColumn(Modifier.fillMaxSize().padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(messages) { (sender, body) ->
                    val isUser = sender == "You"
                    Column(Modifier.fillMaxWidth(), horizontalAlignment = if (isUser) Alignment.End else Alignment.Start) {
                        Text(sender, color = Accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Surface(color = if (isUser) Panel2 else Color(0xFF202D42), shape = RoundedCornerShape(13.dp)) {
                            Text(body, modifier = Modifier.padding(11.dp), fontSize = 13.sp, color = Color.White)
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(9.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(value = input, onValueChange = onInput, modifier = Modifier.weight(1f), placeholder = { Text("Ask about your documentary...") }, maxLines = 3)
            IconButton(onClick = {
                if (input.isNotBlank()) {
                    val reply = offlineReply(input)
                    onMessages(messages + ("You" to input.trim()) + ("Studio Assistant" to reply))
                    onInput("")
                }
            }) { Icon(Icons.Filled.Send, contentDescription = "Send", tint = Accent) }
        }
        Text("Offline demo replies only. Connect an authorized AI provider to enable live AI chat.", color = Muted, fontSize = 10.sp, modifier = Modifier.padding(bottom = 8.dp))
    }
}

private fun offlineReply(message: String): String {
    val q = message.lowercase()
    return when {
        "topic" in q || "vidiq" in q -> "Paste a topic from vidIQ in the Research page. The vidIQ connection has not been configured yet."
        "voice" in q || "narrator" in q -> "Choose and save a narrator profile in Studio. Actual voice generation needs an authorized text-to-speech provider."
        "animation" in q || "visual" in q || "footage" in q -> "Plan a unique scene for each script beat. Use licensed footage plus custom 3D animation. Generation services are not connected yet."
        "music" in q || "sound" in q -> "Choose a mood that supports the story, keep narration clear, and use YouTube Audio Library or correctly licensed tracks."
        "publish" in q || "youtube" in q -> "Publishing is not connected. The intended workflow requires preview, originality and rights checks, then authorized YouTube scheduling."
        else -> "I can guide the workflow in offline demo mode. Live AI answers will require an authorized AI provider; no paid calls are made by this build."
    }
}

@Composable
private fun FeatureRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String, route: String, onNavigate: (String) -> Unit) {
    Surface(color = Panel, shape = RoundedCornerShape(15.dp), modifier = Modifier.fillMaxWidth().clickable { onNavigate(route) }) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = Accent, modifier = Modifier.size(25.dp))
            Spacer(Modifier.width(13.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Text(subtitle, color = Muted, fontSize = 11.sp)
            }
            Icon(Icons.Filled.ChevronRight, null, tint = Muted)
        }
    }
}

@Composable
private fun PageHeading(title: String, subtitle: String) {
    Column(Modifier.padding(bottom = 5.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Text(title, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted, fontSize = 12.sp)
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(title, color = Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.3.sp)
}

@Composable
private fun InfoCard(title: String, body: String) {
    Surface(color = Panel, shape = RoundedCornerShape(15.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, fontWeight = FontWeight.SemiBold)
            Text(body, color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
        }
    }
}

@Composable
private fun StatusLine(label: String, status: String, connected: Boolean) {
    Surface(color = Panel, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(13.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(label, modifier = Modifier.weight(1f), fontSize = 13.sp)
            Text(status, color = if (connected) Good else Color(0xFFFFC477), fontSize = 11.sp)
        }
    }
}
