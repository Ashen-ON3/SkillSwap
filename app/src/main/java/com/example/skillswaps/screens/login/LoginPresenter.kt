package com.example.skillswaps.screens.login

import com.example.skillswaps.data.repositories.UserRepository

class LoginPresenter(private val view: LoginContract.View) : LoginContract.Presenter {
    override fun onLoginClicked(username: String, password: String) {
        if (username.isEmpty() || password.isEmpty()) {
            view.showError("Fields cannot be empty!")
            return
        }
        val user = UserRepository.validateUser(username, password)
        if (user != null) {
            UserRepository.saveLoggedInUser(username)
            view.navigateToHomeScreen(username)
        } else {
            view.showError("Invalid credentials!")
        }
    }
}