
package com.dialbridge.companion

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputNumber =
            findViewById<EditText>(R.id.inputNumber)

        val inputMessage =
            findViewById<EditText>(R.id.inputMessage)

        val btnCall =
            findViewById<Button>(R.id.btnCall)

        val btnSms =
            findViewById<Button>(R.id.btnSms)

        val statusText =
            findViewById<TextView>(R.id.textStatus)

        btnCall.setOnClickListener {

            val number = inputNumber.text.toString().trim()

            if (number.isBlank()) {
                inputNumber.error = "Enter mobile number"
                return@setOnClickListener
            }

            val opened = SimHelper.placeCall(
                this,
                number,
                1
            )

            statusText.text = if (opened) {
                "Confirm your call in the Phone app"
            } else {
                "Unable to open Phone app"
            }
        }

        btnSms.setOnClickListener {

            val number = inputNumber.text.toString().trim()
            val message = inputMessage.text.toString().trim()

            if (number.isBlank()) {
                inputNumber.error = "Enter mobile number"
                return@setOnClickListener
            }

            if (message.isBlank()) {
                inputMessage.error = "Enter message"
                return@setOnClickListener
            }

            val opened = SimHelper.sendSms(
                this,
                number,
                message,
                1
            )

            statusText.text = if (opened) {
                "Confirm and send in the Messaging app"
            } else {
                "Unable to open Messaging app"
            }
        }
    }
}
