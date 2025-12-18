package com.zeyneparslan.hw2

import android.app.Dialog
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.ViewModelProvider
import com.zeyneparslan.hw2.adapter.CustomRecyclerViewAdapter
import com.zeyneparslan.hw2.databinding.ActivitySecondBinding
import com.zeyneparslan.hw2.db.Recipe
import com.zeyneparslan.hw2.db.RecipeViewModel

class SecondActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding
    lateinit var adapter: CustomRecyclerViewAdapter
    private lateinit var recipeViewModel: RecipeViewModel
    lateinit var dialog: Dialog
    private var existingRecipe: Recipe? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        recipeViewModel = ViewModelProvider(this)[RecipeViewModel::class.java]

        existingRecipe = intent.getParcelableExtra<Recipe>("recipe")

        if (existingRecipe != null) {
            binding.recipeForm.setName(existingRecipe!!.name)
            binding.recipeForm.setDescription(existingRecipe!!.description)
            binding.recipeForm.setTime(existingRecipe!!.time)
            binding.recipeForm.setFavorite(existingRecipe!!.isFavorite)
        }

        binding.buttonBack.setOnClickListener {
            finish()
        }

        binding.btnDetails.setOnClickListener {
            if (binding.recipeForm.getName().isEmpty()) {
                Toast.makeText(this, R.string.invalid_input, Toast.LENGTH_LONG).show()
            } else if (binding.recipeForm.getDescription().isEmpty()) {
                Toast.makeText(this, R.string.invalid_input, Toast.LENGTH_LONG).show()
            } else if (binding.recipeForm.getTime() == 0) {
                Toast.makeText(this, R.string.invalid_input, Toast.LENGTH_LONG).show()
            } else {
                val res = Intent()
                if (existingRecipe != null) {
                    val updatedRecipe = existingRecipe!!.copy(
                        name = binding.recipeForm.getName(),
                        description = binding.recipeForm.getDescription(),
                        time = binding.recipeForm.getTime(),
                        isFavorite = binding.recipeForm.isFavorite()
                    )
                    res.putExtra("recipe", updatedRecipe)
                } else {
                    val newRecipe = Recipe(
                        name = binding.recipeForm.getName(),
                        description = binding.recipeForm.getDescription(),
                        time = binding.recipeForm.getTime(),
                        isFavorite = binding.recipeForm.isFavorite()
                    )
                    res.putExtra("recipe", newRecipe)
                }
                setResult(RESULT_OK, res)
                finish()
            }
        }
    }



}

