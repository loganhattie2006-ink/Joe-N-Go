package com.example.joego.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.joego.Data.Entity.Coffee

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CafeBottomSheet(
    cafe: Coffee,
    onDismiss: () -> Unit,
    onSeeMore: () -> Unit
) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(cafe.shop, style = MaterialTheme.typography.titleLarge)
                    Text("${cafe.reviews} \u2605", style = MaterialTheme.typography.bodyMedium)
                }
                // TODO (favourites): replace with the favourite button later
                Icon(
                    imageVector = if (cafe.isFavourite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = if (cafe.isFavourite) "Favourite" else "Not favourite"
                )
            }
            Text(cafe.address)
            Text(cafe.hours)
            Button(onClick = onSeeMore) {
                Text("See more")
            }
        }
    }
}