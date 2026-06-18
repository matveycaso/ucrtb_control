package com.example.ucrtb.ui.leaderboard

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ucrtb.R
import com.example.ucrtb.data.model.LeaderboardEntry
import com.example.ucrtb.databinding.ItemLeaderboardBinding

class LeaderboardAdapter(
    private val leaderboard: List<LeaderboardEntry>,
    private val startingRank: Int = 4
) : RecyclerView.Adapter<LeaderboardAdapter.ViewHolder>() {

    inner class ViewHolder(
        private val binding: ItemLeaderboardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(entry: LeaderboardEntry, position: Int) {
            val actualRank = startingRank + position
            binding.rankTextView.text = actualRank.toString()
            binding.playerNameTextView.text = entry.playerName
            binding.scoreTextView.text = entry.score.toString()

            // Подсветка топ-10
            if (actualRank <= 10) {
                binding.rankTextView.setTextColor(
                    binding.root.context.getColor(R.color.blue_primary)
                )
            } else {
                binding.rankTextView.setTextColor(
                    binding.root.context.getColor(R.color.black)
                )
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemLeaderboardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(leaderboard[position], position)
    }

    override fun getItemCount(): Int = leaderboard.size
}