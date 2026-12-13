package com.example.joego.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.StarHalf
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.joego.Data.Entity.Coffee
import com.example.joego.ui.components.FavouriteButton
import com.example.joego.ui.components.PlaceholderCafeImage
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.OutlinedButton

@Composable
fun CurrentCafe(
    cafe: Coffee,
    onToggleFavourite: () -> Unit,
    onShowOnMap: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(cafe.shop, style = MaterialTheme.typography.headlineMedium)
            Row(verticalAlignment = Alignment.CenterVertically) {
                StarRating(cafe.reviews)
                Text("  ${cafe.reviews}", modifier = Modifier.weight(1f))
                FavouriteButton(
                    isFavourite = cafe.isFavourite,
                    onToggle = onToggleFavourite
                )
            }

            Text(cafe.address)
            Text(cafe.hours)
            OutlinedButton(onClick = onShowOnMap) {
                Icon(Icons.Default.LocationOn, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Show on map")
            }
            Text("Price: ${cafe.prices}")
            Text(cafe.description)
        }

        //  since we only got one picture per cafe for now this doesnt really do much
        // but if we setup coffee to get several pictures, we can build this list from them
        // and the swipeable carousel below will show up automatically.
        val images = listOf(cafe.pictures).filter { it != 0 }
        if (images.size > 1) {
            ImageCarousel(images, cafe.shop)
        } else {
            // 0 = no picture, SafeCafeImage shows the placeholder for it
            CafeImage(images.firstOrNull() ?: 0, cafe.shop)
        }
    }
}

@Composable
private fun StarRating(rating: Float) {
    // Rounds down to the nearest half star
    val halves = (rating * 2).toInt()
    Row {
        for (star in 1..5) {
            Icon(
                imageVector = when {
                    halves >= star * 2 -> Icons.Default.Star
                    halves == star * 2 - 1 -> Icons.AutoMirrored.Filled.StarHalf
                    else -> Icons.Default.StarBorder
                },
                contentDescription = null
            )
        }
    }
}

@Composable
private fun CafeImage(@DrawableRes image: Int, shopName: String) {
    Card(
        modifier = Modifier
            .padding(horizontal = 24.dp)
            .fillMaxWidth()
            .height(260.dp)
    ) {
        PlaceholderCafeImage(
            image = image,
            contentDescription = "Photo of $shopName",
            modifier = Modifier.fillMaxSize()
        )
    }
}

// swipeable photos, only used when a cafe has more than one
@Composable
private fun ImageCarousel(images: List<Int>, shopName: String) {
    val pagerState = rememberPagerState(pageCount = { images.size })
    HorizontalPager(
        state = pagerState,
        contentPadding = PaddingValues(horizontal = 48.dp),
        pageSpacing = 12.dp
    ) { page ->
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
        ) {
            PlaceholderCafeImage(
                image = images[page],
                contentDescription = "Photo ${page + 1} of $shopName",
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}