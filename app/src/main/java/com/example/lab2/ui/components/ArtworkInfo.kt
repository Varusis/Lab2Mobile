package com.example.lab2.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2.model.Artwork

@Composable
fun ArtworkInfo(artwork: Artwork, modifier: Modifier = Modifier) {
    Surface(
        color = Color(0xFFF3F3F3),
        modifier = modifier.padding(horizontal = 16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(stringResource(artwork.titleRes), fontSize = 22.sp)
            Text("${stringResource(artwork.artistRes)} (${stringResource(artwork.yearRes)})", fontWeight = FontWeight.Bold)
        }
    }
}