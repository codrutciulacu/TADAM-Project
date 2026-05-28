package com.codrut.personal.finalprojecttadam.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.codrut.personal.finalprojecttadam.data.local.entity.AlbumEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AlbumDao {
    @Query("SELECT * FROM album")
    fun getAll(): Flow<List<AlbumEntity>>

    @Upsert
    suspend fun upsertAll(albums: List<AlbumEntity>)
}
