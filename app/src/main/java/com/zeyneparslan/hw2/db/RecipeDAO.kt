package com.zeyneparslan.hw2.db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.zeyneparslan.hw2.util.Constants
import kotlinx.coroutines.flow.Flow

@Dao
interface RecipeDAO {
    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    fun insertRecipe(recipe: Recipe)

    @Update
    fun updateRecipe(recipe: Recipe) : Int

    @Delete
    fun deleteRecipe(recipe: Recipe) : Int

    @Query("SELECT * FROM ${Constants.TABLENAME} ORDER BY id DESC")
    fun getAllRecipes(): LiveData<List<Recipe>>

    @Query("SELECT * FROM ${Constants.TABLENAME} WHERE id =:id")
    fun getRecipeById(id:Int): Recipe

    @Query("SELECT * FROM ${Constants.TABLENAME} WHERE name LIKE :name")
    fun getRecipeByName(name:String): Flow<List<Recipe>>

}