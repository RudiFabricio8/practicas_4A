package com.example.moviles.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.moviles.data.local.AppDatabase
import com.example.moviles.data.local.entity.FormEntry
import com.example.moviles.repository.FormRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class FormViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: FormRepository
    val allEntries: Flow<List<FormEntry>>

    var nameInput by mutableStateOf("")
        private set

    var emailInput by mutableStateOf("")
        private set

    init {
        val formDao = AppDatabase.getDatabase(application).formDao()
        repository = FormRepository(formDao)
        allEntries = repository.allEntries
    }

    fun updateName(newName: String) {
        nameInput = newName
    }

    fun updateEmail(newEmail: String) {
        emailInput = newEmail
    }

    fun saveEntry() {
        if (nameInput.isNotBlank() && emailInput.isNotBlank()) {
            viewModelScope.launch {
                repository.insert(FormEntry(name = nameInput, email = emailInput))
                nameInput = ""
                emailInput = ""
            }
        }
    }

    fun deleteEntry(entry: FormEntry) {
        viewModelScope.launch {
            repository.delete(entry)
        }
    }

    fun deleteAllEntries() {
        viewModelScope.launch {
            repository.deleteAll()
        }
    }
}