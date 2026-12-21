package com.insidestrange.studio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.time.LocalDate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { StudioApp() }
    }
}

@Composable
private fun StudioApp() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("studio", 0) }
    var topic by remember { mutableStateOf(prefs.getString("topic", "") ?: "") }
    var script by remember { mutableStateOf(prefs.getString("script", "") ?: "") }
    var status by remember { mutableStateOf("Draft workspace ready") }
    MaterialTheme(colorScheme = darkColorScheme()) {
        Scaffold { padding ->
            Column(
                Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text("INSIDE STRANGE", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Text("STUDIO • ANDROID MVP", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                Card {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Today's production", style = MaterialTheme.typography.titleLarge)
                        Text(LocalDate.now().toString())
                        Text("Target: one original English documentary Short • 9:16")
                        Text("Status: $status", color = MaterialTheme.colorScheme.secondary)
                    }
                }
                Text("1. Daily topic", style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(
                    value = topic, onValueChange = { topic = it; prefs.edit().putString("topic", it).apply() },
                    modifier = Modifier.fillMaxWidth(), label = { Text("Paste today's vidIQ topic") },
                    minLines = 2
                )
                Text("2. Script workspace", style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(
                    value = script, onValueChange = { script = it; prefs.edit().putString("script", it).apply() },
                    modifier = Modifier.fillMaxWidth(), label = { Text("Original English script") },
                    minLines = 7
                )
                Button(
                    onClick = { status = if (topic.isBlank()) "Add a topic before saving" else "Draft saved on this phone"; prefs.edit().putString("topic", topic).putString("script", script).apply() },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Save draft") }
                OutlinedButton(onClick = { status = "No paid services are called by this MVP. Connectors are not configured."; }, modifier = Modifier.fillMaxWidth()) {
                    Text("Check integrations")
                }
                Card {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Automation status", style = MaterialTheme.typography.titleMedium)
                        Text("Not yet connected: vidIQ research, AI script generation, licensed footage/3D rendering, narration, YouTube upload/scheduling, analytics.")
                        Text("This build does not upload or publish anything and will not trigger paid API usage.")
                    }
                }
                Text("Free-first • no hidden billing • drafts stay on this device", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
