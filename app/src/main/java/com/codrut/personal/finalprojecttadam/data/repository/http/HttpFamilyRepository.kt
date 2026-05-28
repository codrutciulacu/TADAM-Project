package com.codrut.personal.finalprojecttadam.data.repository.http

import com.codrut.personal.finalprojecttadam.data.local.dao.FamilyDao
import com.codrut.personal.finalprojecttadam.data.local.entity.toDomain
import com.codrut.personal.finalprojecttadam.data.local.entity.toEntity
import com.codrut.personal.finalprojecttadam.data.model.FamilyMember
import com.codrut.personal.finalprojecttadam.data.remote.TadamApiService
import com.codrut.personal.finalprojecttadam.data.repository.FamilyRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class HttpFamilyRepository(
    private val api: TadamApiService,
    private val dao: FamilyDao,
) : FamilyRepository {
    override fun getFamilyMembers(): Flow<List<FamilyMember>> = channelFlow {
        launch {
            dao.getAll().map { entities -> entities.map { it.toDomain() } }.collect { send(it) }
        }
        runCatching { dao.upsertAll(api.getFamilyMembers().map { it.toEntity() }) }
    }
}
