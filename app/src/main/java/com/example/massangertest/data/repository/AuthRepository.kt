package com.example.massangertest.data.repository

import android.content.Context
import com.example.massangertest.data.api.RetrofitClient
import com.example.massangertest.data.model.user.SignupRequest
import com.example.massangertest.data.model.user.UserResponse
import retrofit2.Response

class AuthRepository {
    suspend fun signup(request: SignupRequest, context: Context): Response<UserResponse> {
        return RetrofitClient.getApi(context).signup(request)
    }
}
