package com.raygan.app

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
            setBackgroundColor(0xFF101522.toInt())
        }

        val title = TextView(this).apply {
            text = "🐶 RAYGAN"
            textSize = 32f
            setTextColor(0xFFFF4055.toInt())
            gravity = Gravity.CENTER
        }

        val start = Button(this).apply {
            text = "ЗАПУСТИТЬ ПЛАВАЮЩЕЕ МЕНЮ"

            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivity(intent)
                } else {
                    val service = Intent(
                        this@MainActivity,
                        OverlayService::class.java
                    )

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        startForegroundService(service)
                    } else {
                        startService(service)
                    }
                }
            }
        }

        layout.addView(title)
        layout.addView(start)
        setContentView(layout)
    }
}
