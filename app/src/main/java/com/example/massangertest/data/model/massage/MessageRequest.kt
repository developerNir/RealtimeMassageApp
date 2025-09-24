package com.example.massangertest.data.model.massage


data class MessageRequest(
    val text: String?,
    val image: String? = null // base64 or URL
)
