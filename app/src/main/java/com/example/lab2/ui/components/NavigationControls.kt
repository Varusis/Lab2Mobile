package com.example.lab2.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.lab2.R

@Composable
fun NavigationControls(
    isPrevEnabled: Boolean,
    isNextEnabled: Boolean,
    onPrev: () -> Unit,
    onNext: () -> Unit
) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
        Button(onClick = onPrev, enabled = isPrevEnabled, modifier = Modifier.widthIn(min = 120.dp)) {
            Text(stringResource(R.string.previous))
        }
        Button(onClick = onNext, enabled = isNextEnabled, modifier = Modifier.widthIn(min = 120.dp)) {
            Text(stringResource(R.string.next))
        }
    }
}