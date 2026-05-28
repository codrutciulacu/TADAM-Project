package com.codrut.personal.finalprojecttadam.data.repository.http

import com.codrut.personal.finalprojecttadam.data.local.dao.DayPlanDao
import com.codrut.personal.finalprojecttadam.data.local.entity.toDomain
import com.codrut.personal.finalprojecttadam.data.local.entity.toEntity
import com.codrut.personal.finalprojecttadam.data.model.DayPlanItem
import com.codrut.personal.finalprojecttadam.data.remote.AddDayPlanItemRequest
import com.codrut.personal.finalprojecttadam.data.remote.TadamApiService
import com.codrut.personal.finalprojecttadam.data.repository.DayPlanRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class HttpDayPlanRepository(
    private val api: TadamApiService,
    private val dao: DayPlanDao,
) : DayPlanRepository {
    override fun getDayPlan(): Flow<List<DayPlanItem>> = channelFlow {
        launch {
            dao.getAll().map { entities -> entities.map { it.toDomain() } }.collect { send(it) }
        }
        runCatching {
            val remote = api.getDayPlan()
            dao.deleteAll()
            dao.upsertAll(remote.map { it.toEntity() })
        }
    }

    override suspend fun addItem(item: DayPlanItem) {
        dao.upsert(item.toEntity())
        runCatching {
            api.addDayPlanItem(AddDayPlanItemRequest(time = item.time, emoji = item.emoji, title = item.title, color = item.color.name))
        }
    }

    override suspend fun removeItem(id: String) {
        dao.delete(id)
        runCatching { api.deleteDayPlanItem(id) }
    }
}
