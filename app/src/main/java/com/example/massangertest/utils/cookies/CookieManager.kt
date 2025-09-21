package com.example.massangertest.utils.cookies


import android.content.Context
import android.content.SharedPreferences
import okhttp3.Interceptor
import okhttp3.Response

// ✅ Utility class for SharedPreferences
object CookieManager {
    private const val PREFS_NAME = "cookie_prefs"
    private const val COOKIE_KEY = "cookies"

    fun saveCookies(context: Context, cookies: Set<String>) {
        val prefs: SharedPreferences =
            context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putStringSet(COOKIE_KEY, cookies).apply()
    }

    fun getCookies(context: Context): Set<String> {
        val prefs: SharedPreferences =
            context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getStringSet(COOKIE_KEY, emptySet()) ?: emptySet()
    }
}


