
package com.dialbridge.companion

import android.content.Context

object BridgeConfig {

    const val DEFAULT_SERVER_URL = ""
    const val DEFAULT_ROOM_ID = ""
    const val DEFAULT_PAIRING_CODE = ""

    private const val PREFS_NAME = "dialbridge_prefs"
    private const val KEY_SERVER_URL = "server_url"
    private const val KEY_API_KEY = "api_key"
    private const val KEY_SIM_SLOT = "default_sim_slot"

    fun getServerUrl(context: Context): String {
        val prefs = context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )
        return prefs.getString(
            KEY_SERVER_URL,
            DEFAULT_SERVER_URL
        ) ?: DEFAULT_SERVER_URL
    }

    fun getApiKey(context: Context): String {
        return ""
    }

    fun getDefaultSimSlot(context: Context): Int {
        val prefs = context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )
        return prefs.getInt(
            KEY_SIM_SLOT,
            1
        ).coerceIn(1, 2)
    }

    fun save(
        context: Context,
        serverUrl: String,
        apiKey: String,
        simSlot: Int
    ) {
        context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )
            .edit()
            .putString(
                KEY_SERVER_URL,
                serverUrl.trim().trimEnd('/')
            )
            .remove(KEY_API_KEY)
            .putInt(
                KEY_SIM_SLOT,
                simSlot.coerceIn(1, 2)
            )
            .apply()
    }
}
