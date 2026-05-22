package com.example.skillswaps

import android.app.Application
import com.example.skillswaps.data.repositories.UserRepository

class SkillSwapsApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        UserRepository.init(applicationContext)
    }
}