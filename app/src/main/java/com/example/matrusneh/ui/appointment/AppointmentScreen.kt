package com.example.matrusneh.ui.appointment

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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.matrusneh.ui.components.MatruGradientBackground
import kotlinx.coroutines.delay
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppointmentScreen(
    onBack: () -> Unit,
    viewModel: AppointmentViewModel = hiltViewModel(),
) {
    val ui by viewModel.ui.collectAsStateWithLifecycle()
    var showPicker by remember { mutableStateOf(false) }
    var showClearConfirm by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    var tick by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(ui.millis) {
        while (true) {
            delay(1000)
            tick = System.currentTimeMillis()
        }
    }

    val millis = ui.millis
    val zone = ZoneId.systemDefault()
    val countdownText = remember(millis, tick) {
        if (millis == null) return@remember ""
        val remaining = millis - tick
        if (remaining <= 0L) return@remember "Visit time reached or passed — please follow your clinic plan."
        val totalSec = remaining / 1000
        val d = totalSec / 86_400
        val hours = (totalSec % 86_400) / 3600
        val minutes = (totalSec % 3600) / 60
        val seconds = totalSec % 60
        "${d}d ${hours}h ${minutes}m ${seconds}s"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Check-up countdown") },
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
                    text = "Choose your next scan or vaccination date. We remind you one day before at 9:00.",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Button(onClick = { showPicker = true }, modifier = Modifier.fillMaxWidth()) {
                    Text("Pick appointment date")
                }
                OutlinedButton(
                    onClick = { showClearConfirm = true },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = millis != null,
                ) {
                    Text("Clear appointment")
                }
                if (millis != null) {
                    val localDate = Instant.ofEpochMilli(millis).atZone(zone).toLocalDate()
                    val formatted = DateTimeFormatter.ofPattern("EEE, d MMM yyyy", Locale.getDefault())
                        .format(localDate)
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                        ),
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Next visit", style = MaterialTheme.typography.labelMedium)
                            Text(formatted, style = MaterialTheme.typography.titleLarge)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "Days until (calendar): ${ui.daysRemaining ?: 0}",
                                style = MaterialTheme.typography.bodyLarge,
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Countdown", style = MaterialTheme.typography.labelMedium)
                            Text(countdownText, style = MaterialTheme.typography.titleMedium)
                        }
                    }
                }
            }
        }
    }

    if (showPicker) {
        DatePickerDialog(
            onDismissRequest = { showPicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { picked ->
                            viewModel.saveAppointment(picked)
                        }
                        showPicker = false
                    },
                ) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showPicker = false }) {
                    Text("Cancel")
                }
            },
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showClearConfirm) {
        AlertDialog(
            onDismissRequest = { showClearConfirm = false },
            title = { Text("Clear appointment?") },
            text = { Text("Reminders for this visit will be cancelled.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.clearAppointment()
                        showClearConfirm = false
                    },
                ) {
                    Text("Clear")
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearConfirm = false }) {
                    Text("Keep")
                }
            },
        )
    }
}
