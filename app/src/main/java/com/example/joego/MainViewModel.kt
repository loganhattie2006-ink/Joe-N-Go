package com.example.joego

import android.Manifest
import android.annotation.SuppressLint
import android.app.Application
import android.content.pm.PackageManager
import android.location.Location
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import androidx.lifecycle.AndroidViewModel
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.lifecycle.viewModelScope
import com.example.joego.Data.Dao.CoffeeDao
import com.example.joego.Data.Entity.Coffee
import kotlinx.coroutines.launch
import com.example.joego.Data.Dao.listshop
import kotlinx.coroutines.flow.update

data class UserLocation(val latitude: Double, val longitude: Double)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val fusedLocationClient =
        LocationServices.getFusedLocationProviderClient(application)

    private val _userLocation = MutableStateFlow<UserLocation?>(null)
    val userLocation: StateFlow<UserLocation?> = _userLocation.asStateFlow()

    private val _locationPermissionGranted = MutableStateFlow(checkPermission())
    val locationPermissionGranted: StateFlow<Boolean> = _locationPermissionGranted.asStateFlow()

    private val _coffeeShops = MutableStateFlow<List<Coffee>>(emptyList())
    val coffeeShops: StateFlow<List<Coffee>> = _coffeeShops.asStateFlow()

    // kept so the ViewModel can save favourite changes later
    private var coffeeDao: CoffeeDao? = null

    fun loadCoffeeShops(dao: CoffeeDao) {
        coffeeDao = dao
        viewModelScope.launch {
            if (dao.getAll().isEmpty()) {
                dao.insertAll(listshop) // seed only the first time
            }
            _coffeeShops.value = dao.getAll()
        }
    }

    fun toggleFavourite(cafeId: Int) {
        val dao = coffeeDao ?: return
        val cafe = _coffeeShops.value.find { it.id == cafeId } ?: return
        val newValue = !cafe.isFavourite

        viewModelScope.launch {
            dao.setFavourite(cafeId, newValue)
            _coffeeShops.update { list ->
                list.map { if (it.id == cafeId) it.copy(isFavourite = newValue) else it }
            }
        }
    }

    private val _cafeToShowOnMap = MutableStateFlow<Int?>(null)
    val cafeToShowOnMap: StateFlow<Int?> = _cafeToShowOnMap.asStateFlow()

    fun showCafeOnMap(cafeId: Int) {
        _cafeToShowOnMap.value = cafeId
    }

    fun clearCafeToShowOnMap() {
        _cafeToShowOnMap.value = null
    }

    private fun checkPermission(): Boolean {
        val context = getApplication<Application>()
        return ContextCompat.checkSelfPermission(
            context, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(
                    context, Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED
    }

    fun onPermissionResult(granted: Boolean) {
        _locationPermissionGranted.value = granted
        if (granted) fetchLocation()
    }

    @SuppressLint("MissingPermission")
    fun fetchLocation() {
        if (!checkPermission()) return

        fusedLocationClient// get ths user device location current
            .getCurrentLocation(Priority.PRIORITY_BALANCED_POWER_ACCURACY, null)
            .addOnSuccessListener { location ->
                if (location != null) {//checks if the location is null
                    _userLocation.value = UserLocation(location.latitude, location.longitude)
                } else {
                    fusedLocationClient.lastLocation.addOnSuccessListener { last ->
                        last?.let {
                            _userLocation.value = UserLocation(it.latitude, it.longitude)
                        }
                    }
                }
            }
            .addOnFailureListener {
            }
    }

    // storing current location
    var location by mutableStateOf<Location?>(null)
        private set // other classes can read but can't modify it

    @SuppressLint("MissingPermission") // silence warning
    fun refreshLocation() {
        fusedLocationClient// this gets the gps from the device
            .getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
            .addOnSuccessListener { result ->
                location = result
                val lat = location?.latitude;
                val long = location?.longitude;

                // sending lat and long to functionNameGoesHere()
                // functionNameGoesHere("$lat,$long")

                val latlng = "lat: ${location?.latitude}, lng: ${location?.longitude}"
                Log.i("MainViewModel", "Phone is location at $latlng.")
            }
    }
}