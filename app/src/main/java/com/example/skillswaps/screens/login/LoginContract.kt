package com.example.skillswaps.screens.login

interface LoginContract {
    interface View {
        fun showError(errorText: String)
        fun navigateToHomeScreen(username: String)
        fun navigateToRegister()
    }

    interface Presenter {
        fun onLoginClicked(username: String, password: String)
    }
}