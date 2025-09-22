package com.example.massangertest.data.repository

import android.content.Context
import com.example.massangertest.data.api.ApiService
import com.example.massangertest.data.api.RetrofitClient
import com.example.massangertest.data.model.user.MessageResponse
import com.example.massangertest.data.model.user.UpdateProfileRequest
import com.example.massangertest.data.model.user.User
import retrofit2.Call
import retrofit2.Response

class ChatRepository(private val context: Context) {
    private val api: ApiService = RetrofitClient.getApi(context)

    fun getAllContacts(jwtToken: String): Call<List<User>> {
        // Must pass as: "jwt=yourToken"
        return api.getAllContacts("$jwtToken")
    }

    fun getAllChat(jwtToken: String): Call<List<User>> {
        // Must pass as: "jwt=yourToken"
        return api.getAllChat("$jwtToken")
    }

    fun updateProfile(jwtToken: String, profilePicBase64: String): Call<MessageResponse> {
//        return api.updateProfile(request, "$jwtToken")
        val body = mapOf("profilePic" to profilePicBase64)
        return api.updateProfile(jwtToken, body)   // send as cookie header
    }




//    fun updateProfile(token: String, profilePicBase64: String): Call<MessageResponse> {
//
//    }

//    fun getMessagesByUserId(userId: String): Call<List<Message>> = api.getMessagesByUserId(userId)
}