package com.example.skillswaps.screens.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.skillswaps.R
import com.example.skillswaps.screens.home.HomeActivity
import com.example.skillswaps.screens.register.RegisterActivity

class LoginActivity : AppCompatActivity(), LoginContract.View {

    private lateinit var presenter: LoginPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        presenter = LoginPresenter(this)

        val loginTxt = findViewById<EditText>(R.id.loginTxt)
        val passwordToggle = findViewById<EditText>(R.id.password_toggle)
        val textSignUp = findViewById<TextView>(R.id.textSignUp)
        val buttonLogin = findViewById<Button>(R.id.buttonLogin)

        textSignUp.setOnClickListener {
            navigateToRegister()
        }

        buttonLogin.setOnClickListener {
            val username = loginTxt.text.toString()
            val password = passwordToggle.text.toString()
            presenter.onLoginClicked(username, password)
        }
    }

    override fun showError(errorText: String) {
        Toast.makeText(this, errorText, Toast.LENGTH_SHORT).show()
    }

    override fun navigateToHomeScreen(username: String) {
        val intent = Intent(this, HomeActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
        finish()
    }

    override fun navigateToRegister() {
        val intent = Intent(this, RegisterActivity::class.java)
        startActivity(intent)
    }
}