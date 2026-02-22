package com.example.lab2.ui

import com.example.lab2.model.Artwork

data class ArtSpaceUiState(
    val currentArtwork: Artwork,
    val currentIndex: Int = 0,
    val isNextEnabled: Boolean = true,
    val isPreviousEnabled: Boolean = false
)