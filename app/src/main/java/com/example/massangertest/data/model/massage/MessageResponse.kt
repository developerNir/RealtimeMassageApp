package com.example.massangertest.data.model.massage


data class MessageResponse(
    val _id: String,
    val senderId: String,
    val receiverId: String,
    val text: String?,
    val image: String?,
    val createdAt: String
)