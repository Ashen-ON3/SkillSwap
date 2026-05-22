package com.example.skillswaps.screens.chat

import com.example.skillswaps.data.models.Message

interface ChatContract {
    interface View {
        fun displayMessages(messages: List<Message>)
        fun clearInput()
    }

    interface Presenter {
        fun loadMessages(user1: String, user2: String)
        fun sendMessage(sender: String, receiver: String, text: String)
    }
}