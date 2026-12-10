package com.example.joego.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.joego.Data.Entity.Coffee

/**
 * Search box for the top of the map. Typing shows up to 5 cafes whose name contains the text,
 * picking one (or pressing the keyboard's search key, which picks the first) calls onCafeSelected.
 */
@Composable
fun CafeSearchBar(
    cafes: List<Coffee>,
    onCafeSelected: (Coffee) -> Unit,
    modifier: Modifier = Modifier
) {
    var query by rememberSaveable { mutableStateOf("") }
    var hasFocus by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current

    val matches = remember(query, cafes) {
        if (query.isBlank()) {
            emptyList()
        } else {
            cafes.filter { it.shop.contains(query.trim(), ignoreCase = true) }.take(5)
        }
    }

    fun select(cafe: Coffee) {
        query = ""
        focusManager.clearFocus() // also closes the keyboard
        onCafeSelected(cafe)
    }

    Column(modifier = modifier) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier
                .fillMaxWidth()
                .onFocusChanged { hasFocus = it.isFocused },
            placeholder = { Text("Search cafes") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { query = "" }) {
                        Icon(Icons.Default.Close, contentDescription = "Clear search")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(28.dp),
            // solid background so the box is readable on top of the map
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface
            ),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(
                onSearch = { matches.firstOrNull()?.let { select(it) } }
            )
        )

        if (hasFocus && query.isNotBlank()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                if (matches.isEmpty()) {
                    Text("No cafes found", modifier = Modifier.padding(16.dp))
                } else {
                    matches.forEach { cafe ->
                        Text(
                            text = cafe.shop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { select(cafe) }
                                .padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}