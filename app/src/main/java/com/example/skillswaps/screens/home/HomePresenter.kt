package com.example.skillswaps.screens.home

import com.example.skillswaps.data.repositories.UserRepository

class HomePresenter(private val view: HomeContract.View) : HomeContract.Presenter {

    override fun loadDiscoveryUsers() {
        val currentUser = UserRepository.getLoggedInUser() ?: ""
        val users = UserRepository.getDiscoveryUsers(currentUser)
        if (users.isEmpty()) {
            view.showError("No users found.")
        } else {
            view.showUsers(users)
        }
    }

    override fun onUserClicked(username: String) {
        view.navigateToProfile(username)
    }

    override fun onLogoutClicked() {
        UserRepository.logoutUser()
        view.navigateToLogin()
    }
}