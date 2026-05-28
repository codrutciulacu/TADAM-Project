package com.codrut.personal.finalprojecttadam.data.repository

import com.codrut.personal.finalprojecttadam.data.model.DayPlanItem
import kotlinx.coroutines.flow.Flow

interface DayPlanRepository {
    fun getDayPlan(): Flow<List<DayPlanItem>>
    suspend fun addItem(item: DayPlanItem)
    suspend fun removeItem(id: String)
}
