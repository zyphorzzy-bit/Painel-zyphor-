
package com.zyphor.booster

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.Typeface
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.MotionEvent
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class FloatingService : Service() {

    private lateinit var windowManager: WindowManager
    private var bubble: TextView? = null
    private var panel: LinearLayout? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {
        if (bubble == null) {
            createBubble()
        }
        return START_NOT_STICKY
    }

    private fun createBubble() {
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            else
                WindowManager.LayoutParams.TYPE_PHONE,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = 30
            y = 250
        }

        bubble = TextView(this).apply {
            text = "Z"
            textSize = 24f
            setTextColor(Color.CYAN)
            setTypeface(null, Typeface.BOLD)
            gravity = Gravity.CENTER
            setBackgroundColor(Color.rgb(15, 20, 25))
            setPadding(20, 12, 20, 12)

            setOnClickListener {
                togglePanel()
            }

            setOnLongClickListener {
                stopSelf()
                true
            }
        }

        try {
            windowManager.addView(bubble, params)
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Não foi possível abrir o botão flutuante.",
                Toast.LENGTH_SHORT
            ).show()
            stopSelf()
        }
    }

    private fun togglePanel() {
        if (panel != null) {
            removePanel()
            return
        }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 20, 24, 20)
            setBackgroundColor(Color.rgb(15, 20, 25))
        }

        val title = TextView(this).apply {
            text = "ZYPhor Booster"
            textSize = 19f
            setTextColor(Color.CYAN)
            setTypeface(null, Typeface.BOLD)
        }

        val description = TextView(this).apply {
            text = "Painel rápido\n\nPerfil: configurado no aplicativo\n\nDica: feche apps que não estiver usando."
            textSize = 14f
            setTextColor(Color.WHITE)
            setPadding(0, 16, 0, 16)
        }

        val close = TextView(this).apply {
            text = "FECHAR PAINEL"
            textSize = 14f
            setTextColor(Color.CYAN)
            setPadding(0, 12, 0, 0)
            setOnClickListener {
                removePanel()
            }
        }

        content.addView(title)
        content.addView(description)
        content.addView(close)

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            else
                WindowManager.LayoutParams.TYPE_PHONE,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.CENTER
        }

        try {
            windowManager.addView(content, params)
            panel = content
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Não foi possível abrir o painel.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun removePanel() {
        panel?.let {
            try {
                windowManager.removeView(it)
            } catch (_: Exception) {
            }
        }
        panel = null
    }

    override fun onDestroy() {
        removePanel()

        bubble?.let {
            try {
                windowManager.removeView(it)
            } catch (_: Exception) {
            }
        }

        bubble = null
        super.onDestroy()
    }
}
