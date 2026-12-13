package com.example.joego.ui.screens

import java.time.format.DateTimeFormatter
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime
import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalFlexBoxApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.joego.Data.Entity.Coffee
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.DoneOutline
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.joego.ui.components.FavouriteButton


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CafeList(
    cafes: List<Coffee>,
    onSeeMore: (Int) -> Unit,
    onFavouriteToggle: (Int) -> Unit
) {
//    var selectedFilter by remember {
//        mutableStateOf("All")
//    }
    var selectedFilter by rememberSaveable {
        mutableStateOf("All")
    }


    val displayedCafes = when (selectedFilter) {

        "Favourite" ->
            cafes.filter { it.isFavourite }

        "Rating" ->
            cafes.sortedByDescending { it.reviews }

//        "Open" ->
//            cafes.filter { isCafeOpen(it.hours) }
        "Open" ->
            cafes.filter {
                println("Checking: ${it.shop} | ${it.hours}")
                isCafeOpen(it.hours)
            }

        else ->
            cafes
    }


    LazyColumn {
        item {
//            Filter(
//                onFilterSelected = { filter ->
//                    selectedFilter = filter
//                }
//            )
            Filter(
                selectedFilter = selectedFilter,
                onFilterSelected = { filter ->
                    selectedFilter = filter
                }
            )

        }

        items(displayedCafes) { cafe ->
            CafeCard(
                cafe = cafe,
                onClick = {
                    onSeeMore(cafe.id)
                },
                onFavouriteToggle = onFavouriteToggle
            )
        }
    }
}

// Code Reference: https://medium.com/@rowaido.game/mastering-layout-basics-in-jetpack-compose-8f85853855e3
@Composable
fun CafeCard(
    cafe: Coffee,
    onClick: (Int) -> Unit,
    onFavouriteToggle: (Int) -> Unit
) {
    Card (
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary, // Background color
            contentColor = MaterialTheme.colorScheme.onPrimary // Text/icon color
        ),
        modifier = Modifier
            .padding(16.dp)
            .size(width = 400.dp, height = 150.dp)
            .clickable {
                onClick(cafe.id)
            },

    ) {

        // Heart icon
        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier
                .fillMaxSize() // box fills entire space
                .padding(16.dp)
        ) {
            FavouriteButton(
                isFavourite = cafe.isFavourite,
                onToggle = {
                    onFavouriteToggle(cafe.id)
                },
                modifier = Modifier.align(Alignment.BottomEnd)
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

// Composable credit: https://developer.android.com/develop/ui/compose/components/button-group
@OptIn(ExperimentalFlexBoxApi::class)
@Composable
fun Filter(
    selectedFilter: String,
    onFilterSelected: (String) -> Unit
) {
    val options = listOf("All", "Favourite", "Rating", "Open")

    val unCheckedIcons =
        listOf(
            Icons.Default.DoneOutline,
            Icons.Default.FavoriteBorder,
            Icons.Default.StarBorder,
            Icons.Default.HourglassEmpty

        )
    val checkedIcons =
        listOf(
            Icons.Default.Done,
            Icons.Default.Favorite,
            Icons.Default.Star,
            Icons.Default.HourglassFull

        )

    FlowRow(
        modifier = Modifier
            .padding(horizontal = 8.dp)
            .fillMaxWidth(),
    ) {
        options.forEachIndexed { index, label ->
            ToggleButton(
                checked = selectedFilter == label,
                        onCheckedChange = {
                            onFilterSelected(label)
                        },
                modifier = Modifier.semantics { role = Role.RadioButton },
            ) {
                Icon(
                    imageVector =
                        if (selectedFilter == label)

                        checkedIcons[index]
                        else
                            unCheckedIcons[index],
                    contentDescription = label
                )
                if (selectedFilter != label) {
                Spacer(Modifier.size(ToggleButtonDefaults.IconSpacing))
                    Text(label)
                }
            }
        }
    }
}

// Helper function to check if the cafe is open
// Code Credit: Function was refined with MS Copilot
fun isCafeOpen(hours: String): Boolean {
    val currentDay = LocalDate.now().dayOfWeek
    val currentTime = LocalTime.now()

    // Handle simple format:
    // "7:00-18:00"
    if (!hours.contains(" ")) {
        return try {

            val times = hours.split("-")

            val openTime =
                LocalTime.parse(
                    times[0].trim().padStart(5, '0')
                )

            val closeTime =
                LocalTime.parse(
                    times[1].trim().padStart(5, '0')
                )

            currentTime >= openTime &&
                    currentTime <= closeTime

        } catch (e: Exception) {
            false
        }
    }

    // Handle schedules separated by semicolons
    for (schedule in hours.split(";")) {

        val trimmed = schedule.trim()

        val firstSpace = trimmed.indexOf(' ')

        if (firstSpace == -1) continue

        val dayPart =
            trimmed.substring(0, firstSpace)

        val timePart =
            trimmed.substring(firstSpace + 1)

        val currentMatches = isCurrentDay(
            currentDay,
            dayPart
        )

        if (!currentMatches) {
            continue
        }

        try {

            val times = timePart.split("-")

            val openTime =
                LocalTime.parse(
                    times[0].trim().padStart(5, '0')
                )

            val closeTime =
                LocalTime.parse(
                    times[1].trim().padStart(5, '0')
                )

            if (
                currentTime >= openTime &&
                currentTime <= closeTime
            ) {
                println("Hours = $hours")

                println("OPEN")

                return true
            }

        } catch (e: Exception) {
            // Invalid schedule format
        }
    }

    return false
}

// helper function to find current day
fun isCurrentDay(
    currentDay: DayOfWeek,
    dayRange: String
): Boolean {

    val dayMap = mapOf(
        "Mon" to DayOfWeek.MONDAY,
        "Tue" to DayOfWeek.TUESDAY,
        "Wed" to DayOfWeek.WEDNESDAY,
        "Thu" to DayOfWeek.THURSDAY,
        "Fri" to DayOfWeek.FRIDAY,
        "Sat" to DayOfWeek.SATURDAY,
        "Sun" to DayOfWeek.SUNDAY
    )

    // Single day
    if (!dayRange.contains("-")) {

        return dayMap[dayRange] == currentDay
    }

    // Day range
    val parts = dayRange.split("-")

    val startDay = dayMap[parts[0]]
    val endDay = dayMap[parts[1]]

    if (startDay == null || endDay == null) {
        return false
    }

    return currentDay.value in
            startDay.value..endDay.value
}

