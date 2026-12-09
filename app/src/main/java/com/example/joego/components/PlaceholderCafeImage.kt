package com.example.joego.ui.components

import android.content.Context
import android.graphics.BitmapFactory
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import kotlin.math.max

// Photos are shrunk to roughly this many pixels on their longest side.
// Plenty for a list thumbnail or a cafe page, and keeps big images from using lots of memory.
private const val MAX_IMAGE_SIZE_PX = 1024

/**
 * Shows a cafe photo, or a placeholder if the image can't be loaded
 * using this instead of painterResource(), which crashes the app when the image fails.
 *
 * Only for photos (png/jpg), not vector drawables.
 */
@Composable
fun PlaceholderCafeImage(
    @DrawableRes image: Int,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val context = LocalContext.current
    // Decoded once per image id. null means it failed to load.
    val bitmap = remember(image) {
        runCatching { loadScaledBitmap(context, image) }.getOrNull()
    }

    if (bitmap != null) {
        Image(
            bitmap = bitmap,
            contentDescription = contentDescription,
            contentScale = contentScale,
            modifier = modifier
        )
    } else {
        Box(
            modifier = modifier.background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.LocalCafe,
                contentDescription = "No photo available",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}



// CafeList was crashing after first trying and i couldnt figure out why, Ai was used to diagnose and help solve the image issue
// Reads the image size first, then loads a smaller copy (every 2nd, 4th, 8th... pixel).
// inScaled = false stops Android blowing the image up for high density screens,
// which is what makes a 2400px image huge in memory. Throws if the id doesn't exist.
private fun loadScaledBitmap(context: Context, @DrawableRes id: Int): ImageBitmap? {
    val res = context.resources

    val bounds = BitmapFactory.Options().apply {
        inJustDecodeBounds = true
        inScaled = false
    }
    BitmapFactory.decodeResource(res, id, bounds)
    if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null

    var sampleSize = 1
    while (max(bounds.outWidth, bounds.outHeight) / sampleSize > MAX_IMAGE_SIZE_PX) {
        sampleSize *= 2
    }

    val options = BitmapFactory.Options().apply {
        inScaled = false
        inSampleSize = sampleSize
    }
    return BitmapFactory.decodeResource(res, id, options)?.asImageBitmap()
}