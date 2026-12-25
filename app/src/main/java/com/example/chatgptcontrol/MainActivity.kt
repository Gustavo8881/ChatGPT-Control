package com.example.chatgptcontrol

import android.os.Bundle
import android.provider.Settings
import android.content.Intent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * ChatGPT-Control prototype.
 *
 * This is a transparent, user-controlled prototype only. It does NOT:
 *  - silently enable accessibility services
 *  - collect credentials
 *  - access messages
 *  - run in the background without user action
 *
 * Accessibility permission is optional and must be enabled manually by the
 * user in system settings. The app only opens the settings screen and lets
 * the user decide.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    InfoScreen(onOpenAccessibilitySettings = {
                        // Only opens the system settings page; the user must
                        // enable the service manually. Nothing is enabled here.
                        startActivity(
                            Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                        )
                    })
                }
            }
        }
    }
}

@Composable
fun InfoScreen(onOpenAccessibilitySettings: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "ChatGPT-Control (prototype)",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "This is a transparent, user-controlled prototype. " +
                "It never enables accessibility services on its own, never " +
                "collects credentials, never reads your messages, and never " +
                "runs in the background without your action."
        )
        Text(
            text = "Accessibility permission is OPTIONAL. If you choose to " +
                "use it, you must enable it manually in system settings.",
            fontWeight = FontWeight.SemiBold
        )
        Button(onClick = onOpenAccessibilitySettings) {
            Text("Open Accessibility Settings")
        }
        Text(
            text = "Tapping the button above only opens the system settings " +
                "screen. You decide whether to enable anything.",
            fontSize = 12.sp
        )
    }
}
