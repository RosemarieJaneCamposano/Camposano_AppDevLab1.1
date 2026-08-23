package com.example.camposano_labact11

import android.os.Bundle
import android.widget.TextView
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity
import androidx.core.graphics.toColorInt
import android.graphics.drawable.GradientDrawable


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val redInput = findViewById<EditText>(R.id.redInput)
        val greenInput = findViewById<EditText>(R.id.greenInput)
        val blueInput = findViewById<EditText>(R.id.blueInput)

        val createButton = findViewById<Button>(R.id.createButton)
        val colorDisplay = findViewById<TextView>(R.id.colorDisplay)

        createButton.setOnClickListener {

            val red = redInput.text.toString()
            val green = greenInput.text.toString()
            val blue = blueInput.text.toString()

            if (red.length == 2 &&
                green.length == 2 &&
                blue.length == 2
            ) {

                val hexColor = "#$red$green$blue"

                try {
                    val color = hexColor.toColorInt()
                    val drawable = colorDisplay.background.mutate() as GradientDrawable
                    drawable.setColor(color)

                    drawable.setColor(color)

                    redInput.text.clear()
                    greenInput.text.clear()
                    blueInput.text.clear()

                } catch (_: IllegalArgumentException) {
                    // Invalid hexadecimal color
                }
            }
        }
    }
}