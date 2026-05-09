package com.chocolatiers.app

import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.chocolatiers.app.databinding.ActivityShopBinding

class ShopActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_PRODUCT_NAME = "extra_product_name"
        const val EXTRA_PRODUCT_DESC = "extra_product_desc"
        const val EXTRA_PRODUCT_PRICE = "extra_product_price"
    }

    private lateinit var binding: ActivityShopBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShopBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val name = intent.getStringExtra(EXTRA_PRODUCT_NAME) ?: "Product"
        val desc = intent.getStringExtra(EXTRA_PRODUCT_DESC) ?: ""
        val price = intent.getStringExtra(EXTRA_PRODUCT_PRICE) ?: ""

        supportActionBar?.title = name
        binding.tvProductName.text = name
        binding.tvProductDescription.text = desc
        binding.tvProductPrice.text = price

        val emojiMap = mapOf(
            "Truffles" to "🍫",
            "Fudge" to "🍬",
            "Bars" to "🍫",
            "Caramels" to "🍮"
        )
        binding.tvProductEmoji.text = emojiMap[name] ?: "🍫"

        binding.btnAddToCart.setOnClickListener {
            binding.btnAddToCart.text = "✓ Added to Cart"
            binding.btnAddToCart.isEnabled = false
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            onBackPressedDispatcher.onBackPressed()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
