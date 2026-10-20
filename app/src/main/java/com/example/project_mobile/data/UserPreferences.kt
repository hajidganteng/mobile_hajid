package com.example.project_mobile.data

import android.content.Context
import android.content.SharedPreferences

/**
 * Class Helper untuk mengelola SharedPreferences (Session Management)
 */
class UserPreferences(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREF_NAME = "zey_user_prefs"
        private const val KEY_IS_LOGIN = "isLogin"
        private const val KEY_USERNAME = "username"
        private const val KEY_FULL_NAME = "fullName"
    }

    var isLogin: Boolean
        get() = prefs.getBoolean(KEY_IS_LOGIN, false)
        set(value) = prefs.edit().putBoolean(KEY_IS_LOGIN, value).apply()

    var username: String
        get() = prefs.getString(KEY_USERNAME, "") ?: ""
        set(value) = prefs.edit().putString(KEY_USERNAME, value).apply()

    var fullName: String
        get() = prefs.getString(KEY_FULL_NAME, "Budi Santoso") ?: "Budi Santoso"
        set(value) = prefs.edit().putString(KEY_FULL_NAME, value).apply()

    fun saveSession(username: String, fullName: String = "Budi Santoso") {
        prefs.edit()
            .putBoolean(KEY_IS_LOGIN, true)
            .putString(KEY_USERNAME, username)
            .putString(KEY_FULL_NAME, fullName)
            .apply()
    }

    fun clearSession() {
        prefs.edit().clear().apply()
    }
}
