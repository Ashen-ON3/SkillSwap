package com.example.skillswaps.screens.register

interface RegisterContract {
    interface View {
        fun showMessage(message: String)
        fun navigateToLogin()
    }

    interface Presenter {
        fun onRegisterClicked(name: String, password: String)
    }
}