package com.example.skillswaps.screens.home

import com.example.skillswaps.data.models.UserInfo

interface HomeContract {
    interface View {
        fun showUsers(users: List<UserInfo>)
        fun showError(message: String)
        fun navigateToProfile(username: String)
        fun navigateToLogin()
    }
    interface Presenter {
        fun loadDiscoveryUsers()
        fun onUserClicked(username: String)
        fun onLogoutClicked()
    }
}