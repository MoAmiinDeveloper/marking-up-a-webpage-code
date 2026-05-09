package com.chocolatiers.app

data class Product(
    val name: String,
    val description: String,
    val emoji: String,
    val price: String
)

data class Recipe(
    val title: String,
    val description: String,
    val prepTime: String,
    val cookTime: String,
    val yield: String
)

data class Ingredient(val amount: String, val name: String)

data class NutritionFact(val label: String, val value: String)
