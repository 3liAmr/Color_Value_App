package com.example.color_value_app

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [color::class], version = 1)
abstract class ColorDatabase : RoomDatabase() {

    abstract fun colorDao(): colorDao

    companion object {

        @Volatile
        private var INSTANCE: ColorDatabase? = null

        fun getDatabase(context: Context): ColorDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ColorDatabase::class.java,
                    "color_db"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}