package com.example.massangertest.data.repository

import android.content.Context
import com.example.massangertest.data.api.ApiService
import com.example.massangertest.data.api.RetrofitClient
import com.example.massangertest.data.model.contract.AllContractUser
import com.example.massangertest.data.model.user.User
import com.example.massangertest.data.model.user.UserResponse
import dagger.hilt.android.qualifiers.ApplicationContext
import retrofit2.Call
import retrofit2.Response

class ChatRepository(private val context: Context) {
    private val api: ApiService = RetrofitClient.getApi(context)

    fun getAllContacts(jwtToken: String): Call<List<User>> {
        // Must pass as: "jwt=yourToken"
        return api.getAllContacts("$jwtToken")
    }

//    fun getMessagesByUserId(userId: String): Call<List<Message>> = api.getMessagesByUserId(userId)
}