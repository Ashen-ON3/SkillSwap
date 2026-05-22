package com.example.skillswaps.screens.register

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.skillswaps.R
import com.example.skillswaps.screens.login.LoginActivity

class RegisterActivity : AppCompatActivity(), RegisterContract.View {

    private lateinit var presenter: RegisterContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        presenter = RegisterPresenter(this)

        // Bind XML IDs
        val registerName = findViewById<EditText>(R.id.registerName)
        val registerPassword = findViewById<EditText>(R.id.registerPassword)
        val registerConfirmPassword = findViewById<EditText>(R.id.registerConfirmPassword)
        val buttonSignUp = findViewById<Button>(R.id.buttonSignUp)
        val backToLogin = findViewById<TextView>(R.id.backtologin)

        // Sign Up button click
        buttonSignUp.setOnClickListener {
            val username = registerName.text.toString().trim()
            val password = registerPassword.text.toString()
            val confirmPassword = registerConfirmPassword.text.toString()

            presenter.onRegisterClicked(username, password, confirmPassword)
        }

        // "I already have an account" navigates back to Login
        backToLogin.setOnClickListener {
            navigateToLogin()
        }
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}