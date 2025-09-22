package com.example.massangertest.utils.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.massangertest.R
import com.example.massangertest.data.model.user.User

//import com.example.massangertest.data.model.contract.AllContractUser

//class ContactsAdapter(private val onClick: (AllContractUser) -> Unit) :
//    ListAdapter<AllContractUser, ContactsAdapter.ContactViewHolder>(DiffCallback()) {
//
//    class ContactViewHolder(val binding: ContactItemBinding) :
//        RecyclerView.ViewHolder(binding.root)
//
//    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
//        val binding = ContactItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
//        return ContactViewHolder(binding)
//    }
//
//    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
//        val user = getItem(position)
//        holder.binding.username.text = user.fullName
//        holder.binding.email.text = user.email
//
//        if (!user.profilePic.isNullOrEmpty()) {
//            Glide.with(holder.binding.root.context)
//                .load(user.profilePic)
//                .circleCrop()
//                .into(holder.binding.profileImage)
//        } else {
//            holder.binding.profileImage.setImageResource(R.drawable.ic_default_profile)
//        }
//
//        holder.itemView.setOnClickListener { onClick(user) }
//    }
//
//    class DiffCallback : DiffUtil.ItemCallback<AllContractUser>() {
//        override fun areItemsTheSame(oldItem: AllContractUser, newItem: AllContractUser) = oldItem._id == newItem._id
//        override fun areContentsTheSame(oldItem: AllContractUser, newItem: AllContractUser) = oldItem == newItem
//    }
//}


class ContactsAdapter(
    private var contacts: List<User>
) : RecyclerView.Adapter<ContactsAdapter.ContactViewHolder>() {

    inner class ContactViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameText: TextView = itemView.findViewById(R.id.txtUserName)
        val emailText: TextView = itemView.findViewById(R.id.txtLastMessage)
        val profileImage: ImageView = itemView.findViewById(R.id.imgUser)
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
    }

    override fun getItemCount() = contacts.size

    fun updateData(newContacts: List<User>) {
        contacts = newContacts
        notifyDataSetChanged()
    }
}
