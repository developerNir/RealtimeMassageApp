package com.example.massangertest.data.api


import com.example.massangertest.data.model.user.SignupRequest
import com.example.massangertest.data.model.user.User
import com.example.massangertest.data.model.user.UserResponse
import retrofit2.Call
import retrofit2.Response

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {


    @POST("auth/signup")
    suspend fun signup(
        @Body request: SignupRequest
    ): Response<UserResponse>


    // GET all contacts (requires JWT cookie/session)
    @GET("contacts")
    fun getAllContacts(): Call<List<UserResponse>>

//    @POST("login")
//    suspend fun login(@Body login: LoginRequest): Response<AuthResponse>
//
//    @POST("logout")
//    suspend fun logout(): Response<GeneralResponse>
//
//    @POST("uploadProfile")
//    suspend fun uploadProfile(@Body profile: ProfileRequest): Response<User>
//
//    @GET("chat/{id}")
//    suspend fun getMessages(@Path("id") userId: String): Response<List<Message>>
//
//    @POST("send/{id}")
//    suspend fun sendMessage(
//        @Path("id") receiverId: String,
//        @Body message: MessageRequest
//    ): Response<Message>
}
