package com.codrut.personal.finalprojecttadam.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.codrut.personal.finalprojecttadam.data.local.entity.DayPlanItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DayPlanDao {
    @Query("SELECT * FROM day_plan_item")
    fun getAll(): Flow<List<DayPlanItemEntity>>

    @Upsert
    suspend fun upsertAll(items: List<DayPlanItemEntity>)

    @Upsert
    suspend fun upsert(item: DayPlanItemEntity)

    @Query("DELETE FROM day_plan_item WHERE id = :id")
    suspend fun delete(id: String)

    @Query("DELETE FROM day_plan_item")
    suspend fun deleteAll()
}
