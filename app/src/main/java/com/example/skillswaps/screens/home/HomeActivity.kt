package com.example.skillswaps.screens.home

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.skillswaps.R
import com.example.skillswaps.screens.login.LoginActivity

class HomeActivity : AppCompatActivity(), HomeContract.View {

    private lateinit var presenter: HomePresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        presenter = HomePresenter(this)

        val textviewWelcome = findViewById<TextView>(R.id.textviewWelcome)
        val buttonLogout = findViewById<Button>(R.id.buttonLogout)

        // Grab the username passed from the Login Screen
        val username = intent.getStringExtra("username")
        textviewWelcome.text = "Welcome $username!"

        buttonLogout.setOnClickListener {
            presenter.onLogoutButtonClicked()
        }
    }

    override fun navigateToLoginScreen() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish() // Ensure the user can't press back to return to the home screen after logging out
    }
}