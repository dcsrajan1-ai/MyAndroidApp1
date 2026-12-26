
package com.dialbridge.companion

import android.content.Context
import android.content.Intent
import android.net.Uri

object SimHelper {

    fun placeCall(
        context: Context,
        number: String,
        simSlot: Int
    ): Boolean {
        return try {
            val intent = Intent(
                Intent.ACTION_DIAL,
                Uri.fromParts("tel", number.trim(), null)
            )
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            false
        }
    }

    fun sendSms(
        context: Context,
        number: String,
        message: String,
        simSlot: Int
    ): Boolean {
        return try {
            val intent = Intent(
                Intent.ACTION_SENDTO,
                Uri.fromParts("smsto", number.trim(), null)
            )
            intent.putExtra("sms_body", message)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            false
        }
    }
}
