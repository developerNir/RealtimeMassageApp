package com.example.massangertest.data.repository

import android.content.Context
import com.example.massangertest.data.api.ApiService
import com.example.massangertest.data.api.RetrofitClient
import com.example.massangertest.data.model.contract.AllContractUser
import com.example.massangertest.data.model.user.UserResponse
import dagger.hilt.android.qualifiers.ApplicationContext
import retrofit2.Call
import retrofit2.Response

class ChatRepository(private val api: ApiService) {



        suspend fun getAllContacts(): List<AllContractUser>? {
            val response = api.getAllContacts()
            return if (response.isSuccessful) response.body() else null
        }





}