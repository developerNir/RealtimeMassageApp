package com.example.massangertest.data.repository

import android.content.Context
import com.example.massangertest.data.api.RetrofitClient
import com.example.massangertest.data.model.user.LoginRequest
import com.example.massangertest.data.model.user.MessageResponse
import com.example.massangertest.data.model.user.SignupRequest
import com.example.massangertest.data.model.user.UpdateProfileRequest
import com.example.massangertest.data.model.user.UserResponse
import retrofit2.Call
import retrofit2.Response

class AuthRepository {
    suspend fun signup(request: SignupRequest, context: Context): Response<UserResponse> {
        return RetrofitClient.getApi(context).signup(request)
    }

    suspend fun login(request: LoginRequest, context: Context): Response<UserResponse> {
        return RetrofitClient.getApi(context).login(request)
    }

    suspend fun logout(context: Context): Response<MessageResponse> {
        return RetrofitClient.getApi(context).logout()
    }


//    suspend fun updateProfile(jwtToken: String, request: UpdateProfileRequest, context: Context): Response<UserResponse> {
//        return RetrofitClient.getApi(context).updateProfile(request, "$jwtToken")
//    }



}
