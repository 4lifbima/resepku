package com.example.resepku.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [RecipeEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ResepkuDatabase : RoomDatabase() {
    
    abstract fun recipeDao(): RecipeDao
    
    companion object {
        @Volatile
        private var INSTANCE: ResepkuDatabase? = null
        
        fun getDatabase(context: Context): ResepkuDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ResepkuDatabase::class.java,
                    "resepku_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
