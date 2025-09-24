package com.example.massangertest.data.api


import com.example.massangertest.data.model.contract.AllContractUser
import com.example.massangertest.data.model.massage.MessageRequest
import com.example.massangertest.data.model.user.LoginRequest
import com.example.massangertest.data.model.user.MessageResponse
import com.example.massangertest.data.model.user.SignupRequest
import com.example.massangertest.data.model.user.UpdateProfileRequest
import com.example.massangertest.data.model.user.User
import com.example.massangertest.data.model.user.UserResponse
import retrofit2.Call
import retrofit2.Response

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {


    @POST("auth/signup")
    suspend fun signup(
        @Body request: SignupRequest
    ): Response<UserResponse>

    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<UserResponse>

    @POST("auth/logout")
    suspend fun logout(): Response<MessageResponse>


    @PUT("auth/update-profile")
    fun updateProfile(
        @Header("Cookie") cookie: String,
        @Body body: Map<String, String>
    ): Call<MessageResponse>



    @GET("messages/contacts")
    fun getAllContacts(
        @Header("Cookie") cookie: String   // 👈 inject "jwt=token"
    ): Call<List<User>>




    @GET("messages/chats")
    fun getAllChat(
        @Header("Cookie") cookie: String   // 👈 inject "jwt=token"
    ): Call<List<User>>


    @POST("messages/send/{id}")
    suspend fun sendMessage(
        @Path("id") receiverId: String,
        @Body body: MessageRequest
    ): MessageResponse


// api/messages/send/:id
//    @GET("messages/contacts")
//    fun getAllContacts(): Call<List<User>>
//
//    @GET("message/{id}")
//    fun getMessagesByUserId(@Path("id") userId: String): Call<List<Message>>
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
