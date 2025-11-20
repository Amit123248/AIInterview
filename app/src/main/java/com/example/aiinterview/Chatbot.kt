package com.example.aiinterview

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aiinterview.ui.theme.AIInterviewTheme

// If you want this to be a runnable Activity, uncomment below and implement ChatViewModel/MessageModel.
// class MainActivity : ComponentActivity() {
//     override fun onCreate(savedInstanceState: Bundle?) {
//         super.onCreate(savedInstanceState)
//         setContent {
//             AIInterviewTheme {
//                 // val vm = ChatViewModel() // obtain ViewModel properly in real app
//                 // Chatbot(name = "Easy Bot", modifier = Modifier, viewModel = vm)
//             }
//         }
//     }
// }

@Composable
fun Chatbot(name: String, modifier: Modifier = Modifier, viewModel: ChatViewModel) {
    Column(modifier = modifier) {
        AppHeader(title = name)

        // Make the message list expand to fill available space
        MessageList(
            modifier = Modifier.weight(1f),
            messageList = viewModel.messageList
        )

        MessageInput(onMessageSend = { text ->
            viewModel.sendMessage(text)
        })
    }
}

@Composable
fun MessageList(modifier: Modifier = Modifier, messageList: List<MessageModel>) {
    // Show newest at bottom; LazyColumn by default scrolls from top, so we keep order as is.
    LazyColumn(
        modifier = modifier,
        reverseLayout = false
    ) {
        items(messageList) { message ->
            MessageRow(messageModel = message)
        }
    }
}

@Composable
fun MessageRow(messageModel: MessageModel) {
    val isModel = messageModel.role == "model"

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 6.dp),
        horizontalArrangement = if (isModel) Arrangement.Start else Arrangement.End,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                // give the bubble some max width behavior if desired; simple padding for now
                .background(
                    color = if (isModel) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.primary,
                )
                .padding(12.dp)
        ) {
            Text(
                text = messageModel.message,
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp,
                color = Color.White
            )
        }
    }
}

@Composable
fun MessageInput(onMessageSend: (String) -> Unit) {
    var message by remember { mutableStateOf("") }

    Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
        OutlinedTextField(
            modifier = Modifier.weight(1f),
            value = message,
            onValueChange = { message = it },
            label = { Text("Type a message") }
        )

        IconButton(onClick = {
            val toSend = message.trim()
            if (toSend.isNotEmpty()) {
                onMessageSend(toSend) // call the callback with the message
                message = ""          // clear the input after send
            }
        }) {
            Icon(imageVector = Icons.Filled.Send, contentDescription = "Send")
        }
    }
}

@Composable
fun AppHeader(title: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
    ) {
        Text(
            modifier = Modifier.padding(16.dp),
            text = title,
            color = Color.White,
            fontSize = 22.sp
        )
    }
}
