package br.com.ada.movieapp.screens.details

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun DetailsScreen() {
    Scaffold { innerPadding ->
        Text(
            modifier = Modifier.padding(innerPadding),
            text = "Details Screen"
        )
    }
}