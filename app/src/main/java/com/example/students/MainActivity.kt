package com.example.students

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.students.viewmodel.StudentViewModel
import com.example.students.presentation.navegation.NavManager
import com.example.students.ui.theme.StudentsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val studentViewModel = ViewModelProvider(this)[StudentViewModel::class.java]
        enableEdgeToEdge()
        setContent {
            StudentsTheme {
                NavManager(studentViewModel)
            }
        }
    }
}