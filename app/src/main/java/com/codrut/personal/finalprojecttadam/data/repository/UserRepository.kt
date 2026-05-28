package com.codrut.personal.finalprojecttadam.data.repository

import com.codrut.personal.finalprojecttadam.data.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUser(): Flow<User>
}
