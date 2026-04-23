package com.example.skillswaps.data.repositories

object UserRepository {


    private val userDatabase = mutableMapOf<String, String>()

    init {
        userDatabase["testuser"] = "1234"
    }

    fun registerUser(username: String, password: String): Boolean {
        if (userDatabase.containsKey(username)) {
            return false
        }
        userDatabase[username] = password
        return true
    }

    fun validateUser(username: String, password: String): String? {
        return if (userDatabase[username] == password) {
            username
        } else {
            null
        }
    }
}