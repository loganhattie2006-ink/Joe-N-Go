package com.example.joego.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mapbox.geojson.Point
import com.mapbox.maps.MapboxExperimental
import com.mapbox.maps.extension.compose.MapEffect
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.maps.plugin.PuckBearing
import com.mapbox.maps.plugin.locationcomponent.createDefault2DPuck
import com.mapbox.maps.plugin.locationcomponent.location
import com.mapbox.maps.plugin.viewport.data.FollowPuckViewportStateBearing
import com.mapbox.maps.plugin.viewport.data.FollowPuckViewportStateOptions
import androidx.compose.ui.res.painterResource
import com.example.joego.R
import com.mapbox.maps.extension.style.layers.properties.generated.IconAnchor
import com.example.joego.Data.Entity.Coffee
import com.example.joego.ui.components.CafeBottomSheet
import com.example.joego.ui.components.CafeSearchBar
import com.mapbox.maps.dsl.cameraOptions
import com.mapbox.maps.plugin.animation.MapAnimationOptions
import com.mapbox.maps.extension.compose.annotation.generated.PointAnnotation
import com.mapbox.maps.extension.compose.annotation.rememberIconImage

@OptIn(MapboxExperimental::class)
@Composable
fun MapScreen(
    modifier: Modifier = Modifier,
    coffeeShops: List<Coffee> = emptyList(),
    onSeeMore: (Int) -> Unit = {},
    onToggleFavourite: (Int) -> Unit = {},
    cafeToShow: Int? = null,
    onCafeShown: () -> Unit = {}
) {
    // id of the tapped cafe, null when the bottom sheet is closed
    var selectedCafeId by rememberSaveable { mutableStateOf<Int?>(null) }

    val mapViewportState = rememberMapViewportState {
        setCameraOptions {
            center(Point.fromLngLat(-63.5752, 44.6488)) // HRM fallback until location arrives
            zoom(10.5)
            pitch(0.0)
            bearing(0.0)
        }
    }

    // Flies the camera to the user's puck and zooms in keeps north up
    fun recenter() {
        mapViewportState.transitionToFollowPuckState(
            followPuckViewportStateOptions = FollowPuckViewportStateOptions.Builder()
                .zoom(14.0)
                .pitch(0.0)
                .bearing(FollowPuckViewportStateBearing.Constant(0.0))
                .build()
        )
    }

    Box(modifier = modifier.fillMaxSize()) {
        MapboxMap(
            modifier = Modifier.fillMaxSize(),
            mapViewportState = mapViewportState
        ) {
            MapEffect(Unit) { mapView -> // this for the marker
                mapView.location.updateSettings {
                    locationPuck = createDefault2DPuck(withBearing = true)// set the marker on the map
                    enabled = true// to turn the marker off
                    puckBearing = PuckBearing.COURSE// tells the arrow to move
                    puckBearingEnabled = true// add the move marker
                }
                if (cafeToShow == null) recenter() // zoom to the user on launch
            }
            MapEffect(cafeToShow) { _ ->
                val cafe = coffeeShops.find { it.id == cafeToShow } ?: return@MapEffect
                mapViewportState.flyTo(
                    cameraOptions {
                        center(Point.fromLngLat(cafe.long.toDouble(), cafe.lat.toDouble()))
                        zoom(15.0)
                    },
                    MapAnimationOptions.mapAnimationOptions { duration(1500) }
                )
                selectedCafeId = cafe.id // opens the bottom sheet
                onCafeShown() // clears the request so it only happens once
            }
            val markerIcon = rememberIconImage(
                key = "coffee_marker",
                painter = painterResource(R.drawable.coffee_marker)
            )
            val favouriteMarkerIcon = rememberIconImage(
                key = "favourite_coffee_marker",
                painter = painterResource(R.drawable.favourite_coffee_marker)
            )
            coffeeShops.forEach { shop ->
                PointAnnotation(
                    point = Point.fromLngLat(shop.long.toDouble(), shop.lat.toDouble())
                ) {
                    iconImage = if (shop.isFavourite) favouriteMarkerIcon else markerIcon
                    iconSize = 1.0 // tweak if the pins look too small or too big
                    iconAnchor = IconAnchor.BOTTOM // pin tip sits on the cafe's location
                    interactionsState.onClicked {
                        selectedCafeId = shop.id
                        true // tap handled
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = { recenter() },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Default.MyLocation, contentDescription = "Recenter on my location")
        }

        CafeSearchBar(
            cafes = coffeeShops,
            onCafeSelected = { cafe ->
                selectedCafeId = cafe.id // opens the bottom sheet
                mapViewportState.flyTo(
                    cameraOptions {
                        center(Point.fromLngLat(cafe.long.toDouble(), cafe.lat.toDouble()))
                        zoom(15.0)
                    },
                    MapAnimationOptions.mapAnimationOptions { duration(1500) }
                )
            },
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        )
    }

    coffeeShops.find { it.id == selectedCafeId }?.let { cafe ->
        CafeBottomSheet(
            cafe = cafe,
            onDismiss = { selectedCafeId = null },
            onToggleFavourite = { onToggleFavourite(cafe.id) },
            onSeeMore = {
                selectedCafeId = null
                onSeeMore(cafe.id)
            }
        )
    }
}