package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.UserPrefsRepository
import com.example.ui.ServiceGuideApp
import com.example.ui.theme.ServiceGuideTheme
import com.example.viewmodel.ServiceGuideViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val prefsRepository = UserPrefsRepository(applicationContext)
        setContent {
            ServiceGuideTheme {
                val guideViewModel: ServiceGuideViewModel = viewModel(
                    factory = ServiceGuideViewModel.Factory(prefsRepository)
                )
                ServiceGuideApp(viewModel = guideViewModel)
            }
        }
    }
}
