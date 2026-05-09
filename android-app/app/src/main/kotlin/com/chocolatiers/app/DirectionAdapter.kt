package com.chocolatiers.app

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.chocolatiers.app.databinding.ItemDirectionBinding

class DirectionAdapter(private val directions: List<String>) :
    RecyclerView.Adapter<DirectionAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemDirectionBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemDirectionBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.tvStep.text = "${position + 1}"
        holder.binding.tvDirection.text = directions[position]
    }

    override fun getItemCount() = directions.size
}
