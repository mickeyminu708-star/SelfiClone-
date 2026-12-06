package com.selficlone.app.utils

import android.content.Context
import android.content.SharedPreferences

object Prefs {

    private const val NAME = "selficlone_prefs"

    private fun prefs(ctx: Context): SharedPreferences =
        ctx.getSharedPreferences(NAME, Context.MODE_PRIVATE)

    fun setDrivingMode(ctx: Context, on: Boolean) {
        prefs(ctx).edit().putBoolean("driving_mode", on).apply()
    }

    fun isDrivingMode(ctx: Context): Boolean =
        prefs(ctx).getBoolean("driving_mode", false)

    fun setAutoReplyEnabled(ctx: Context, on: Boolean) {
        prefs(ctx).edit().putBoolean("auto_reply", on).apply()
    }

    fun isAutoReplyEnabled(ctx: Context): Boolean =
        prefs(ctx).getBoolean("auto_reply", true)

    fun setUserName(ctx: Context, name: String) {
        prefs(ctx).edit().putString("user_name", name).apply()
        CloneBrain.userName = name
    }

    fun getUserName(ctx: Context): String =
        prefs(ctx).getString("user_name", "User") ?: "User"

    fun setGroqKey(ctx: Context, key: String) {
        prefs(ctx).edit().putString("groq_key", key).apply()
        CloneBrain.groqApiKey = key
    }

    fun getGroqKey(ctx: Context): String =
        prefs(ctx).getString("groq_key", "") ?: ""

    fun addFeedMemory(ctx: Context, text: String) {
        val old = prefs(ctx).getString("feed_memory", "") ?: ""
        val entry = text.trim()
        if (entry.isEmpty()) return
        val updated = if (old.isEmpty()) entry else "$old\n$entry"
        val lines = updated.lines().takeLast(100)
        prefs(ctx).edit().putString("feed_memory", lines.joinToString("\n")).apply()
    }

    fun getFeedMemory(ctx: Context): String =
        prefs(ctx).getString("feed_memory", "") ?: ""

    fun addReplyLog(ctx: Context, number: String, reply: String) {
        val existing = prefs(ctx).getString("reply_logs", "") ?: ""
        val entry = "${System.currentTimeMillis()}|$number|$reply"
        val updated = if (existing.isEmpty()) entry else "$existing\n$entry"
        val lines = updated.lines().takeLast(50)
        prefs(ctx).edit().putString("reply_logs", lines.joinToString("\n")).apply()
    }

    fun loadIntoBrain(ctx: Context) {
        CloneBrain.userName = getUserName(ctx)
        CloneBrain.groqApiKey = getGroqKey(ctx)
        CloneBrain.extraMemory = getFeedMemory(ctx)
    }
}
