package com.chocolatiers.app

import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.chocolatiers.app.databinding.ActivityRecipeBinding

class RecipeActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_RECIPE_TITLE = "extra_recipe_title"
    }

    private lateinit var binding: ActivityRecipeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecipeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val title = intent.getStringExtra(EXTRA_RECIPE_TITLE) ?: "Recipe"
        supportActionBar?.title = title

        if (title == "Chocolate Chip Cookies") {
            loadChocolateChipCookies()
        } else {
            loadChocolateCake()
        }
    }

    private fun loadChocolateChipCookies() {
        binding.tvRecipeTitle.text = "Chocolate Chip Cookies"
        binding.tvRecipeDescription.text =
            "Not typically soft and doughy—but instead thin, crispy deliciously chewy. " +
            "And extremely difficult to eat just one."
        binding.tvEmoji.text = "🍪"
        binding.tvYield.text = "18–20 cookies"
        binding.tvPrepTime.text = "20 minutes"
        binding.tvCookTime.text = "11 minutes"

        val ingredients = listOf(
            Ingredient("7 tbsp", "soy-free margarine"),
            Ingredient("1 tbsp", "extra virgin olive oil"),
            Ingredient("½ cup", "packed brown sugar"),
            Ingredient("¼ cup", "cane sugar"),
            Ingredient("1", "flax egg (1 tbsp ground flax + 3 tbsp water)"),
            Ingredient("1 tsp", "vanilla extract"),
            Ingredient("½ tsp", "baking soda"),
            Ingredient("½ tsp", "salt"),
            Ingredient("1 cup", "oat flour"),
            Ingredient("1 cup", "almond flour"),
            Ingredient("¼ tsp", "cinnamon"),
            Ingredient("½ cup", "dark chocolate chips")
        )
        binding.rvIngredients.layoutManager = LinearLayoutManager(this)
        binding.rvIngredients.adapter = IngredientAdapter(ingredients)

        val directions = listOf(
            "Preheat oven to 350° and line a baking sheet with parchment paper.",
            "Mix together the flax egg and set aside.",
            "With an electric mixer, beat the margarine and oil until fluffy.",
            "Add the sugars and beat for another 1–2 minutes until creamy.",
            "Beat in the flax egg & remaining ingredients.",
            "Fold in the chocolate chips.",
            "Shape balls of dough and place them on the baking sheet.",
            "Bake for about 10–11 minutes, until slightly golden around the edges.",
            "Allow them to cool for 5–10 minutes on the baking sheet, then transfer to a cooling rack for another 10 minutes."
        )
        binding.rvDirections.layoutManager = LinearLayoutManager(this)
        binding.rvDirections.adapter = DirectionAdapter(directions)

        val nutrition = listOf(
            NutritionFact("Serving size", "1 cookie"),
            NutritionFact("Calories", "68"),
            NutritionFact("Fat", "3.5 g"),
            NutritionFact("Sodium", "42 mg"),
            NutritionFact("Carbohydrates", "9 g"),
            NutritionFact("Sugar", "5 g"),
            NutritionFact("Protein", "1 g")
        )
        binding.rvNutrition.layoutManager = LinearLayoutManager(this)
        binding.rvNutrition.adapter = NutritionAdapter(nutrition)
    }

    private fun loadChocolateCake() {
        binding.tvRecipeTitle.text = "Chocolate Cake"
        binding.tvRecipeDescription.text =
            "Gluten-free & vegan cake—but definitely not taste-free."
        binding.tvEmoji.text = "🎂"
        binding.tvYield.text = "8 servings"
        binding.tvPrepTime.text = "30 minutes"
        binding.tvCookTime.text = "35 minutes"

        val ingredients = listOf(
            Ingredient("2 cups", "almond flour"),
            Ingredient("½ cup", "cacao powder"),
            Ingredient("1 tsp", "baking soda"),
            Ingredient("¼ tsp", "salt"),
            Ingredient("3", "flax eggs"),
            Ingredient("¾ cup", "maple syrup"),
            Ingredient("⅓ cup", "coconut oil, melted"),
            Ingredient("1 tsp", "vanilla extract"),
            Ingredient("1 cup", "dark chocolate chips")
        )
        binding.rvIngredients.layoutManager = LinearLayoutManager(this)
        binding.rvIngredients.adapter = IngredientAdapter(ingredients)

        val directions = listOf(
            "Preheat oven to 325° and grease a 9-inch round cake pan.",
            "Whisk together almond flour, cacao, baking soda, and salt.",
            "In a separate bowl, mix flax eggs, maple syrup, coconut oil, and vanilla.",
            "Combine wet and dry ingredients until smooth.",
            "Fold in chocolate chips.",
            "Pour batter into the prepared pan.",
            "Bake for 30–35 minutes until a toothpick comes out clean.",
            "Cool completely before frosting."
        )
        binding.rvDirections.layoutManager = LinearLayoutManager(this)
        binding.rvDirections.adapter = DirectionAdapter(directions)

        val nutrition = listOf(
            NutritionFact("Serving size", "1 slice"),
            NutritionFact("Calories", "320"),
            NutritionFact("Fat", "24 g"),
            NutritionFact("Sodium", "120 mg"),
            NutritionFact("Carbohydrates", "28 g"),
            NutritionFact("Sugar", "18 g"),
            NutritionFact("Protein", "7 g")
        )
        binding.rvNutrition.layoutManager = LinearLayoutManager(this)
        binding.rvNutrition.adapter = NutritionAdapter(nutrition)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            onBackPressedDispatcher.onBackPressed()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
