package com.example.skillswaps.data.models

data class UserInfo(
    val username: String,
    val password: String,
    var displayName: String = "",       // Changed to var
    var bio: String = "",               // Changed to var
    var skillsToTeach: List<String> = emptyList(), // Changed to var
    var skillsToLearn: List<String> = emptyList()  // Changed to var
)