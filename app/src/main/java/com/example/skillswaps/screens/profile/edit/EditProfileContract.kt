package com.example.skillswaps.screens.profile.edit

import com.example.skillswaps.data.models.UserInfo

interface EditProfileContract {
    interface View {
        fun populateExistingData(user: UserInfo)
        fun showSaveSuccess()
        fun showError(message: String)
    }

    interface Presenter {
        fun loadExistingProfile(username: String)
        fun saveProfile(
            username: String,
            displayName: String,
            bio: String,
            teachSkills: List<String>,
            learnSkills: List<String>
        )
    }
}