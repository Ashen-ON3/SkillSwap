package com.example.skillswaps.screens.home

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.skillswaps.R
import com.example.skillswaps.data.models.UserInfo
import com.example.skillswaps.screens.login.LoginActivity
import com.example.skillswaps.screens.home.profilemenu.ProfileMenuBottomSheet
import com.example.skillswaps.screens.profile.ProfileDetailActivity
import com.example.skillswaps.data.repositories.UserRepository

class HomeActivity : AppCompatActivity(), HomeContract.View {

    private lateinit var presenter: HomePresenter
    private lateinit var recyclerView: RecyclerView
    private lateinit var textWelcome: TextView
    private lateinit var iconProfileMenu: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        presenter = HomePresenter(this)

        recyclerView = findViewById(R.id.recyclerViewUsers)
        textWelcome = findViewById(R.id.textWelcome)
        iconProfileMenu = findViewById(R.id.iconProfileMenu) // Updated ID!

        recyclerView.layoutManager = LinearLayoutManager(this)

        val username = intent.getStringExtra("username") ?: "User"
        textWelcome.text = "Welcome, $username 👋"

        // Trigger the sleek BottomSheet when the profile icon is clicked
        iconProfileMenu.setOnClickListener {
            val bottomSheet = ProfileMenuBottomSheet.newInstance(username)
            bottomSheet.show(supportFragmentManager, "ProfileMenuBottomSheet")
        }

        presenter.loadDiscoveryUsers()
    }

    fun triggerLogout() {
        presenter.onLogoutClicked()
    }

    fun navigateToMyProfile() {
        val intent = Intent(this, ProfileDetailActivity::class.java)
        val currentUsername = UserRepository.getLoggedInUser() ?: intent.getStringExtra("username") ?: ""
        intent.putExtra("username", currentUsername)
        startActivity(intent)
    }

    override fun showUsers(users: List<UserInfo>) {
        val adapter = com.example.skillswaps.screens.home.adapter.UserAdapter(users) { user ->
            presenter.onUserClicked(user.username)
        }
        recyclerView.adapter = adapter
    }

    override fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun navigateToProfile(username: String) {
        val intent = Intent(this, ProfileDetailActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
    }

    override fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}