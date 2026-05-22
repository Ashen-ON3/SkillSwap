package com.example.skillswaps.screens.profile.edit

import com.example.skillswaps.data.repositories.UserRepository

class EditProfilePresenter(private val view: EditProfileContract.View) : EditProfileContract.Presenter {

    override fun loadExistingProfile(username: String) {
        val user = UserRepository.getUserByUsername(username)
        if (user != null) {
            view.populateExistingData(user)
        } else {
            view.showError("Could not load your profile data.")
        }
    }

    override fun saveProfile(
        username: String,
        displayName: String,
        bio: String,
        teachSkills: List<String>,
        learnSkills: List<String>
    ) {
        // Validate
        if (displayName.isBlank()) {
            view.showError("Display name cannot be empty.")
            return
        }

        // Save to repository
        val isSaved = UserRepository.updateUserProfile(username, displayName, bio, teachSkills, learnSkills)

        if (isSaved) {
            view.showSaveSuccess()
        } else {
            view.showError("Failed to save profile.")
        }
    }
}