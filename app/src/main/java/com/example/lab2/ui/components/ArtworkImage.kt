package com.example.lab2.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.lab2.model.Artwork

@Composable
fun ArtworkImage(artwork: Artwork, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.padding(16.dp),
        shadowElevation = 8.dp,
        border = BorderStroke(2.dp, Color.LightGray)
    ) {
        Image(
            painter = painterResource(artwork.imageRes),
            contentDescription = stringResource(artwork.titleRes),
            modifier = Modifier.padding(20.dp)
        )
    }
}