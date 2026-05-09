package com.chocolatiers.app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.chocolatiers.app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        setupProducts()
        setupRecipes()
    }

    private fun setupProducts() {
        val products = listOf(
            Product(
                name = "Truffles",
                description = "Dark, bittersweet chocolate balls of pure dreaminess.",
                emoji = "🍫",
                price = "$18.99"
            ),
            Product(
                name = "Fudge",
                description = "The sweet wonderfulness like your Granny used to make.",
                emoji = "🍬",
                price = "$12.99"
            ),
            Product(
                name = "Bars",
                description = "A chocolate junkie's heavyweight, with a minimum of 80% cacao.",
                emoji = "🍫",
                price = "$8.99"
            ),
            Product(
                name = "Caramels",
                description = "The delicious intersection of sweet and salty.",
                emoji = "🍮",
                price = "$14.99"
            )
        )

        binding.rvProducts.apply {
            layoutManager = GridLayoutManager(this@MainActivity, 2)
            adapter = ProductAdapter(products) { product ->
                val intent = Intent(this@MainActivity, ShopActivity::class.java)
                intent.putExtra(ShopActivity.EXTRA_PRODUCT_NAME, product.name)
                intent.putExtra(ShopActivity.EXTRA_PRODUCT_DESC, product.description)
                intent.putExtra(ShopActivity.EXTRA_PRODUCT_PRICE, product.price)
                startActivity(intent)
            }
        }
    }

    private fun setupRecipes() {
        val recipes = listOf(
            Recipe(
                title = "Chocolate Chip Cookies",
                description = "Use our oversized chips to make thin & crispy cookies.",
                prepTime = "20 min",
                cookTime = "11 min",
                yield = "18–20 cookies"
            ),
            Recipe(
                title = "Chocolate Cake",
                description = "Gluten-free & vegan cake—but definitely not taste-free.",
                prepTime = "30 min",
                cookTime = "35 min",
                yield = "8 servings"
            )
        )

        binding.rvRecipes.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = RecipeAdapter(recipes) { recipe ->
                val intent = Intent(this@MainActivity, RecipeActivity::class.java)
                intent.putExtra(RecipeActivity.EXTRA_RECIPE_TITLE, recipe.title)
                startActivity(intent)
            }
        }
    }
}
