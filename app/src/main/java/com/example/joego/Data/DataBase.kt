package com.example.joego.Data

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.example.joego.Data.Dao.CoffeeDao
import com.example.joego.Data.Entity.Coffee

@Database(entities = [Coffee::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun CoffeeDao(): CoffeeDao
}