package com.example.matrusneh.ui.health

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.matrusneh.R
import com.example.matrusneh.ui.components.MatruGradientBackground
import com.example.matrusneh.ui.theme.AlertRed
import com.example.matrusneh.ui.theme.AlertRedContainer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HealthAlertScreen(
    onBack: () -> Unit,
    viewModel: HealthAlertViewModel = hiltViewModel(),
) {
    var active by remember { mutableStateOf<DangerSymptom?>(null) }
    val context = LocalContext.current
    val helpline = stringResource(R.string.emergency_helpline)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Health alert") },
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
                Text(
                    "If you notice any of these red-flag signs, act today. This screen is for education and does not replace a doctor.",
                    style = MaterialTheme.typography.bodyMedium,
                )
                viewModel.symptoms.forEach { s ->
                    FilterChip(
                        selected = active?.id == s.id,
                        onClick = {
                            active = s
                            viewModel.logSymptom(s.id)
                        },
                        label = { Text(s.label) },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
                if (active != null) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = AlertRedContainer,
                        ),
                    ) {
                        Column(Modifier.padding(20.dp)) {
                            Text(
                                "URGENT: ${active!!.label}",
                                style = MaterialTheme.typography.titleLarge,
                                color = AlertRed,
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(active!!.advice, style = MaterialTheme.typography.bodyLarge)
                            Spacer(Modifier.height(16.dp))
                            Button(
                                onClick = {
                                    val intent = Intent(Intent.ACTION_DIAL).apply {
                                        data = Uri.parse("tel:$helpline")
                                    }
                                    context.startActivity(intent)
                                },
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center,
                                ) {
                                    Icon(Icons.Filled.Phone, contentDescription = null)
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        stringResource(R.string.emergency_call) + " ($helpline)",
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
