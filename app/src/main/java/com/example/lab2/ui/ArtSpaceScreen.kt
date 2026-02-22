package com.example.lab2.ui

import android.content.res.Configuration
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab2.ui.components.*

@Composable
fun ArtSpaceScreen(artViewModel: ArtSpaceViewModel = viewModel()) {
    val uiState by artViewModel.uiState.collectAsState()
    val configuration = LocalConfiguration.current

    if (configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) {
        Row(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ArtworkImage(uiState.currentArtwork, Modifier.weight(1f))
            Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                ArtworkInfo(uiState.currentArtwork)
                Spacer(Modifier.height(16.dp))
                NavigationControls(uiState.isPreviousEnabled, uiState.isNextEnabled, artViewModel::onPrevious, artViewModel::onNext)
            }
        }
    } else {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            ArtworkImage(uiState.currentArtwork)
            Spacer(Modifier.height(16.dp))
            ArtworkInfo(uiState.currentArtwork)
            Spacer(Modifier.height(24.dp))
            NavigationControls(uiState.isPreviousEnabled, uiState.isNextEnabled, artViewModel::onPrevious, artViewModel::onNext)
        }
    }
}