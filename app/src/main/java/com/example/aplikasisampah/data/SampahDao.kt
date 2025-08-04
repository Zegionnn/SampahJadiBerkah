package com.example.aplikasisampah.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
@Dao
interface SampahDao {
    @Insert
    suspend fun insert(sampah: Sampah)

    @Update
    suspend fun update(sampah: Sampah)

    @Delete
    suspend fun delete(sampah: Sampah)

    @Query("SELECT * FROM Sampah WHERE dikonfirmasi = 0")
    suspend fun getPendingSampah(): List<Sampah>

    @Query("SELECT * FROM Sampah WHERE dikonfirmasi = 1")
    suspend fun getConfirmedSampah(): List<Sampah>
}
