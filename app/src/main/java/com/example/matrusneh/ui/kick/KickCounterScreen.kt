package com.example.matrusneh.ui.kick

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.matrusneh.ui.components.MatruGradientBackground
import kotlin.math.max

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KickCounterScreen(
    onBack: () -> Unit,
    viewModel: KickCounterViewModel = hiltViewModel(),
) {
    val today by viewModel.todayCount.collectAsStateWithLifecycle()
    val hourly by viewModel.kicksPerHourWeek.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val pulse = rememberInfiniteTransition(label = "kickPulse")
    val pulseScale by pulse.animateFloat(
        initialValue = 1f,
        targetValue = 1.03f,
        animationSpec = infiniteRepeatable(
            tween(1200),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "pulse",
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kick counter") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
    ) { padding ->
        MatruGradientBackground {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Tap once each time you feel a kick\n(Double taps within 1 second are ignored)",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Today’s total kicks",
                    style = MaterialTheme.typography.titleMedium,
                )
                Text(
                    text = today.toString(),
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    onClick = {
                        val recorded = viewModel.registerKick()
                        if (!recorded) {
                            android.widget.Toast.makeText(
                                context,
                                "Please wait a moment between taps",
                                android.widget.Toast.LENGTH_SHORT,
                            ).show()
                        }
                    },
                    modifier = Modifier
                        .size(200.dp)
                        .scale(pulseScale),
                    shape = CircleShape,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                    ),
                    elevation = CardDefaults.cardElevation(8.dp),
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "TAP",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onPrimary,
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
                Text("Kicks per hour (last 7 days)", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                HourlyBarChart(buckets = hourly)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Tip: Count within the same hour chart helps you notice quiet periods.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun HourlyBarChart(buckets: List<Int>) {
    val maxVal = max(buckets.maxOrNull() ?: 0, 1)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .padding(12.dp),
            ) {
            val barWidth = size.width / 24f
            val chartHeight = size.height - 24f
            for (h in 0 until 24) {
                val count = buckets.getOrElse(h) { 0 }
                val barH = chartHeight * (count.toFloat() / maxVal)
                val left = h * barWidth + barWidth * 0.12f
                val top = chartHeight - barH + 12f
                drawRoundRect(
                    color = androidx.compose.ui.graphics.Color(0xFFE879A8),
                    topLeft = Offset(left, top),
                    size = Size(barWidth * 0.76f, barH),
                    cornerRadius = CornerRadius(4f, 4f),
                )
            }
            drawLine(
                color = androidx.compose.ui.graphics.Color.Gray.copy(alpha = 0.4f),
                start = Offset(0f, chartHeight + 12f),
                end = Offset(size.width, chartHeight + 12f),
                strokeWidth = 2f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f)),
            )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text("0h", style = MaterialTheme.typography.labelSmall)
                Text("12h", style = MaterialTheme.typography.labelSmall)
                Text("23h", style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}
