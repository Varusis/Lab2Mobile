package com.example.lab2.ui

import androidx.lifecycle.ViewModel
import com.example.lab2.R
import com.example.lab2.model.Artwork
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ArtSpaceViewModel : ViewModel() {

    private val artworks = listOf(
        Artwork(R.drawable.art1, R.string.art1_title, R.string.art1_artist, R.string.art1_year),
        Artwork(R.drawable.art2, R.string.art2_title, R.string.art2_artist, R.string.art2_year),
        Artwork(R.drawable.art3, R.string.art3_title, R.string.art3_artist, R.string.art3_year)
    )

    private val _uiState = MutableStateFlow(ArtSpaceUiState(currentArtwork = artworks[0]))
    val uiState: StateFlow<ArtSpaceUiState> = _uiState.asStateFlow()

    fun onNext() {
        if (_uiState.value.currentIndex < artworks.size - 1) {
            updateState(_uiState.value.currentIndex + 1)
        }
    }

    fun onPrevious() {
        if (_uiState.value.currentIndex > 0) {
            updateState(_uiState.value.currentIndex - 1)
        }
    }

    private fun updateState(newIndex: Int) {
        _uiState.update { it.copy(
            currentIndex = newIndex,
            currentArtwork = artworks[newIndex],
            isNextEnabled = newIndex < artworks.size - 1,
            isPreviousEnabled = newIndex > 0
        )}
    }
}