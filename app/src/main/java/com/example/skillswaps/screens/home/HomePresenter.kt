package com.example.skillswaps.screens.home

class HomePresenter(private val view: HomeContract.View): HomeContract.Presenter {
    override fun onLogoutButtonClicked() {
        // Reset state logic here when DB is implemented
        view.navigateToLoginScreen()
    }

    override fun startTimer() {
        // TODO: initiates logic for timer
    }

    override fun endTimer() {
        // TODO: stops timer, prompts for editing entry, and saves time entry
    }
}