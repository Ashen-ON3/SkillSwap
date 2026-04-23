package com.example.skillswaps.screens.register

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.skillswaps.R
import com.example.skillswaps.screens.login.LoginActivity

class RegisterActivity : AppCompatActivity(), RegisterContract.View {

    private lateinit var presenter: RegisterPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Link the presenter
        presenter = RegisterPresenter(this)

        // Bind your specific XML IDs
        val registerName = findViewById<EditText>(R.id.registerName)
        val registerPassword = findViewById<EditText>(R.id.registerPassword)
        val buttonSignUp = findViewById<Button>(R.id.buttonSignUp)

        // Listen for the button click
        buttonSignUp.setOnClickListener {
            val name = registerName.text.toString()
            val password = registerPassword.text.toString()
            presenter.onRegisterClicked(name, password)
        }
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun navigateToLogin() {
        // Send them back to the login screen to enter their new credentials
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish() // Closes the register screen
    }
}