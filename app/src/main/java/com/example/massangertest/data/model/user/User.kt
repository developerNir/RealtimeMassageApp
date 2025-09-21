package com.example.massangertest.data.model.user

data class User(
    val _id: String,
    val fullName: String,
    val email: String,
    val profilePic: String? = null
)
