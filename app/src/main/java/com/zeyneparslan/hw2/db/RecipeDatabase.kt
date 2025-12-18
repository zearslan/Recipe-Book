package com.zeyneparslan.hw2.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.zeyneparslan.hw2.util.Constants


@Database(entities = [Recipe::class], version = 1)
abstract class RecipeDatabase: RoomDatabase() {

    abstract fun getDao(): RecipeDAO

    companion object {
        @Volatile
        private var INSTANCE: RecipeDatabase? = null

        fun getDatabase(context: Context): RecipeDatabase {
            val tempInstance = INSTANCE
            if (tempInstance != null) {
                return tempInstance
            }

            synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RecipeDatabase::class.java, Constants.DATABASENAME
                ).build()
                INSTANCE = instance
                return instance
            }
        }
    }
}