package com.codrut.personal.finalprojecttadam.data.repository.http

import com.codrut.personal.finalprojecttadam.data.local.dao.AlbumDao
import com.codrut.personal.finalprojecttadam.data.local.entity.toDomain
import com.codrut.personal.finalprojecttadam.data.local.entity.toEntity
import com.codrut.personal.finalprojecttadam.data.model.Album
import com.codrut.personal.finalprojecttadam.data.remote.TadamApiService
import com.codrut.personal.finalprojecttadam.data.repository.MemoryBookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class HttpMemoryBookRepository(
    private val api: TadamApiService,
    private val dao: AlbumDao,
) : MemoryBookRepository {
    override fun getAlbums(): Flow<List<Album>> = channelFlow {
        launch {
            dao.getAll().map { entities -> entities.map { it.toDomain() } }.collect { send(it) }
        }
        runCatching { dao.upsertAll(api.getAlbums().map { it.toEntity() }) }
    }
}
