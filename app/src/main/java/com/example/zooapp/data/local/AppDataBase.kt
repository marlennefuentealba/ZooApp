package com.example.zooapp.data.local

import androidx.room.*

@Dao
interface AnimalDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(animales: List<AnimalEntity>)

    @Query("SELECT * FROM animals")
    suspend fun getAll(): List<AnimalEntity>
}