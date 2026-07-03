package com.example.nfcadblocker

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.graphics.drawable.GradientDrawable
import android.content.res.ColorStateList
import androidx.core.graphics.toColorInt

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        val rootLayout = FrameLayout(this)
        rootLayout.setBackgroundColor("#595959".toColorInt())

        val columnLayout = LinearLayout(this)
        columnLayout.orientation = LinearLayout.VERTICAL

        // Instagram row
        val row = LinearLayout(this)
        row.orientation = LinearLayout.HORIZONTAL
        row.gravity = Gravity.CENTER_VERTICAL
        row.setPadding(0, 0, 0, 24)

        val label = TextView(this)
        label.text = "Instagram"
        label.textSize = 18f
        label.setPadding(0, 0, 24, 0)
        label.setTextColor(Color.parseColor("#f7f2f2"))

        val button = Button(this)
        button.text = "Click Me"

        var isEnabled = true

        val enabledShape = GradientDrawable()
        enabledShape.cornerRadius = 24f
        enabledShape.setColor(Color.parseColor("#09ad48"))

        val disabledShape = GradientDrawable()
        disabledShape.cornerRadius = 24f
        disabledShape.setColor(Color.RED)

        button.background = enabledShape

        button.setOnClickListener {
            isEnabled = !isEnabled
            if (isEnabled) {
                button.text = "Enabled"
                button.background = enabledShape
            } else {
                button.text = "Disabled"
                button.background = disabledShape
            }
        }

        row.addView(label)
        row.addView(button)

        // TikTok row
        val tiktokRow = LinearLayout(this)
        tiktokRow.orientation = LinearLayout.HORIZONTAL
        tiktokRow.gravity = Gravity.CENTER_VERTICAL

        val tiktokLabel = TextView(this)
        tiktokLabel.text = "TikTok"
        tiktokLabel.textSize = 18f
        tiktokLabel.setPadding(0, 0, 24, 0)
        tiktokLabel.setTextColor(Color.parseColor("#f7f2f2"))


        val tiktokSwitch = Switch(this)
        tiktokSwitch.isChecked = true
        tiktokSwitch.scaleX = 1.2f
        tiktokSwitch.scaleY = 1.2f

        val thumbStates = arrayOf(
            intArrayOf(android.R.attr.state_checked),
            intArrayOf(-android.R.attr.state_checked)
        )
        val thumbColors = intArrayOf(
            Color.parseColor("#09ad48"),
            Color.RED
        )
        tiktokSwitch.thumbTintList = ColorStateList(thumbStates, thumbColors)

        val trackStates = arrayOf(
            intArrayOf(android.R.attr.state_checked),
            intArrayOf(-android.R.attr.state_checked)
        )
        val trackColors = intArrayOf(
            Color.parseColor("#A5D6A7"),
            Color.parseColor("#FFCDD2")
        )
        tiktokSwitch.trackTintList = ColorStateList(trackStates, trackColors)

        tiktokSwitch.setOnCheckedChangeListener { _, isChecked ->
            // isChecked = true means TikTok is enabled, false means disabled
        }

        tiktokRow.addView(tiktokLabel)
        tiktokRow.addView(tiktokSwitch)

        columnLayout.addView(row)
        columnLayout.addView(tiktokRow)

        val columnParams = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.WRAP_CONTENT,
            FrameLayout.LayoutParams.WRAP_CONTENT
        )
        columnParams.gravity = Gravity.CENTER
        columnLayout.layoutParams = columnParams

        rootLayout.addView(columnLayout)
        setContentView(rootLayout)

        ViewCompat.setOnApplyWindowInsetsListener(rootLayout) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}