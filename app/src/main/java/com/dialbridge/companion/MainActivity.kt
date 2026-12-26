
package com.dialbridge.companion

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val serverInput = findViewById<EditText>(R.id.inputServerUrl)
        val apiKeyInput = findViewById<EditText>(R.id.inputApiKey)
        val roomInfo = findViewById<TextView>(R.id.textRoomInfo)
        val statusText = findViewById<TextView>(R.id.textStatus)
        val btnPermissions = findViewById<Button>(R.id.btnPermissions)
        val btnStart = findViewById<Button>(R.id.btnStartBridge)
        val btnStop = findViewById<Button>(R.id.btnStopBridge)

        serverInput.setText(BridgeConfig.getServerUrl(this))
        apiKeyInput.setText(BridgeConfig.getApiKey(this))

        roomInfo.text = "DialBridge Safe Mode"
        btnPermissions.text = "Allow Notifications"

        btnPermissions.setOnClickListener {
            if (Build.VERSION.SDK_INT >= 33 &&
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    42
                )
            } else {
                Toast.makeText(
                    this,
                    "No additional permission required",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        btnStart.setOnClickListener {
            val url = serverInput.text.toString().trim()
            val key = apiKeyInput.text.toString().trim()

            if (!url.startsWith("https://") || key.isBlank()) {
                Toast.makeText(
                    this,
                    "Enter HTTPS URL and API key",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            BridgeConfig.save(this, url, key, 1)

            val serviceIntent = Intent(
                this,
                BridgeService::class.java
            )

            ContextCompat.startForegroundService(
                this,
                serviceIntent
            )

            statusText.text = "Connection service started"
        }

        btnStop.setOnClickListener {
            stopService(
                Intent(this, BridgeService::class.java)
            )
            statusText.text = "Bridge service stopped"
        }
    }
}
