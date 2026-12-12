package com.example.joego.ui.screens

import android.R.attr.direction
import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.indication
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalFlexBoxApi
import androidx.compose.foundation.layout.FlexBox
import androidx.compose.foundation.layout.FlexDirection
import androidx.compose.foundation.layout.FlexWrap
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
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.HourglassFull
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
import androidx.compose.runtime.mutableStateOf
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
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.ButtonGroup
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import com.example.joego.ui.components.FavouriteButton


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CafeList(
    onSeeMore: (Int) -> Unit
) {

    var showFilters by remember {
        mutableStateOf(false)
    }

    var favoriteFilterEnabled by remember {
        mutableStateOf(false)
    }

    val displayedCafes =
        if (favoriteFilterEnabled) {
            listshop.filter { it.isFavourite }
        } else {
            listshop
        }

    LazyColumn {

        item {

            // --------------------------------------------------
            ButtonGroupSample()

            FilterButton(
                onClick = {
                    showFilters = !showFilters
                }
            )

            if (showFilters) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {

                    OutlinedButton(
                        onClick = {
                            favoriteFilterEnabled =
                                !favoriteFilterEnabled
                        }
                    ) {
                        Text(
                            if (favoriteFilterEnabled)
                                "Favorites" // CHANGE SO THE BUTTON SHOWS ITS PRESSED
                            else
                                "Favorites"
                        )
                    }

                    OutlinedButton(
                        onClick = {
                            // Open filter later
                        }
                    ) {
                        Text("Open")
                    }

                    OutlinedButton(
                        onClick = {
                            // Rating filter later
                        }
                    ) {
                        Text("Rating")
                    }
                }
            }
        }

        // for loop dispaying cafes
        items(displayedCafes) { cafe ->

            CafeCard(
                cafe = cafe,
//                onClick = onSeeMore
                onClick = {
                    onSeeMore(cafe.id)
                }

            )
        }
    }
}

// Filter Button
@Composable
fun FilterButton(
    onClick: () -> Unit = {}
) {
    OutlinedButton(
        onClick = { onClick() }
    ) {
        Text("Filter")
    }
}

// Code Reference: https://medium.com/@rowaido.game/mastering-layout-basics-in-jetpack-compose-8f85853855e3
@Composable
fun CafeCard(
    cafe: Coffee,
    onClick: (Int) -> Unit
) {
    Card (
        modifier = Modifier
            .padding(16.dp)
            .size(width = 400.dp, height = 150.dp)
            .clickable {
                onClick(cafe.id)
            }
    ) {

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
@Composable
fun ButtonGroup(
    onFilterSelected: (String) -> Unit
) {

    val options = listOf("Favorite", "Open", "Rating")

    var selectedIndex by remember {
        mutableIntStateOf(0)
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {

        options.forEachIndexed { index, label ->

            OutlinedButton(
                onClick = {
                    selectedIndex = index
                    onFilterSelected(label)
                }
            ) {
                Text(label)
            }
        }
    }
}

@Composable
fun ButtonGroupSample() {
    val numButtons = 10
    ButtonGroup(
        overflowIndicator = { menuState ->
            ButtonGroupDefaults.OverflowIndicator(menuState = menuState)
        }
    ) {
        for (i in 0 until numButtons) {
            clickableItem(onClick = {}, label = "$i")
        }
    }
}

@OptIn(ExperimentalFlexBoxApi::class)
@Composable
fun Filter() {
    val options = listOf("Favourite", "Rating", "Open")
    val unCheckedIcons =
        listOf(
            Icons.Default.FavoriteBorder,
            Icons.Default.StarBorder,
            Icons.Default.HourglassEmpty

        )
    val checkedIcons =
        listOf(
            Icons.Default.Favorite,
            Icons.Default.Star,
            Icons.Default.HourglassFull

        )
    var selectedIndex by remember { mutableIntStateOf(0) }

    FlowRow(
        modifier = Modifier.padding(horizontal = 8.dp).fillMaxWidth(),
//        config = {
//            direction(FlexDirection.Row)
//            wrap(FlexWrap.Wrap)
//            columnGap(ButtonGroupDefaults.ConnectedSpaceBetween)
//            rowGap(2.dp)
//        },
    ) {
        options.forEachIndexed { index, label ->
            ToggleButton(
                checked = selectedIndex == index,
                onCheckedChange = { selectedIndex = index },
//                shapes =
//                    when (index) {
//                        0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
//                        options.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
//                        else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
//                    },
                modifier = Modifier.semantics { role = Role.RadioButton },
            ) {
                Icon(
                    painter =
                        rememberVectorPainter(
                            if (selectedIndex == index) checkedIcons[index] else unCheckedIcons[index]
                        ),
                    contentDescription = null,
                )
                Spacer(Modifier.size(ToggleButtonDefaults.IconSpacing))
                Text(label)
            }
        }
    }
}
