package com.example.skillswaps.data.repositories

import android.content.Context
import android.content.SharedPreferences
import com.example.skillswaps.data.models.Message
import com.example.skillswaps.data.models.Session // NEW: Imported the Session model
import com.example.skillswaps.data.models.UserInfo

object UserRepository {

    private const val PREF_NAME = "skillswaps_prefs"
    private const val KEY_LOGGED_IN_USER = "logged_in_user"

    private lateinit var prefs: SharedPreferences

    // In-memory databases (demo data for presentation)
    private val userDatabase = mutableMapOf<String, UserInfo>()
    private val messagesDatabase = mutableListOf<Message>()
    private val sessionsDatabase = mutableListOf<Session>() // NEW: Stores our bookings

    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        seedDemoUsers()
    }

    private fun seedDemoUsers() {
        if (userDatabase.isNotEmpty()) return
        userDatabase["anna"] = UserInfo(
            username = "anna",
            password = "1234",
            displayName = "Anna Reyes",
            bio = "Passionate about music and languages.",
            skillsToTeach = listOf("Guitar", "Music Theory", "Spanish"),
            skillsToLearn = listOf("Android Development", "Photography")
        )
        userDatabase["carlos"] = UserInfo(
            username = "carlos",
            password = "1234",
            displayName = "Carlos Mendez",
            bio = "Software engineer who loves to cook.",
            skillsToTeach = listOf("Python", "Web Development", "Cooking"),
            skillsToLearn = listOf("Guitar", "Public Speaking")
        )
        userDatabase["maya"] = UserInfo(
            username = "maya",
            password = "1234",
            displayName = "Maya Santos",
            bio = "Graphic designer and yoga enthusiast.",
            skillsToTeach = listOf("Graphic Design", "Yoga", "Illustration"),
            skillsToLearn = listOf("Spanish", "Piano")
        )
        userDatabase["leo"] = UserInfo(
            username = "leo",
            password = "1234",
            displayName = "Leo Cruz",
            bio = "Fitness coach and Android developer.",
            skillsToTeach = listOf("Fitness Training", "Android Dev", "Kotlin"),
            skillsToLearn = listOf("Cooking", "Photography")
        )
        userDatabase["sofia"] = UserInfo(
            username = "sofia",
            password = "1234",
            displayName = "Sofia Lim",
            bio = "Photographer and travel blogger.",
            skillsToTeach = listOf("Photography", "Video Editing", "Blogging"),
            skillsToLearn = listOf("Fitness", "Web Development")
        )
    }

    fun registerUser(username: String, password: String): Boolean {
        if (userDatabase.containsKey(username)) return false
        userDatabase[username] = UserInfo(username = username, password = password)
        return true
    }

    fun updateUserProfile(
        username: String,
        displayName: String,
        bio: String,
        teachSkills: List<String>,
        learnSkills: List<String>
    ): Boolean {
        val user = userDatabase[username] ?: return false

        user.displayName = displayName
        user.bio = bio
        user.skillsToTeach = teachSkills
        user.skillsToLearn = learnSkills

        userDatabase[username] = user
        return true
    }

    fun validateUser(username: String, password: String): UserInfo? {
        val user = userDatabase[username]
        return if (user != null && user.password == password) user else null
    }

    fun getAllUsers(): List<UserInfo> = userDatabase.values.toList()

    fun getUserByUsername(username: String): UserInfo? = userDatabase[username]

    fun getDiscoveryUsers(currentUsername: String): List<UserInfo> {
        return userDatabase.values.filter { it.username != currentUsername }
    }

    fun saveLoggedInUser(username: String) {
        prefs.edit().putString(KEY_LOGGED_IN_USER, username).apply()
    }

    fun getLoggedInUser(): String? {
        return prefs.getString(KEY_LOGGED_IN_USER, null)
    }

    fun logoutUser() {
        prefs.edit().remove(KEY_LOGGED_IN_USER).apply()
    }

    // --- NEW CHAT FUNCTIONS ---

    fun sendMessage(sender: String, receiver: String, text: String) {
        messagesDatabase.add(Message(sender, receiver, text))
    }

    fun getChatHistory(user1: String, user2: String): List<Message> {
        return messagesDatabase.filter {
            (it.senderUsername == user1 && it.receiverUsername == user2) ||
                    (it.senderUsername == user2 && it.receiverUsername == user1)
        }.sortedBy { it.timestamp }
    }

    // --- NEW SESSION FUNCTIONS ---

    fun createSession(requester: String, teacher: String, skill: String, date: String) {
        sessionsDatabase.add(Session(requesterUsername = requester, teacherUsername = teacher, skill = skill, date = date))
    }

    fun getUserSessions(username: String): List<Session> {
        // Returns any session where the user is either teaching or learning
        return sessionsDatabase.filter {
            it.requesterUsername == username || it.teacherUsername == username
        }
    }
}