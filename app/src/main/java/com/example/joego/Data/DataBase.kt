package com.example.joego.Data

import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.example.joego.Data.Dao.CoffeeDao
import com.example.joego.Data.Entity.Coffee

@Database(entities = [Coffee::class], version = 2)// this help knofie read the sqlLite
abstract class AppDatabase : RoomDatabase() {
    abstract fun CoffeeDao(): CoffeeDao
}


