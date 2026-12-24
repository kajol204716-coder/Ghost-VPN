package com.ghostvpn.app

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.view.Gravity

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setBackgroundColor(Color.rgb(15, 20, 35))
        layout.setPadding(30, 30, 30, 30)

        val title = TextView(this)
        title.text = "GHOST VPN"
        title.textSize = 30f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val button = Button(this)
        button.text = "CONNECT VPN"

        val status = TextView(this)
        status.text = "Status: Disconnected"
        status.textSize = 18f
        status.setTextColor(Color.WHITE)
        status.gravity = Gravity.CENTER

        button.setOnClickListener {
            status.text = "Status: VPN setup required"
        }

        layout.addView(title)
        layout.addView(button)
        layout.addView(status)

        setContentView(layout)
    }
}
