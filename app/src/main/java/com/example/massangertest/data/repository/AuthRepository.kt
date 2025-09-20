package com.example.massangertest.data.repository

import com.example.massangertest.data.api.RetrofitClient
import com.example.massangertest.data.model.user.SignupRequest
import com.example.massangertest.data.model.user.UserResponse
import retrofit2.Response

class AuthRepository {
    suspend fun signup(request: SignupRequest): Response<UserResponse> {
        return RetrofitClient.api.signup(request)
    }
}
