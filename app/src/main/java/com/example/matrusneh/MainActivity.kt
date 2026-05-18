package com.example.matrusneh

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.app.ActivityCompat
import com.example.matrusneh.data.datastore.AppPreferences
import com.example.matrusneh.ui.MatruSnehApp
import com.example.matrusneh.ui.theme.MatruSnehTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var appPreferences: AppPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                0,
            )
        }
        setContent {
            val darkPref by appPreferences.darkMode.collectAsState(initial = isSystemInDarkTheme())
            MatruSnehTheme(darkTheme = darkPref, dynamicColor = false) {
                MatruSnehApp()
            }
        }
    }
}
