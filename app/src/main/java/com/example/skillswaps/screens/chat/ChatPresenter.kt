package com.example.skillswaps.screens.chat

import com.example.skillswaps.data.repositories.UserRepository

class ChatPresenter(private val view: ChatContract.View) : ChatContract.Presenter {

    override fun loadMessages(user1: String, user2: String) {
        val history = UserRepository.getChatHistory(user1, user2)
        view.displayMessages(history)
    }

    override fun sendMessage(sender: String, receiver: String, text: String) {
        if (text.isNotBlank()) {
            UserRepository.sendMessage(sender, receiver, text.trim())
            view.clearInput()
            loadMessages(sender, receiver) // Instantly reload to show the new message
        }
    }
}