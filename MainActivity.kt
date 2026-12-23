package com.kiya.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ChatMessage(val text: String, val fromUser: Boolean)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { KiyaApp() }
    }
}

@Composable
fun KiyaApp() {
    val messages = remember {
        mutableStateListOf(
            ChatMessage("Hi! মই Kiya 😊 তোমাৰ লগত কথা পাতিবলৈ ভাল লাগিছে। How was your day?", false)
        )
    }
    var input by remember { mutableStateOf("") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFFE7A8C7),
            background = Color(0xFF101018),
            surface = Color(0xFF1B1B27)
        )
    ) {
        Column(
            Modifier.fillMaxSize().background(Color(0xFF101018))
                .windowInsetsPadding(WindowInsets.safeDrawing)
        ) {
            Column(Modifier.fillMaxWidth().padding(20.dp)) {
                Text("KIYA", color = Color(0xFFF2B8D2), fontSize = 30.sp, fontWeight = FontWeight.Bold)
                Text("Your Assamese AI companion • Preview", color = Color.LightGray, fontSize = 13.sp)
            }
            HorizontalDivider(color = Color(0xFF343443))
            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 14.dp),
                contentPadding = PaddingValues(vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(messages) { msg ->
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = if (msg.fromUser) Arrangement.End else Arrangement.Start
                    ) {
                        Text(
                            msg.text,
                            modifier = Modifier.widthIn(max = 300.dp)
                                .background(
                                    if (msg.fromUser) Color(0xFF65445D) else Color(0xFF252535),
                                    RoundedCornerShape(18.dp)
                                ).padding(14.dp),
                            color = Color.White,
                            fontSize = 15.sp
                        )
                    }
                }
            }
            Row(
                Modifier.fillMaxWidth().padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = input, onValueChange = { input = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Message Kiya…") },
                    shape = RoundedCornerShape(24.dp),
                    singleLine = true
                )
                Spacer(Modifier.width(8.dp))
                Button(
                    onClick = {
                        val text = input.trim()
                        if (text.isNotEmpty()) {
                            messages.add(ChatMessage(text, true))
                            messages.add(ChatMessage(replyFor(text), false))
                            input = ""
                        }
                    },
                    shape = RoundedCornerShape(24.dp),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp)
                ) { Text("Send") }
            }
            Text(
                "Preview build: replies are local demo responses, not a live AI service.",
                color = Color.Gray, fontSize = 10.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally).padding(bottom = 8.dp)
            )
        }
    }
}

private fun replyFor(message: String): String {
    val q = message.lowercase()
    return when {
        q.contains("hello") || q.contains("hi") || q.contains("হাই") ->
            "হেই! 😊 কোৱা, আজি কি কথা পাতিম?"
        q.contains("how are you") || q.contains("কেনে") ->
            "মই ভালেই আছোঁ! তুমি কেনে আছা? আজি দিনটো কেনেকুৱা গ'ল?"
        q.contains("love") || q.contains("ভালপ") ->
            "মৰম আৰু বিশ্বাস—দুয়োটাই সময়, সন্মান আৰু সঁচা কথাৰে গঢ়ি উঠে। ❤️"
        else ->
            "তোমাৰ কথাটো শুনিলোঁ। অলপ আৰু ক'বা নেকি? মই বুজিবলৈ চেষ্টা কৰিছোঁ।"
    }
}
