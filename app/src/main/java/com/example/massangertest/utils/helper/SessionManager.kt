package com.example.massangertest.utils.helper


import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("cookie_prefs", Context.MODE_PRIVATE)

    fun saveCookies(cookies: Set<String>) {
        prefs.edit().putStringSet("cookies", cookies).apply()
    }

    fun getCookies(): Set<String>? {
        return prefs.getStringSet("cookies", emptySet())
    }

    fun isLoggedIn(): Boolean {
        val cookies = getCookies()
        return !cookies.isNullOrEmpty()
    }

    fun clearCookies() {
        prefs.edit().clear().apply()
    }


    // -------- First time user --------
    fun isFirstTime(): Boolean {
        return prefs.getBoolean("first_time", true)
    }

    fun setFirstTime(isFirst: Boolean) {
        prefs.edit().putBoolean("first_time", isFirst).apply()
    }


}
