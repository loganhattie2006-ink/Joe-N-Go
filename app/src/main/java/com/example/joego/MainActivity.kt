package com.example.joego

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.example.joego.Data.AppDatabase
import com.example.joego.Data.Dao.listshop
import com.example.joego.Data.Entity.Coffee
import com.example.joego.ui.screens.Navigation
import com.example.joego.ui.theme.JoeGoTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JoeGoTheme {

                val db =  Room.databaseBuilder<AppDatabase>(applicationContext, "Coffee")// this prepres the database for the connect for later
                        .setDriver(AndroidSQLiteDriver())
                        .build()
                val coffeeDao = db.CoffeeDao()
                    var coffeeShops by remember { mutableStateOf<List<Coffee>>(emptyList()) }//this is a varbel so you can call the database
                LaunchedEffect(Unit) {
                    if (coffeeDao.getAll().isEmpty()) {
                        coffeeDao.insertAll(listshop) // adds the data to the table
                    }
                    coffeeShops = coffeeDao.getAll()
                }
                    Navigation()
                }


//                val viewModel: MainViewModel = viewModel()
//                val userLocation by viewModel.userLocation.collectAsStateWithLifecycle()
//
//                val permissionLauncher = rememberLauncherForActivityResult(
//                    ActivityResultContracts.RequestMultiplePermissions()) { results ->
//                    viewModel.onPermissionResult(results.values.any { it })
//                }
//                LaunchedEffect(Unit) {
//                    if (viewModel.locationPermissionGranted.value) {viewModel.fetchLocation()
//                    } else {
//                        permissionLauncher.launch(
//                            arrayOf(
//                                Manifest.permission.ACCESS_FINE_LOCATION,
//                                Manifest.permission.ACCESS_COARSE_LOCATION
//                            )
//                        )
//                    }
//                }
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    MapScreen(modifier = Modifier.padding(innerPadding)) // just set to open map for testing, change later
//                }
            }
        }
    }
