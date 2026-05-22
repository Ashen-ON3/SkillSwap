package com.example.skillswaps.screens.register

import com.example.skillswaps.data.repositories.UserRepository

class RegisterPresenter(private val view: RegisterContract.View) : RegisterContract.Presenter {

    override fun onRegisterClicked(username: String, password: String, confirmPassword: String) {
        // 1. Basic validation check for all fields
        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            view.showMessage("Please fill out all fields!")
            return
        }

        // 2. Check if passwords match
        if (password != confirmPassword) {
            view.showMessage("Passwords do not match!")
            return
        }

        // 3. Save the data to the Repository matching username requirements
        val isRegistered = UserRepository.registerUser(username, password)

        // 4. Decide what to do based on the result
        if (isRegistered) {
            view.showMessage("Registration successful!")
            view.navigateToLogin()
        } else {
            view.showMessage("That username is already taken!")
        }
    }
}