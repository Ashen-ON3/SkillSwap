package com.example.skillswaps.screens.profile.edit

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.skillswaps.R
import com.example.skillswaps.data.models.UserInfo
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup

class EditProfileActivity : AppCompatActivity(), EditProfileContract.View {

    private lateinit var presenter: EditProfilePresenter
    private var currentUsername: String = ""

    // UI Elements
    private lateinit var editDisplayName: EditText
    private lateinit var editBio: EditText
    private lateinit var inputTeachSkill: EditText
    private lateinit var inputLearnSkill: EditText
    private lateinit var chipGroupTeach: ChipGroup
    private lateinit var chipGroupLearn: ChipGroup
    private lateinit var spinnerLearningStyle: Spinner
    private lateinit var spinnerTeachingStyle: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        presenter = EditProfilePresenter(this)
        currentUsername = intent.getStringExtra("username") ?: ""

        // Bind UI Elements
        editDisplayName = findViewById(R.id.editDisplayName)
        editBio = findViewById(R.id.editBio)
        inputTeachSkill = findViewById(R.id.inputTeachSkill)
        inputLearnSkill = findViewById(R.id.inputLearnSkill)
        chipGroupTeach = findViewById(R.id.chipGroupTeach)
        chipGroupLearn = findViewById(R.id.chipGroupLearn)
        spinnerLearningStyle = findViewById(R.id.spinnerLearningStyle)
        spinnerTeachingStyle = findViewById(R.id.spinnerTeachingStyle)

        setupSpinners()
        setupClickListeners()

        // Load existing data into the form
        presenter.loadExistingProfile(currentUsername)
    }

    private fun setupSpinners() {
        val learningOptions = arrayOf("Visual", "Auditory", "Kinesthetic", "Mixed")
        val teachingOptions = arrayOf("Structured", "Conversational", "Hands-on", "Mentoring")

        spinnerLearningStyle.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, learningOptions)
        spinnerTeachingStyle.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, teachingOptions)
    }

    private fun setupClickListeners() {
        findViewById<TextView>(R.id.buttonBackEdit).setOnClickListener { finish() }

        // Add Teach Skill
        findViewById<Button>(R.id.buttonAddTeach).setOnClickListener {
            val skill = inputTeachSkill.text.toString().trim()
            if (skill.isNotEmpty()) {
                addChip(skill, chipGroupTeach)
                inputTeachSkill.text.clear()
            }
        }

        // Add Learn Skill
        findViewById<Button>(R.id.buttonAddLearn).setOnClickListener {
            val skill = inputLearnSkill.text.toString().trim()
            if (skill.isNotEmpty()) {
                addChip(skill, chipGroupLearn)
                inputLearnSkill.text.clear()
            }
        }

        // Save Button
        findViewById<Button>(R.id.buttonSaveProfile).setOnClickListener {
            // Extract text from all chips
            val teachSkills = mutableListOf<String>()
            for (i in 0 until chipGroupTeach.childCount) {
                val chip = chipGroupTeach.getChildAt(i) as? Chip
                chip?.let { teachSkills.add(it.text.toString()) }
            }

            val learnSkills = mutableListOf<String>()
            for (i in 0 until chipGroupLearn.childCount) {
                val chip = chipGroupLearn.getChildAt(i) as? Chip
                chip?.let { learnSkills.add(it.text.toString()) }
            }

            presenter.saveProfile(
                username = currentUsername,
                displayName = editDisplayName.text.toString(),
                bio = editBio.text.toString(),
                teachSkills = teachSkills,
                learnSkills = learnSkills
            )
        }
    }

    // Helper function to create a dismissible chip
    private fun addChip(text: String, group: ChipGroup) {
        val chip = Chip(this)
        chip.text = text
        chip.isCloseIconVisible = true
        chip.setOnCloseIconClickListener {
            group.removeView(chip)
        }
        group.addView(chip)
    }

    override fun populateExistingData(user: UserInfo) {
        editDisplayName.setText(user.displayName.ifEmpty { user.username })
        editBio.setText(user.bio)

        // Load existing chips
        user.skillsToTeach.forEach { addChip(it, chipGroupTeach) }
        user.skillsToLearn.forEach { addChip(it, chipGroupLearn) }
    }

    override fun showSaveSuccess() {
        Toast.makeText(this, "Profile Saved!", Toast.LENGTH_SHORT).show()
        finish() // Go back to the View Profile screen to see the changes!
    }

    override fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}