package com.example.ucrtb.ui.games

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ucrtb.databinding.ItemGameBinding
import com.example.ucrtb.data.model.Game
import com.example.ucrtb.R

class GameListAdapter(
    private val games: List<Game>,
    private val onItemClick: (Game) -> Unit
) : RecyclerView.Adapter<GameListAdapter.GameViewHolder>() {

    inner class GameViewHolder(
        private val binding: ItemGameBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(game: Game) {
            binding.gameNameTextView.text = game.name
            binding.gameDescriptionTextView.text = game.description
            binding.gameIconImageView.setImageResource(game.iconResId)

            // Выделяем карточку QR-кода голубым цветом (уже голубая по умолчанию)
            if (game.isQrButton) {
                binding.gameCardLayout.background.setTint(
                    binding.root.context.getColor(R.color.blue_light)
                )
            }

            binding.root.setOnClickListener {
                onItemClick(game)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val binding = ItemGameBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return GameViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        holder.bind(games[position])
    }

    override fun getItemCount(): Int = games.size
}