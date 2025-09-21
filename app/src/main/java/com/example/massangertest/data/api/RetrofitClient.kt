package com.example.massangertest.data.api
import android.content.Context
import com.example.massangertest.utils.cookies.AddCookiesInterceptor
import com.example.massangertest.utils.cookies.SaveCookiesInterceptor

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor

object RetrofitClient {
    private const val BASE_URL = "https://massagertestrealtimedata-u8337.sevalla.app/api/"
    // ↑ for Android Emulator, use 10.0.2.2 instead of localhost

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

//    private val client = OkHttpClient.Builder()
//        .addInterceptor(logging)
//        .build()


    private fun createClient(context: Context): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        return OkHttpClient.Builder()
            .addInterceptor(AddCookiesInterceptor(context))   // attach cookies to requests
            .addInterceptor(SaveCookiesInterceptor(context))  // save cookies from responses
            .addInterceptor(logging)
            .build()
    }






    fun getApi(context: Context): ApiService {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(createClient(context))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
