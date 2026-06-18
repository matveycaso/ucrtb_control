package com.example.ucrtb.data.model

data class Game(
    val id: String,
    val name: String,
    val description: String,
    val iconResId: Int,
    val isQrButton: Boolean = false,
    val isGameControl: Boolean = false  // Новый флаг для игр с управлением
)