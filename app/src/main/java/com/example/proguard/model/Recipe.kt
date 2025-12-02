package com.example.proguard.model

data class Ingredient(val name: String, val quantity: String, val isSecret: Boolean = false)

data class Recipe(val id: String, val name: String, val ingredients: List<Ingredient>)
