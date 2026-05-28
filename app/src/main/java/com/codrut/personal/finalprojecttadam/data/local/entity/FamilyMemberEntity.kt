package com.codrut.personal.finalprojecttadam.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.codrut.personal.finalprojecttadam.data.model.ColorToken
import com.codrut.personal.finalprojecttadam.data.model.FamilyMember
import com.codrut.personal.finalprojecttadam.data.remote.FamilyMemberDto

@Entity(tableName = "family_member")
data class FamilyMemberEntity(
    @PrimaryKey val id: String,
    val name: String,
    val relation: String,
    val emoji: String,
    val phoneNumber: String,
    val color: String,
)

fun FamilyMemberEntity.toDomain() = FamilyMember(
    id = id, name = name, relation = relation, emoji = emoji, phoneNumber = phoneNumber,
    color = runCatching { ColorToken.valueOf(color) }.getOrDefault(ColorToken.SoftWhite),
)

fun FamilyMemberDto.toEntity() = FamilyMemberEntity(id = id, name = name, relation = relation, emoji = emoji, phoneNumber = phoneNumber, color = color)
