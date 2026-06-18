package com.example.ucrtb.ui.main

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.ucrtb.R
import com.example.ucrtb.ui.camera.CameraActivity
import com.example.ucrtb.ui.games.GamesListActivity
import com.example.ucrtb.ui.leaderboard.LeaderboardActivity
import com.example.ucrtb.ui.manipulator.ManipulatorActivity
import com.example.ucrtb.ui.settings.SettingsActivity
import com.example.ucrtb.ui.qrcode.QrScannerActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Убираем ActionBar
        supportActionBar?.hide()

        setupNavigationButtons()
        setupLeaderboardButtons()
        setupRecords()
    }

    private fun setupNavigationButtons() {
        // Кнопка игр (нижняя навигация)
        findViewById<LinearLayout>(R.id.gamesNavButton).setOnClickListener {
            startActivity(Intent(this, GamesListActivity::class.java))
        }

        // Кнопка камеры/QR (нижняя навигация)
        findViewById<LinearLayout>(R.id.cameraNavButton).setOnClickListener {
            startActivity(Intent(this, QrScannerActivity::class.java))
        }

        // Кнопка настроек (нижняя навигация)
        findViewById<LinearLayout>(R.id.settingsNavButton).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }

    private fun setupLeaderboardButtons() {
        // Гонки - клик на всю строку
        findViewById<LinearLayout>(R.id.racingLeaderboardButton).setOnClickListener {
            val intent = Intent(this, LeaderboardActivity::class.java).apply {
                putExtra("GAME_NAME", getString(R.string.racing))
                putExtra("GAME_TYPE", "racing")
            }
            startActivity(intent)
        }

        // Манипулятор
        findViewById<LinearLayout>(R.id.manipulatorLeaderboardButton).setOnClickListener {
            val intent = Intent(this, LeaderboardActivity::class.java).apply {
                putExtra("GAME_NAME", getString(R.string.manipulator))
                putExtra("GAME_TYPE", "manipulator")
            }
            startActivity(intent)
        }

        // Мини-игры
        findViewById<LinearLayout>(R.id.miniGamesLeaderboardButton).setOnClickListener {
            val intent = Intent(this, LeaderboardActivity::class.java).apply {
                putExtra("GAME_NAME", getString(R.string.mini_games))
                putExtra("GAME_TYPE", "mini_games")
            }
            startActivity(intent)
        }

        // Камера
        findViewById<LinearLayout>(R.id.cameraLeaderboardButton).setOnClickListener {
            val intent = Intent(this, LeaderboardActivity::class.java).apply {
                putExtra("GAME_NAME", getString(R.string.camera))
                putExtra("GAME_TYPE", "camera")
            }
            startActivity(intent)
        }

        // Дополнительно 1
        findViewById<LinearLayout>(R.id.other1LeaderboardButton).setOnClickListener {
            val intent = Intent(this, LeaderboardActivity::class.java).apply {
                putExtra("GAME_NAME", getString(R.string.other_1))
                putExtra("GAME_TYPE", "other_1")
            }
            startActivity(intent)
        }

        // Дополнительно 2
        findViewById<LinearLayout>(R.id.other2LeaderboardButton).setOnClickListener {
            val intent = Intent(this, LeaderboardActivity::class.java).apply {
                putExtra("GAME_NAME", getString(R.string.other_2))
                putExtra("GAME_TYPE", "other_2")
            }
            startActivity(intent)
        }
    }

    private fun setupRecords() {
        // Здесь можно загрузить реальные рекорды из базы данных
        // Пока устанавливаем тестовые значения
        findViewById<TextView>(R.id.racingRecordTextView).text = "0"
        findViewById<TextView>(R.id.manipulatorRecordTextView).text = "0"
        findViewById<TextView>(R.id.miniGamesRecordTextView).text = "0"
        findViewById<TextView>(R.id.cameraRecordTextView).text = "0"
        findViewById<TextView>(R.id.other1RecordTextView).text = "0"
        findViewById<TextView>(R.id.other2RecordTextView).text = "0"
    }
}