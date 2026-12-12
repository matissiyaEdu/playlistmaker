package com.practicum.playlistmaker

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val mainButtonSearchView = findViewById<Button>(R.id.main_button_search)
        val imageClickListener: View.OnClickListener = object : View.OnClickListener {
            override fun onClick(v: View?) {
                Toast.makeText(this@MainActivity, "Нажали на Поиск!", Toast.LENGTH_SHORT).show()
            }
        }
        mainButtonSearchView.setOnClickListener(imageClickListener)

        val mainButtonLibraryView = findViewById<Button>(R.id.main_button_library)
        mainButtonLibraryView.setOnClickListener {
            Toast.makeText(this@MainActivity, "Нажали на Медиатека!", Toast.LENGTH_SHORT).show()
        }

        val mainButtonSettingsView = findViewById<Button>(R.id.main_button_settings)
        mainButtonSettingsView.setOnClickListener {
            Toast.makeText(this@MainActivity, "Нажали на Настройки!", Toast.LENGTH_SHORT).show()
        }
    }
}