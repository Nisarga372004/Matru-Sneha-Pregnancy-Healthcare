package com.example.matrusneh.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.matrusneh.ui.theme.Cream
import com.example.matrusneh.ui.theme.Pink80
import com.example.matrusneh.ui.theme.Purple80

@Composable
fun MatruGradientBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Pink80.copy(alpha = 0.35f),
                        Cream,
                        Purple80.copy(alpha = 0.25f),
                        Color.White,
                    ),
                ),
            ),
        content = content,
    )
}
