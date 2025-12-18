package com.zeyneparslan.hw2.customViews

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import com.zeyneparslan.hw2.R
import com.zeyneparslan.hw2.databinding.RecipeFormBinding

class RecipeView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : LinearLayout(context, attrs) {

    private val binding = RecipeFormBinding.inflate(LayoutInflater.from(context), this, true)

    fun getName(): String {
        return binding.etRecipeName.text.toString()
    }

    fun getDescription(): String {
        return binding.etRecipeDescription.text.toString()
    }

    fun getTime(): Int {
        return binding.etRecipeTime.text.toString().toIntOrNull() ?: 0
    }

    fun isFavorite(): Boolean {
        return binding.cbIsFavorite.isChecked
    }

    fun setName(name: String) {
        binding.etRecipeName.setText(name)
    }

    fun setDescription(description: String) {
        binding.etRecipeDescription.setText(description)
    }

    fun setTime(time: Int) {
        binding.etRecipeTime.setText(time.toString())
    }

    fun setFavorite(isFavorite: Boolean) {
        binding.cbIsFavorite.isChecked = isFavorite
    }
}

