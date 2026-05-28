package com.codrut.personal.finalprojecttadam.data.repository.http

import com.codrut.personal.finalprojecttadam.data.local.dao.UserDao
import com.codrut.personal.finalprojecttadam.data.local.entity.toDomain
import com.codrut.personal.finalprojecttadam.data.local.entity.toEntity
import com.codrut.personal.finalprojecttadam.data.model.User
import com.codrut.personal.finalprojecttadam.data.remote.TadamApiService
import com.codrut.personal.finalprojecttadam.data.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class HttpUserRepository(
    private val api: TadamApiService,
    private val dao: UserDao,
) : UserRepository {
    override fun getUser(): Flow<User> = channelFlow {
        launch {
            dao.get().filterNotNull().map { it.toDomain() }.collect { send(it) }
        }
        runCatching { dao.upsert(api.getUser().toDomain().toEntity()) }
    }
}
