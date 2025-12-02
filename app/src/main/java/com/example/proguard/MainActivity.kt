package com.example.proguard

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.proguard.model.Ingredient
import com.example.proguard.model.Recipe

class MainActivity : AppCompatActivity() {
    private val recipes = mutableListOf<Recipe>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Simulation of adding a sensitive recipe
        val secretIngredient = Ingredient("Secret Sauce", "100ml", isSecret = true)
        val normalIngredient = Ingredient("Pasta", "500g", isSecret = false)
        
        val recipe = Recipe(
            id = "rec_001",
            name = "Grandma's Secret Pasta",
            ingredients = listOf(normalIngredient, secretIngredient)
        )

        addRecipe(recipe)
        
        // This log should be stripped by ProGuard rules
        Log.d("MainActivity", "Recipe added: ${recipe.name}")
    }

    private fun addRecipe(recipe: Recipe) {
        recipes.add(recipe)
        // In a real app, we would save this to a database or display it
    }
}
