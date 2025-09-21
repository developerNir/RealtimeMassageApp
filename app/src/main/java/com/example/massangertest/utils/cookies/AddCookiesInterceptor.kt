package com.example.massangertest.utils.cookies

import android.content.Context
import android.util.Log
import okhttp3.Interceptor
import okhttp3.Response
// ✅ Interceptor for adding cookies to request
//class AddCookiesInterceptor(private val context: Context) : Interceptor {
//    override fun intercept(chain: Interceptor.Chain): Response {
//        val requestBuilder = chain.request().newBuilder()
//
//        val cookies = CookieManager.getCookies(context)
//        for (cookie in cookies) {
//            requestBuilder.addHeader("Cookie", cookie)
//        }
//
//        return chain.proceed(requestBuilder.build())
//    }
//}



class AddCookiesInterceptor(private val context: Context) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val requestBuilder = chain.request().newBuilder()

        val cookies = CookieManager.getCookies(context)
        for (cookie in cookies) {
            requestBuilder.addHeader("Cookie", cookie) // ✅ will send only jwt=xxxx
            Log.d("ContactsVM", "intercept: ${cookie}")

        }

        return chain.proceed(requestBuilder.build())
    }
}
