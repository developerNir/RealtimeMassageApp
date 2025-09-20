package com.example.massangertest.utils.cookies

import android.content.Context
import android.util.Log
import okhttp3.Interceptor
import okhttp3.Response

class SaveCookiesInterceptor(private val context: Context) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val response = chain.proceed(chain.request())

        val cookies = response.headers("Set-Cookie")
        if (cookies.isNotEmpty()) {
            val prefs = context.getSharedPreferences("cookie_prefs", Context.MODE_PRIVATE)
            val editor = prefs.edit()
            // Save all cookies as a set
            Log.d("allCookiesNira", "intercept: cookies ${cookies}")
            editor.putStringSet("cookies", cookies.toSet())
            editor.apply()
        }

        return response
    }
}
