package com.example.skillswaps.screens.home.profilemenu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.example.skillswaps.R
import com.example.skillswaps.screens.home.HomeActivity
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class ProfileMenuBottomSheet : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile_menu, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Get the username passed from HomeActivity
        val username = arguments?.getString("ARG_USERNAME") ?: "User"

        // Bind views
        val textMenuUsername = view.findViewById<TextView>(R.id.textMenuUsername)
        val btnMenuViewProfile = view.findViewById<TextView>(R.id.btnMenuViewProfile)
        val btnMenuLogout = view.findViewById<TextView>(R.id.btnMenuLogout)

        textMenuUsername.text = username

        // Handle Clicks
        btnMenuViewProfile.setOnClickListener {
            dismiss() // Close the bottom sheet
            (activity as? HomeActivity)?.navigateToMyProfile() // Tell Activity to navigate
        }

        btnMenuLogout.setOnClickListener {
            dismiss() // Close the bottom sheet
            (activity as? HomeActivity)?.triggerLogout() // Tell Activity to log out
        }
    }

    companion object {
        fun newInstance(username: String): ProfileMenuBottomSheet {
            val fragment = ProfileMenuBottomSheet()
            val args = Bundle()
            args.putString("ARG_USERNAME", username)
            fragment.arguments = args
            return fragment
        }
    }
}