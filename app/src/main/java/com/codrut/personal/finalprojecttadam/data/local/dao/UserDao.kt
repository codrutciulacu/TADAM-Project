package com.codrut.personal.finalprojecttadam.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.codrut.personal.finalprojecttadam.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM user LIMIT 1")
    fun get(): Flow<UserEntity?>

    @Upsert
    suspend fun upsert(user: UserEntity)
}
