package com.example.skillswaps.screens.chat

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.skillswaps.R
import com.example.skillswaps.data.models.Message
import com.example.skillswaps.data.repositories.UserRepository

class ChatActivity : AppCompatActivity(), ChatContract.View {

    private lateinit var presenter: ChatPresenter
    private lateinit var adapter: ChatAdapter

    private lateinit var recyclerView: RecyclerView
    private lateinit var inputMessage: EditText
    private lateinit var buttonSend: Button
    private lateinit var textChatHeader: TextView
    private lateinit var buttonBackChat: TextView

    private var currentUser: String = ""
    private var otherUser: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        presenter = ChatPresenter(this)

        // Get the users involved in this chat
        currentUser = UserRepository.getLoggedInUser() ?: ""
        otherUser = intent.getStringExtra("other_username") ?: ""

        // Bind UI
        recyclerView = findViewById(R.id.recyclerViewChat)
        inputMessage = findViewById(R.id.inputMessage)
        buttonSend = findViewById(R.id.buttonSend)
        textChatHeader = findViewById(R.id.textChatHeader)
        buttonBackChat = findViewById(R.id.buttonBackChat)

        textChatHeader.text = "Chat with $otherUser"

        // Setup RecyclerView
        adapter = ChatAdapter(emptyList(), currentUser)
        val layoutManager = LinearLayoutManager(this)
        layoutManager.stackFromEnd = true // Makes messages start from the bottom
        recyclerView.layoutManager = layoutManager
        recyclerView.adapter = adapter

        // Button Clicks
        buttonBackChat.setOnClickListener { finish() }

        buttonSend.setOnClickListener {
            val text = inputMessage.text.toString()
            presenter.sendMessage(currentUser, otherUser, text)
        }

        // Load history initially
        presenter.loadMessages(currentUser, otherUser)
    }

    override fun displayMessages(messages: List<Message>) {
        adapter.updateMessages(messages)
        if (messages.isNotEmpty()) {
            recyclerView.smoothScrollToPosition(messages.size - 1) // Scroll to the newest message
        }
    }

    override fun clearInput() {
        inputMessage.text.clear()
    }
}