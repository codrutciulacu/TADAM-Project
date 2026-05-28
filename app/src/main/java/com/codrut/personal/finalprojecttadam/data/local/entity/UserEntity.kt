package com.codrut.personal.finalprojecttadam.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.codrut.personal.finalprojecttadam.data.model.User

@Entity(tableName = "user")
data class UserEntity(
    @PrimaryKey val id: String,
    val name: String,
)

fun UserEntity.toDomain() = User(id = id, name = name)
fun User.toEntity() = UserEntity(id = id, name = name)
