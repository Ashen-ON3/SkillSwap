package com.example.skillswaps.data.models

data class Message(
    val senderUsername: String,
    val receiverUsername: String,
    val text: String,
    val timestamp: Long = System.currentTimeMillis()
)