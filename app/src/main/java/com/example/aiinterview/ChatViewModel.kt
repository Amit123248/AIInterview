package com.example.aiinterview

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {

    // List to store messages
    val messageList = mutableStateListOf<MessageModel>()

    // Create Chat session once — NOT inside sendMessage()
    private val generativeModel = GenerativeModel(
        modelName = "gemini-pro",
        apiKey = "YOUR_API_KEY_HERE"   // ❗ Replace your key, Do NOT keep it hard-coded
    )

    private val chat = generativeModel.startChat()  // persistent chat session

    fun sendMessage(question: String) {
        viewModelScope.launch {

            try {
                // Add user message
                messageList.add(MessageModel(question, "user"))

                // Send message to Gemini
                val response = chat.sendMessage(question)

                // Add model reply
                val reply = response.text ?: "No response"
                messageList.add(MessageModel(reply, "model"))

            } catch (e: Exception) {
                Log.e("ChatViewModel", "Error: ${e.message}")
                messageList.add(
                    MessageModel("Something went wrong. Try again.", "model")
                )
            }
        }
    }
}
