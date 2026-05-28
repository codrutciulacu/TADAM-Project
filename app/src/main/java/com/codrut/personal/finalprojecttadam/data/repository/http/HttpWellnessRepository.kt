package com.codrut.personal.finalprojecttadam.data.repository.http

import com.codrut.personal.finalprojecttadam.data.local.dao.MoodEntryDao
import com.codrut.personal.finalprojecttadam.data.local.entity.toDomain
import com.codrut.personal.finalprojecttadam.data.local.entity.toEntity
import com.codrut.personal.finalprojecttadam.data.model.MoodEntry
import com.codrut.personal.finalprojecttadam.data.remote.SaveMoodRequest
import com.codrut.personal.finalprojecttadam.data.remote.TadamApiService
import com.codrut.personal.finalprojecttadam.data.repository.WellnessRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class HttpWellnessRepository(
    private val api: TadamApiService,
    private val dao: MoodEntryDao,
) : WellnessRepository {
    override fun getTodayMood(): Flow<MoodEntry?> = channelFlow {
        launch {
            dao.getLatest().map { it?.toDomain() }.collect { send(it) }
        }
        runCatching {
            val remote = api.getTodayMood()
            if (remote != null) dao.upsert(remote.toEntity())
        }
    }

    override suspend fun saveMoodEntry(entry: MoodEntry) {
        dao.upsert(entry.toEntity())
        runCatching { api.saveMood(SaveMoodRequest(mood = entry.mood.name)) }
    }
}
