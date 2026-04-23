package com.example.skillswaps.screens.register

// Make sure to import your repository!
import com.example.skillswaps.data.repositories.UserRepository

class RegisterPresenter(private val view: RegisterContract.View) : RegisterContract.Presenter {

    override fun onRegisterClicked(name: String, password: String) {
        // 1. Basic validation check
        if (name.isEmpty() || password.isEmpty()) {
            view.showMessage("Please fill out all fields!")
            return
        }

        // 2. Actually save the data to the Repository!
        val isRegistered = UserRepository.registerUser(name, password)

        // 3. Decide what to do based on the result
        if (isRegistered) {
            view.showMessage("Registration successful!")
            view.navigateToLogin()
        } else {
            view.showMessage("That username is already taken!")
        }
    }
}