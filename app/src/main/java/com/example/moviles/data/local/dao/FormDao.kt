package com.example.moviles.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Delete
import com.example.moviles.data.local.entity.FormEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface FormDao {

    @Query("SELECT * FROM form_entries ORDER BY id DESC")
    fun getAllEntries(): Flow<List<FormEntry>>

    @Insert
    suspend fun insertEntry(entry: FormEntry)

    @Delete
    suspend fun deleteEntry(entry: FormEntry)

    @Query("DELETE FROM form_entries")
    suspend fun deleteAllEntries()
}