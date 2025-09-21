package com.example.massangertest.utils.helper


import android.content.Context
import android.content.SharedPreferences
import com.example.massangertest.data.model.user.UserResponse

class SessionManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("cookie_prefs", Context.MODE_PRIVATE)
        private val prefsApp : SharedPreferences = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)



    private val editor = prefsApp.edit()

    fun saveUser(user: UserResponse) {
        editor.putString("user_id", user._id)
        editor.putString("fullName", user.fullName)
        editor.putString("email", user.email)
        editor.putString("profilePic", user.profilePic ?: "")
        editor.apply()
    }

    fun getUserId(): String? = prefsApp.getString("user_id", null)
    fun getFullName(): String? = prefsApp.getString("fullName", null)
    fun getEmail(): String? = prefsApp.getString("email", null)
    fun getProfilePic(): String? = prefsApp.getString("profilePic", "")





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
        prefsApp.edit().clear().apply()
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
