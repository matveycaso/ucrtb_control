package com.example.ucrtb.ui.game

import android.content.pm.ActivityInfo
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.ucrtb.R
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sqrt

class GameControlActivity : AppCompatActivity() {

    private var score = 0
    private var record = 0
    private var isPaused = false
    private val handler = Handler(Looper.getMainLooper())

    // Позиции джойстиков
    private var leftJoystickX = 0f
    private var leftJoystickY = 0f
    private var rightJoystickX = 0f
    private var rightJoystickY = 0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game_control)

        val gameName = intent.getStringExtra("GAME_NAME") ?: "Игра"
        showOrientationWarning()
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE

        setupJoysticks()
        setupButtons()
        setupGameLoop()
    }

    private fun setupJoysticks() {
        // Левый джойстик
        val leftContainer = findViewById<FrameLayout>(R.id.leftJoystickContainer)
        val leftKnob = findViewById<View>(R.id.leftJoystickKnob)
        setupJoystickTouch(leftContainer, leftKnob, isLeft = true)

        // Правый джойстик
        val rightContainer = findViewById<FrameLayout>(R.id.rightJoystickContainer)
        val rightKnob = findViewById<View>(R.id.rightJoystickKnob)
        setupJoystickTouch(rightContainer, rightKnob, isLeft = false)
    }

    private fun setupJoystickTouch(container: FrameLayout, knob: View, isLeft: Boolean) {
        var initialX = 0f
        var initialY = 0f
        var knobX = 0f
        var knobY = 0f

        container.setOnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    initialX = event.x
                    initialY = event.y
                    true
                }
                MotionEvent.ACTION_MOVE -> {
                    val dx = event.x - initialX
                    val dy = event.y - initialY

                    // Ограничиваем движение кругом
                    val distance = sqrt(dx * dx + dy * dy)
                    val maxDistance = container.width / 2f - knob.width / 2f

                    val limitedDistance = min(distance, maxDistance)
                    val angle = kotlin.math.atan2(dy.toDouble(), dx.toDouble()).toFloat()

                    knobX = (limitedDistance * kotlin.math.cos(angle.toDouble())).toFloat()
                    knobY = (limitedDistance * kotlin.math.sin(angle.toDouble())).toFloat()

                    knob.translationX = knobX
                    knob.translationY = knobY

                    // Нормализуем значения от -1 до 1
                    val normalizedX = knobX / maxDistance
                    val normalizedY = knobY / maxDistance

                    if (isLeft) {
                        leftJoystickX = normalizedX
                        leftJoystickY = normalizedY
                    } else {
                        rightJoystickX = normalizedX
                        rightJoystickY = normalizedY
                    }

                    true
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    // Возвращаем в центр
                    knob.animate()
                        .translationX(0f)
                        .translationY(0f)
                        .setDuration(100)
                        .start()

                    if (isLeft) {
                        leftJoystickX = 0f
                        leftJoystickY = 0f
                    } else {
                        rightJoystickX = 0f
                        rightJoystickY = 0f
                    }
                    true
                }
                else -> false
            }
        }
    }

    private fun setupButtons() {
        // Кнопки PS4
        findViewById<Button>(R.id.btnTriangle).setOnClickListener {
            onButtonPressed("△")
        }

        findViewById<Button>(R.id.btnCircle).setOnClickListener {
            onButtonPressed("○")
        }

        findViewById<Button>(R.id.btnCross).setOnClickListener {
            onButtonPressed("✕")
        }

        findViewById<Button>(R.id.btnSquare).setOnClickListener {
            onButtonPressed("□")
        }

        // Кнопка PS
        findViewById<Button>(R.id.btnPS).setOnClickListener {
            Toast.makeText(this, "PS Button", Toast.LENGTH_SHORT).show()
        }

        // D-Pad
        findViewById<Button>(R.id.btnDpadUp).setOnClickListener { onDpadPressed("UP") }
        findViewById<Button>(R.id.btnDpadDown).setOnClickListener { onDpadPressed("DOWN") }
        findViewById<Button>(R.id.btnDpadLeft).setOnClickListener { onDpadPressed("LEFT") }
        findViewById<Button>(R.id.btnDpadRight).setOnClickListener { onDpadPressed("RIGHT") }

        // Share и Options
        findViewById<Button>(R.id.btnShare).setOnClickListener {
            Toast.makeText(this, "Share", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnOptions).setOnClickListener {
            togglePause()
        }
    }

    private fun setupGameLoop() {
        val gameLoop = object : Runnable {
            override fun run() {
                if (!isPaused) {
                    updateGame()
                }
                handler.postDelayed(this, 100)
            }
        }
        handler.post(gameLoop)
    }

    private fun updateGame() {
        // Используем значения джойстиков
        if (abs(leftJoystickX) > 0.1f || abs(leftJoystickY) > 0.1f) {
            score++
            findViewById<TextView>(R.id.gameScoreTextView).text = score.toString()

            if (score > record) {
                record = score
                findViewById<TextView>(R.id.gameRecordTextView).text = record.toString()
            }
        }
    }

    private fun onButtonPressed(button: String) {
        Toast.makeText(this, "Кнопка: $button", Toast.LENGTH_SHORT).show()
    }

    private fun onDpadPressed(direction: String) {
        Toast.makeText(this, "D-Pad: $direction", Toast.LENGTH_SHORT).show()
    }

    private fun togglePause() {
        isPaused = !isPaused
        if (isPaused) {
            Toast.makeText(this, "Пауза", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showOrientationWarning() {
        AlertDialog.Builder(this)
            .setTitle("🎮 Горизонтальный режим")
            .setMessage("Экран повернётся для удобной игры как на PlayStation!\n\nПродолжить?")
            .setPositiveButton("Да") { dialog, _ -> dialog.dismiss() }
            .setNegativeButton("Отмена") { dialog, _ ->
                dialog.dismiss()
                finish()
            }
            .setCancelable(false)
            .show()
    }

//    override fun onBackPressed() {
//        saveRecord()
//        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
//        super.onBackPressed()
//    }

    private fun saveRecord() {
        Toast.makeText(this, "Рекорд: $record", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
    }
}