package com.example.skillswaps.screens.home.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.skillswaps.R
import com.example.skillswaps.data.models.UserInfo

class UserAdapter(
    private val users: List<UserInfo>,
    private val onUserClicked: (UserInfo) -> Unit
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    inner class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textName: TextView = itemView.findViewById(R.id.textCardName)
        val textBio: TextView = itemView.findViewById(R.id.textCardBio)
        val textTeach: TextView = itemView.findViewById(R.id.textCardTeach)
        val textLearn: TextView = itemView.findViewById(R.id.textCardLearn)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_user_card, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]
        holder.textName.text = if (user.displayName.isNotEmpty()) user.displayName else user.username
        holder.textBio.text = if (user.bio.isNotEmpty()) user.bio else "No bio yet."
        holder.textTeach.text = if (user.skillsToTeach.isNotEmpty())
            user.skillsToTeach.joinToString(" • ")
        else "None listed"
        holder.textLearn.text = if (user.skillsToLearn.isNotEmpty())
            user.skillsToLearn.joinToString(" • ")
        else "None listed"
        holder.itemView.setOnClickListener { onUserClicked(user) }
    }

    override fun getItemCount() = users.size
}