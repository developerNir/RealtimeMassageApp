package com.example.massangertest.utils.cookies

import android.content.Context
import android.util.Log
import okhttp3.Interceptor
import okhttp3.Response



// ✅ Interceptor for saving cookies from server response
//class SaveCookiesInterceptor(private val context: Context) : Interceptor {
//    override fun intercept(chain: Interceptor.Chain): Response {
//        val response = chain.proceed(chain.request())
//
//        if (response.headers("Set-Cookie").isNotEmpty()) {
//            val cookies = response.headers("Set-Cookie").toSet()
//            CookieManager.saveCookies(context, cookies)
//        }
//
//        return response
//    }
//}



class SaveCookiesInterceptor(private val context: Context) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val response = chain.proceed(chain.request())

        val setCookieHeaders = response.headers("Set-Cookie")

        // ✅ Look only for the "jwt=" cookie
        val jwtCookie = setCookieHeaders
            .firstOrNull { it.startsWith("jwt=") }  // find cookie starting with "jwt="
            ?.substringBefore(";")                  // remove extra attributes like Path, HttpOnly

        if (jwtCookie != null) {
            CookieManager.saveCookies(context, setOf(jwtCookie))
        }

        return response
    }
}