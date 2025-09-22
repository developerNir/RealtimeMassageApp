package com.example.massangertest.utils.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat.startActivity
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.massangertest.R
import com.example.massangertest.data.model.user.User
import com.example.massangertest.ui.auth.MassageActivity


class ContactsAdapter(
    private var contacts: List<User>
) : RecyclerView.Adapter<ContactsAdapter.ContactViewHolder>() {

    inner class ContactViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameText: TextView = itemView.findViewById(R.id.txtUserName)
        val emailText: TextView = itemView.findViewById(R.id.txtLastMessage)
        val profileImage: ImageView = itemView.findViewById(R.id.imgUser)
        val layoutItemUser: LinearLayout = itemView.findViewById(R.id.listOfUserLayout)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_user, parent, false)
        return ContactViewHolder(view)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        val user = contacts[position]
        holder.nameText.text = user.fullName
        holder.emailText.text = user.email

        // load image if available
        if (!user.profilePic.isNullOrEmpty()) {
            Glide.with(holder.itemView.context)
                .load(user.profilePic)
                .circleCrop()
                .into(holder.profileImage)
        } else {
            holder.profileImage.setImageResource(R.drawable.ic_profile)
        }

        holder.layoutItemUser.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, MassageActivity::class.java)

            intent.putExtra("userId", user._id) // or user.fullName, etc.
            intent.putExtra("userName", user.fullName)
            intent.putExtra("userImage", user.profilePic)


            context.startActivity(intent)
        }




    }

    override fun getItemCount() = contacts.size

    fun updateData(newContacts: List<User>) {
        contacts = newContacts
        notifyDataSetChanged()
    }
}
