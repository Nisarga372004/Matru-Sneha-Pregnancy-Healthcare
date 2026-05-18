package com.example.matrusneh.ui.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.matrusneh.ui.components.MatruGradientBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onBack: () -> Unit,
    viewModel: ProfileViewModel = hiltViewModel(),
) {
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val dark by viewModel.darkMode.collectAsStateWithLifecycle()

    var name by remember { mutableStateOf("") }
    var lmpMillis by remember { mutableStateOf<Long?>(null) }
    var showLmpPicker by remember { mutableStateOf(false) }
    val lmpPickerState = rememberDatePickerState(initialSelectedDateMillis = lmpMillis)

    LaunchedEffect(profile) {
        name = profile?.displayName.orEmpty()
        lmpMillis = profile?.lmpDateMillis
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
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
                    "Your details stay only on this phone.",
                    style = MaterialTheme.typography.bodyMedium,
                )
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Your name") },
                    singleLine = true,
                )
                Button(onClick = { showLmpPicker = true }, modifier = Modifier.fillMaxWidth()) {
                    Text(
                        if (lmpMillis != null) {
                            "Change last period start date"
                        } else {
                            "Choose last period start date"
                        },
                    )
                }
                if (lmpMillis != null) {
                    Text(
                        "LMP saved — week updates use this date.",
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text("Dark mode", style = MaterialTheme.typography.bodyLarge)
                    Switch(checked = dark, onCheckedChange = viewModel::setDarkMode)
                }
                Button(
                    onClick = { viewModel.save(name, lmpMillis) },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Save")
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    if (showLmpPicker) {
        DatePickerDialog(
            onDismissRequest = { showLmpPicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        lmpPickerState.selectedDateMillis?.let { lmpMillis = it }
                        showLmpPicker = false
                    },
                ) {
                    Text("Use this date")
                }
            },
            dismissButton = {
                TextButton(onClick = { showLmpPicker = false }) {
                    Text("Cancel")
                }
            },
        ) {
            DatePicker(state = lmpPickerState)
        }
    }
}
