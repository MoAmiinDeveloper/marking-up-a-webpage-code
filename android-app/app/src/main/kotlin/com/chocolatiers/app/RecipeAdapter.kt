package com.chocolatiers.app

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.chocolatiers.app.databinding.ItemRecipeBinding

class RecipeAdapter(
    private val recipes: List<Recipe>,
    private val onClick: (Recipe) -> Unit
) : RecyclerView.Adapter<RecipeAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemRecipeBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRecipeBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val recipe = recipes[position]
        with(holder.binding) {
            tvTitle.text = recipe.title
            tvDescription.text = recipe.description
            tvPrepTime.text = "Prep: ${recipe.prepTime}"
            tvCookTime.text = "Cook: ${recipe.cookTime}"
            tvYield.text = "Yield: ${recipe.yield}"
            root.setOnClickListener { onClick(recipe) }
        }
    }

    override fun getItemCount() = recipes.size
}
