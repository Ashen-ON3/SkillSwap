package com.example.skillswaps.screens.profile

import com.example.skillswaps.data.models.UserInfo

interface ProfileDetailContract {
    interface View {
        fun showProfile(user: UserInfo)
        fun showError(message: String)
        fun showMessageConfirmation(username: String)
        fun showSessionConfirmation(username: String)

        // New UI Toggle Methods
        fun showOwnerControls()
        fun showGuestControls()
    }
    interface Presenter {
        fun loadProfile(username: String)
        fun onMessageClicked(username: String)
        fun onCreateSessionClicked(username: String)
    }
}