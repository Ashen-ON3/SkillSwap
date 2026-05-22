package com.example.skillswaps.screens.session

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import com.example.skillswaps.R
import com.example.skillswaps.data.repositories.UserRepository
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import java.util.Calendar

class CreateSessionBottomSheet : BottomSheetDialogFragment() {

    private lateinit var spinnerSkills: Spinner
    private lateinit var textSelectDate: TextView
    private lateinit var buttonSubmitSession: Button

    private var selectedDate: String = ""
    private var teacherUsername: String = ""
    private var currentUser: String = ""

    companion object {
        fun newInstance(teacherUsername: String): CreateSessionBottomSheet {
            val fragment = CreateSessionBottomSheet()
            val args = Bundle()
            args.putString("teacher_username", teacherUsername)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_create_session, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        teacherUsername = arguments?.getString("teacher_username") ?: ""
        currentUser = UserRepository.getLoggedInUser() ?: ""

        spinnerSkills = view.findViewById(R.id.spinnerSkills)
        textSelectDate = view.findViewById(R.id.textSelectDate)
        buttonSubmitSession = view.findViewById(R.id.buttonSubmitSession)

        setupSpinner()

        textSelectDate.setOnClickListener {
            showDatePicker()
        }

        buttonSubmitSession.setOnClickListener {
            submitSession()
        }
    }

    private fun setupSpinner() {
        val teacher = UserRepository.getUserByUsername(teacherUsername)
        val skills = teacher?.skillsToTeach ?: emptyList()

        if (skills.isEmpty()) {
            val emptyAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, listOf("No skills listed"))
            spinnerSkills.adapter = emptyAdapter
            buttonSubmitSession.isEnabled = false
        } else {
            val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, skills)
            spinnerSkills.adapter = adapter
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(requireContext(), { _, selectedYear, selectedMonth, selectedDay ->
            // Format the date nicely
            selectedDate = "${selectedMonth + 1}/$selectedDay/$selectedYear"
            textSelectDate.text = "🗓️ $selectedDate"
        }, year, month, day)

        // Prevent picking dates in the past
        datePickerDialog.datePicker.minDate = System.currentTimeMillis()
        datePickerDialog.show()
    }

    private fun submitSession() {
        val skill = spinnerSkills.selectedItem.toString()

        if (selectedDate.isEmpty()) {
            Toast.makeText(context, "Please select a date", Toast.LENGTH_SHORT).show()
            return
        }

        UserRepository.createSession(currentUser, teacherUsername, skill, selectedDate)
        Toast.makeText(context, "Session Requested!", Toast.LENGTH_SHORT).show()
        dismiss() // Close the bottom sheet
    }
}