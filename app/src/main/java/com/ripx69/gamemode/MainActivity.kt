package com.ripx69.gamemode

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
        setContent { GameModeApp() }
    }
}

@Composable
fun GameModeApp() {
    var enabled by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0B0B12))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("GAME MODE", color = Color.White, fontSize = 36.sp, fontWeight = FontWeight.Bold)
        Text("RIPX69", color = Color(0xFF00E5FF), fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(40.dp))
        Text(
            if (enabled) "AKTIF 🔥" else "NONAKTIF",
            color = if (enabled) Color(0xFF00E676) else Color.Gray,
            fontSize = 20.sp
        )
        Spacer(Modifier.height(16.dp))
        Switch(checked = enabled, onCheckedChange = { enabled = it })
    }
}
