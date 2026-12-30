package com.example.lab.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AdventureDao {

    @Query(
        "SELECT * FROM adventures" +
                " ORDER BY id DESC")

    fun getAll(): Flow<List<AdventureEntity>>

    @Query("SELECT * FROM adventures WHERE id = :id")
    fun getById(id: Int): Flow<AdventureEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(adventure: AdventureEntity)

    @Update
    suspend fun update(adventure: AdventureEntity)

    @Delete
    suspend fun delete(adventure: AdventureEntity)
}
