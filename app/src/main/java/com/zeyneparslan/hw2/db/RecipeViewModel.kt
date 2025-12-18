package com.zeyneparslan.hw2.db

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RecipeViewModel(application:Application):AndroidViewModel(application) {
    val readAllData: LiveData<List<Recipe>>
    lateinit var RecipeDAO: RecipeDAO

    init {
        RecipeDAO = RecipeDatabase.getDatabase(application).getDao()
        readAllData = RecipeDAO.getAllRecipes()
    }

    fun addRecipe(Recipe:Recipe){
        viewModelScope.launch(Dispatchers.IO){
            RecipeDAO.insertRecipe(Recipe)
        }
    }
    fun addRecipes(Recipes: List<Recipe>){
        viewModelScope.launch(Dispatchers.IO) {
            Recipes.forEach{
                RecipeDAO.insertRecipe(it)
            }
        }
    }
    fun deleteRecipe(Recipe:Recipe, onResult: (Int)->Unit){
        viewModelScope.launch(Dispatchers.IO){
            val numberOfDeletedRecords= RecipeDAO.deleteRecipe(Recipe)
            withContext(Dispatchers.Main) {
                onResult(numberOfDeletedRecords)
            }
        }
    }

    fun updateRecipe(Recipe:Recipe,onResult: (Int)->Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val numberOfUpdatedRecords = RecipeDAO.updateRecipe(Recipe)
            withContext(Dispatchers.Main) {
                onResult(numberOfUpdatedRecords)
            }
        }
    }



}