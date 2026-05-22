package com.example.skillswaps.data.models

import java.util.UUID

data class Session(
    val id: String = UUID.randomUUID().toString(),
    val requesterUsername: String,
    val teacherUsername: String,
    val skill: String,
    val date: String,
    val status: String = "PENDING" // Can be PENDING, ACCEPTED, or DECLINED
)