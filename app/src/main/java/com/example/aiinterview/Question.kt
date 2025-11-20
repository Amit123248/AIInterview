package com.example.aiinterview

data class Question(
    val id: Int,
    val text: String,
    val options: List<String>,
    val correctIndex: Int,           // 0-based correct answer
    var selectedIndex: Int = -1,     // user's choice, -1 = not answered
    var reviewMode: Boolean = false  // when true, adapter will show correct/incorrect colors
)
