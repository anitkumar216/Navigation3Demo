package com.anitkumar.navigation3demo.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier


@Composable
fun WelcomeScreenUi(
    modifier: Modifier,
    navigateToDashboardScreen: (String) -> Unit
) {

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {

        Button(
            onClick = {
                navigateToDashboardScreen("Data from Welcome Screen")
            }
        ) {
            Text(
                text = "Go To Dashboard Screen"
            )
        }

    }

}