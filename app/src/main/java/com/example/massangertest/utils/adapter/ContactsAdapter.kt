package com.example.massangertest.utils.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.massangertest.R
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
