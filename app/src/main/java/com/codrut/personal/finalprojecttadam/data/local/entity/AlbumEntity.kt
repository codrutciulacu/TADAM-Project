package com.codrut.personal.finalprojecttadam.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.codrut.personal.finalprojecttadam.data.model.Album
import com.codrut.personal.finalprojecttadam.data.model.ColorToken
import com.codrut.personal.finalprojecttadam.data.remote.AlbumDto

@Entity(tableName = "album")
data class AlbumEntity(
    @PrimaryKey val id: String,
    val name: String,
    val emoji: String,
    val color: String,
)

fun AlbumEntity.toDomain() = Album(
    id = id, name = name, emoji = emoji,
    color = runCatching { ColorToken.valueOf(color) }.getOrDefault(ColorToken.SoftWhite),
)

fun AlbumDto.toEntity() = AlbumEntity(id = id, name = name, emoji = emoji, color = color)
