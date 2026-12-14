package com.example.project_mobile.data

import android.content.Context
import android.content.SharedPreferences

/**
 * Class Helper untuk mengelola SharedPreferences (Session Management & Pengingat Penjemputan)
 */
class UserPreferences(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREF_NAME = "jibon_user_prefs"
        private const val KEY_IS_LOGIN = "isLogin"
        private const val KEY_USERNAME = "username"
        private const val KEY_FULL_NAME = "fullName"

        // Keys untuk Pengingat Penjemputan (Reminder)
        private const val KEY_REMINDER_ENABLED = "isReminderEnabled"
        private const val KEY_KODE_PENGAJUAN = "reminderKodePengajuan"
        private const val KEY_TANGGAL_PENJEMPUTAN = "reminderTanggal"
        private const val KEY_WAKTU_PENJEMPUTAN = "reminderWaktu"
        private const val KEY_STATUS_PENGAJUAN = "reminderStatus"
    }

    var isLogin: Boolean
        get() = prefs.getBoolean(KEY_IS_LOGIN, false)
        set(value) = prefs.edit().putBoolean(KEY_IS_LOGIN, value).apply()

    var username: String
        get() = prefs.getString(KEY_USERNAME, "") ?: ""
        set(value) = prefs.edit().putString(KEY_USERNAME, value).apply()

    var fullName: String
        get() {
            val name = prefs.getString(KEY_FULL_NAME, "Hajid") ?: "Hajid"
            return if (name == "Budi Santoso") "Hajid" else name
        }
        set(value) = prefs.edit().putString(KEY_FULL_NAME, value).apply()

    // Status Pengingat
    var isReminderEnabled: Boolean
        get() = prefs.getBoolean(KEY_REMINDER_ENABLED, true)
        set(value) = prefs.edit().putBoolean(KEY_REMINDER_ENABLED, value).apply()

    var reminderKodePengajuan: String
        get() = prefs.getString(KEY_KODE_PENGAJUAN, "#JIBON-20261012-04") ?: "#JIBON-20261012-04"
        set(value) = prefs.edit().putString(KEY_KODE_PENGAJUAN, value).apply()

    var reminderTanggal: String
        get() = prefs.getString(KEY_TANGGAL_PENJEMPUTAN, "15 Oktober 2026") ?: "15 Oktober 2026"
        set(value) = prefs.edit().putString(KEY_TANGGAL_PENJEMPUTAN, value).apply()

    var reminderWaktu: String
        get() = prefs.getString(KEY_WAKTU_PENJEMPUTAN, "14:30") ?: "14:30"
        set(value) = prefs.edit().putString(KEY_WAKTU_PENJEMPUTAN, value).apply()

    var reminderStatus: String
        get() = prefs.getString(KEY_STATUS_PENGAJUAN, "Proses Penjemputan") ?: "Proses Penjemputan"
        set(value) = prefs.edit().putString(KEY_STATUS_PENGAJUAN, value).apply()

    fun updateJadwalPenjemputan(kode: String, tanggal: String, waktu: String, status: String = "Proses Penjemputan") {
        prefs.edit()
            .putString(KEY_KODE_PENGAJUAN, kode)
            .putString(KEY_TANGGAL_PENJEMPUTAN, tanggal)
            .putString(KEY_WAKTU_PENJEMPUTAN, waktu)
            .putString(KEY_STATUS_PENGAJUAN, status)
            .apply()
    }

    fun saveSession(username: String, fullName: String = "Hajid") {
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
