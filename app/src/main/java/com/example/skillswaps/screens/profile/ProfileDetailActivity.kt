package com.example.skillswaps.screens.profile

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.skillswaps.R
import com.example.skillswaps.data.models.UserInfo
import com.example.skillswaps.screens.profile.edit.EditProfileActivity
import com.example.skillswaps.screens.chat.ChatActivity
// NEW: Import the session bottom sheet
import com.example.skillswaps.screens.session.CreateSessionBottomSheet

class ProfileDetailActivity : AppCompatActivity(), ProfileDetailContract.View {

    private lateinit var presenter: ProfileDetailPresenter

    private lateinit var textName: TextView
    private lateinit var textBio: TextView
    private lateinit var textTeach: TextView
    private lateinit var textLearn: TextView
    private lateinit var buttonMessage: Button
    private lateinit var buttonSession: Button
    private lateinit var buttonEditProfile: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile_detail)

        presenter = ProfileDetailPresenter(this)

        textName = findViewById(R.id.textDetailName)
        textBio = findViewById(R.id.textDetailBio)
        textTeach = findViewById(R.id.textDetailTeach)
        textLearn = findViewById(R.id.textDetailLearn)
        buttonMessage = findViewById(R.id.buttonMessage)
        buttonSession = findViewById(R.id.buttonSession)
        buttonEditProfile = findViewById(R.id.buttonEditProfile)

        val username = intent.getStringExtra("username") ?: ""
        presenter.loadProfile(username)

        buttonMessage.setOnClickListener {
            val intent = Intent(this, ChatActivity::class.java)
            intent.putExtra("other_username", username)
            startActivity(intent)
        }

        // UPDATED: Now triggers the Create Session sliding menu!
        buttonSession.setOnClickListener {
            val bottomSheet = CreateSessionBottomSheet.newInstance(username)
            bottomSheet.show(supportFragmentManager, "CreateSession")
        }

        buttonEditProfile.setOnClickListener {
            val intent = Intent(this, EditProfileActivity::class.java)
            intent.putExtra("username", username)
            startActivity(intent)
        }

        val buttonBack = findViewById<TextView>(R.id.buttonBack)
        buttonBack.setOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        val username = intent.getStringExtra("username") ?: ""
        presenter.loadProfile(username)
    }

    // --- UI Toggle Implementations ---

    override fun showOwnerControls() {
        buttonEditProfile.visibility = View.VISIBLE
        buttonMessage.visibility = View.GONE
        buttonSession.visibility = View.GONE
    }

    override fun showGuestControls() {
        buttonEditProfile.visibility = View.GONE
        buttonMessage.visibility = View.VISIBLE
        buttonSession.visibility = View.VISIBLE
    }

    // ---------------------------------

    override fun showProfile(user: UserInfo) {
        textName.text = if (user.displayName.isNotEmpty()) user.displayName else user.username
        textBio.text = if (user.bio.isNotEmpty()) user.bio else "No bio available."
        textTeach.text = if (user.skillsToTeach.isNotEmpty())
            user.skillsToTeach.joinToString("\n") { "• $it" }
        else "None listed"
        textLearn.text = if (user.skillsToLearn.isNotEmpty())
            user.skillsToLearn.joinToString("\n") { "• $it" }
        else "None listed"
    }

    override fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        finish()
    }

    override fun showMessageConfirmation(username: String) {
        // Left intact for the contract, though unused now.
    }

    override fun showSessionConfirmation(username: String) {
        // Left intact for the contract, though unused now.
    }
}