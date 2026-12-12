package com.example.joego

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.example.joego.Data.AppDatabase
import com.example.joego.ui.screens.Navigation
import com.example.joego.ui.theme.JoeGoTheme

class MainActivity : ComponentActivity() {

    // Built once for the whole Activity, instead of on every recomposition
    private val db by lazy {
        Room.databaseBuilder<AppDatabase>(applicationContext, "Coffee")
            .setDriver(AndroidSQLiteDriver())
            .fallbackToDestructiveMigration(dropAllTables = true)
            .build()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JoeGoTheme {
                val viewModel: MainViewModel = viewModel()
                val coffeeShops by viewModel.coffeeShops.collectAsStateWithLifecycle()

                LaunchedEffect(Unit) {
                    viewModel.loadCoffeeShops(db.CoffeeDao())
                }

//                Navigation(coffeeShops = coffeeShops)
                Navigation(
                    coffeeShops = coffeeShops,
                    onFavouriteToggle = viewModel::toggleFavourite
                )

            }
        }
    }
}