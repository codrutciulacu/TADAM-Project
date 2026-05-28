package com.codrut.personal.finalprojecttadam.data.repository

import com.codrut.personal.finalprojecttadam.data.model.Album
import kotlinx.coroutines.flow.Flow

interface MemoryBookRepository {
    fun getAlbums(): Flow<List<Album>>
}
