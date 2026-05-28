package com.codrut.personal.finalprojecttadam.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.codrut.personal.finalprojecttadam.data.model.ColorToken
import com.codrut.personal.finalprojecttadam.data.model.DayPlanItem
import com.codrut.personal.finalprojecttadam.data.remote.DayPlanItemDto

@Entity(tableName = "day_plan_item")
data class DayPlanItemEntity(
    @PrimaryKey val id: String,
    val time: String,
    val emoji: String,
    val title: String,
    val color: String,
)

fun DayPlanItemEntity.toDomain() = DayPlanItem(
    id = id, time = time, emoji = emoji, title = title,
    color = runCatching { ColorToken.valueOf(color) }.getOrDefault(ColorToken.SoftWhite),
)

fun DayPlanItem.toEntity() = DayPlanItemEntity(id = id, time = time, emoji = emoji, title = title, color = color.name)
fun DayPlanItemDto.toEntity() = DayPlanItemEntity(id = id, time = time, emoji = emoji, title = title, color = color)
