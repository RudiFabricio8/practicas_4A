package com.example.coroutines

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.coroutines.presentation.navegation.NavManager
import com.example.coroutines.presentation.viewmodel.CoroutinesViewModel
import com.example.coroutines.ui.theme.CoroutinesTheme
import kotlin.getValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: CoroutinesViewModel by viewModels()
            CoroutinesTheme {
                NavManager(viewModel)
            }
        }
    }
}