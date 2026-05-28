package com.codrut.personal.finalprojecttadam.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.codrut.personal.finalprojecttadam.data.local.entity.FamilyMemberEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FamilyDao {
    @Query("SELECT * FROM family_member")
    fun getAll(): Flow<List<FamilyMemberEntity>>

    @Upsert
    suspend fun upsertAll(members: List<FamilyMemberEntity>)
}
