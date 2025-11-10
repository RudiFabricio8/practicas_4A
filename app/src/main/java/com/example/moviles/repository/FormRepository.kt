package com.example.moviles.repository

import com.example.moviles.data.local.dao.FormDao
import com.example.moviles.data.local.entity.FormEntry
import kotlinx.coroutines.flow.Flow

class FormRepository(private val formDao: FormDao) {

    val allEntries: Flow<List<FormEntry>> = formDao.getAllEntries()

    suspend fun insert(entry: FormEntry) {
        formDao.insertEntry(entry)
    }

    suspend fun delete(entry: FormEntry) {
        formDao.deleteEntry(entry)
    }

    suspend fun deleteAll() {
        formDao.deleteAllEntries()
    }
}