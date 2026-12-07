package com.example.joego.ui.screens

import android.R.attr.direction
import androidx.compose.ui.semantics.Role
import android.widget.ToggleButton
import androidx.compose.foundation.Image
import androidx.compose.foundation.indication
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AccessTimeFilled
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.joego.Data.Dao.CoffeeDao
import com.example.joego.Data.Dao.listshop
import com.example.joego.Data.Entity.Coffee


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CafeList() {
    LazyColumn {
        item {
            FilterButton()
        }

        // For loop looping through all cafe shops
        items(listshop) { cafe ->
            CafeCard(cafe)
        }
    }
}

// Filter Button
@Composable
fun FilterButton(onClick: () -> Unit = {}) {
    OutlinedButton(onClick = { onClick() }) {
        Text("Filter")
    }
}

// Code Reference: https://medium.com/@rowaido.game/mastering-layout-basics-in-jetpack-compose-8f85853855e3
@Composable
fun CafeCard(cafe: Coffee) {
    Card (
        modifier = Modifier
            .padding(16.dp)
            .size(width = 400.dp, height = 150.dp)
    ) {
        // -------- Cafe Name
        // |  pic | Stars (star icon)
        // |      | Address
        // -------- Time

        // Heart icon
        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier
                .fillMaxSize() // box fills entire space
                .padding(16.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .align(Alignment.TopEnd)
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
            ) {
                Image(
                    painter = painterResource(cafe.pictures),
                    contentDescription = "cafe.shop",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(80.dp)
//                        .clip(CircleShape)
                )
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = cafe.shop,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text(cafe.address)

                    Text("${cafe.reviews}")

                    Text(cafe.hours)
                }
            }
        }
    }
}

// Code Credit: https://developer.android.com/develop/ui/compose/components/button-group
//@Composable
//fun SingleSelectConnectedButtonGroupSample() {
//    val options = listOf("Favorite", "Open", "Rating")
//    val unCheckedIcons =
//        listOf(
//            Icons.Default.FavoriteBorder,
//            Icons.Default.AccessTime,
//            Icons.Default.StarBorder
//        )
//    val checkedIcons =
//        listOf(
//            Icons.Default.Favorite,
//            Icons.Default.AccessTimeFilled,
//            Icons.Default.Star
//        )
//    var selectedIndex by remember { mutableIntStateOf(0) }
//
//    FlexBox(
//        modifier = Modifier.padding(horizontal = 8.dp).fillMaxWidth(),
//        config = {
//            direction(FlexDirection.Row)
//            wrap(FlexWrap.Wrap)
//            columnGap(ButtonGroupDefaults.ConnectedSpaceBetween)
//            rowGap(2.dp)
//        },
//    ) {
//        options.forEachIndexed { index, label ->
//            ToggleButton(
//                checked = selectedIndex == index,
//                onCheckedChange = { selectedIndex = index },
//                shapes =
//                    when (index) {
//                        0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
//                        options.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
//                        else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
//                    },
//                modifier = Modifier.semantics { role = Role.RadioButton },
//            ) {
//                Icon(
//                    imageVector =
//                        if (selectedIndex == index)
//                            checkedIcons[index]
//                        else
//                            uncheckedIcons[index],
//                    contentDescription = null
//                )
//                Spacer(size(ToggleButtonDefaults.IconSpacing))
//                Text(label)
//            }
//        }
//    }
//}