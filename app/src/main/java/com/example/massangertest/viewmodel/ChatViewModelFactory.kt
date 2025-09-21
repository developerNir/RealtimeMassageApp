package com.example.massangertest.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.massangertest.data.repository.ChatRepository
import android.content.Context


class ChatViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repo = ChatRepository(context)
        return ChatViewModel(repo) as T
    }
}

