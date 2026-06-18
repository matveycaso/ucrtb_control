package com.example.ucrtb.ui.settings

import android.os.Bundle
import android.widget.Button
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.ucrtb.R

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Настройки"

        findViewById<Switch>(R.id.darkThemeSwitch).setOnCheckedChangeListener { _, isChecked ->
            // Логика смены темы
        }

        findViewById<Button>(R.id.changeLanguageButton).setOnClickListener {
            // Смена языка
        }

        findViewById<Button>(R.id.logoutButton).setOnClickListener {
            finish()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}