package com.example.ucrtb.ui.leaderboard

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.ucrtb.R
import com.example.ucrtb.data.model.LeaderboardEntry

class LeaderboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_leaderboard)
        supportActionBar?.hide()
        val gameName = intent.getStringExtra("GAME_NAME") ?: "Игра"
        findViewById<TextView>(R.id.gameNameTextView).text = gameName
        loadLeaderboard()
    }

    private fun loadLeaderboard() {
        val players: List<LeaderboardEntry> = listOf(
            LeaderboardEntry("Player_One", 950),
            LeaderboardEntry("Pro_Gamer", 820),
            LeaderboardEntry("SpeedKing", 745),
            LeaderboardEntry("NightWolf", 680),
            LeaderboardEntry("StarPlayer", 590),
            LeaderboardEntry("CoolDude", 520),
            LeaderboardEntry("FastRunner", 460),
            LeaderboardEntry("SkyWalker", 390),
            LeaderboardEntry("DarkKnight", 330),
            LeaderboardEntry("NewPlayer", 270)
        )
        if (players.size >= 1) {
            findViewById<TextView>(R.id.firstPlaceName).text = players[0].playerName
            findViewById<TextView>(R.id.firstPlaceScore).text = players[0].score.toString()
        }
        if (players.size >= 2) {
            findViewById<TextView>(R.id.secondPlaceName).text = players[1].playerName
            findViewById<TextView>(R.id.secondPlaceScore).text = players[1].score.toString()
        }
        if (players.size >= 3) {
            findViewById<TextView>(R.id.thirdPlaceName).text = players[2].playerName
            findViewById<TextView>(R.id.thirdPlaceScore).text = players[2].score.toString()
        }
        if (players.size >= 4) {
            findViewById<TextView>(R.id.name4TextView).text = players[3].playerName
            findViewById<TextView>(R.id.score4TextView).text = players[3].score.toString()
        }
        if (players.size >= 5) {
            findViewById<TextView>(R.id.name5TextView).text = players[4].playerName
            findViewById<TextView>(R.id.score5TextView).text = players[4].score.toString()
        }
        if (players.size >= 6) {
            findViewById<TextView>(R.id.name6TextView).text = players[5].playerName
            findViewById<TextView>(R.id.score6TextView).text = players[5].score.toString()
        }
        if (players.size >= 7) {
            findViewById<TextView>(R.id.name7TextView).text = players[6].playerName
            findViewById<TextView>(R.id.score7TextView).text = players[6].score.toString()
        }
        if (players.size >= 8) {
            findViewById<TextView>(R.id.name8TextView).text = players[7].playerName
            findViewById<TextView>(R.id.score8TextView).text = players[7].score.toString()
        }
        if (players.size >= 9) {
            findViewById<TextView>(R.id.name9TextView).text = players[8].playerName
            findViewById<TextView>(R.id.score9TextView).text = players[8].score.toString()
        }
        if (players.size >= 10) {
            findViewById<TextView>(R.id.name10TextView).text = players[9].playerName
            findViewById<TextView>(R.id.score10TextView).text = players[9].score.toString()
        }
    }
}