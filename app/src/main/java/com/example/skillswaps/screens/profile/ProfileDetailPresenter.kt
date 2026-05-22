package com.example.skillswaps.screens.profile

import com.example.skillswaps.data.repositories.UserRepository

class ProfileDetailPresenter(private val view: ProfileDetailContract.View) : ProfileDetailContract.Presenter {

    override fun loadProfile(username: String) {
        val user = UserRepository.getUserByUsername(username)

        if (user != null) {
            view.showProfile(user)

            // Logic check: Is this my profile or someone else's?
            val currentLoggedInUser = UserRepository.getLoggedInUser()
            if (username == currentLoggedInUser) {
                view.showOwnerControls()
            } else {
                view.showGuestControls()
            }

        } else {
            view.showError("User not found.")
        }
    }

    override fun onMessageClicked(username: String) {
        view.showMessageConfirmation(username)
    }

    override fun onCreateSessionClicked(username: String) {
        view.showSessionConfirmation(username)
    }
}