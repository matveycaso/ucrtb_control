package com.example.ucrtb.ui.games

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ucrtb.R
import com.example.ucrtb.data.model.Game
import com.example.ucrtb.ui.main.MainActivity
import com.example.ucrtb.ui.qrcode.QrScannerActivity
import com.example.ucrtb.ui.game.GameControlActivity

@Suppress("DEPRECATION")
class GamesListActivity : AppCompatActivity() {

    companion object {
        private const val QR_REQUEST_CODE = 1001
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_games)

        // Скрываем ActionBar
        supportActionBar?.hide()

        setupRecyclerView()
        setupBottomNavigation()
    }

    private fun setupRecyclerView() {
        val recyclerView = findViewById<RecyclerView>(R.id.gamesRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val games = getGamesList()
        val adapter = GameListAdapter(games) { game ->
            onGameClick(game)
        }
        recyclerView.adapter = adapter
    }

    private fun getGamesList(): List<Game> {
        return listOf(
            Game(
                id = "1",
                name = getString(R.string.mini_games),
                description = getString(R.string.mini_games_desc),
                iconResId = R.drawable.ic_game_mini_games
            ),
            Game(
                id = "2",
                name = getString(R.string.racing),
                description = getString(R.string.racing_desc),
                iconResId = R.drawable.ic_game_racing
            ),
            Game(
                id = "3",
                name = getString(R.string.manipulator_qr),
                description = getString(R.string.manipulator_qr_desc),
                iconResId = R.drawable.ic_game_manipulator,
                isQrButton = true  // Флаг для QR-кнопки
            ),
           Game(
                 id = "4",
                 name = "Змейка",
                 description = "Классическая игра. Собирайте еду и растите!",
                 iconResId = R.drawable.ic_games,  // создайте иконку или используйте существующую
                 isGameControl = true  // флаг для перехода на экран управления
            )
        )
    }

    private fun onGameClick(game: Game) {
        when {
            game.isQrButton -> {
                val intent = Intent(this, QrScannerActivity::class.java)
                startActivityForResult(intent, QR_REQUEST_CODE)
            }
            game.isGameControl -> {
                // Переход на экран управления игрой
                val intent = Intent(this, GameControlActivity::class.java).apply {
                    putExtra("GAME_NAME", game.name)
                }
                startActivity(intent)
            }
            else -> {
                Toast.makeText(this, "Запуск: ${game.name}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupBottomNavigation() {
        findViewById<LinearLayout>(R.id.homeNavButton).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == QR_REQUEST_CODE) {
            if (resultCode == RESULT_OK) {
                val qrResult = data?.getStringExtra("QR_RESULT")
                handleQRResult(qrResult)
            } else {
                Toast.makeText(this, "Сканирование отменено", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun handleQRResult(qrData: String?) {
        if (qrData != null) {
            // Обработка отсканированного QR-кода
            Toast.makeText(
                this,
                "Подключение к устройству: $qrData",
                Toast.LENGTH_LONG
            ).show()

            // Здесь можно:
            // 1. Извлечь ID устройства из QR
            // 2. Установить соединение
            // 3. Перейти на экран управления
        }
    }
}