package com.example.matrusneh.ui.week

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.matrusneh.ui.components.MatruGradientBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeekTrackerScreen(
    onBack: () -> Unit,
    viewModel: WeekTrackerViewModel = hiltViewModel(),
) {
    val ui by viewModel.ui.collectAsStateWithLifecycle()
    val week = ui.currentWeek
    val growth = ui.growth
    val progress = ((week ?: 0).coerceIn(0, 40)) / 40f

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pregnancy week & growth") },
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
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (week == null) {
                    Text(
                        "Add your last menstrual period (LMP) in Profile to see your current week and baby’s growth card.",
                        style = MaterialTheme.typography.bodyLarge,
                    )
                } else {
                    Text("Current week (from LMP)", style = MaterialTheme.typography.labelLarge)
                    Text(
                        "Week $week of 40",
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp),
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    growth?.let { g ->
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            ),
                        ) {
                            Column(Modifier.padding(16.dp)) {
                                Text("This week’s milestone", style = MaterialTheme.typography.titleMedium)
                                Spacer(Modifier.height(8.dp))
                                Text(g.milestoneEn, style = MaterialTheme.typography.bodyLarge)
                                Spacer(Modifier.height(6.dp))
                                Text(g.milestoneKn, style = MaterialTheme.typography.bodyMedium)
                                Spacer(Modifier.height(16.dp))
                                Text("Care tip", style = MaterialTheme.typography.titleMedium)
                                Spacer(Modifier.height(8.dp))
                                Text(g.careTipEn, style = MaterialTheme.typography.bodyLarge)
                                Spacer(Modifier.height(6.dp))
                                Text(g.careTipKn, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }
        }
    }
}
