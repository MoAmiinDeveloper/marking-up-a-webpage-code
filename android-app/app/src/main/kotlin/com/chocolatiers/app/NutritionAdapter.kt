package com.chocolatiers.app

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.chocolatiers.app.databinding.ItemNutritionBinding

class NutritionAdapter(private val facts: List<NutritionFact>) :
    RecyclerView.Adapter<NutritionAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemNutritionBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemNutritionBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val fact = facts[position]
        holder.binding.tvLabel.text = fact.label
        holder.binding.tvValue.text = fact.value
    }

    override fun getItemCount() = facts.size
}
