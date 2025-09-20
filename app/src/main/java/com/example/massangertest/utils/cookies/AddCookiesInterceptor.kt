package com.example.massangertest.utils.cookies

import android.content.Context
import okhttp3.Interceptor
import okhttp3.Response

class AddCookiesInterceptor(private val context: Context) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val prefs = context.getSharedPreferences("cookie_prefs", Context.MODE_PRIVATE)
        val cookies = prefs.getStringSet("cookies", emptySet())

        val requestBuilder = chain.request().newBuilder()
        cookies?.forEach { cookie ->
            requestBuilder.addHeader("Cookie", cookie)
        }

        return chain.proceed(requestBuilder.build())
    }
}
