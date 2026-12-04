package com.example.joego.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.Image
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

@Composable
fun CurrentCafe(cafe: Coffee, modifier: Modifier = Modifier) {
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
                // TODO (favourites): add/remove button goes here
                Icon(
                    imageVector = if (cafe.isFavourite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = if (cafe.isFavourite) "Favourite" else "Not favourite"
                )
            }

            Text(cafe.address)
            Text(cafe.hours)
            // TODO: add a description column to Coffee, then show it here
            Text("Description coming soon")
        }

        ImageCarousel()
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
private fun ImageCarousel() {
    // Placeholder pages until we have real cafe photos
    val pagerState = rememberPagerState(pageCount = { 3 })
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
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Image, contentDescription = "Photo ${page + 1} placeholder")
            }
        }
    }
}