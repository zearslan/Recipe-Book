package com.zeyneparslan.hw2.db

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.zeyneparslan.hw2.util.Constants
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "${Constants.TABLENAME}")
data class Recipe(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val description: String,
    val time: Int,
    val isFavorite: Boolean
) :Parcelable {

    companion object {
        fun prepareData(): ArrayList<Recipe> {
            val list = ArrayList<Recipe>()

            list.add(
                Recipe(
                    name = "Slow-Simmer Chicken Stew",
                    description = "A hearty chicken stew that needs time to simmer so all the flavors fully develop.",
                    time = 60,
                    isFavorite = false
                )
            )

            list.add(
                Recipe(
                    name = "Quick Pasta Alfredo",
                    description = "A creamy pasta dish that comes together fast but still tastes rich and satisfying.",
                    time = 40,
                    isFavorite = false
                )
            )

            list.add(
                Recipe(
                    name = "Speedy Avocado Toast",
                    description = "A simple and fresh snack you can prepare in just a few minutes.",
                    time = 20,
                    isFavorite = true
                )
            )
            return list
        }
    }
}